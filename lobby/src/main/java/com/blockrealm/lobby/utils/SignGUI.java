package com.blockrealm.lobby.utils;

import com.blockrealm.lobby.LobbyPlugin;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.function.BiConsumer;

public class SignGUI {

    private final LobbyPlugin plugin;

    public SignGUI(LobbyPlugin plugin) {
        this.plugin = plugin;
    }

    public void open(Player player, String[] defaultLines, BiConsumer<Player, String[]> response) {
        try {
            new SignMenuFactory(player, defaultLines, response).open();
        } catch (Exception e) {
            e.printStackTrace();
            player.sendMessage("§cError opening Sign GUI.");
        }
    }

    private class SignMenuFactory {
        private final Player player;
        private final String[] lines;
        private final BiConsumer<Player, String[]> response;
        private Object position;

        public SignMenuFactory(Player player, String[] lines, BiConsumer<Player, String[]> response) {
            this.player = player;
            this.lines = lines;
            this.response = response;
        }

        public void open() throws Exception {
            org.bukkit.Location loc = player.getLocation();
            int x = loc.getBlockX();
            int y = 0;
            int z = loc.getBlockZ();

            Class<?> blockPositionClass = getNMSClass("BlockPosition");
            Constructor<?> blockPositionConstructor = blockPositionClass.getConstructor(int.class, int.class,
                    int.class);
            this.position = blockPositionConstructor.newInstance(x, y, z);

            Object entityPlayer = getEntityPlayer(player);
            Object playerConnection = entityPlayer.getClass().getField("playerConnection").get(entityPlayer);

            
            Class<?> packetBlockChangeClass = getNMSClass("PacketPlayOutBlockChange");
            Class<?> worldClass = getNMSClass("World");
            Object world = entityPlayer.getClass().getMethod("getWorld").invoke(entityPlayer);
            Object packetBlockChange = packetBlockChangeClass.getConstructor(worldClass, blockPositionClass)
                    .newInstance(world, position);

            Class<?> blockClass = getNMSClass("Block");
            Object signBlock = blockClass.getMethod("getById", int.class).invoke(null, 63);
            Field blockField = packetBlockChangeClass.getField("block");
            blockField.setAccessible(true);
            try {
                Method fromLegacy = blockClass.getMethod("fromLegacyData", int.class);
                Object blockData = fromLegacy.invoke(signBlock, 0);
                blockField.set(packetBlockChange, blockData);
            } catch (Exception e) {
                e.printStackTrace();
            }
            sendPacket(playerConnection, packetBlockChange);

            
            Class<?> packetUpdateSignClass = getNMSClass("PacketPlayOutUpdateSign");
            Class<?> componentClass = getNMSClass("IChatBaseComponent");
            Class<?> textComponentClass = getNMSClass("ChatComponentText");

            Object[] components = (Object[]) java.lang.reflect.Array.newInstance(componentClass, 4);
            for (int i = 0; i < 4; i++) {
                String txt = (i < lines.length && lines[i] != null) ? lines[i] : "";
                components[i] = textComponentClass.getConstructor(String.class).newInstance(txt);
            }
            Object packetUpdate = packetUpdateSignClass
                    .getConstructor(worldClass, blockPositionClass, components.getClass())
                    .newInstance(world, position, components);
            sendPacket(playerConnection, packetUpdate);

            
            Class<?> packetOpenClass = getNMSClass("PacketPlayOutOpenSignEditor");
            Object packetOpen = packetOpenClass.getConstructor(blockPositionClass).newInstance(position);
            sendPacket(playerConnection, packetOpen);

            
            inject(playerConnection);
        }

        private void inject(Object playerConnection) {
            try {
                Object networkManager = playerConnection.getClass().getField("networkManager").get(playerConnection);
                Object channel = networkManager.getClass().getField("channel").get(networkManager);
                Object pipeline = channel.getClass().getMethod("pipeline").invoke(channel);

                Class<?> channelHandlerClass = Class.forName("io.netty.channel.ChannelHandler");

                
                Method getMethod = pipeline.getClass().getMethod("get", String.class);
                if (getMethod.invoke(pipeline, "SignGUI-" + player.getName()) != null) {
                    Method removeMethod = pipeline.getClass().getMethod("remove", String.class);
                    removeMethod.setAccessible(true);
                    removeMethod.invoke(pipeline, "SignGUI-" + player.getName());
                }

                
                InvocationHandler handler = new InvocationHandler() {
                    @Override
                    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
                        if (method.getName().equals("channelRead")) {
                            Object ctx = args[0]; 
                            Object msg = args[1]; 

                            if (msg.getClass().getSimpleName().equals("PacketPlayInUpdateSign")) {
                                Bukkit.getLogger().info("SignGUI: PacketPlayInUpdateSign received.");
                                Object pos = msg.getClass().getMethod("a").invoke(msg);
                                if (pos.equals(position)) {
                                    Bukkit.getLogger().info("SignGUI: Position matches.");
                                    Object[] raw = (Object[]) msg.getClass().getMethod("b").invoke(msg);
                                    String[] input = new String[4];
                                    for (int i = 0; i < 4; i++) {
                                        try {
                                            input[i] = (String) raw[i].getClass().getMethod("getText").invoke(raw[i]);
                                        } catch (Exception e) {
                                            
                                            try {
                                                
                                                input[i] = raw[i] != null ? raw[i].toString() : "";
                                            } catch (Exception ex) {
                                                input[i] = "";
                                            }
                                        }
                                        Bukkit.getLogger().info("SignGUI Line " + i + ": " + input[i]);
                                    }

                                    Bukkit.getScheduler().runTask(plugin, () -> {
                                        try {
                                            player.sendBlockChange(
                                                    new org.bukkit.Location(player.getWorld(),
                                                            ((Integer) getFieldValue(pos, "x")),
                                                            ((Integer) getFieldValue(pos, "y")),
                                                            ((Integer) getFieldValue(pos, "z"))),
                                                    Material.BEDROCK, (byte) 0);

                                            Bukkit.getLogger().info("SignGUI: Accepting response with input: "
                                                    + java.util.Arrays.toString(input));
                                            response.accept(player, input);

                                            Method removeMethod = pipeline.getClass().getMethod("remove", String.class);
                                            removeMethod.setAccessible(true);
                                            removeMethod.invoke(pipeline, "SignGUI-" + player.getName());
                                        } catch (Exception e) {
                                            e.printStackTrace();
                                        }
                                    });
                                    return null; 
                                } else {
                                    Bukkit.getLogger().info("SignGUI: Position DOES NOT match. Expected: " + position
                                            + ", Got: " + pos);
                                }
                            }

                            
                            ctx.getClass().getMethod("fireChannelRead", Object.class).invoke(ctx, msg);
                            return null;
                        }

                        
                        if (method.getName().equals("handlerAdded"))
                            return null;
                        if (method.getName().equals("handlerRemoved"))
                            return null;
                        if (method.getName().equals("exceptionCaught")) {
                            
                            Object ctx = args[0];
                            Throwable cause = (Throwable) args[1];
                            ctx.getClass().getMethod("fireExceptionCaught", Throwable.class).invoke(ctx, cause);
                            return null;
                        }
                        return null; 
                    }
                };

                
                
                
                Class<?> inboundHandlerClass = Class.forName("io.netty.channel.ChannelInboundHandler");

                Object proxy = Proxy.newProxyInstance(
                        inboundHandlerClass.getClassLoader(),
                        new Class[] { inboundHandlerClass }, 
                        handler);

                Method addBefore = pipeline.getClass().getMethod("addBefore", String.class, String.class,
                        channelHandlerClass);
                addBefore.invoke(pipeline, "packet_handler", "SignGUI-" + player.getName(), proxy);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void sendPacket(Object connection, Object packet) throws Exception {
        connection.getClass().getMethod("sendPacket", getNMSClass("Packet")).invoke(connection, packet);
    }

    private Class<?> getNMSClass(String name) throws ClassNotFoundException {
        String version = Bukkit.getServer().getClass().getPackage().getName().split("\\.")[3];
        return Class.forName("net.minecraft.server." + version + "." + name);
    }

    private Object getEntityPlayer(Player player) throws Exception {
        return player.getClass().getMethod("getHandle").invoke(player);
    }

    private Object getFieldValue(Object obj, String fieldName) {
        try {
            Field f = obj.getClass().getDeclaredField(fieldName);
            f.setAccessible(true);
            return f.get(obj);
        } catch (Exception e) {
            return 0;
        }
    }
}

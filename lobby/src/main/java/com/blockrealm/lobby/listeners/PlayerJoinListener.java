package com.blockrealm.lobby.listeners;

import org.bukkit.ChatColor;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.Color;
import org.bukkit.FireworkEffect;
import org.bukkit.entity.Firework;
import org.bukkit.inventory.meta.FireworkMeta;
import java.util.ArrayList;
import java.util.List;

public class PlayerJoinListener implements Listener {

    private final com.blockrealm.lobby.LobbyPlugin plugin;

    public PlayerJoinListener(com.blockrealm.lobby.LobbyPlugin plugin) {
        this.plugin = plugin;
    }

    private String getMsg(Player player, String key) {
        return plugin.getLanguageManager().getMessage(player, key);
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        event.setJoinMessage(null);
        Player player = event.getPlayer();

        
        for (int i = 0; i < 100; i++) {
            player.sendMessage("");
        }

        player.setGameMode(GameMode.ADVENTURE);
        player.setHealth(20);
        player.setFoodLevel(20);
        player.setSaturation(20);
        player.getInventory().clear();
        player.getInventory().setArmorContents(null);

        
        java.util.UUID uuid = player.getUniqueId();
        com.blockrealm.utilities.database.PlayerRepository repo = plugin.getPlayerRepository();

        if (!repo.exists(uuid)) {
            
            repo.createPlayer(uuid, player.getName());
            spawnFireworks(player);

            
            String site = plugin.getConfig().getString("links.site");
            String loja = plugin.getConfig().getString("links.loja");
            String discord = plugin.getConfig().getString("links.discord");

            player.sendMessage(ChatColor.translateAlternateColorCodes('&', "&r"));
            String line1 = getMsg(player, "msg.welcome.line1").replace("%player%", player.getName());
            player.sendMessage(ChatColor.translateAlternateColorCodes('&', line1));
            player.sendMessage(ChatColor.translateAlternateColorCodes('&', getMsg(player, "msg.welcome.line2")));
            player.sendMessage(ChatColor.translateAlternateColorCodes('&', "&r"));
            player.sendMessage(ChatColor.translateAlternateColorCodes('&', "&f Site: &b" + site));
            player.sendMessage(ChatColor.translateAlternateColorCodes('&', "&f Discord: &b" + discord));
            player.sendMessage(ChatColor.translateAlternateColorCodes('&', "&f Loja: &b" + loja));
            player.sendMessage(ChatColor.translateAlternateColorCodes('&', "&r"));

            
            plugin.getAchievementManager().unlockAchievement(player, com.blockrealm.lobby.model.Achievement.FIRST_JOIN);
        } else {
            repo.updateLastLogin(uuid, player.getName());
        }

        
        com.blockrealm.utilities.managers.VanishManager vanishManager = plugin.getVanishManager();
        boolean isStaff = vanishManager.isStaff(player);

        if (isStaff) {
            vanishManager.setVanished(player, true);
        } else {
            com.blockrealm.utilities.database.PlayerData data = repo.getPlayer(uuid);
            if (data != null && data.getGroup() != com.blockrealm.utilities.utils.Group.MEMBRO) {
                String prefix = data.getGroup().getFormattedTag();
                for (Player p : org.bukkit.Bukkit.getOnlinePlayers()) {
                    String msg = getMsg(p, "msg.join.vip").replace("%prefix%", prefix).replace("%player%",
                            player.getName());
                    p.sendMessage(ChatColor.translateAlternateColorCodes('&', msg));
                }
            }
        }

        
        player.setPlayerTime(18000, false);

        
        com.blockrealm.utilities.database.PlayerData persistentData = repo.getPlayer(uuid);
        int visibilityState = (persistentData != null) ? persistentData.getVisibilityState() : 0;

        
        if (persistentData != null && persistentData.isMusicEnabled()) {
            plugin.getMusicManager().addListener(player);
        }

        
        if (plugin.getConfig().contains("lobby.world")) {
            org.bukkit.World world = org.bukkit.Bukkit.getWorld(plugin.getConfig().getString("lobby.world"));
            double x = plugin.getConfig().getDouble("lobby.x");
            double y = plugin.getConfig().getDouble("lobby.y");
            double z = plugin.getConfig().getDouble("lobby.z");
            float yaw = (float) plugin.getConfig().getDouble("lobby.yaw");
            float pitch = (float) plugin.getConfig().getDouble("lobby.pitch");
            org.bukkit.Location lobbyLoc = new org.bukkit.Location(world, x, y, z, yaw, pitch);

            
            if (persistentData != null && persistentData.getGroup() != com.blockrealm.utilities.utils.Group.MEMBRO) {
                lobbyLoc.add(0, 5, 0); 
                player.teleport(lobbyLoc);
                player.setAllowFlight(true);
                player.setFlying(true);
            } else {
                player.teleport(lobbyLoc);
                player.setAllowFlight(false);
                player.setFlying(false);
            }
        }

        com.blockrealm.lobby.LobbyPlugin.getInstance().getLogger().info("Giving lobby items to " + player.getName());
        giveLobbyItems(player);

        
        if (persistentData != null) {
            
            
            new org.bukkit.scheduler.BukkitRunnable() {
                @Override
                public void run() {
                    if (player.isOnline()) {
                        com.blockrealm.utilities.database.PlayerData fresh = plugin.getPlayerRepository()
                                .getPlayer(player.getUniqueId());
                        if (fresh != null && fresh.getCurrentPet() != null) {
                            plugin.getPetManager().spawnPet(player, fresh.getCurrentPet(),
                                    fresh.getCurrentPetName() != null ? fresh.getCurrentPetName() : "Pet");
                        }
                    }
                }
            }.runTaskLater(plugin, 20L);
        }

        
        if (persistentData != null) {
            new org.bukkit.scheduler.BukkitRunnable() {
                @Override
                public void run() {
                    if (player.isOnline()) {
                        com.blockrealm.utilities.database.PlayerData fresh = plugin.getPlayerRepository()
                                .getPlayer(player.getUniqueId());
                        if (fresh != null && fresh.getCurrentMorph() != null) {
                            org.bukkit.entity.EntityType type = plugin.getHotbarManager()
                                    .getEntityTypeFromPermission(fresh.getCurrentMorph());
                            if (type != null) {
                                plugin.getMorphManager().morphPlayer(player, type);
                            }
                        }
                    }
                }
            }.runTaskLater(plugin, 25L);
        }

        
        if (persistentData != null) {
            new org.bukkit.scheduler.BukkitRunnable() {
                @Override
                public void run() {
                    if (player.isOnline()) {
                        com.blockrealm.utilities.database.PlayerData fresh = plugin.getPlayerRepository()
                                .getPlayer(player.getUniqueId());
                        if (fresh != null && fresh.getCurrentMiniature() != null
                                && !fresh.getCurrentMiniature().isEmpty()) {
                            plugin.getMiniatureManager().spawnMiniature(player, fresh.getCurrentMiniature());
                        }
                    }
                }
            }.runTaskLater(plugin, 30L);
        }
    }

    @EventHandler
    public void onQuit(org.bukkit.event.player.PlayerQuitEvent event) {
        event.setQuitMessage(null);
        plugin.getMusicManager().removeListener(event.getPlayer());
        plugin.getPetManager().removePet(event.getPlayer());
        plugin.getMorphManager().unmorphPlayer(event.getPlayer());
        plugin.getMiniatureManager().removeMiniature(event.getPlayer());
    }

    private void giveLobbyItems(Player player) {
        plugin.getHotbarManager().giveHotbarItems(player);
        plugin.getHotbarManager().restoreCosmetics(player);
        plugin.getHotbarManager().validateEquippedCosmetics(player); 
        new com.blockrealm.lobby.tasks.WelcomeTask(player).runTaskTimer(plugin, 5L, 3L);
        com.blockrealm.lobby.utils.LobbyScoreboard.setScoreboard(player);
        plugin.getNametagManager().updateNametag(player);
        org.bukkit.Bukkit.getScheduler().runTaskLaterAsynchronously(plugin, () -> {
            com.blockrealm.utilities.database.FriendRepository friendRepo = plugin.getFriendRepository();
            if (friendRepo == null)
                return;
            java.util.List<java.util.UUID> friends = friendRepo.getFriends(player.getUniqueId());
            List<String> onlineFriends = new ArrayList<>();
            for (java.util.UUID friendId : friends) {
                org.bukkit.entity.Player p = org.bukkit.Bukkit.getPlayer(friendId);
                if (p != null && p.isOnline()) {
                    onlineFriends.add(p.getName());
                }
            }
            if (!onlineFriends.isEmpty()) {
                String names = String.join(", ", onlineFriends);
                String lang = plugin.getPlayerRepository().getPlayer(player.getUniqueId()).getLanguage();
                String friendLabel = "friends";
                if ("pt_BR".equals(lang) || "es_ES".equals(lang))
                    friendLabel = (onlineFriends.size() == 1) ? "amigo" : "amigos";
                else
                    friendLabel = (onlineFriends.size() == 1) ? "friend" : "friends";

                String msg = getMsg(player, "msg.friends.online")
                        .replace("%count%", String.valueOf(onlineFriends.size()))
                        .replace("%label%", friendLabel)
                        .replace("%names%", names);
                player.sendMessage(ChatColor.translateAlternateColorCodes('&', msg));
                player.playSound(player.getLocation(), org.bukkit.Sound.ORB_PICKUP, 1.0f, 1.5f);
            }
            java.util.List<java.util.UUID> requests = friendRepo.getPendingRequests(player.getUniqueId());
            if (!requests.isEmpty()) {
                String baseMsg = getMsg(player, "msg.friends.requests").replace("%count%",
                        String.valueOf(requests.size()));
                net.md_5.bungee.api.chat.TextComponent msg = new net.md_5.bungee.api.chat.TextComponent(
                        ChatColor.translateAlternateColorCodes('&', baseMsg));
                net.md_5.bungee.api.chat.TextComponent btn = new net.md_5.bungee.api.chat.TextComponent(
                        getMsg(player, "msg.friends.requests.view"));
                btn.setColor(net.md_5.bungee.api.ChatColor.GREEN);
                btn.setBold(true);
                btn.setClickEvent(new net.md_5.bungee.api.chat.ClickEvent(
                        net.md_5.bungee.api.chat.ClickEvent.Action.RUN_COMMAND, "/amigos pedidos"));
                btn.setHoverEvent(new net.md_5.bungee.api.chat.HoverEvent(
                        net.md_5.bungee.api.chat.HoverEvent.Action.SHOW_TEXT,
                        new net.md_5.bungee.api.chat.ComponentBuilder(getMsg(player, "msg.friends.requests.hover"))
                                .create()));
                msg.addExtra(btn);
                player.spigot().sendMessage(msg);
                player.playSound(player.getLocation(), org.bukkit.Sound.LEVEL_UP, 1.0f, 2.0f);
            }
        }, 40L);
    }

    private void spawnFireworks(Player player) {
        org.bukkit.scheduler.BukkitRunnable runnable = new org.bukkit.scheduler.BukkitRunnable() {
            int count = 0;

            @Override
            public void run() {
                if (count >= 3) {
                    this.cancel();
                    return;
                }
                org.bukkit.Location loc = player.getLocation().add(
                        java.util.concurrent.ThreadLocalRandom.current().nextDouble(-2, 2), 0,
                        java.util.concurrent.ThreadLocalRandom.current().nextDouble(-2, 2));
                Firework fw = (Firework) loc.getWorld().spawn(loc, Firework.class);
                FireworkMeta fm = fw.getFireworkMeta();
                fm.addEffect(FireworkEffect.builder().flicker(true).trail(true).with(FireworkEffect.Type.BALL_LARGE)
                        .withColor(Color.AQUA, Color.PURPLE, Color.ORANGE).withFade(Color.WHITE).build());
                fm.setPower(1);
                fw.setFireworkMeta(fm);
                count++;
            }
        };
        runnable.runTaskTimer(plugin, 0L, 10L);
    }
}

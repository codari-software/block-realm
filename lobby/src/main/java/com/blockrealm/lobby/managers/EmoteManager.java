package com.blockrealm.lobby.managers;

import com.blockrealm.lobby.LobbyPlugin;
import com.blockrealm.utilities.utils.Group;
import com.blockrealm.utilities.database.PlayerData;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Effect;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;

public class EmoteManager {

    private final LobbyPlugin plugin;

    public EmoteManager(LobbyPlugin plugin) {
        this.plugin = plugin;
    }

    public enum EmoteType {
        LOVE("Amor", "&cExpressar Amor", Material.RED_ROSE, Effect.HEART, Sound.ORB_PICKUP, null, "emotes.love"),
        RAGE("Raiva", "&cExpressar Raiva", Material.REDSTONE_BLOCK, Effect.VILLAGER_THUNDERCLOUD, Sound.VILLAGER_NO,
                com.blockrealm.utilities.utils.Group.GALACTICO, "emotes.rage"),
        HAPPY("Feliz", "&aExpressar Felicidade", Material.EMERALD, Effect.HAPPY_VILLAGER, Sound.LEVEL_UP, null,
                "emotes.happy"),
        MAGIC("Mágica", "&dExpressar Mágica", Material.ENCHANTMENT_TABLE, Effect.WITCH_MAGIC, Sound.FIZZ,
                com.blockrealm.utilities.utils.Group.COMANDANTE, "emotes.magic"),
        NOTE("Música", "&9Expressar Música", Material.NOTE_BLOCK, Effect.NOTE, Sound.NOTE_PLING, null, "emotes.note"),
        FLAME("Chamas", "&6Expressar Poder", Material.BLAZE_POWDER, Effect.MOBSPAWNER_FLAMES, Sound.BLAZE_BREATH,
                com.blockrealm.utilities.utils.Group.ASTRONAUTA, "emotes.flame");

        private final String name;
        private final String displayName;
        private final Material icon;
        private final Effect effect;
        private final Sound sound;
        private final Group group; 
        private final String permission;

        EmoteType(String name, String displayName, Material icon, Effect effect, Sound sound,
                Group group, String permission) { 
            this.name = name;
            this.displayName = displayName;
            this.icon = icon;
            this.effect = effect;
            this.sound = sound;
            this.group = group;
            this.permission = permission;
        }
    }

    public void openEmotesMenu(Player player) {
        Inventory gui = Bukkit.createInventory(null, 27,
                plugin.getLanguageManager().getMessage(player, "menu.cosmetics.emotes.title"));

        int[] slots = { 10, 11, 12, 14, 15, 16 };
        int index = 0;

        for (EmoteType emote : EmoteType.values()) {
            if (index >= slots.length)
                break;

            boolean unlocked = (emote.permission != null && player.hasPermission(emote.permission));

            Group playerGroup = Group.MEMBRO;
            PlayerData data = com.blockrealm.lobby.LobbyPlugin.getInstance()
                    .getPlayerRepository().getPlayer(player.getUniqueId());
            if (data != null) {
                playerGroup = data.getGroup();
            }

            if (emote.group == null) {
                unlocked = true;
            } else if (!unlocked && playerGroup != null) {
                unlocked = playerGroup.ordinal() <= emote.group.ordinal();
            }

            ItemStack item;
            if (!unlocked) { 
                item = new ItemStack(Material.FIREWORK_CHARGE);
                ItemMeta meta = item.getItemMeta();
                meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', emote.displayName));
                List<String> lore = new ArrayList<>();

                String rankDisplay = emote.group.getColor() + emote.group.getTag() + " " + emote.group.getName();
                String exclusive = plugin.getLanguageManager().getMessage(player, "item.cosmetics.exclusive")
                        .replace("%rank%", rankDisplay);

                lore.add("");
                lore.add(ChatColor.translateAlternateColorCodes('&', exclusive));
                meta.setLore(lore);
                item.setItemMeta(meta);
            } else { 
                item = new ItemStack(emote.icon);
                ItemMeta meta = item.getItemMeta();
                meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', emote.displayName));
                
                item.setItemMeta(meta);
            }

            gui.setItem(slots[index++], item);
        }

        
        ItemStack back = new ItemStack(Material.ARROW);
        ItemMeta backMeta = back.getItemMeta();
        backMeta.setDisplayName(ChatColor.translateAlternateColorCodes('&',
                plugin.getLanguageManager().getMessage(player, "item.back.name")));
        back.setItemMeta(backMeta);
        gui.setItem(26, back);

        player.openInventory(gui);
    }

    public void playEmote(Player player, EmoteType emote) {
        
        player.getWorld().playSound(player.getLocation(), emote.sound, 1f, 1f);

        
        
        
        
        for (int i = 0; i < 5; i++) {
            player.getWorld().playEffect(player.getLocation().add(0, 2, 0), emote.effect, 0);
        }

        player.sendMessage(
                ChatColor.translateAlternateColorCodes('&', "&6&lBlockly &8» " + plugin.getLanguageManager()
                        .getMessage(player, "msg.emote.used").replace("%emote%", emote.name)));
    }

    public EmoteType getEmoteByIcon(Material icon) {
        for (EmoteType e : EmoteType.values()) {
            if (e.icon == icon)
                return e;
        }
        return null;
    }
}

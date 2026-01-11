package com.blockrealm.lobby.commands;

import com.blockrealm.lobby.LobbyPlugin;
import com.blockrealm.utilities.utils.Group;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;

public class MusicCommand implements CommandExecutor {

    private final LobbyPlugin plugin;

    public MusicCommand(LobbyPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Apenas jogadores.");
            return true;
        }

        Player player = (Player) sender;
        com.blockrealm.utilities.database.PlayerData data = plugin.getPlayerRepository()
                .getPlayer(player.getUniqueId());

        if (data == null || data.getGroup().ordinal() > Group.ASTRONAUTA.ordinal()) {
            
            
            
            
            
            
            
            
            
            
            
            

            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            

            player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    "&6&lBlockly &8» &cVocê não tem permissão para utilizar este comando."));
            player.playSound(player.getLocation(), org.bukkit.Sound.VILLAGER_NO, 1f, 1f);
            player.addPotionEffect(
                    new org.bukkit.potion.PotionEffect(org.bukkit.potion.PotionEffectType.BLINDNESS, 40, 1));
            return true;
        }

        player.playSound(player.getLocation(), org.bukkit.Sound.CLICK, 1f, 1f);
        openMusicMenu(player);
        return true;
    }

    private void openMusicMenu(Player player) {
        Inventory gui = Bukkit.createInventory(null, 27, "DJ Music Menu");

        List<String> songs = plugin.getMusicManager().getPlaylist();
        String current = plugin.getMusicManager().getCurrentSongName();

        int slot = 0;
        for (int i = 0; i < songs.size(); i++) {
            String songName = songs.get(i);
            ItemStack disc;
            if (songName.equals(current)) {
                disc = new ItemStack(Material.RECORD_11); 
                ItemMeta meta = disc.getItemMeta();
                meta.setDisplayName(ChatColor.GREEN + "▶ " + songName);
                List<String> lore = new ArrayList<>();
                lore.add(ChatColor.GRAY + "Tocando agora...");
                meta.setLore(lore);
                disc.setItemMeta(meta);
            } else {
                disc = new ItemStack(Material.RECORD_3); 
                ItemMeta meta = disc.getItemMeta();
                meta.setDisplayName(ChatColor.YELLOW + songName);
                List<String> lore = new ArrayList<>();
                lore.add(ChatColor.GRAY + "Clique para tocar.");
                meta.setLore(lore);
                disc.setItemMeta(meta);
            }
            gui.setItem(slot++, disc);
        }

        player.openInventory(gui);
    }
}

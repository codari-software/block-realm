package com.blockrealm.utilities.commands;

import com.blockrealm.utilities.UtilitiesPlugin;
import com.blockrealm.utilities.database.PlayerData;
import com.blockrealm.utilities.utils.Group;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class TeleportCommand implements CommandExecutor {

    private final UtilitiesPlugin plugin;

    public TeleportCommand(UtilitiesPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(ChatColor.RED + "Apenas jogadores.");
            return true;
        }

        Player player = (Player) sender;

        
        
        if (!plugin.getVanishManager().isStaff(player)) {
            player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMessage(player, "msg.no_permission")));
            player.playSound(player.getLocation(), org.bukkit.Sound.VILLAGER_NO, 1.0f, 1.0f);
            player.addPotionEffect(
                    new org.bukkit.potion.PotionEffect(org.bukkit.potion.PotionEffectType.BLINDNESS, 40, 1));
            return true;
        }

        if (args.length == 0) {
            player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMessage(player, "msg.cmd.tp.usage")));
            return true;
        }

        if (args.length == 1) {
            
            Player target = Bukkit.getPlayer(args[0]);
            if (target == null) {
                player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                        plugin.getLanguageManager().getMessage(player, "msg.cmd.tp.not_found").replace("%player%",
                                args[0])));
                return true;
            }
            player.teleport(target);
            notifyAdmins("[LOG] " + player.getName() + " se teleportou para " + target.getName());
            player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMessage(player, "msg.cmd.tp.success").replace("%target%",
                            target.getName())));
            return true;
        }

        if (args.length == 2) {
            
            Player subject = Bukkit.getPlayer(args[0]);
            Player target = Bukkit.getPlayer(args[1]);

            if (subject == null || target == null) {
                player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                        plugin.getLanguageManager().getMessage(player, "msg.cmd.tp.not_found_one")));
                return true;
            }

            subject.teleport(target);
            notifyAdmins(
                    "[LOG] " + player.getName() + " teleportou " + subject.getName() + " para " + target.getName());
            player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMessage(player, "msg.cmd.tp.success_other")
                            .replace("%player%", subject.getName()).replace("%target%", target.getName())));
            subject.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMessage(subject, "msg.cmd.tp.notify_other").replace("%target%",
                            target.getName())));
            return true;
        }

        return true;
    }

    private void notifyAdmins(String message) {
        
        plugin.getLogger().info(message);

        
        for (Player p : Bukkit.getOnlinePlayers()) {
            PlayerData data = plugin.getPlayerRepository().getPlayer(p.getUniqueId());
            if (data != null && data.getGroup().ordinal() <= Group.ADMIN.ordinal()) {
                p.sendMessage(ChatColor.GRAY + message);
            }
        }
    }
}

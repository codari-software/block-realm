package com.blockrealm.utilities.managers;

import com.blockrealm.utilities.UtilitiesPlugin;
import com.blockrealm.utilities.database.ClanRepository;
import com.blockrealm.utilities.model.Clan;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.*;

public class ClanManager {

    private final UtilitiesPlugin plugin;
    private final ClanRepository repository;
    private final Map<String, Clan> clans; 
    private final Map<UUID, String> playerClanMap; 
    private final Map<UUID, String> pendingClanInvites; 

    public ClanManager(UtilitiesPlugin plugin) {
        this.plugin = plugin;
        this.repository = new ClanRepository(plugin.getSQLDatabase());
        this.repository.createTables();
        this.clans = new HashMap<>();
        this.playerClanMap = new HashMap<>();
        this.pendingClanInvites = new HashMap<>();

        loadClans();
    }

    private void loadClans() {
        Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
            Map<String, Clan> loaded = repository.loadAllClans();
            Bukkit.getScheduler().runTask(plugin, () -> {
                clans.putAll(loaded);
                for (Clan clan : clans.values()) {
                    for (UUID member : clan.getMembers()) {
                        playerClanMap.put(member, clan.getName());
                    }
                }
                plugin.getLogger().info("Loaded " + clans.size() + " clans.");
            });
        });
    }

    public Clan getClan(String name) {
        return clans.get(name);
    }

    public Clan getClan(Player player) {
        String clanName = playerClanMap.get(player.getUniqueId());
        if (clanName == null)
            return null;
        return clans.get(clanName);
    }

    public void createClan(Player leader, String name, String tag) {
        if (getClan(leader) != null) {
            leader.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMessage(leader, "msg.clan.already_in")));
            return;
        }

        if (clans.containsKey(name)) {
            leader.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMessage(leader, "msg.clan.name_taken")));
            return;
        }

        Clan clan = new Clan(name, tag, leader.getUniqueId());
        clans.put(name, clan);
        playerClanMap.put(leader.getUniqueId(), name);

        Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
            repository.createClan(name, tag, leader.getUniqueId());
        });

        leader.sendMessage(ChatColor.translateAlternateColorCodes('&',
                plugin.getLanguageManager().getMessage(leader, "msg.clan.created").replace("%name%", name)));
        openClanMenu(leader); 
    }

    public void leaveClan(Player player) {
        Clan clan = getClan(player);
        if (clan == null)
            return;

        if (clan.getLeader().equals(player.getUniqueId())) {
            disbandClan(player);
        } else {
            clan.removeMember(player.getUniqueId());
            playerClanMap.remove(player.getUniqueId());

            Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
                repository.removeMember(player.getUniqueId());
            });

            player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMessage(player, "msg.clan.left")));
            player.closeInventory();
        }
    }

    public void disbandClan(Player leader) {
        Clan clan = getClan(leader);
        if (clan == null || !clan.getLeader().equals(leader.getUniqueId()))
            return;

        for (UUID member : clan.getMembers()) {
            playerClanMap.remove(member);
            Player p = Bukkit.getPlayer(member);
            if (p != null) {
                p.sendMessage(ChatColor.translateAlternateColorCodes('&',
                        plugin.getLanguageManager().getMessage(p, "msg.clan.disbanded")));
            }
        }

        clans.remove(clan.getName());

        Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
            repository.deleteClan(clan.getName());
        });

        leader.closeInventory();
    }

    public void invitePlayer(Player inviter, String targetName) {
        Clan clan = getClan(inviter);
        if (clan == null)
            return;

        if (!clan.getLeader().equals(inviter.getUniqueId())) {
            inviter.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMessage(inviter, "msg.clan.only_leader_invite")));
            return;
        }

        Player target = Bukkit.getPlayer(targetName);
        if (target == null) {
            inviter.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMessage(inviter, "msg.clan.player_not_found")));
            return;
        }

        if (getClan(target) != null) {
            inviter.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMessage(inviter, "msg.clan.target_already_in")));
            return;
        }

        if (pendingClanInvites.containsKey(target.getUniqueId())) {
            inviter.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMessage(inviter, "msg.clan.invite.pending")));
            return;
        }

        pendingClanInvites.put(target.getUniqueId(), clan.getName());

        
        Bukkit.getScheduler().runTaskLater(plugin, () -> {
            if (pendingClanInvites.containsKey(target.getUniqueId())
                    && pendingClanInvites.get(target.getUniqueId()).equals(clan.getName())) {
                pendingClanInvites.remove(target.getUniqueId());
                if (target.isOnline())
                    target.sendMessage(ChatColor.translateAlternateColorCodes('&',
                            plugin.getLanguageManager().getMessage(target, "msg.clan.invite.expired_target")
                                    .replace("%clan%", clan.getName())));
                if (inviter.isOnline())
                    inviter.sendMessage(ChatColor.translateAlternateColorCodes('&',
                            plugin.getLanguageManager().getMessage(inviter, "msg.clan.invite.expired_sender")
                                    .replace("%target%", target.getName())));
            }
        }, 20 * 300);

        inviter.sendMessage(ChatColor.translateAlternateColorCodes('&',
                plugin.getLanguageManager().getMessage(inviter, "msg.clan.invite.sent").replace("%target%",
                        target.getName())));

        
        net.md_5.bungee.api.chat.TextComponent msg = new net.md_5.bungee.api.chat.TextComponent(
                ChatColor.translateAlternateColorCodes('&', plugin.getLanguageManager()
                        .getMessage(target, "msg.clan.invite.received").replace("%clan%", clan.getName())));

        net.md_5.bungee.api.chat.TextComponent accept = new net.md_5.bungee.api.chat.TextComponent("§a[ACEITAR]");
        accept.setClickEvent(new net.md_5.bungee.api.chat.ClickEvent(
                net.md_5.bungee.api.chat.ClickEvent.Action.RUN_COMMAND, "/clan aceitar " + clan.getName()));
        accept.setHoverEvent(
                new net.md_5.bungee.api.chat.HoverEvent(net.md_5.bungee.api.chat.HoverEvent.Action.SHOW_TEXT,
                        new net.md_5.bungee.api.chat.ComponentBuilder("§aClique para aceitar").create()));

        net.md_5.bungee.api.chat.TextComponent space = new net.md_5.bungee.api.chat.TextComponent(" ");

        net.md_5.bungee.api.chat.TextComponent deny = new net.md_5.bungee.api.chat.TextComponent("§c[NEGAR]");
        deny.setClickEvent(new net.md_5.bungee.api.chat.ClickEvent(
                net.md_5.bungee.api.chat.ClickEvent.Action.RUN_COMMAND, "/clan negar " + clan.getName()));
        deny.setHoverEvent(
                new net.md_5.bungee.api.chat.HoverEvent(net.md_5.bungee.api.chat.HoverEvent.Action.SHOW_TEXT,
                        new net.md_5.bungee.api.chat.ComponentBuilder("§cClique para negar").create()));

        msg.addExtra(accept);
        msg.addExtra(space);
        msg.addExtra(deny);
        target.spigot().sendMessage(msg);
    }

    public void acceptInvite(Player player, String clanName) {
        if (!pendingClanInvites.containsKey(player.getUniqueId())) {
            player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMessage(player, "msg.clan.invite.none")));
            return;
        }

        String pendingToken = pendingClanInvites.get(player.getUniqueId());
        
        if (!pendingToken.equalsIgnoreCase(clanName) && !pendingToken.equals(clanName)) {
            
            player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMessage(player, "msg.clan.invite.wrong_clan").replace("%clan%",
                            clanName)));
            return;
        }

        Clan clan = clans.get(pendingToken);
        if (clan == null) {
            player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMessage(player, "msg.clan.not_exist")));
            pendingClanInvites.remove(player.getUniqueId());
            return;
        }

        pendingClanInvites.remove(player.getUniqueId());
        clan.addMember(player.getUniqueId());
        playerClanMap.put(player.getUniqueId(), pendingToken);

        Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
            repository.addMember(pendingToken, player.getUniqueId());
        });

        player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                plugin.getLanguageManager().getMessage(player, "msg.clan.joined").replace("%clan%", clan.getName())));

        Player leader = Bukkit.getPlayer(clan.getLeader());
        if (leader != null)
            leader.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMessage(leader, "msg.clan.member_joined").replace("%player%",
                            player.getName())));
    }

    public void denyInvite(Player player, String clanName) {
        if (pendingClanInvites.containsKey(player.getUniqueId())
                && pendingClanInvites.get(player.getUniqueId()).equals(clanName)) {
            pendingClanInvites.remove(player.getUniqueId());
            player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMessage(player, "msg.clan.invite.denied")));
        } else {
            player.sendMessage(
                    ChatColor.translateAlternateColorCodes('&',
                            plugin.getLanguageManager().getMessage(player, "msg.clan.invite.invalid")));
        }
    }

    

    public void openClanMenu(Player player) {
        Clan clan = getClan(player);

        if (clan == null) {
            
            Inventory gui = Bukkit.createInventory(null, 27,
                    plugin.getLanguageManager().getMessage(player, "menu.clan.system.title"));

            
            ItemStack create = new ItemStack(Material.NETHER_STAR);
            ItemMeta createMeta = create.getItemMeta();
            createMeta.setDisplayName(
                    ChatColor.GREEN + plugin.getLanguageManager().getMessage(player, "item.clan.create.name"));
            createMeta.setLore(Arrays
                    .asList(ChatColor.GRAY + plugin.getLanguageManager().getMessage(player, "item.clan.create.lore")));
            create.setItemMeta(createMeta);
            gui.setItem(12, create);

            
            ItemStack rank = new ItemStack(Material.BOOK);
            ItemMeta rankMeta = rank.getItemMeta();
            rankMeta.setDisplayName(
                    ChatColor.YELLOW + plugin.getLanguageManager().getMessage(player, "item.clan.rankings.name"));
            rankMeta.setLore(
                    Arrays.asList(ChatColor.GRAY + plugin.getLanguageManager()
                            .getMessage(player, "item.clan.rankings.lore").replace("\\n", "\n")));
            rank.setItemMeta(rankMeta);
            gui.setItem(14, rank);

            player.openInventory(gui);

        } else {
            
            Inventory gui = Bukkit.createInventory(null, 45,
                    plugin.getLanguageManager().getMessage(player, "menu.clan.manage.title"));

            
            ItemStack info = new ItemStack(Material.PAPER);
            ItemMeta infoMeta = info.getItemMeta();
            infoMeta.setDisplayName(ChatColor.AQUA
                    + plugin.getLanguageManager().getMessage(player, "item.clan.info.name") + clan.getName());
            infoMeta.setLore(Arrays.asList(
                    ChatColor.GRAY + "Tag: " + ChatColor.WHITE + clan.getTag(),
                    ChatColor.GRAY + plugin.getLanguageManager().getMessage(player, "lore.clan.leader")
                            + ChatColor.WHITE + Bukkit.getOfflinePlayer(clan.getLeader()).getName(),
                    ChatColor.GRAY + plugin.getLanguageManager().getMessage(player, "lore.clan.members")
                            + ChatColor.WHITE + clan.getMembers().size()));
            info.setItemMeta(infoMeta);
            gui.setItem(13, info);

            
            ItemStack members = new ItemStack(Material.SKULL_ITEM, 1, (short) 3);
            ItemMeta membersMeta = members.getItemMeta();
            membersMeta.setDisplayName(
                    ChatColor.GREEN + plugin.getLanguageManager().getMessage(player, "item.clan.members.name"));
            membersMeta.setLore(Arrays
                    .asList(ChatColor.GRAY + plugin.getLanguageManager().getMessage(player, "item.clan.members.lore")));
            members.setItemMeta(membersMeta);
            members.setItemMeta(membersMeta);
            gui.setItem(29, members);

            
            if (clan.getLeader().equals(player.getUniqueId())) {
                ItemStack invite = new ItemStack(Material.BOOK_AND_QUILL);
                ItemMeta inviteMeta = invite.getItemMeta();
                inviteMeta.setDisplayName(
                        ChatColor.YELLOW + plugin.getLanguageManager().getMessage(player, "item.clan.add_player.name"));
                inviteMeta.setLore(Arrays.asList(
                        ChatColor.GRAY + plugin.getLanguageManager().getMessage(player, "item.clan.add_player.lore")));
                invite.setItemMeta(inviteMeta);
                gui.setItem(31, invite);
            }

            
            ItemStack leave = new ItemStack(Material.BARRIER);
            ItemMeta leaveMeta = leave.getItemMeta();
            if (clan.getLeader().equals(player.getUniqueId())) {
                leaveMeta.setDisplayName(
                        ChatColor.RED + plugin.getLanguageManager().getMessage(player, "item.clan.disband.name"));
                leaveMeta.setLore(Arrays.asList(
                        ChatColor.GRAY + plugin.getLanguageManager().getMessage(player, "item.clan.disband.lore")));
            } else {
                leaveMeta.setDisplayName(
                        ChatColor.RED + plugin.getLanguageManager().getMessage(player, "item.clan.leave.name"));
                leaveMeta.setLore(Arrays.asList(
                        ChatColor.GRAY + plugin.getLanguageManager().getMessage(player, "item.clan.leave.lore")));
            }
            leave.setItemMeta(leaveMeta);
            gui.setItem(33, leave);

            player.openInventory(gui);
        }
    }

    public void openClanMembersMenu(Player player) {
        Clan clan = getClan(player);
        if (clan == null)
            return;

        Inventory gui = Bukkit.createInventory(null, 54,
                plugin.getLanguageManager().getMessage(player, "menu.clan.members.title"));

        int slot = 0;
        for (UUID memberId : clan.getMembers()) {
            if (slot >= 53)
                break;

            String memberName = Bukkit.getOfflinePlayer(memberId).getName();
            ItemStack skull = new ItemStack(Material.SKULL_ITEM, 1, (short) 3);
            org.bukkit.inventory.meta.SkullMeta meta = (org.bukkit.inventory.meta.SkullMeta) skull.getItemMeta();
            if (memberName != null) {
                meta.setOwner(memberName);
                meta.setDisplayName(ChatColor.GREEN + memberName);
            } else {
                meta.setDisplayName(ChatColor.GREEN + "Desconhecido");
            }

            List<String> lore = new ArrayList<>();
            if (clan.getLeader().equals(memberId)) {
                lore.add(ChatColor.GOLD + plugin.getLanguageManager().getMessage(player, "lore.clan.leader"));
            } else {
                lore.add(ChatColor.GRAY + plugin.getLanguageManager().getMessage(player, "lore.clan.member"));
            }
            meta.setLore(lore);
            skull.setItemMeta(meta);

            gui.setItem(slot++, skull);
        }

        
        ItemStack back = new ItemStack(Material.ARROW);
        ItemMeta backMeta = back.getItemMeta();
        backMeta.setDisplayName(ChatColor.RED + "Voltar");
        back.setItemMeta(backMeta);
        gui.setItem(53, back);

        player.openInventory(gui);
    }
}

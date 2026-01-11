package com.blockrealm.utilities.managers;

import com.blockrealm.utilities.UtilitiesPlugin;
import com.blockrealm.utilities.database.PartyRepository;
import com.blockrealm.utilities.database.PlayerData;
import com.blockrealm.utilities.model.Party;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.*;

public class PartyManager {

    private final UtilitiesPlugin plugin;
    private final Map<UUID, Party> parties; 
    private final Map<UUID, UUID> playerPartyMap; 
    private final Map<UUID, UUID> pendingInvites; 
    private final Map<UUID, Integer> leaderDisconnectTasks; 
    private final PartyRepository repository;

    public PartyManager(UtilitiesPlugin plugin) {
        this.plugin = plugin;
        this.repository = plugin.getPartyRepository();
        this.parties = new HashMap<>();
        this.playerPartyMap = new HashMap<>();
        this.pendingInvites = new HashMap<>();
        this.leaderDisconnectTasks = new HashMap<>();

        reloadParties();
    }

    public void reloadParties() {
        Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
            Map<UUID, Party> loaded = repository.loadAllParties();
            Bukkit.getScheduler().runTask(plugin, () -> {
                parties.clear();
                playerPartyMap.clear();
                parties.putAll(loaded);

                
                for (Party p : parties.values()) {
                    playerPartyMap.put(p.getLeader(), p.getLeader());
                    for (UUID member : p.getMembers()) {
                        playerPartyMap.put(member, p.getLeader());
                    }
                }
                plugin.getLogger().info("Loaded " + parties.size() + " parties from database.");
            });
        });
    }

    public Party getParty(Player player) {
        UUID leaderId = playerPartyMap.get(player.getUniqueId());
        if (leaderId == null)
            return null;
        return parties.get(leaderId);
    }

    public Map<UUID, Party> getParties() {
        return Collections.unmodifiableMap(parties);
    }

    public void createParty(Player leader) {
        if (getParty(leader) != null) {
            leader.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMessage(leader, "msg.party.already_in_party")));
            return;
        }

        Party party = new Party(leader.getUniqueId());
        parties.put(leader.getUniqueId(), party);
        playerPartyMap.put(leader.getUniqueId(), leader.getUniqueId());

        
        Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
            repository.createParty(leader.getUniqueId(), false);
        });

        leader.sendMessage(ChatColor.translateAlternateColorCodes('&',
                plugin.getLanguageManager().getMessage(leader, "msg.party.created")));
        openPartyMenu(leader); 
    }

    public void invitePlayer(Player leader, Player target) {
        if (leader.getUniqueId().equals(target.getUniqueId())) {
            leader.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMessage(leader, "msg.party.invite.self")));
            return;
        }

        PlayerData leaderData = plugin.getPlayerRepository()
                .getPlayer(leader.getUniqueId());
        if (leaderData != null && !leaderData.isAllowParty()) {
            leader.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMessage(leader, "msg.party.disabled_self")));
            return;
        }

        PlayerData targetData = plugin.getPlayerRepository()
                .getPlayer(target.getUniqueId());
        if (targetData != null && !targetData.isAllowParty()) {
            leader.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMessage(leader, "msg.party.disabled")));
            return;
        }

        Party party = getParty(leader);
        if (party == null) {

            if (getParty(target) != null) {
                leader.sendMessage(ChatColor.translateAlternateColorCodes('&',
                        plugin.getLanguageManager().getMessage(leader, "msg.party.target_already_in_party")));
                return;
            }

            createParty(leader); 
            party = getParty(leader);
        }

        if (!party.getLeader().equals(leader.getUniqueId())) {
            leader.sendMessage(
                    ChatColor.translateAlternateColorCodes('&',
                            plugin.getLanguageManager().getMessage(leader, "msg.party.only_leader_invite")));
            return;
        }

        if (getParty(target) != null) {
            leader.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMessage(leader, "msg.party.target_already_in_party")));
            return;
        }

        pendingInvites.put(target.getUniqueId(), leader.getUniqueId());

        
        Bukkit.getScheduler().runTaskLater(plugin, () -> {
            if (pendingInvites.containsKey(target.getUniqueId())
                    && pendingInvites.get(target.getUniqueId()).equals(leader.getUniqueId())) {
                pendingInvites.remove(target.getUniqueId());
                if (target.isOnline()) {
                    target.sendMessage(ChatColor.translateAlternateColorCodes('&',
                            plugin.getLanguageManager().getMessage(target, "msg.party.invite.expired_target")
                                    .replace("%leader%", leader.getName())));
                }
                if (leader.isOnline()) {
                    leader.sendMessage(ChatColor.translateAlternateColorCodes('&',
                            plugin.getLanguageManager().getMessage(leader, "msg.party.invite.expired_sender")
                                    .replace("%target%", target.getName())));
                }
            }
        }, 20 * 60); 

        leader.sendMessage(ChatColor.translateAlternateColorCodes('&',
                plugin.getLanguageManager().getMessage(leader, "msg.party.invite.sent").replace("%target%",
                        target.getName())));

        
        net.md_5.bungee.api.chat.TextComponent message = new net.md_5.bungee.api.chat.TextComponent(
                ChatColor.translateAlternateColorCodes('&', plugin.getLanguageManager()
                        .getMessage(target, "msg.party.invite.received").replace("%leader%", leader.getName())));

        net.md_5.bungee.api.chat.TextComponent accept = new net.md_5.bungee.api.chat.TextComponent("§a[ACEITAR]");
        accept.setClickEvent(new net.md_5.bungee.api.chat.ClickEvent(
                net.md_5.bungee.api.chat.ClickEvent.Action.RUN_COMMAND, "/party aceitar " + leader.getName()));
        accept.setHoverEvent(
                new net.md_5.bungee.api.chat.HoverEvent(net.md_5.bungee.api.chat.HoverEvent.Action.SHOW_TEXT,
                        new net.md_5.bungee.api.chat.ComponentBuilder("§aClique para aceitar").create()));

        net.md_5.bungee.api.chat.TextComponent space = new net.md_5.bungee.api.chat.TextComponent(" ");

        net.md_5.bungee.api.chat.TextComponent deny = new net.md_5.bungee.api.chat.TextComponent("§c[NEGAR]");
        deny.setClickEvent(new net.md_5.bungee.api.chat.ClickEvent(
                net.md_5.bungee.api.chat.ClickEvent.Action.RUN_COMMAND, "/party negar " + leader.getName()));
        deny.setHoverEvent(new net.md_5.bungee.api.chat.HoverEvent(net.md_5.bungee.api.chat.HoverEvent.Action.SHOW_TEXT,
                new net.md_5.bungee.api.chat.ComponentBuilder("§cClique para negar").create()));

        message.addExtra(accept);
        message.addExtra(space);
        message.addExtra(deny);

        target.spigot().sendMessage(message);
    }

    public void acceptInvite(Player player, String leaderName) {
        if (!pendingInvites.containsKey(player.getUniqueId())) {
            player.sendMessage(
                    ChatColor.translateAlternateColorCodes('&', "&6&lBlockly &8» &cVocê não tem convites pendentes."));
            return;
        }

        UUID leaderId = pendingInvites.get(player.getUniqueId());
        Player leader = Bukkit.getPlayer(leaderId);

        if (leader == null || !leader.isOnline()) {
            player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMessage(player, "msg.party.leader_offline")));
            pendingInvites.remove(player.getUniqueId());
            return;
        }

        Party party = parties.get(leaderId);
        if (party == null) {
            player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMessage(player, "msg.party.disbanded_or_null")));
            pendingInvites.remove(player.getUniqueId());
            return;
        }

        pendingInvites.remove(player.getUniqueId());

        party.addMember(player.getUniqueId());
        playerPartyMap.put(player.getUniqueId(), leaderId);

        Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
            repository.addMember(leaderId, player.getUniqueId());
        });

        player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                plugin.getLanguageManager().getMessage(player, "msg.party.joined").replace("%leader%",
                        leader.getName())));
        leader.sendMessage(ChatColor.translateAlternateColorCodes('&',
                plugin.getLanguageManager().getMessage(leader, "msg.party.member_joined").replace("%player%",
                        player.getName())));

        for (UUID member : party.getMembers()) {
            if (member.equals(player.getUniqueId()) || member.equals(leaderId))
                continue;
            Player p = Bukkit.getPlayer(member);
            if (p != null)
                p.sendMessage(ChatColor.translateAlternateColorCodes('&',
                        "&6&lBlockly &8» &a" + player.getName() + " entrou na party."));
        }
    }

    public void denyInvite(Player player) {
        if (!pendingInvites.containsKey(player.getUniqueId())) {
            player.sendMessage(
                    ChatColor.translateAlternateColorCodes('&', "&6&lBlockly &8» &cVocê não tem convites pendentes."));
            return;
        }

        UUID leaderId = pendingInvites.remove(player.getUniqueId());
        Player leader = Bukkit.getPlayer(leaderId);

        player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                plugin.getLanguageManager().getMessage(player, "msg.party.invite.denied")));
        if (leader != null) {
            leader.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMessage(leader, "msg.party.invite.denied_sender").replace("%player%",
                            player.getName())));
        }
    }

    public void leaveParty(Player player) {
        Party party = getParty(player);
        if (party == null)
            return;

        if (party.getLeader().equals(player.getUniqueId())) {
            disbandParty(party);
        } else {
            party.removeMember(player.getUniqueId());
            playerPartyMap.remove(player.getUniqueId());

            Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
                repository.removeMember(player.getUniqueId());
            });

            player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMessage(player, "msg.party.left")));

            Player leader = Bukkit.getPlayer(party.getLeader());
            if (leader != null) {
                leader.sendMessage(ChatColor.translateAlternateColorCodes('&',
                        plugin.getLanguageManager().getMessage(leader, "msg.party.member_left").replace("%player%",
                                player.getName())));
            }
        }
        player.closeInventory();
    }

    public void disbandParty(Party party) {
        disbandParty(party, true);
    }

    public void disbandParty(Party party, boolean async) {
        for (UUID memberId : party.getMembers()) {
            playerPartyMap.remove(memberId);
            Player p = Bukkit.getPlayer(memberId);
            if (p != null) {
                p.sendMessage(ChatColor.translateAlternateColorCodes('&',
                        plugin.getLanguageManager().getMessage(p, "msg.party.disbanded")));
            }
        }
        playerPartyMap.remove(party.getLeader());

        parties.remove(party.getLeader());

        if (async) {
            Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
                repository.deleteParty(party.getLeader());
            });
        } else {
            repository.deleteParty(party.getLeader());
        }
    }

    public void togglePublic(Player player) {
        Party party = getParty(player);
        if (party != null && party.getLeader().equals(player.getUniqueId())) {
            party.setPublic(!party.isPublic());

            boolean isPublic = party.isPublic();
            Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
                repository.setPublic(player.getUniqueId(), isPublic);
            });

            player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMessage(player, "msg.party.privacy_changed").replace("%status%",
                            (party.isPublic() ? "&aPública" : "&cPrivada"))));
            openPartyMenu(player);
        }
    }

    public void openPartyMenu(Player player) {
        Party party = getParty(player);

        if (party == null) {
            Inventory gui = Bukkit.createInventory(null, 27,
                    plugin.getLanguageManager().getMessage(player, "menu.party.system.title"));

            ItemStack create = new ItemStack(Material.NETHER_STAR);
            ItemMeta createMeta = create.getItemMeta();
            createMeta.setDisplayName(
                    ChatColor.GREEN + plugin.getLanguageManager().getMessage(player, "item.party.create.name"));
            createMeta.setLore(Arrays
                    .asList(ChatColor.GRAY + plugin.getLanguageManager().getMessage(player, "item.party.create.lore")));
            create.setItemMeta(createMeta);
            gui.setItem(12, create);

            ItemStack joinIds = new ItemStack(Material.BOOK);
            ItemMeta joinMeta = joinIds.getItemMeta();
            joinMeta.setDisplayName(
                    ChatColor.YELLOW + plugin.getLanguageManager().getMessage(player, "item.party.search.name"));
            joinMeta.setLore(Arrays
                    .asList(ChatColor.GRAY + plugin.getLanguageManager().getMessage(player, "item.party.search.lore")));
            joinIds.setItemMeta(joinMeta);
            gui.setItem(14, joinIds);

            player.openInventory(gui);

        } else {
            Inventory gui = Bukkit.createInventory(null, 45,
                    plugin.getLanguageManager().getMessage(player, "menu.party.manage.title"));

            ItemStack invite = new ItemStack(Material.PAPER);
            ItemMeta inviteMeta = invite.getItemMeta();
            inviteMeta.setDisplayName(
                    ChatColor.YELLOW + plugin.getLanguageManager().getMessage(player, "item.party.invite.name"));
            invite.setItemMeta(inviteMeta);
            gui.setItem(10, invite);

            ItemStack toggle = new ItemStack(party.isPublic() ? Material.EYE_OF_ENDER : Material.ENDER_PEARL);
            if (!party.isPublic()) {
                toggle = new ItemStack(Material.INK_SACK, 1, (short) 8); 
            } else {
                toggle = new ItemStack(Material.INK_SACK, 1, (short) 10); 
            }

            ItemMeta toggleMeta = toggle.getItemMeta();
            toggleMeta.setDisplayName(ChatColor.AQUA
                    + (party.isPublic() ? plugin.getLanguageManager().getMessage(player, "item.party.toggle.public")
                            : plugin.getLanguageManager().getMessage(player, "item.party.toggle.private")));
            toggle.setItemMeta(toggleMeta);
            gui.setItem(12, toggle);

            ItemStack match = new ItemStack(Material.DIAMOND_SWORD);
            ItemMeta matchMeta = match.getItemMeta();
            matchMeta.setDisplayName(
                    ChatColor.GOLD + plugin.getLanguageManager().getMessage(player, "item.party.match.name"));
            match.setItemMeta(matchMeta);
            gui.setItem(14, match);

            ItemStack members = new ItemStack(Material.SKULL_ITEM, 1, (short) 3);
            org.bukkit.inventory.meta.SkullMeta membersMeta = (org.bukkit.inventory.meta.SkullMeta) members
                    .getItemMeta();
            membersMeta.setDisplayName(
                    ChatColor.GREEN + plugin.getLanguageManager().getMessage(player, "item.party.members.name"));
            membersMeta.setLore(Arrays.asList(
                    ChatColor.GRAY + plugin.getLanguageManager().getMessage(player, "item.party.members.lore")));
            membersMeta.setOwner(player.getName());
            members.setItemMeta(membersMeta);
            gui.setItem(16, members);

            ItemStack leave = new ItemStack(Material.BARRIER);
            ItemMeta leaveMeta = leave.getItemMeta();
            if (party.getLeader().equals(player.getUniqueId())) {
                leaveMeta.setDisplayName(
                        ChatColor.RED + plugin.getLanguageManager().getMessage(player, "item.party.disband.name"));
            } else {
                leaveMeta.setDisplayName(
                        ChatColor.RED + plugin.getLanguageManager().getMessage(player, "item.party.leave.name"));
            }
            leave.setItemMeta(leaveMeta);
            gui.setItem(31, leave);

            player.openInventory(gui);
        }
    }

    public void joinPublicParty(Player player, UUID leaderId) {
        Party party = parties.get(leaderId);
        if (party == null) {
            player.sendMessage(
                    ChatColor.translateAlternateColorCodes('&',
                            plugin.getLanguageManager().getMessage(player, "msg.party.disbanded_or_null")));
            return;
        }

        if (!party.isPublic()) {
            player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMessage(player, "msg.party.not_public")));
            return;
        }

        if (party.isMember(player.getUniqueId())) {
            player.sendMessage(
                    ChatColor.translateAlternateColorCodes('&',
                            plugin.getLanguageManager().getMessage(player, "msg.party.already_in_this_party")));
            return;
        }

        party.addMember(player.getUniqueId());
        playerPartyMap.put(player.getUniqueId(), leaderId);

        Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
            repository.addMember(leaderId, player.getUniqueId());
        });

        Player leader = Bukkit.getPlayer(leaderId);

        player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                plugin.getLanguageManager().getMessage(player, "msg.party.joined_public").replace("%leader%",
                        (leader != null ? leader.getName() : "Unknown"))));

        if (leader != null) {
            leader.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMessage(leader, "msg.party.member_joined_public").replace("%player%",
                            player.getName())));
        }

        for (UUID member : party.getMembers()) {
            if (member.equals(player.getUniqueId()) || member.equals(leaderId))
                continue;
            Player p = Bukkit.getPlayer(member);
            if (p != null)
                p.sendMessage(ChatColor.translateAlternateColorCodes('&',
                        plugin.getLanguageManager().getMessage(p, "msg.party.member_joined").replace("%player%",
                                player.getName())));
        }

        player.closeInventory();
    }

    public void openPublicPartiesMenu(Player player) {
        Inventory gui = Bukkit.createInventory(null, 54,
                plugin.getLanguageManager().getMessage(player, "menu.party.public.title"));

        int slot = 0;
        for (Party party : parties.values()) {
            if (party.isPublic()) {
                if (slot >= 53)
                    break;

                UUID leaderId = party.getLeader();
                String leaderName = Bukkit.getOfflinePlayer(leaderId).getName();

                ItemStack head = new ItemStack(Material.SKULL_ITEM, 1, (short) 3);
                org.bukkit.inventory.meta.SkullMeta meta = (org.bukkit.inventory.meta.SkullMeta) head.getItemMeta();
                if (leaderName != null) {
                    meta.setOwner(leaderName);
                    meta.setDisplayName(ChatColor.GREEN + plugin.getLanguageManager()
                            .getMessage(player, "item.party.public.name").replace("%leader%", leaderName));
                } else {
                    meta.setDisplayName(ChatColor.GREEN
                            + plugin.getLanguageManager().getMessage(player, "item.party.public.unknown"));
                }

                List<String> lore = new ArrayList<>();
                lore.add(ChatColor.GRAY + plugin.getLanguageManager().getMessage(player, "lore.party.members_count")
                        + ChatColor.YELLOW + party.getMembers().size());
                lore.add("");
                lore.add(ChatColor.YELLOW + plugin.getLanguageManager().getMessage(player, "lore.party.click_join"));
                meta.setLore(lore);
                head.setItemMeta(meta);

                gui.setItem(slot++, head);
            }
        }

        ItemStack back = new ItemStack(Material.ARROW);
        ItemMeta backMeta = back.getItemMeta();
        backMeta.setDisplayName(ChatColor.RED + "Voltar");
        back.setItemMeta(backMeta);
        gui.setItem(53, back);

        player.openInventory(gui);
    }

    public void openPartyMembersMenu(Player player) {
        Party party = getParty(player);
        if (party == null)
            return;

        Inventory gui = Bukkit.createInventory(null, 54,
                plugin.getLanguageManager().getMessage(player, "menu.party.members.title"));

        int slot = 0;
        for (UUID memberId : party.getMembers()) {
            if (slot >= 53)
                break;

            String memberName = Bukkit.getOfflinePlayer(memberId).getName();
            ItemStack skull = new ItemStack(Material.SKULL_ITEM, 1, (short) 3);
            org.bukkit.inventory.meta.SkullMeta meta = (org.bukkit.inventory.meta.SkullMeta) skull.getItemMeta();
            if (memberName != null) {
                meta.setOwner(memberName);
                meta.setDisplayName(ChatColor.GREEN + memberName);
            } else {
                meta.setDisplayName(ChatColor.GREEN + plugin.getLanguageManager().getMessage(player, "word.unknown"));
            }

            List<String> lore = new ArrayList<>();
            if (party.getLeader().equals(memberId)) {
                lore.add(ChatColor.GOLD + plugin.getLanguageManager().getMessage(player, "lore.party.leader"));
            } else {
                lore.add(ChatColor.GRAY + plugin.getLanguageManager().getMessage(player, "lore.party.member"));
                if (party.getLeader().equals(player.getUniqueId())) {
                    lore.add(plugin.getLanguageManager().getMessage(player, "lore.party.promote"));
                    lore.add(plugin.getLanguageManager().getMessage(player, "lore.party.kick"));
                }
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

    public void promoteLeader(Player currentLeader, UUID newLeaderId) {
        Party party = getParty(currentLeader);
        if (party == null || !party.getLeader().equals(currentLeader.getUniqueId())) {
            currentLeader.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMessage(currentLeader, "msg.party.not_leader")));
            return;
        }

        if (currentLeader.getUniqueId().equals(newLeaderId)) {
            currentLeader.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMessage(currentLeader, "msg.party.promote_self")));
            return;
        }

        if (!party.isMember(newLeaderId)) {
            currentLeader.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMessage(currentLeader, "msg.party.member_not_found")));
            return;
        }

        Player newLeaderToken = Bukkit.getPlayer(newLeaderId);
        String newLeaderName = (newLeaderToken != null) ? newLeaderToken.getName() : "Desconhecido";

        UUID oldLeaderId = currentLeader.getUniqueId();

        Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
            repository.updateLeader(oldLeaderId, newLeaderId);

            Bukkit.getScheduler().runTask(plugin, () -> {
                parties.remove(oldLeaderId);
                party.setLeader(newLeaderId);
                parties.put(newLeaderId, party);

                playerPartyMap.put(oldLeaderId, newLeaderId);
                playerPartyMap.put(newLeaderId, newLeaderId);

                for (UUID memberId : party.getMembers()) {
                    playerPartyMap.put(memberId, newLeaderId);
                }

                currentLeader.sendMessage(ChatColor.translateAlternateColorCodes('&',
                        plugin.getLanguageManager().getMessage(currentLeader, "msg.party.promoted_sender")
                                .replace("%player%", newLeaderName)));
                if (newLeaderToken != null) {
                    newLeaderToken.sendMessage(ChatColor.translateAlternateColorCodes('&',
                            plugin.getLanguageManager().getMessage(newLeaderToken, "msg.party.promoted_target")));
                }

                currentLeader.closeInventory();
            });
        });
    }

    public void kickMember(Player leader, UUID memberId) {
        Party party = getParty(leader);
        if (party == null || !party.getLeader().equals(leader.getUniqueId())) {
            leader.sendMessage(
                    ChatColor.translateAlternateColorCodes('&',
                            plugin.getLanguageManager().getMessage(leader, "msg.party.not_leader")));
            return;
        }

        if (leader.getUniqueId().equals(memberId)) {
            leader.sendMessage(
                    ChatColor.translateAlternateColorCodes('&',
                            plugin.getLanguageManager().getMessage(leader, "msg.party.kick_self")));
            return;
        }

        if (!party.isMember(memberId)) {
            leader.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMessage(leader, "msg.party.member_not_found")));
            return;
        }

        party.removeMember(memberId);
        playerPartyMap.remove(memberId);

        Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
            repository.removeMember(memberId);
        });

        String memberName = Bukkit.getOfflinePlayer(memberId).getName();
        leader.sendMessage(ChatColor.translateAlternateColorCodes('&',
                plugin.getLanguageManager().getMessage(leader, "msg.party.kicked_sender").replace("%player%",
                        (memberName != null ? memberName : "Unknown"))));

        Player kickedPlayer = Bukkit.getPlayer(memberId);
        if (kickedPlayer != null) {
            kickedPlayer
                    .sendMessage(ChatColor.translateAlternateColorCodes('&',
                            plugin.getLanguageManager().getMessage(kickedPlayer, "msg.party.kicked_target")
                                    .replace("%leader%", leader.getName())));
        }

        for (UUID mid : party.getMembers()) {
            if (mid.equals(leader.getUniqueId()))
                continue;
            Player p = Bukkit.getPlayer(mid);
            if (p != null) {
                p.sendMessage(ChatColor.translateAlternateColorCodes('&',
                        plugin.getLanguageManager().getMessage(p, "msg.party.kicked_broadcast").replace("%player%",
                                (memberName != null ? memberName : "Unknown"))));
            }
        }

        openPartyMembersMenu(leader);
    }

    public void sendPartyChat(Player sender, String message) {
        Party party = getParty(sender);
        if (party == null) {
            sender.sendMessage(
                    ChatColor.translateAlternateColorCodes('&',
                            plugin.getLanguageManager().getMessage(sender, "msg.party.not_in_party")));
            return;
        }

        for (UUID memberId : party.getMembers()) {
            Player member = Bukkit.getPlayer(memberId);
            if (member != null && member.isOnline()) {
                member.sendMessage(ChatColor.translateAlternateColorCodes('&',
                        plugin.getLanguageManager().getMessage(member, "msg.party.chat.format")
                                .replace("%sender%", sender.getName()).replace("%msg%", message)));
            }
        }
    }

    public void openCustomMatchMenu(Player player) {
        Party party = getParty(player);
        if (party == null || !party.getLeader().equals(player.getUniqueId())) {
            player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMessage(player, "msg.party.only_leader_start")));
            return;
        }

        Inventory gui = Bukkit.createInventory(null, 27,
                plugin.getLanguageManager().getMessage(player, "menu.party.custom.title"));

        ItemStack sw = new ItemStack(Material.DIAMOND_SWORD);
        ItemMeta swMeta = sw.getItemMeta();
        swMeta.setDisplayName(ChatColor.AQUA + plugin.getLanguageManager().getMessage(player, "game.skywars.name"));
        swMeta.setLore(Arrays
                .asList(ChatColor.GRAY + plugin.getLanguageManager().getMessage(player, "game.skywars.start_lore")));
        sw.setItemMeta(swMeta);
        gui.setItem(11, sw);

        ItemStack bw = new ItemStack(Material.BED);
        ItemMeta bwMeta = bw.getItemMeta();
        bwMeta.setDisplayName(ChatColor.RED + plugin.getLanguageManager().getMessage(player, "game.bedwars.name"));
        bwMeta.setLore(Arrays
                .asList(ChatColor.GRAY + plugin.getLanguageManager().getMessage(player, "game.bedwars.start_lore")));
        bw.setItemMeta(bwMeta);
        gui.setItem(13, bw);

        ItemStack hg = new ItemStack(Material.CHEST);
        ItemMeta hgMeta = hg.getItemMeta();
        hgMeta.setDisplayName(ChatColor.GOLD + plugin.getLanguageManager().getMessage(player, "game.hg.name"));
        hgMeta.setLore(
                Arrays.asList(ChatColor.GRAY + plugin.getLanguageManager().getMessage(player, "game.hg.start_lore")));
        hg.setItemMeta(hgMeta);
        gui.setItem(15, hg);

        ItemStack back = new ItemStack(Material.ARROW);
        ItemMeta backMeta = back.getItemMeta();
        backMeta.setDisplayName(ChatColor.RED + "Voltar");
        back.setItemMeta(backMeta);
        gui.setItem(26, back);

        player.openInventory(gui);
    }

    public void disbandAllParties() {
        List<Party> allParties = new ArrayList<>(parties.values());
        for (Party party : allParties) {
            disbandParty(party, false);
        }
    }

    public void handlePlayerDisconnect(Player player) {
        Party party = getParty(player);
        if (party == null) {
            return;
        }

        boolean anyOnline = false;
        for (UUID memberId : party.getMembers()) {
            if (memberId.equals(player.getUniqueId()))
                continue;

            Player p = Bukkit.getPlayer(memberId);
            if (p != null && p.isOnline()) {
                anyOnline = true;
                break;
            }
        }

        if (!anyOnline) {
            if (leaderDisconnectTasks.containsKey(party.getLeader())) {
                int taskId = leaderDisconnectTasks.remove(party.getLeader());
                Bukkit.getScheduler().cancelTask(taskId);
            }
            disbandParty(party);

        } else if (party.getLeader().equals(player.getUniqueId())) {
            int taskId = Bukkit.getScheduler().scheduleSyncDelayedTask(plugin, () -> {
                if (leaderDisconnectTasks.containsKey(player.getUniqueId())) {
                    leaderDisconnectTasks.remove(player.getUniqueId());
                    disbandParty(party);
                }
            }, 10 * 60 * 20L); 

            leaderDisconnectTasks.put(player.getUniqueId(), taskId);
        }
    }

    public void handleLeaderJoin(Player player) {
        if (leaderDisconnectTasks.containsKey(player.getUniqueId())) {
            int taskId = leaderDisconnectTasks.remove(player.getUniqueId());
            Bukkit.getScheduler().cancelTask(taskId);
        }
    }
}

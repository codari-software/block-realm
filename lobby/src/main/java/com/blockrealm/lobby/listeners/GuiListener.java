package com.blockrealm.lobby.listeners;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import com.blockrealm.lobby.LobbyPlugin;
import java.util.List;

public class GuiListener implements Listener {

    
    

    private boolean checkTitle(org.bukkit.inventory.Inventory inventory, Player player, String key) {
        String expected = LobbyPlugin.getInstance().getLanguageManager().getMessage(player, key);
        return inventory.getTitle().equals(ChatColor.translateAlternateColorCodes('&', expected));
    }

    private boolean checkTitleStartsWith(org.bukkit.inventory.Inventory inventory, Player player, String key) {
        String expected = LobbyPlugin.getInstance().getLanguageManager().getMessage(player, key);
        return inventory.getTitle().startsWith(ChatColor.translateAlternateColorCodes('&', expected));
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        if (!(event.getWhoClicked() instanceof Player))
            return;
        Player player = (Player) event.getWhoClicked();

        if (event.getInventory() == null || event.getInventory().getTitle() == null)
            return;

        
        if (player.getGameMode() != org.bukkit.GameMode.CREATIVE) {
            if (event.getClickedInventory() != null && event.getClickedInventory().equals(player.getInventory())) {
                int slot = event.getSlot();
                if (slot == 0 || slot == 1 || slot == 4 || slot == 7 || slot == 8) {
                    event.setCancelled(true);
                    return;
                }
            }
            
            if (event.getAction() == org.bukkit.event.inventory.InventoryAction.HOTBAR_SWAP
                    || event.getAction() == org.bukkit.event.inventory.InventoryAction.HOTBAR_MOVE_AND_READD) {
                int hotbarButton = event.getHotbarButton();
                if (hotbarButton == 0 || hotbarButton == 1 || hotbarButton == 4 || hotbarButton == 7
                        || hotbarButton == 8) {
                    event.setCancelled(true);
                    return;
                }
            }
        }

        
        if (checkTitle(event.getInventory(), player, "menu.profile.title")) {
            event.setCancelled(true); 

            ItemStack clicked = event.getCurrentItem();
            if (clicked == null || clicked.getType() == Material.AIR)
                return;

            
            if (event.getSlot() == 29) {
                LobbyPlugin.getInstance().getFriendManager().openFriendsMenu(player);
            }

            
            if (event.getSlot() == 30) {
                LobbyPlugin.getInstance().getPartyManager().openPartyMenu(player);
            }

            
            if (event.getSlot() == 32) {
                LobbyPlugin.getInstance().getClanManager().openClanMenu(player);
            }

            
            if (event.getSlot() == 33) {
                LobbyPlugin.getInstance().getAchievementManager().openAchievementsMenu(player);
            }

            
            if (event.getSlot() == 38) {
                LobbyPlugin.getInstance().getHotbarManager().openFavoriteMinigames(player);
            }

            
            if (event.getSlot() == 41) {
                LobbyPlugin.getInstance().getHotbarManager().openPreferences(player);
            }

            
            if (event.getSlot() == 39) {
                LobbyPlugin.getInstance().getHotbarManager().openBattlePassMenu(player);
            }

            
            if (event.getSlot() == 42) {
                LobbyPlugin.getInstance().getHotbarManager().openLanguageMenu(player);
            }
        }

        
        if (checkTitle(event.getInventory(), player, "menu.favorites.title")) {
            event.setCancelled(true);
            ItemStack item = event.getCurrentItem();
            if (item == null || item.getType() == Material.AIR)
                return;

            if (item.getType() == Material.ARROW && event.getSlot() == 26) {
                LobbyPlugin.getInstance().getHotbarManager().openProfile(player);
            } else {
                String game = null;
                if (item.getType() == Material.EYE_OF_ENDER)
                    game = "SkyWars";
                if (item.getType() == Material.BED)
                    game = "BedWars";
                if (item.getType() == Material.CAKE)
                    game = "Party Games";
                if (item.getType() == Material.BEACON)
                    game = "Galaxy Wars";

                if (game != null) {
                    if (event.isLeftClick()) {
                        String coloredName = LobbyPlugin.getInstance().getHotbarManager()
                                .getGameTitle(player, game);
                        String msg = LobbyPlugin.getInstance().getLanguageManager()
                                .getMessage(player, "msg.connect")
                                .replace("%game%", coloredName);
                        player.sendMessage(ChatColor.translateAlternateColorCodes('&', msg));
                        
                        player.closeInventory();
                    } else if (event.isRightClick()) {
                        LobbyPlugin.getInstance().getHotbarManager().toggleFavorite(player, game);
                    }
                }
            }
        }

        
        if (checkTitleStartsWith(event.getInventory(), player, "menu.achievement.title")) {
            event.setCancelled(true);
            ItemStack item = event.getCurrentItem();
            if (item == null || item.getType() == Material.AIR)
                return;

            String title = event.getInventory().getTitle();
            String prefix = ChatColor.translateAlternateColorCodes('&', LobbyPlugin.getInstance()
                    .getLanguageManager().getMessage(player, "menu.achievement.title"));
            int currentPage = 1;
            try {
                if (title.startsWith(prefix)) {
                    String numPart = title.substring(prefix.length());
                    currentPage = Integer.parseInt(numPart);
                }
            } catch (NumberFormatException e) {
                currentPage = 1;
            }

            if (item.getType() == Material.BOOK && event.getSlot() == 45) { 
                LobbyPlugin.getInstance().getHotbarManager().openProfile(player);
            } else if (item.getType() == Material.BARRIER && event.getSlot() == 53) { 
                player.closeInventory();
            } else if (item.getType() == Material.ARROW) {
                if (event.getSlot() == 48) { 
                    LobbyPlugin.getInstance().getAchievementManager().openAchievementsMenu(player,
                            currentPage - 2);
                } else if (event.getSlot() == 50) { 
                    LobbyPlugin.getInstance().getAchievementManager().openAchievementsMenu(player,
                            currentPage);
                }
            }
        }

        
        
        if (checkTitle(event.getInventory(), player, "menu.preferences.title")) {
            event.setCancelled(true);
            ItemStack clicked = event.getCurrentItem();
            if (clicked == null || clicked.getType() == Material.AIR)
                return;

            com.blockrealm.lobby.LobbyPlugin plugin = LobbyPlugin.getInstance();
            com.blockrealm.utilities.database.PlayerRepository repo = plugin.getPlayerRepository();
            com.blockrealm.utilities.database.PlayerData data = repo.getPlayer(player.getUniqueId());

            
            if (event.getSlot() == 30) {
                plugin.getHotbarManager().applyVisibility(player, 0, true);
                plugin.getHotbarManager().openPreferences(player);
                return;
            } else if (event.getSlot() == 31) {
                plugin.getHotbarManager().applyVisibility(player, 1, true);
                plugin.getHotbarManager().openPreferences(player);
                return;
            } else if (event.getSlot() == 32) {
                plugin.getHotbarManager().applyVisibility(player, 2, true);
                plugin.getHotbarManager().openPreferences(player);
                return;
            }

            if (data == null)
                return;

            String column = null;
            boolean currentValue = false;

            if (event.getSlot() == 10) { 
                column = "allow_tell";
                currentValue = data.isAllowTell();
            } else if (event.getSlot() == 11) { 
                column = "allow_party";
                currentValue = data.isAllowParty();
            } else if (event.getSlot() == 12) { 
                column = "allow_friend";
                currentValue = data.isAllowFriend();
            } else if (event.getSlot() == 14) { 
                column = "blood_enabled";
                currentValue = data.isBloodEnabled();
            } else if (event.getSlot() == 15) { 
                column = "autoplay_enabled";
                currentValue = data.isAutoplayEnabled();
            } else if (event.getSlot() == 16) { 
                column = "music_enabled";
                currentValue = data.isMusicEnabled();
            }

            if (column != null) {
                boolean newValue = !currentValue;
                final String col = column;
                player.playSound(player.getLocation(), org.bukkit.Sound.CLICK, 1f, 1f);

                
                if (col.equals("music_enabled")) {
                    plugin.getMusicManager().toggleListener(player, newValue);
                }

                
                
                
                

                org.bukkit.Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
                    repo.updatePreference(player.getUniqueId(), col, newValue);
                    org.bukkit.Bukkit.getScheduler().runTask(plugin, () -> {
                        plugin.getHotbarManager().openPreferences(player);
                    });
                });
            }
        }

        
        if (checkTitle(event.getInventory(), player, "menu.battlepass.title")) {
            event.setCancelled(true);

            ItemStack item = event.getCurrentItem();
            if (item == null || item.getType() == Material.AIR)
                return;

            if (item.getType() == Material.ARROW && event.getSlot() == 49) { 
                LobbyPlugin.getInstance().getHotbarManager().openProfile(player);
            } else if (item.getType() == Material.BOOK && event.getSlot() == 40) { 
                LobbyPlugin.getInstance().getHotbarManager().openBattlePassRewardsMenu(player);
            }
        }

        
        if (checkTitle(event.getInventory(), player, "menu.language.title")) {
            event.setCancelled(true);

            ItemStack item = event.getCurrentItem();
            if (item == null || item.getType() == Material.AIR)
                return;

            
            if (item.getType() == Material.ARROW && event.getSlot() == 22) {
                LobbyPlugin.getInstance().getHotbarManager().openProfile(player);
                return;
            }

            String lang = null;
            if (event.getSlot() == 11)
                lang = "pt_BR";
            if (event.getSlot() == 13)
                lang = "en_US";
            if (event.getSlot() == 15)
                lang = "es_ES";

            if (lang != null) {
                LobbyPlugin.getInstance().getPlayerRepository()
                        .updateLanguage(player.getUniqueId(), lang);
                player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                        LobbyPlugin.getInstance().getLanguageManager().getMessage(player,
                                "msg.language.updated")));
                player.playSound(player.getLocation(), org.bukkit.Sound.LEVEL_UP, 1f, 1f);
                player.closeInventory();

                
                com.blockrealm.lobby.utils.LobbyScoreboard.setScoreboard(player);
                LobbyPlugin.getInstance().getHotbarManager().giveHotbarItems(player);
            }
        }

        
        if (checkTitle(event.getInventory(), player, "menu.rewards.title")) {
            event.setCancelled(true);

            ItemStack item = event.getCurrentItem();
            if (item != null && item.getType() == Material.ARROW && event.getSlot() == 49) { 
                LobbyPlugin.getInstance().getHotbarManager().openBattlePassMenu(player);
            }
        }

        
        if (checkTitle(event.getInventory(), player, "menu.selector.title")) {
            event.setCancelled(true);
            ItemStack item = event.getCurrentItem();
            if (item == null || item.getType() == Material.AIR)
                return;

            String game = null;
            if (item.getType() == Material.EYE_OF_ENDER)
                game = "SkyWars";
            if (item.getType() == Material.BED)
                game = "BedWars";
            if (item.getType() == Material.CAKE)
                game = "Party Games";
            if (item.getType() == Material.BEACON)
                game = "Galaxy Wars";

            if (game != null) {
                if (event.isRightClick()) {
                    LobbyPlugin.getInstance().getHotbarManager().toggleFavorite(player, game);
                    player.closeInventory();
                } else if (event.isLeftClick()) {
                    String msg = LobbyPlugin.getInstance().getLanguageManager()
                            .getMessage(player, "msg.connect")
                            .replace("%game%", game);
                    player.sendMessage(ChatColor.translateAlternateColorCodes('&', msg));
                    
                }
            }
        }

        
        if (checkTitle(event.getInventory(), player, "menu.blockly.title")) {
            event.setCancelled(true);
            ItemStack clicked = event.getCurrentItem();
            if (clicked == null || clicked.getType() == Material.AIR)
                return;

            player.closeInventory();

            
            if (event.getSlot() == 11) {
                String[] tips = {
                        LobbyPlugin.getInstance().getLanguageManager().getMessage(player,
                                "msg.ai.tip.1"),
                        LobbyPlugin.getInstance().getLanguageManager().getMessage(player,
                                "msg.ai.tip.2"),
                        LobbyPlugin.getInstance().getLanguageManager().getMessage(player,
                                "msg.ai.tip.3"),
                        LobbyPlugin.getInstance().getLanguageManager().getMessage(player,
                                "msg.ai.tip.4"),
                        LobbyPlugin.getInstance().getLanguageManager().getMessage(player,
                                "msg.ai.tip.5"),
                        LobbyPlugin.getInstance().getLanguageManager().getMessage(player,
                                "msg.ai.tip.6")
                };
                String tip = tips[(int) (Math.random() * tips.length)];
                player.sendMessage(ChatColor.translateAlternateColorCodes('&', "&6&lBlockly &8» " + tip));
                player.playSound(player.getLocation(), org.bukkit.Sound.ORB_PICKUP, 1.0f, 1.0f);
            }

            
            if (event.getSlot() == 13) {
                player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                        LobbyPlugin.getInstance().getLanguageManager().getMessage(player,
                                "msg.ai.analyzing")));
                new org.bukkit.scheduler.BukkitRunnable() {
                    @Override
                    public void run() {
                        int ping = getPing(player);
                        String msg = LobbyPlugin.getInstance().getLanguageManager()
                                .getMessage(player, "msg.ai.analysis.done").replace("%ping%", String.valueOf(ping));
                        player.sendMessage(ChatColor.translateAlternateColorCodes('&', msg));
                        player.playSound(player.getLocation(), org.bukkit.Sound.LEVEL_UP, 1.0f, 2.0f);
                    }
                }.runTaskLater(com.blockrealm.lobby.LobbyPlugin.getPlugin(com.blockrealm.lobby.LobbyPlugin.class), 40L);
            }

            
            if (event.getSlot() == 15) {
                player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                        LobbyPlugin.getInstance().getLanguageManager().getMessage(player,
                                "msg.ai.mining.start")));
                player.playSound(player.getLocation(), org.bukkit.Sound.IRONGOLEM_THROW, 1.0f, 0.5f);
                new org.bukkit.scheduler.BukkitRunnable() {

                    @Override
                    public void run() {
                        com.blockrealm.utilities.database.PlayerData data = LobbyPlugin.getInstance()
                                .getPlayerRepository().getPlayer(player.getUniqueId());
                        if (data != null && data.getGroup() == com.blockrealm.utilities.utils.Group.CEO) {
                            player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                                    LobbyPlugin.getInstance().getLanguageManager()
                                            .getMessage(player, "msg.ai.success")));
                            player.playSound(player.getLocation(), org.bukkit.Sound.LEVEL_UP, 1.0f, 1.0f);
                        } else {
                            player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                                    LobbyPlugin.getInstance().getLanguageManager()
                                            .getMessage(player, "msg.ai.fail")));
                            player.playSound(player.getLocation(), org.bukkit.Sound.VILLAGER_NO, 1.0f, 1.0f);
                        }
                    }
                }.runTaskLater(com.blockrealm.lobby.LobbyPlugin.getPlugin(com.blockrealm.lobby.LobbyPlugin.class), 60L);
            }

            
            if (event.getSlot() == 31) {
                String msg = LobbyPlugin.getInstance().getLanguageManager().getMessage(player, "msg.support");
                msg = msg.replace("%site%", "www.blockrealm.com");
                player.sendMessage(ChatColor.translateAlternateColorCodes('&', msg));
                player.playSound(player.getLocation(), org.bukkit.Sound.NOTE_PLING, 1.0f, 2.0f);
            }

            
            if (event.getSlot() == 40) {
                LobbyPlugin.getInstance().getHotbarManager().openProfile(player);
            }
        }

        
        if (checkTitle(event.getInventory(), player, "menu.friend.list.title")) {
            event.setCancelled(true);

            ItemStack item = event.getCurrentItem();
            if (item != null && item.getType() != Material.AIR) {
                if (event.getSlot() == 49) {
                    LobbyPlugin.getInstance().getFriendManager().openRequestsMenu(player);
                } else if (item.getType() == Material.SKULL_ITEM) {
                    
                    if (item.getItemMeta() instanceof org.bukkit.inventory.meta.SkullMeta) {
                        org.bukkit.inventory.meta.SkullMeta skull = (org.bukkit.inventory.meta.SkullMeta) item
                                .getItemMeta();
                        if (skull.getOwner() != null) {
                            LobbyPlugin.getInstance().getFriendManager()
                                    .openFriendManagement(player, skull.getOwner());
                        }
                    }
                }
            }
        }

        
        if (checkTitle(event.getInventory(), player, "menu.friend.requests.title")) {
            event.setCancelled(true);
            ItemStack item = event.getCurrentItem();
            if (item != null && item.getType() != Material.AIR) {
                if (event.getSlot() == 31) { 
                    LobbyPlugin.getInstance().getFriendManager().openFriendsMenu(player);
                } else if (item.getType() == Material.SKULL_ITEM) {
                    
                    if (item.getItemMeta() instanceof org.bukkit.inventory.meta.SkullMeta) {
                        org.bukkit.inventory.meta.SkullMeta skull = (org.bukkit.inventory.meta.SkullMeta) item
                                .getItemMeta();
                        String targetName = skull.getOwner();
                        if (targetName != null) {
                            player.closeInventory();
                            if (event.isLeftClick()) {
                                player.performCommand("amigos aceitar " + targetName);
                            } else if (event.isRightClick()) {
                                player.performCommand("amigos negar " + targetName);
                            }
                        }
                    }
                }
            }
        }

        
        if (checkTitleStartsWith(event.getInventory(), player, "menu.friend.manage.prefix")) {
            event.setCancelled(true);
            ItemStack item = event.getCurrentItem();
            if (item == null || item.getType() == Material.AIR)
                return;

            String prefix = ChatColor.translateAlternateColorCodes('&', LobbyPlugin.getInstance()
                    .getLanguageManager().getMessage(player, "menu.friend.manage.prefix"));
            String targetName = event.getInventory().getTitle().replace(prefix, "");

            if (item.getType() == Material.TNT) { 
                player.closeInventory();
                player.performCommand("amigos remover " + targetName);
            }

            if (item.getType() == Material.ARROW) { 
                LobbyPlugin.getInstance().getFriendManager().openFriendsMenu(player);
            }
        }

        
        if (checkTitle(event.getInventory(), player, "menu.party.system.title")) {
            event.setCancelled(true);
            ItemStack item = event.getCurrentItem();
            if (item == null || item.getType() == Material.AIR)
                return;

            if (item.getType() == Material.NETHER_STAR) { 
                player.closeInventory();
                LobbyPlugin.getInstance().getPartyManager().createParty(player);
            } else if (item.getType() == Material.BOOK) { 
                player.closeInventory();
                LobbyPlugin.getInstance().getPartyManager().openPublicPartiesMenu(player);
            }
        }

        
        if (checkTitle(event.getInventory(), player, "menu.party.public.title")) {
            event.setCancelled(true);
            ItemStack item = event.getCurrentItem();
            if (item == null || item.getType() == Material.AIR)
                return;

            if (item.getType() == Material.ARROW) { 
                LobbyPlugin.getInstance().getPartyManager().openPartyMenu(player);
            } else if (item.getType() == Material.SKULL_ITEM) {
                
                if (item.getItemMeta() instanceof org.bukkit.inventory.meta.SkullMeta) {
                    org.bukkit.inventory.meta.SkullMeta skull = (org.bukkit.inventory.meta.SkullMeta) item
                            .getItemMeta();
                    if (skull.getOwner() != null) {
                        
                        
                        
                        Player targetLeader = org.bukkit.Bukkit.getPlayer(skull.getOwner());
                        if (targetLeader != null) {
                            LobbyPlugin.getInstance().getPartyManager().joinPublicParty(player,
                                    targetLeader.getUniqueId());
                        } else {
                            
                            
                            
                            
                            
                            
                            

                            java.util.UUID foundId = null;
                            for (com.blockrealm.utilities.model.Party p : LobbyPlugin.getInstance()
                                    .getPartyManager().getParties().values()) { 
                                                                                
                                
                                
                                
                                foundId = org.bukkit.Bukkit.getOfflinePlayer(skull.getOwner()).getUniqueId();
                                break;
                            }

                            if (foundId != null) {
                                LobbyPlugin.getInstance().getPartyManager().joinPublicParty(player,
                                        foundId);
                            } else {
                                player.sendMessage(ChatColor.RED + "Erro ao encontrar party.");
                            }
                        }
                    }
                }
            }
        }

        if (checkTitle(event.getInventory(), player, "menu.party.manage.title")) {
            event.setCancelled(true);
            ItemStack item = event.getCurrentItem();
            if (item == null || item.getType() == Material.AIR)
                return;

            if (item.getType() == Material.PAPER && event.getSlot() == 10) { 
                player.closeInventory();

                LobbyPlugin.getInstance().getAnvilGUI().open(player, "Nick do Jogador",
                        (p, text) -> {
                            String targetName = text;
                            if (targetName != null && !targetName.isEmpty() && !targetName.equals("Nick do Jogador")) {
                                Player target = org.bukkit.Bukkit.getPlayer(targetName);
                                if (target != null) {
                                    if (target.getUniqueId().equals(p.getUniqueId())) {
                                        p.sendMessage(ChatColor.translateAlternateColorCodes('&',
                                                "&6&lBlockly &8» &cVocê não pode convidar a si mesmo."));
                                    } else {
                                        LobbyPlugin.getInstance().getPartyManager().invitePlayer(p,
                                                target);
                                    }
                                } else {
                                    p.sendMessage(ChatColor.translateAlternateColorCodes('&',
                                            "&6&lBlockly &8» &cJogador não encontrado."));
                                }
                            } else {
                                p.sendMessage(ChatColor.translateAlternateColorCodes('&',
                                        "&6&lBlockly &8» &cNick inválido."));
                            }
                        });
            } else if (item.getType() == Material.INK_SACK && (item.getDurability() == 8 || item.getDurability() == 10)
                    && event.getSlot() == 12) { 
                                                
                                                
                LobbyPlugin.getInstance().getPartyManager().togglePublic(player);
                
            } else if (item.getType() == Material.DIAMOND_SWORD && event.getSlot() == 14) { 
                player.closeInventory();
                LobbyPlugin.getInstance().getPartyManager().openCustomMatchMenu(player);
            } else if (item.getType() == Material.BARRIER) { 
                LobbyPlugin.getInstance().getPartyManager().leaveParty(player);
            } else if (item.getType() == Material.SKULL_ITEM && event.getSlot() == 16) { 
                player.closeInventory();
                LobbyPlugin.getInstance().getPartyManager().openPartyMembersMenu(player);
            }

        }

        
        if (checkTitle(event.getInventory(), player, "menu.clan.system.title")) {
            event.setCancelled(true);
            ItemStack item = event.getCurrentItem();
            if (item == null || item.getType() == Material.AIR)
                return;

            if (item.getType() == Material.NETHER_STAR) { 
                player.closeInventory();
                LobbyPlugin.getInstance().getAnvilGUI().open(player, "Nome do Clan", (p, text) -> {
                    String name = text;
                    if (name != null && !name.isEmpty() && !name.equals("Nome do Clan")) {
                        
                        
                        
                        
                        
                        
                        String tag = name.length() > 3 ? name.substring(0, 3).toUpperCase() : name.toUpperCase();

                        LobbyPlugin.getInstance().getClanManager().createClan(p, name, tag);
                    } else {
                        p.sendMessage(ChatColor.translateAlternateColorCodes('&', "&6&lBlockly &8» &cNome inválido."));
                    }
                });
            }
        }

        if (checkTitle(event.getInventory(), player, "menu.clan.manage.title")) {
            event.setCancelled(true);
            ItemStack item = event.getCurrentItem();
            if (item == null || item.getType() == Material.AIR)
                return;

            if (item.getType() == Material.SKULL_ITEM && event.getSlot() == 29) { 
                player.closeInventory();
                LobbyPlugin.getInstance().getClanManager().openClanMembersMenu(player);
            } else if (item.getType() == Material.BARRIER && event.getSlot() == 33) { 
                LobbyPlugin.getInstance().getClanManager().leaveClan(player);
            } else if (item.getType() == Material.BOOK_AND_QUILL && event.getSlot() == 31) { 
                player.closeInventory();
                LobbyPlugin.getInstance().getAnvilGUI().open(player, "Nome do Jogador",
                        (p, text) -> {
                            String targetName = text;
                            if (targetName != null && !targetName.isEmpty() && !targetName.equals("Nome do Jogador")) {
                                LobbyPlugin.getInstance().getClanManager().invitePlayer(p,
                                        targetName);
                            } else {
                                p.sendMessage(ChatColor.translateAlternateColorCodes('&',
                                        "&6&lBlockly &8» &cNome inválido."));
                            }
                        });
            }
        }

        if (checkTitle(event.getInventory(), player, "menu.clan.members.title")) {
            event.setCancelled(true);
            ItemStack item = event.getCurrentItem();
            if (item == null || item.getType() == Material.AIR)
                return;

            if (item.getType() == Material.ARROW) { 
                LobbyPlugin.getInstance().getClanManager().openClanMenu(player);
            }
        }

        
        if (checkTitle(event.getInventory(), player, "menu.party.members.title")) {
            event.setCancelled(true);
            ItemStack item = event.getCurrentItem();
            if (item == null || item.getType() == Material.AIR)
                return;

            if (item.getType() == Material.ARROW) { 
                LobbyPlugin.getInstance().getPartyManager().openPartyMenu(player);
            } else if (item.getType() == Material.SKULL_ITEM) {
                if (item.getItemMeta() instanceof org.bukkit.inventory.meta.SkullMeta) {
                    org.bukkit.inventory.meta.SkullMeta meta = (org.bukkit.inventory.meta.SkullMeta) item.getItemMeta();
                    if (meta.getOwner() != null) {
                        
                        org.bukkit.OfflinePlayer target = org.bukkit.Bukkit.getOfflinePlayer(meta.getOwner());

                        
                        if (event.isRightClick()) {
                            if (target != null && target.getUniqueId() != null) {
                                LobbyPlugin.getInstance().getPartyManager().promoteLeader(player,
                                        target.getUniqueId());
                            }
                        }
                        
                        else if (event.isLeftClick()) {
                            if (target != null && target.getUniqueId() != null) {
                                LobbyPlugin.getInstance().getPartyManager().kickMember(player,
                                        target.getUniqueId());
                            }
                        }
                    }
                }
            }
        }

        
        if (checkTitle(event.getInventory(), player, "menu.party.custom.title")) {
            event.setCancelled(true);
            ItemStack item = event.getCurrentItem();
            if (item == null || item.getType() == Material.AIR)
                return;

            if (item.getType() == Material.ARROW && event.getSlot() == 26) { 
                LobbyPlugin.getInstance().getPartyManager().openPartyMenu(player);
            } else {
                String game = null;
                if (item.getType() == Material.DIAMOND_SWORD)
                    game = "SkyWars";
                if (item.getType() == Material.BED)
                    game = "BedWars";
                if (item.getType() == Material.CHEST)
                    game = "Hunger Games";

                if (game != null) {
                    player.closeInventory();
                    player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                            "&6&lBlockly &8» &aIniciando partida personalizada de " + game + "..."));
                }
            }
        }

        
        handleCosmeticsMenu(event, player);

        
        if (event.getInventory().getTitle().equals("DJ Music Menu")) {
            event.setCancelled(true);
            ItemStack item = event.getCurrentItem();
            if (item == null || item.getType() == Material.AIR)
                return;

            int index = event.getSlot();
            List<String> songs = LobbyPlugin.getInstance().getMusicManager().getPlaylist();
            if (index >= 0 && index < songs.size()) {
                LobbyPlugin.getInstance().getMusicManager().playSong(index);
                String songName = songs.get(index);
                player.closeInventory();

                String msg = ChatColor.translateAlternateColorCodes('&',
                        "&6&lBlockly &8» &f" + player.getName() + " &7alterou a rádio para: &a" + songName);
                org.bukkit.Bukkit.broadcastMessage(msg);
            }
        }

        handleCapesMenu(event, player);
        handleEmotesMenu(event, player);
        handleCosmeticsSubMenu(event, player);
        handlePetSelectionMenu(event, player);
    }

    private int getPing(Player player) {
        try {
            Object entityPlayer = player.getClass().getMethod("getHandle").invoke(player);
            return (int) entityPlayer.getClass().getField("ping").get(entityPlayer);
        } catch (Exception e) {
            return 0;
        }
    }

    
    private void handleCosmeticsMenu(InventoryClickEvent event, Player player) {
        if (checkTitle(event.getInventory(), player, "menu.cosmetics.title")) {
            event.setCancelled(true);
            ItemStack item = event.getCurrentItem();
            if (item == null || item.getType() == Material.AIR)
                return;

            com.blockrealm.lobby.managers.HotbarManager hm = LobbyPlugin.getInstance()
                    .getHotbarManager();

            if (item.getType() == Material.PUMPKIN) 
                hm.openCosmeticsCategory(player, "menu.cosmetics.hats.title");
            else if (item.getType() == Material.LEATHER_CHESTPLATE) 
                hm.openCosmeticsCategory(player, "menu.cosmetics.clothes.title");
            else if (item.getType() == Material.BANNER) 
                hm.openCapesMenu(player);
            else if (item.getType() == Material.BOOK_AND_QUILL) 
                LobbyPlugin.getInstance().getEmoteManager().openEmotesMenu(player);
            else if (item.getType() == Material.GOLD_NUGGET) 
                hm.openCosmeticsCategory(player, "menu.cosmetics.medals.title");
            else if (item.getType() == Material.FIREWORK) 
                hm.openCosmeticsCategory(player, "menu.cosmetics.particles.title");
            else if (item.getType() == Material.BOOK_AND_QUILL) 
                hm.openCosmeticsCategory(player, "menu.cosmetics.emotes.title");
            else if (item.getType() == Material.SLIME_BALL) 
                hm.openCosmeticsCategory(player, "menu.cosmetics.gadgets.title");
            else if (item.getType() == Material.BONE) 
                hm.openPetSelectionMenu(player);
            else if (item.getType() == Material.SADDLE) 
                hm.openCosmeticsCategory(player, "menu.cosmetics.mounts.title");
            else if (item.getType() == Material.BLAZE_ROD) 
                hm.openCosmeticsCategory(player, "menu.cosmetics.morphs.title");
            else if (item.getType() == Material.SKULL_ITEM) 
                hm.openCosmeticsCategory(player, "menu.cosmetics.miniatures.title");
            else if (item.getType() == Material.ARROW && event.getSlot() == 36) 
                player.closeInventory();
        }
    }

    
    private void handleCosmeticsSubMenu(InventoryClickEvent event, Player player) {
        String[] titles = {
                "menu.cosmetics.hats.title",
                "menu.cosmetics.clothes.title",
                
                
                "menu.cosmetics.medals.title",
                "menu.cosmetics.particles.title",
                "menu.cosmetics.emotes.title",
                "menu.cosmetics.gadgets.title",
                "menu.cosmetics.pets.title",
                "menu.cosmetics.mounts.title",
                "menu.cosmetics.morphs.title",
                "menu.cosmetics.miniatures.title",
                "menu.cosmetics.companions.title"
        };

        String currentKey = null;
        int currentPage = 0;
        String invTitle = event.getView().getTitle();

        for (String key : titles) {
            String baseTitle = ChatColor.translateAlternateColorCodes('&',
                    LobbyPlugin.getInstance().getLanguageManager().getMsg(player, key));

            if (invTitle.equals(baseTitle)) {
                currentKey = key;
                currentPage = 0;
                break;
            } else if (invTitle.startsWith(baseTitle) && invTitle.contains("(P")) {
                try {
                    String pagePart = invTitle.substring(invTitle.lastIndexOf("(P") + 2, invTitle.lastIndexOf(")"));
                    currentPage = Integer.parseInt(pagePart) - 1;
                    currentKey = key;
                    break;
                } catch (Exception ignored) {
                }
            }
        }

        if (currentKey == null) {
            return;
        }

        event.setCancelled(true);
        ItemStack item = event.getCurrentItem();
        if (item == null || item.getType() == Material.AIR)
            return;

        if (item.getType() == Material.ARROW) {
            if (event.getSlot() == 49) { 
                LobbyPlugin.getInstance().getHotbarManager().openCosmetics(player);
            } else if (event.getSlot() == 45) { 
                if (currentPage > 0) {
                    LobbyPlugin.getInstance().getHotbarManager().openCosmeticsCategory(player,
                            currentKey, currentPage - 1);
                }
            } else if (event.getSlot() == 53) { 
                LobbyPlugin.getInstance().getHotbarManager().openCosmeticsCategory(player,
                        currentKey, currentPage + 1);
            }
        } else if (item.getType() == Material.BARRIER && event.getSlot() == 50) { 
            LobbyPlugin.getInstance().getHotbarManager().unequipCosmetic(player, currentKey);
            player.closeInventory();
        } else if (item.getType() != Material.STAINED_GLASS_PANE && item.getType() != Material.BARRIER) {
            
            if (item.getType() == Material.FIREWORK_CHARGE) {
                player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                        LobbyPlugin.getInstance().getLanguageManager()
                                .getMsg(player, "msg.cosmetics.locked")));
                player.playSound(player.getLocation(), org.bukkit.Sound.VILLAGER_NO, 1.0f, 1.0f);
                return;
            }

            
            
            if (item.hasItemMeta() && item.getItemMeta().hasDisplayName()) {
                String name = item.getItemMeta().getDisplayName();

                boolean equipped = LobbyPlugin.getInstance().getHotbarManager()
                        .equipCosmetic(player, currentKey, name);

                if (!currentKey.contains("pets") && !currentKey.contains("companions")) {
                    String msg = LobbyPlugin.getInstance().getLanguageManager()
                            .getMsg(player, "msg.cosmetics.selected").replace("%item%", name);

                    player.sendMessage(ChatColor.translateAlternateColorCodes('&', msg));

                    if (equipped) {
                        player.playSound(player.getLocation(), org.bukkit.Sound.LEVEL_UP, 1.0f, 2.0f);
                    } else {
                        player.playSound(player.getLocation(), org.bukkit.Sound.ORB_PICKUP, 1.0f, 1.5f);
                    }
                    player.closeInventory();
                }
            }
        }
    }

    private void handleCapesMenu(InventoryClickEvent event, Player player) {
        if (checkTitle(event.getInventory(), player, "menu.cosmetics.capes.title")) {
            event.setCancelled(true);
            ItemStack item = event.getCurrentItem();
            if (item == null || item.getType() == Material.AIR)
                return;

            if (item.getType() == Material.ARROW && event.getSlot() == 36) { 
                LobbyPlugin.getInstance().getHotbarManager().openCosmetics(player);
                return;
            }

            if (item.getType() == Material.BARRIER && event.getSlot() == 31) { 
                LobbyPlugin.getInstance().getHotbarManager().unequipCape(player);
                player.closeInventory();
                return;
            }

            
            String capeId = null;
            if (event.getSlot() == 11)
                capeId = "dragon";
            else if (event.getSlot() == 12)
                capeId = "creeper";
            else if (event.getSlot() == 13)
                capeId = "mojang";
            else if (event.getSlot() == 14)
                capeId = "globe";
            else if (event.getSlot() == 15)
                capeId = "sun";
            else if (event.getSlot() == 22)
                capeId = "void";

            if (capeId != null) {
                boolean hasAccess = false;
                if (player.hasPermission("cosmetics.capes." + capeId)) {
                    hasAccess = true;
                }

                if (!hasAccess) {
                    com.blockrealm.utilities.utils.Group group = com.blockrealm.utilities.utils.Group.ASTRONAUTA;
                    com.blockrealm.utilities.database.PlayerData data = LobbyPlugin.getInstance().getPlayerRepository()
                            .getPlayer(player.getUniqueId());
                    com.blockrealm.utilities.utils.Group playerGroup = (data != null) ? data.getGroup()
                            : com.blockrealm.utilities.utils.Group.MEMBRO;

                    if (playerGroup.ordinal() <= group.ordinal()) {
                        hasAccess = true;
                    }
                }

                if (hasAccess) {
                    LobbyPlugin.getInstance().getHotbarManager().equipCape(player, capeId);
                } else {
                    player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                            LobbyPlugin.getInstance().getHotbarManager().getMsg(player, "msg.no_permission")));
                    player.playSound(player.getLocation(), org.bukkit.Sound.VILLAGER_NO, 1.0f, 1.0f);
                }
            }
        }
    }

    private void handleEmotesMenu(InventoryClickEvent event, Player player) {
        if (event.getInventory().getTitle().equals("Menu de Emotes")) {
            event.setCancelled(true);
            ItemStack item = event.getCurrentItem();
            if (item == null || item.getType() == Material.AIR)
                return;

            if (item.getType() == Material.ARROW && event.getSlot() == 26) { 
                LobbyPlugin.getInstance().getHotbarManager().openCosmetics(player);
                return;
            }

            if (item.getType() == Material.FIREWORK_CHARGE) {
                player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                        LobbyPlugin.getInstance().getLanguageManager().getMsg(player, "msg.cosmetics.locked")));
                player.playSound(player.getLocation(), org.bukkit.Sound.VILLAGER_NO, 1.0f, 1.0f);
                return;
            }

            com.blockrealm.lobby.managers.EmoteManager.EmoteType type = LobbyPlugin.getInstance()
                    .getEmoteManager().getEmoteByIcon(item.getType());
            if (type != null) {
                LobbyPlugin.getInstance().getEmoteManager().playEmote(player, type);
                player.closeInventory();
            }
        }
    }

    
    private void handlePetSelectionMenu(InventoryClickEvent event, Player player) {
        if (checkTitle(event.getInventory(), player, "menu.pet.selection.title")) {
            event.setCancelled(true);
            ItemStack item = event.getCurrentItem();
            if (item == null || item.getType() == Material.AIR)
                return;

            com.blockrealm.lobby.managers.HotbarManager hm = LobbyPlugin.getInstance().getHotbarManager();

            
            if (event.getSlot() == 11) {
                hm.openCosmeticsCategory(player, "menu.cosmetics.pets.title");
            }
            
            else if (event.getSlot() == 15) {
                hm.openCosmeticsCategory(player, "menu.cosmetics.companions.title");
            }
            
            
            
            else if (event.getSlot() == 13) {
                hm.openCosmeticsCategory(player, "menu.cosmetics.morphs.title");
            }
        }
    }
}

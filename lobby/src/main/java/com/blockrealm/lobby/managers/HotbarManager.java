package com.blockrealm.lobby.managers;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.Set;
import java.util.HashSet;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemFlag;
import com.mojang.authlib.GameProfile;
import com.blockrealm.utilities.utils.Group;
import com.mojang.authlib.properties.Property;
import java.lang.reflect.Field;

public class HotbarManager {

        private final Map<UUID, Long> visibilityCooldowns = new HashMap<>();
        private final Map<UUID, Set<String>> favoriteGames = new HashMap<>();
        private final Map<UUID, org.bukkit.entity.Entity> activeMounts = new HashMap<>(); 

        public void removeMount(Player player) {
                if (activeMounts.containsKey(player.getUniqueId())) {
                        org.bukkit.entity.Entity mount = activeMounts.remove(player.getUniqueId());
                        if (mount != null && mount.isValid()) {
                                mount.remove();
                        }
                }
        }

        public void openServerSelector(Player player) {
                Inventory gui = Bukkit.createInventory(null, 27,
                                ChatColor.translateAlternateColorCodes('&', getMsg(player, "menu.selector.title")));

                
                
                ItemStack skywars = createItem(Material.EYE_OF_ENDER, getMsg(player, "game.skywars.name"),
                                getMsg(player, "game.skywars.lore1"), getMsg(player, "game.skywars.lore2"), "",
                                getMsg(player, "lore.click_play"),
                                getMsg(player, "lore.right_click_favorite"));
                gui.setItem(10, skywars);

                
                ItemStack bedwars = createItem(Material.BED, getMsg(player, "game.bedwars.name"),
                                getMsg(player, "game.bedwars.lore1"), getMsg(player, "game.bedwars.lore2"), "",
                                getMsg(player, "lore.click_play"),
                                getMsg(player, "lore.right_click_favorite"));
                gui.setItem(12, bedwars);

                
                ItemStack partygames = createItem(Material.CAKE, getMsg(player, "game.partygames.name"),
                                getMsg(player, "game.partygames.lore1"), getMsg(player, "game.partygames.lore2"), "",
                                getMsg(player, "lore.click_play"),
                                getMsg(player, "lore.right_click_favorite"));
                gui.setItem(14, partygames);

                
                ItemStack galaxywars = createItem(Material.BEACON, getMsg(player, "game.galaxywars.name"),
                                getMsg(player, "game.galaxywars.lore1"), getMsg(player, "game.galaxywars.lore2"),
                                getMsg(player, "game.galaxywars.lore3"), "",
                                getMsg(player, "lore.click_play"),
                                getMsg(player, "lore.right_click_favorite"));
                gui.setItem(16, galaxywars);

                player.openInventory(gui);
        }

        public String getMsg(Player player, String key) {
                return com.blockrealm.lobby.LobbyPlugin.getInstance().getLanguageManager().getMessage(player, key);
        }

        public void openProfile(Player player) {
                Inventory gui = Bukkit.createInventory(null, 54,
                                ChatColor.translateAlternateColorCodes('&', getMsg(player, "menu.profile.title")));

                
                com.blockrealm.lobby.LobbyPlugin plugin = com.blockrealm.lobby.LobbyPlugin.getInstance();
                com.blockrealm.utilities.database.PlayerData data = plugin.getPlayerRepository()
                                .getPlayer(player.getUniqueId());

                com.blockrealm.utilities.utils.Group group = (data != null && data.getGroup() != null) ? data.getGroup()
                                : com.blockrealm.utilities.utils.Group.MEMBRO;
                String rankDisplay = group.getColor() + (group.getTag().isEmpty() ? "" : group.getTag() + " ")
                                + group.getName();

                java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm");
                String firstLogin = (data != null && data.getFirstLogin() != null) ? sdf.format(data.getFirstLogin())
                                : "N/A";
                String lastLogin = (data != null && data.getLastLogin() != null) ? sdf.format(data.getLastLogin())
                                : "N/A";

                ItemStack stats = createItem(Material.PAPER, getMsg(player, "item.profile.head.name"),
                                getMsg(player, "item.profile.stats.rank").replace("%rank%", rankDisplay),
                                "",
                                getMsg(player, "item.profile.stats.lastlogin").replace("%date%", lastLogin),
                                getMsg(player, "item.profile.stats.firstlogin").replace("%date%", firstLogin));
                gui.setItem(13, stats);

                

                
                ItemStack friends = createItem(Material.SKULL_ITEM, 1, (short) 3,
                                getMsg(player, "item.social.friends.name"),
                                getMsg(player, "item.social.friends.lore"));
                gui.setItem(29, friends);

                
                ItemStack party = createItem(Material.CAKE, getMsg(player, "item.social.party.name"),
                                getMsg(player, "item.social.party.lore"));
                gui.setItem(30, party);

                
                ItemStack clan = createItem(Material.IRON_CHESTPLATE, getMsg(player, "item.social.clan.name"),
                                getMsg(player, "item.social.clan.lore"));
                gui.setItem(32, clan);

                
                ItemStack achievements = createItem(Material.DIAMOND, getMsg(player, "item.social.achievements.name"),
                                getMsg(player, "item.social.achievements.lore"));
                gui.setItem(33, achievements);

                

                
                ItemStack minigames = createItem(Material.DIAMOND_SWORD, getMsg(player, "menu.favorites.title"),
                                getMsg(player, "lore.click_select"));
                gui.setItem(38, minigames);

                
                ItemStack battlepass = createItem(Material.CHEST, getMsg(player, "item.stats.battlepass.name"),
                                getMsg(player, "item.stats.battlepass.lore"));
                gui.setItem(39, battlepass);

                
                ItemStack prefs = createItem(Material.REDSTONE_COMPARATOR,
                                getMsg(player, "item.settings.preferences.name"),
                                getMsg(player, "item.settings.preferences.lore"));
                gui.setItem(41, prefs);

                
                ItemStack language = createSkull(
                                "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNTU3N2M0ZGUxZjUxYTcwNzIyMDIzZTg1NmI1NDNjZDU3MGYxZDBlZTZiOWQxNjdiNTkwMjhjZTFiYzkyZTQ1OCJ9fX0=",
                                getMsg(player, "item.settings.language.name"), getMsg(player, "lore.click_select"));
                gui.setItem(42, language);

                player.openInventory(gui);
        }

        public void openCosmetics(Player player) {
                Inventory gui = Bukkit.createInventory(null, 45,
                                ChatColor.translateAlternateColorCodes('&', getMsg(player, "menu.cosmetics.title")));

                
                
                ItemStack hats = createItem(Material.PUMPKIN, getMsg(player, "item.cosmetics.hats.name"),
                                getMsg(player, "item.cosmetics.hats.lore"), "",
                                getMsg(player, "lore.click_view"));
                gui.setItem(11, hats);

                
                ItemStack clothes = createItem(Material.LEATHER_CHESTPLATE,
                                getMsg(player, "item.cosmetics.clothes.name"),
                                getMsg(player, "item.cosmetics.clothes.lore"), "",
                                getMsg(player, "lore.click_view"));
                gui.setItem(12, clothes);

                
                ItemStack capes = createItem(Material.BANNER, getMsg(player, "item.cosmetics.capes.name"),
                                getMsg(player, "item.cosmetics.capes.lore"), "",
                                getMsg(player, "lore.click_view"));
                gui.setItem(13, capes);

                
                
                ItemStack medals = createItem(Material.GOLD_NUGGET, getMsg(player, "item.cosmetics.medals.name"),
                                getMsg(player, "item.cosmetics.medals.lore"), "",
                                getMsg(player, "lore.click_view"));
                gui.setItem(14, medals);

                
                ItemStack particles = createItem(Material.FIREWORK, getMsg(player, "item.cosmetics.particles.name"),
                                getMsg(player, "item.cosmetics.particles.lore"), "",
                                getMsg(player, "lore.click_view"));
                gui.setItem(15, particles);

                
                
                ItemStack emotes = createItem(Material.BOOK_AND_QUILL, getMsg(player, "item.cosmetics.emotes.name"),
                                getMsg(player, "item.cosmetics.emotes.lore"), "",
                                getMsg(player, "lore.click_view"));
                gui.setItem(22, emotes);

                
                
                ItemStack gadgets = createItem(Material.SLIME_BALL, getMsg(player, "item.cosmetics.gadgets.name"),
                                getMsg(player, "item.cosmetics.gadgets.lore"), "",
                                getMsg(player, "lore.click_view"));
                gui.setItem(29, gadgets);

                
                ItemStack pets = createItem(Material.BONE, getMsg(player, "item.cosmetics.pets.name"),
                                getMsg(player, "item.cosmetics.pets.lore"), "",
                                getMsg(player, "lore.click_view"));
                gui.setItem(30, pets);

                
                ItemStack mounts = createItem(Material.SADDLE, getMsg(player, "item.cosmetics.mounts.name"),
                                getMsg(player, "item.cosmetics.mounts.lore"), "",
                                getMsg(player, "lore.click_view"));
                gui.setItem(31, mounts);

                
                ItemStack morphs = createItem(Material.BLAZE_ROD, getMsg(player, "item.cosmetics.morphs.name"),
                                getMsg(player, "item.cosmetics.morphs.lore"), "",
                                getMsg(player, "lore.click_view"));
                gui.setItem(32, morphs);

                
                ItemStack miniatures = createItem(Material.SKULL_ITEM, getMsg(player, "item.cosmetics.miniatures.name"),
                                getMsg(player, "item.cosmetics.miniatures.lore"), "",
                                getMsg(player, "lore.click_view"));
                gui.setItem(33, miniatures);

                
                ItemStack back = createItem(Material.ARROW, getMsg(player, "item.back.name"),
                                getMsg(player, "item.back.to_profile.lore")); 
                gui.setItem(36, back);

                player.openInventory(gui);
        }

        private ItemStack createCosmeticItem(Player player, com.blockrealm.utilities.utils.Group playerGroup,
                        Material material,
                        String name, String description, com.blockrealm.utilities.utils.Group group,
                        String permission) {
                boolean unlocked = (permission != null && player.hasPermission(permission));
                if (group == null) {
                        unlocked = true;
                } else if (!unlocked && playerGroup != null) {
                        unlocked = playerGroup.ordinal() <= group.ordinal();
                }

                if (!unlocked) {
                        material = Material.FIREWORK_CHARGE;
                }

                if (!unlocked && group != null) {
                        String rankDisplay = group.getColor() + group.getTag() + " " + group.getName();
                        String exclusive = getMsg(player, "item.cosmetics.exclusive").replace("%rank%", rankDisplay);
                        return createItem(material, name, description, "", exclusive);
                }

                return createItem(material, name, description);
        }

        private ItemStack createColoredCosmeticItem(Player player, com.blockrealm.utilities.utils.Group playerGroup,
                        org.bukkit.Color color,
                        String name, String description, com.blockrealm.utilities.utils.Group group,
                        String permission) {
                boolean unlocked = (permission != null && player.hasPermission(permission));
                if (group == null) {
                        unlocked = true;
                } else if (!unlocked && playerGroup != null) {
                        unlocked = playerGroup.ordinal() <= group.ordinal();
                }

                if (!unlocked) {
                        if (group != null) {
                                String rankDisplay = group.getColor() + group.getTag() + " " + group.getName();
                                String exclusive = getMsg(player, "item.cosmetics.exclusive").replace("%rank%",
                                                rankDisplay);
                                return createItem(Material.FIREWORK_CHARGE, name, description, "", exclusive);
                        }
                        return createItem(Material.FIREWORK_CHARGE, name, description);
                }

                ItemStack item = new ItemStack(Material.LEATHER_CHESTPLATE);
                org.bukkit.inventory.meta.LeatherArmorMeta meta = (org.bukkit.inventory.meta.LeatherArmorMeta) item
                                .getItemMeta();
                meta.setColor(color);
                meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', name));

                java.util.List<String> lore = new java.util.ArrayList<>();
                if (description != null && !description.isEmpty()) {
                        lore.add(ChatColor.translateAlternateColorCodes('&', description));
                }

                if (!unlocked && group != null) {
                        String rankDisplay = group.getColor() + group.getTag() + " " + group.getName();
                        String exclusive = getMsg(player, "item.cosmetics.exclusive").replace("%rank%", rankDisplay);
                        lore.add(""); 
                        lore.add(ChatColor.translateAlternateColorCodes('&', exclusive));
                }

                meta.setLore(lore);
                item.setItemMeta(meta);
                return item;
        }

        private ItemStack createCosmeticItem(Player player, com.blockrealm.utilities.utils.Group playerGroup,
                        String texture, String name, String description, com.blockrealm.utilities.utils.Group group,
                        String permission) {
                boolean unlocked = (permission != null && player.hasPermission(permission));
                if (group == null) {
                        unlocked = true;
                } else if (!unlocked && playerGroup != null) {
                        unlocked = playerGroup.ordinal() <= group.ordinal();
                }

                if (!unlocked) {
                        
                        if (group != null) {
                                String rankDisplay = group.getColor() + group.getTag() + " " + group.getName();
                                String exclusive = getMsg(player, "item.cosmetics.exclusive").replace("%rank%",
                                                rankDisplay);
                                return createItem(Material.FIREWORK_CHARGE, name, description, "", exclusive);
                        }
                        return createItem(Material.FIREWORK_CHARGE, name, description);
                }

                
                
                return createSkull(texture, name, description);
        }

        public void openCosmeticsCategory(Player player, String categoryKey) {
                
                openCosmeticsCategory(player, categoryKey, 0);
        }

        public void handleBlockly(Player player) {
                openBlocklyMenu(player);
        }

        public void openBlocklyMenu(Player player) {
                Inventory gui = Bukkit.createInventory(null, 45,
                                ChatColor.translateAlternateColorCodes('&', getMsg(player, "menu.blockly.title")));

                
                ItemStack query = createItem(Material.BOOK, getMsg(player, "item.blockly.query.name"),
                                getMsg(player, "item.blockly.query.lore"), "", getMsg(player, "lore.click_consult"));
                gui.setItem(11, query);

                
                ItemStack diagnos = createItem(Material.BEACON, getMsg(player, "item.blockly.diagnos.name"),
                                getMsg(player, "item.blockly.diagnos.lore"), "", getMsg(player, "lore.click_start"));
                gui.setItem(13, diagnos);

                
                ItemStack mining = createItem(Material.DIAMOND, getMsg(player, "item.blockly.mining.name"),
                                getMsg(player, "item.blockly.mining.lore1"),
                                getMsg(player, "item.blockly.mining.lore2"), "",
                                getMsg(player, "lore.click_mine"));
                gui.setItem(15, mining);

                
                ItemStack support = createItem(Material.PAPER, getMsg(player, "item.blockly.support.name"),
                                getMsg(player, "item.blockly.support.lore"), "", getMsg(player, "lore.click_link"));
                gui.setItem(31, support);

                ItemStack back = createItem(Material.ARROW, getMsg(player, "item.back.name"),
                                getMsg(player, "item.back.to_profile.lore"));
                gui.setItem(40, back);

                player.openInventory(gui);
        }

        public void toggleVisibility(Player player, ItemStack item) {
                if (visibilityCooldowns.containsKey(player.getUniqueId())) {
                        long timeLeft = (visibilityCooldowns.get(player.getUniqueId()) + 3000)
                                        - System.currentTimeMillis();
                        if (timeLeft > 0) {
                                player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                                                getMsg(player, "msg.visibility.cooldown")));
                                return;
                        }
                }
                visibilityCooldowns.put(player.getUniqueId(), System.currentTimeMillis());
                player.playSound(player.getLocation(), org.bukkit.Sound.CLICK, 1.0f, 1.0f);

                
                
                
                

                short currentData = item.getDurability();

                int nextState = 0; 
                if (currentData == 10)
                        nextState = 1; 
                else if (currentData == 5)
                        nextState = 2; 
                else if (currentData == 8)
                        nextState = 0; 

                applyVisibility(player, nextState, true);
        }

        public void applyVisibility(Player player, int state, boolean saveToDb) {
                
                com.blockrealm.lobby.LobbyPlugin plugin = org.bukkit.plugin.java.JavaPlugin
                                .getPlugin(com.blockrealm.lobby.LobbyPlugin.class);
                com.blockrealm.utilities.managers.VanishManager vanishManager = plugin.getVanishManager();
                boolean isPlayerStaff = vanishManager.isStaff(player);

                
                if (saveToDb) {
                        com.blockrealm.utilities.database.PlayerRepository repo = plugin.getPlayerRepository();
                        if (repo != null) {
                                
                                Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
                                        repo.updateVisibility(player.getUniqueId(), state);
                                });
                        }
                }

                if (state == 1) { 
                        com.blockrealm.utilities.database.FriendRepository friendRepo = plugin.getFriendRepository();
                        List<UUID> friends = friendRepo != null ? friendRepo.getFriends(player.getUniqueId())
                                        : new ArrayList<>();

                        for (Player p : Bukkit.getOnlinePlayers()) {
                                if (!p.equals(player)) {
                                        if (vanishManager.isVanished(p) && !isPlayerStaff) {
                                                player.hidePlayer(p);
                                                continue;
                                        }

                                        if (friends.contains(p.getUniqueId())) {
                                                player.showPlayer(p);
                                        } else {
                                                player.hidePlayer(p);
                                        }
                                }
                        }

                        ItemStack newItem = createItem(Material.INK_SACK, 1, (short) 5,
                                        getMsg(player, "item.hotbar.visibility.purple.name"),
                                        getMsg(player, "item.hotbar.visibility.purple.lore"));
                        player.getInventory().setItem(8, newItem);
                        if (saveToDb)
                                player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                                                getMsg(player, "msg.visibility.friends")));

                } else if (state == 2) { 
                        for (Player p : Bukkit.getOnlinePlayers()) {
                                if (!p.equals(player)) {
                                        player.hidePlayer(p);
                                }
                        }

                        ItemStack newItem = createItem(Material.INK_SACK, 1, (short) 8,
                                        getMsg(player, "item.hotbar.visibility.gray.name"),
                                        getMsg(player, "item.hotbar.visibility.gray.lore"));
                        player.getInventory().setItem(8, newItem);
                        if (saveToDb)
                                player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                                                getMsg(player, "msg.visibility.none")));

                } else { 
                        for (Player p : Bukkit.getOnlinePlayers()) {
                                if (!p.equals(player)) {
                                        if (vanishManager.isVanished(p) && !isPlayerStaff) {
                                                player.hidePlayer(p);
                                        } else {
                                                player.showPlayer(p);
                                        }
                                }
                        }

                        ItemStack newItem = createItem(Material.INK_SACK, 1, (short) 10,
                                        getMsg(player, "item.hotbar.visibility.lime.name"),
                                        getMsg(player, "item.hotbar.visibility.lime.lore"));
                        player.getInventory().setItem(8, newItem);
                        if (saveToDb)
                                player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                                                getMsg(player, "msg.visibility.all")));
                }
        }

        public void openPreferences(Player player) {
                Inventory gui = Bukkit.createInventory(null, 36,
                                ChatColor.translateAlternateColorCodes('&', getMsg(player, "menu.preferences.title")));

                com.blockrealm.lobby.LobbyPlugin plugin = org.bukkit.plugin.java.JavaPlugin
                                .getPlugin(com.blockrealm.lobby.LobbyPlugin.class);
                com.blockrealm.utilities.database.PlayerData data = plugin.getPlayerRepository()
                                .getPlayer(player.getUniqueId());

                boolean allowTell = data != null ? data.isAllowTell() : true;
                boolean allowParty = data != null ? data.isAllowParty() : true;
                boolean allowFriend = data != null ? data.isAllowFriend() : true;
                boolean blood = data != null ? data.isBloodEnabled() : true;
                boolean autoPlay = data != null ? data.isAutoplayEnabled() : true;
                boolean music = data != null ? data.isMusicEnabled() : true;

                
                ItemStack tell = createItem(Material.PAPER, getMsg(player, "item.prefs.tell.name"),
                                getMsg(player, "item.prefs.tell.lore1"),
                                getMsg(player, "item.prefs.tell.lore2"), "", getMsg(player, "lore.click_toggle"),
                                allowTell ? getMsg(player, "word.active") : getMsg(player, "word.disabled"));
                if (allowTell)
                        addGlow(tell);
                gui.setItem(10, tell);

                
                ItemStack party = createItem(Material.FIREWORK, getMsg(player, "item.prefs.partyrequest.name"),
                                getMsg(player, "item.prefs.partyrequest.lore1"),
                                getMsg(player, "item.prefs.partyrequest.lore2"), "",
                                getMsg(player, "lore.click_toggle"),
                                allowParty ? getMsg(player, "word.active") : getMsg(player, "word.disabled"));
                if (allowParty)
                        addGlow(party);
                gui.setItem(11, party);

                
                ItemStack friends = createItem(Material.RED_ROSE, getMsg(player, "item.prefs.friendrequest.name"),
                                getMsg(player, "item.prefs.friendrequest.lore1"),
                                getMsg(player, "item.prefs.friendrequest.lore2"), "",
                                getMsg(player, "lore.click_toggle"),
                                allowFriend ? getMsg(player, "word.active") : getMsg(player, "word.disabled"));
                if (allowFriend)
                        addGlow(friends);
                gui.setItem(12, friends);

                
                ItemStack bloodItem = createItem(Material.REDSTONE, getMsg(player, "item.prefs.blood.name"),
                                getMsg(player, "item.prefs.blood.lore1"),
                                getMsg(player, "item.prefs.blood.lore2"), "", getMsg(player, "lore.click_toggle"),
                                blood ? getMsg(player, "word.active") : getMsg(player, "word.disabled"));
                if (blood)
                        addGlow(bloodItem);
                gui.setItem(14, bloodItem);

                
                ItemStack autoplayItem = createItem(Material.FEATHER, getMsg(player, "item.prefs.autoplay.name"),
                                getMsg(player, "item.prefs.autoplay.lore1"),
                                getMsg(player, "item.prefs.autoplay.lore2"), "", getMsg(player, "lore.click_toggle"),
                                autoPlay ? getMsg(player, "word.active") : getMsg(player, "word.disabled"));
                if (autoPlay)
                        addGlow(autoplayItem);
                gui.setItem(15, autoplayItem);

                
                ItemStack musicItem = createItem(Material.NOTE_BLOCK, getMsg(player, "item.prefs.music.name"),
                                getMsg(player, "item.prefs.music.lore1"),
                                getMsg(player, "item.prefs.music.lore2"),
                                "", getMsg(player, "lore.click_toggle"),
                                music ? getMsg(player, "word.active") : getMsg(player, "word.disabled"));
                if (music)
                        addGlow(musicItem);
                gui.setItem(16, musicItem);

                
                int visState = data != null ? data.getVisibilityState() : 0;

                
                ItemStack allVisible = createItem(Material.INK_SACK, 1, (short) 10,
                                getMsg(player, "item.prefs.vis.all.name"),
                                getMsg(player, "item.prefs.vis.all.lore"));
                if (visState == 0)
                        addGlow(allVisible);
                gui.setItem(30, allVisible);

                
                ItemStack friendsOnly = createItem(Material.INK_SACK, 1, (short) 5,
                                getMsg(player, "item.prefs.vis.friends.name"),
                                getMsg(player, "item.prefs.vis.friends.lore"));
                if (visState == 1)
                        addGlow(friendsOnly);
                gui.setItem(31, friendsOnly); 

                
                ItemStack noneVisible = createItem(Material.INK_SACK, 1, (short) 8,
                                getMsg(player, "item.prefs.vis.none.name"),
                                getMsg(player, "item.prefs.vis.none.lore"));
                if (visState == 2)
                        addGlow(noneVisible);
                gui.setItem(32, noneVisible);

                player.openInventory(gui);

        }

        private void addGlow(ItemStack item) {
                ItemMeta meta = item.getItemMeta();
                meta.addEnchant(Enchantment.DURABILITY, 1, true);
                meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
                item.setItemMeta(meta);
        }

        public void openFavoriteMinigames(Player player) {
                Inventory gui = Bukkit.createInventory(null, 27,
                                ChatColor.translateAlternateColorCodes('&', getMsg(player, "menu.favorites.title")));

                String[] games = { "SkyWars", "BedWars", "Party Games", "Galaxy Wars" };
                String[] gameKeys = { "game.skywars.name", "game.bedwars.name", "game.partygames.name",
                                "game.galaxywars.name" };
                Material[] materials = { Material.EYE_OF_ENDER, Material.BED, Material.CAKE, Material.BEACON };

                int slot = 10;
                boolean hasFavorites = false;

                for (int i = 0; i < games.length; i++) {
                        if (isFavorite(player, games[i])) {
                                hasFavorites = true;
                                List<String> lore = new ArrayList<>();
                                lore.add(getMsg(player, "lore.click_play_action"));
                                lore.add(getMsg(player, "lore.click_remove"));
                                lore.add(getMsg(player, "lore.selected"));

                                ItemStack item = createItem(materials[i], getMsg(player, gameKeys[i]),
                                                lore.toArray(new String[0]));
                                ItemMeta meta = item.getItemMeta();
                                meta.addEnchant(Enchantment.DURABILITY, 1, true);
                                meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
                                item.setItemMeta(meta);

                                gui.setItem(slot++, item);
                        }
                }

                if (!hasFavorites) {
                        ItemStack none = createItem(Material.BARRIER, getMsg(player, "item.barrier.none.name"),
                                        getMsg(player, "item.favorites.none.lore1"),
                                        getMsg(player, "item.favorites.none.lore2"));
                        gui.setItem(13, none);
                }

                
                ItemStack back = createItem(Material.ARROW, getMsg(player, "item.back.name"),
                                getMsg(player, "item.back.to_profile.lore"));
                gui.setItem(26, back);

                player.openInventory(gui);
        }

        public void openBattlePassMenu(Player player) {
                Inventory gui = Bukkit.createInventory(null, 54,
                                ChatColor.translateAlternateColorCodes('&', getMsg(player, "menu.battlepass.title")));

                com.blockrealm.lobby.LobbyPlugin plugin = org.bukkit.plugin.java.JavaPlugin
                                .getPlugin(com.blockrealm.lobby.LobbyPlugin.class);
                com.blockrealm.utilities.database.PlayerData data = plugin.getPlayerRepository()
                                .getPlayer(player.getUniqueId());

                int currentTier = data != null ? data.getLevel() : 1;
                int currentXp = data != null ? data.getExperience() : 0;
                int xpToNextTier = currentTier * 100;
                int progress = (int) ((double) currentXp / xpToNextTier * 100);

                
                ItemStack info = createItem(Material.EXP_BOTTLE, getMsg(player, "item.battlepass.progress.name"),
                                getMsg(player, "item.battlepass.progress.lore1") + " &e" + currentTier,
                                getMsg(player, "item.battlepass.progress.lore2") + " &e" + currentXp + " &7/ &e"
                                                + xpToNextTier,
                                getMsg(player, "item.battlepass.progress.lore3") + " &a" + progress + "%");
                gui.setItem(4, info);

                
                int[] slots = { 19, 20, 21, 23, 24, 25 };
                for (int i = 0; i < slots.length; i++) {
                        int requiredTier = currentTier + (i + 1); 
                        ItemStack locked = createItem(Material.STAINED_GLASS_PANE, 1, (short) 14,
                                        getMsg(player, "item.battlepass.reward.name") + " " + requiredTier,
                                        getMsg(player, "item.battlepass.locked.lore1"),
                                        getMsg(player, "item.battlepass.locked.lore2") + " &c" + requiredTier);
                        gui.setItem(slots[i], locked);
                }

                
                ItemStack viewAll = createItem(Material.BOOK, getMsg(player, "item.battlepass.viewall.name"),
                                getMsg(player, "item.battlepass.viewall.lore1"),
                                getMsg(player, "item.battlepass.viewall.lore2"));
                gui.setItem(40, viewAll);

                
                ItemStack back = createItem(Material.ARROW, getMsg(player, "item.back.name"),
                                getMsg(player, "item.back.to_profile.lore"));
                gui.setItem(49, back);

                player.openInventory(gui);
        }

        public void openBattlePassRewardsMenu(Player player) {
                Inventory gui = Bukkit.createInventory(null, 54,
                                ChatColor.translateAlternateColorCodes('&', getMsg(player, "menu.rewards.title")));

                for (int i = 0; i < 45; i++) {
                        int tier = i + 1;
                        Material mat;
                        String rewardName;
                        String raridade;

                        if (tier % 10 == 0) { 
                                mat = Material.ENDER_CHEST;
                                rewardName = "&dCaixa MÃ­stica LendÃ¡ria";
                                raridade = "&d&lLENDÃRIO";
                        } else if (tier % 5 == 0) { 
                                mat = Material.CHEST;
                                rewardName = "&5Caixa MÃ­stica Ã‰pica";
                                raridade = "&5&lÃ‰PICO";
                        } else if (tier % 3 == 0) { 
                                mat = Material.GLOWSTONE_DUST;
                                rewardName = "&bMystery Dust x" + (tier * 10);
                                raridade = "&b&lRARO";
                        } else if (tier % 2 == 0) { 
                                mat = Material.GOLD_INGOT;
                                rewardName = "&eCoins x" + (tier * 100);
                                raridade = "&e&lCOMUM";
                        } else { 
                                mat = Material.GOLD_NUGGET;
                                rewardName = "&eCoins x" + (tier * 50);
                                raridade = "&e&lCOMUM";
                        }

                        
                        
                        
                        
                        

                        String status = "&cBloqueado";
                        
                        

                        ItemStack item = createItem(mat, "&aNÃ­vel " + tier,
                                        "",
                                        "&7Recompensa:",
                                        " " + rewardName,
                                        "",
                                        "&7Raridade: " + raridade,
                                        "",
                                        status);

                        
                        if (mat == Material.ENDER_CHEST || mat == Material.CHEST) {
                                ItemMeta meta = item.getItemMeta();
                                meta.addEnchant(Enchantment.DURABILITY, 1, true);
                                meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
                                item.setItemMeta(meta);
                        }

                        gui.setItem(i, item);
                }

                
                ItemStack back = createItem(Material.ARROW, getMsg(player, "item.back.name"),
                                getMsg(player, "item.back.to_battlepass.lore"));
                gui.setItem(49, back);

                player.openInventory(gui);
        }

        public boolean isFavorite(Player player, String game) {
                return favoriteGames.getOrDefault(player.getUniqueId(), new HashSet<>()).contains(game);
        }

        public void toggleFavorite(Player player, String game) {
                Set<String> favorites = favoriteGames.computeIfAbsent(player.getUniqueId(), k -> new HashSet<>());
                String coloredName = getGameTitle(player, game);
                if (favorites.contains(game)) {
                        favorites.remove(game);
                        player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                                        getMsg(player, "msg.favorite.removed").replace("%game%", coloredName)));
                } else {
                        favorites.add(game);
                        player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                                        getMsg(player, "msg.favorite.added").replace("%game%", coloredName)));
                        player.playSound(player.getLocation(), org.bukkit.Sound.LEVEL_UP, 1.0f, 2.0f);
                }
                openFavoriteMinigames(player); 
        }

        public String getGameTitle(Player player, String game) {
                if (game.equalsIgnoreCase("SkyWars"))
                        return getMsg(player, "game.skywars.name");
                if (game.equalsIgnoreCase("BedWars"))
                        return getMsg(player, "game.bedwars.name");
                if (game.equalsIgnoreCase("Party Games"))
                        return getMsg(player, "game.partygames.name");
                if (game.equalsIgnoreCase("Galaxy Wars"))
                        return getMsg(player, "game.galaxywars.name");
                return game;
        }

        public void openLanguageMenu(Player player) {
                Inventory gui = Bukkit.createInventory(null, 27,
                                ChatColor.translateAlternateColorCodes('&', getMsg(player, "menu.language.title")));

                com.blockrealm.lobby.LobbyPlugin plugin = org.bukkit.plugin.java.JavaPlugin
                                .getPlugin(com.blockrealm.lobby.LobbyPlugin.class);
                com.blockrealm.utilities.database.PlayerData data = plugin.getPlayerRepository()
                                .getPlayer(player.getUniqueId());
                String currentLang = data != null ? data.getLanguage() : "pt_BR";

                
                String brTexture = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOTY2OGExZmI2YWY4MWIyMzFiYmNjNGRlNWY3Zjk1ODAzYmJkMTk0ZjU4MjdkYTAyN2ZhNzAzMjFjZjQ3YyJ9fX0=";
                String usTexture = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNGNhYzk3NzRkYTEyMTcyNDg1MzJjZTE0N2Y3ODMxZjY3YTEyZmRjY2ExY2YwY2I0YjM4NDhkZTZiYzk0YjQifX19";
                String esTexture = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMzJiZDQ1MjE5ODMzMDllMGFkNzZjMWVlMjk4NzQyODc5NTdlYzNkOTZmOGQ4ODkzMjRkYThjODg3ZTQ4NWVhOCJ9fX0=";

                
                boolean isPt = "pt_BR".equals(currentLang);
                ItemStack ptItem = createSkull(brTexture, getMsg(player, "item.language.pt_br.name"),
                                isPt ? getMsg(player, "lore.selected") : getMsg(player, "lore.click_select"));
                if (isPt) {
                        ItemMeta meta = ptItem.getItemMeta();
                        meta.addEnchant(Enchantment.DURABILITY, 1, true);
                        meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
                        ptItem.setItemMeta(meta);
                }
                gui.setItem(11, ptItem);

                
                boolean isEn = "en_US".equals(currentLang);
                ItemStack enItem = createSkull(usTexture, getMsg(player, "item.language.en_us.name"),
                                isEn ? getMsg(player, "lore.selected") : getMsg(player, "lore.click_select"));
                if (isEn) {
                        ItemMeta meta = enItem.getItemMeta();
                        meta.addEnchant(Enchantment.DURABILITY, 1, true);
                        meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
                        enItem.setItemMeta(meta);
                }
                gui.setItem(13, enItem);

                
                boolean isEs = "es_ES".equals(currentLang);
                ItemStack esItem = createSkull(esTexture, getMsg(player, "item.language.es_es.name"),
                                isEs ? getMsg(player, "lore.selected") : getMsg(player, "lore.click_select"));
                if (isEs) {
                        ItemMeta meta = esItem.getItemMeta();
                        meta.addEnchant(Enchantment.DURABILITY, 1, true);
                        meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
                        esItem.setItemMeta(meta);
                }
                gui.setItem(15, esItem);

                
                ItemStack back = createItem(Material.ARROW, getMsg(player, "item.back.name"),
                                getMsg(player, "item.back.to_profile.lore"));
                gui.setItem(22, back);

                player.openInventory(gui);
        }

        

        public void giveHotbarItems(Player player) {
                com.blockrealm.lobby.LobbyPlugin.getInstance().getLogger()
                                .info("HotbarManager: giving items to " + player.getName());
                
                ItemStack compass = createItem(Material.COMPASS, getMsg(player, "item.hotbar.selector.name"),
                                getMsg(player, "item.hotbar.selector.lore"));
                player.getInventory().setItem(0, compass);

                
                ItemStack profile = createSkull(player.getName(), getMsg(player, "item.hotbar.profile.name"),
                                getMsg(player, "item.hotbar.profile.lore"));
                player.getInventory().setItem(1, profile);

                
                ItemStack cosmetics = createItem(Material.CHEST, getMsg(player, "item.hotbar.cosmetics.name"),
                                getMsg(player, "item.hotbar.cosmetics.lore"));
                player.getInventory().setItem(4, cosmetics);

                
                ItemStack blockly = createItem(Material.EYE_OF_ENDER, getMsg(player, "item.hotbar.blockly.name"),
                                getMsg(player, "item.hotbar.blockly.lore"),
                                getMsg(player, "item.hotbar.blockly.lore2"));
                player.getInventory().setItem(7, blockly);

                
                
                
                
                
                
                
                
                com.blockrealm.lobby.LobbyPlugin plugin = com.blockrealm.lobby.LobbyPlugin.getInstance();
                com.blockrealm.utilities.database.PlayerData data = plugin.getPlayerRepository()
                                .getPlayer(player.getUniqueId());
                int visState = (data != null) ? data.getVisibilityState() : 0;
                applyVisibility(player, visState, false);
                player.updateInventory();
        }

        private static final Map<String, GameProfile> profileCache = new HashMap<>();
        private static Field profileField;

        public static ItemStack createSkull(String texture, String name, String... lore) {
                ItemStack item = new ItemStack(Material.SKULL_ITEM, 1, (short) 3);
                org.bukkit.inventory.meta.SkullMeta skullMeta = (org.bukkit.inventory.meta.SkullMeta) item
                                .getItemMeta();

                if (skullMeta == null)
                        return item;

                if (texture.length() > 16) {
                        GameProfile profile;
                        if (profileCache.containsKey(texture)) {
                                profile = profileCache.get(texture);
                        } else {
                                UUID uuid = UUID.nameUUIDFromBytes(texture.getBytes());
                                profile = new GameProfile(uuid, "Skin");
                                profile.getProperties().put("textures", new Property("textures", texture));
                                profileCache.put(texture, profile);
                        }

                        try {
                                if (profileField == null) {
                                        profileField = skullMeta.getClass().getDeclaredField("profile");
                                        profileField.setAccessible(true);
                                }
                                profileField.set(skullMeta, profile);
                        } catch (Exception ignored) {
                        }
                } else {
                        skullMeta.setOwner(texture);
                }

                skullMeta.setDisplayName(ChatColor.translateAlternateColorCodes('&', name));

                if (lore != null && lore.length > 0) {
                        List<String> loreList = new ArrayList<>(lore.length);
                        for (String line : lore) {
                                loreList.add(ChatColor.translateAlternateColorCodes('&', line));
                        }
                        skullMeta.setLore(loreList);
                }

                item.setItemMeta(skullMeta);
                return item;
        }

        private ItemStack createItem(Material material, String name, String... lore) {
                return createItem(material, 1, (short) 0, name, lore);
        }

        private ItemStack createItem(Material material, int amount, short damage, String name, String... lore) {
                ItemStack item = new ItemStack(material, amount, damage);
                ItemMeta meta = item.getItemMeta();
                if (meta != null) {
                        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', name));
                        List<String> loreList = new ArrayList<>();
                        for (String line : lore) {
                                loreList.add(ChatColor.translateAlternateColorCodes('&', line));
                        }
                        meta.setLore(loreList);
                        item.setItemMeta(meta);
                }
                return item;
        }

        private static class CosmeticDefinition {
                Material material;
                short data = 0;
                String texture; 
                String wearTexture; 
                org.bukkit.Color color; 
                String name;
                String lore;
                boolean isKey;
                com.blockrealm.utilities.utils.Group group;
                String permission;
                String chatIcon;

                
                CosmeticDefinition(Material material, String name, String lore, boolean isKey,
                                com.blockrealm.utilities.utils.Group group, String permission, String chatIcon) {
                        this.material = material;
                        this.name = name;
                        this.lore = lore;
                        this.isKey = isKey;
                        this.group = group;
                        this.permission = permission;
                        this.chatIcon = chatIcon;
                }

                
                CosmeticDefinition(Material material, String wearTexture, String name, String lore, boolean isKey,
                                com.blockrealm.utilities.utils.Group group, String permission) {
                        this.material = material;
                        this.wearTexture = wearTexture;
                        this.name = name;
                        this.lore = lore;
                        this.isKey = isKey;
                        this.group = group;
                        this.permission = permission;
                }

                
                CosmeticDefinition(Material material, String name, String lore, boolean isKey,
                                com.blockrealm.utilities.utils.Group group, String permission) {
                        this(material, null, name, lore, isKey, group, permission);
                }

                
                CosmeticDefinition(org.bukkit.Color color, String name, String lore, boolean isKey,
                                com.blockrealm.utilities.utils.Group group, String permission) {
                        this.material = Material.LEATHER_CHESTPLATE;
                        this.color = color;
                        this.name = name;
                        this.lore = lore;
                        this.isKey = isKey;
                        this.group = group;
                        this.permission = permission;
                }

                CosmeticDefinition(String texture, String name, String lore, boolean isKey,
                                com.blockrealm.utilities.utils.Group group, String permission) {
                        this.texture = texture;
                        this.material = Material.SKULL_ITEM;
                        this.name = name;
                        this.lore = lore;
                        this.isKey = isKey;
                        this.group = group;
                        this.permission = permission;
                }

                
                CosmeticDefinition(Material material, int data, String name, String lore, boolean isKey,
                                com.blockrealm.utilities.utils.Group group, String permission) {
                        this.material = material;
                        this.data = (short) data;
                        this.name = name;
                        this.lore = lore;
                        this.isKey = isKey;
                        this.group = group;
                        this.permission = permission;
                }
        }

        private static final java.util.List<CosmeticDefinition> MEDALS = java.util.Arrays.asList(
                        new CosmeticDefinition(Material.GOLD_INGOT, "item.cosmetics.medals.veteran.name",
                                        "item.cosmetics.medals.veteran.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "medals.veteran", "\u2694"),
                        new CosmeticDefinition(Material.IRON_SWORD, "item.cosmetics.medals.combatant.name",
                                        "item.cosmetics.medals.combatant.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "medals.combatant", "\u2620"),
                        new CosmeticDefinition(Material.COMPASS, "item.cosmetics.medals.strategist.name",
                                        "item.cosmetics.medals.strategist.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "medals.strategist", "\u265E"),
                        new CosmeticDefinition(Material.BEACON, "item.cosmetics.medals.leader.name",
                                        "item.cosmetics.medals.leader.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "medals.leader", "\u265B"),
                        new CosmeticDefinition(Material.CAKE, "item.cosmetics.medals.friend.name",
                                        "item.cosmetics.medals.friend.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "medals.friend", "\u2764"),
                        new CosmeticDefinition(Material.NETHER_STAR, "item.cosmetics.medals.vip.name",
                                        "item.cosmetics.medals.vip.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "medals.vip", "\u2605"));

        private static final java.util.List<CosmeticDefinition> HATS = java.util.Arrays.asList(
                        new CosmeticDefinition(Material.ENDER_PORTAL_FRAME,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZDVmZGEzOTQ2NmM3NjhkOTNmMTgwMzZkNzc1ODQxMTEwNzJhYTVmOWJiNTU5MmRkNGIzY2RhN2QzYjc3ODhmNiJ9fX0=",
                                        "item.cosmetics.hats.ancestral_portal.name",
                                        "item.cosmetics.hats.ancestral_portal.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "cosmetics.astronauta"),
                        new CosmeticDefinition(Material.GLASS,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZjAyZjM3MWUyYmViY2Q5ZTgxZDE5M2ZkMjdiMjY1ZTI4M2I1MjExNjNlOTBmM2NmOTNmYTE0YTYxNDAxMGNhOCJ9fX0=",
                                        "item.cosmetics.hats.astronaut.name",
                                        "item.cosmetics.hats.astronaut.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "cosmetics.astronauta"),
                        new CosmeticDefinition(Material.DRAGON_EGG,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvN2UzZDk1ODlkMjM2YWVjODg3ZDJiMzJmZDhkM2I5MTcwMGMyNWI4MzhmY2MwNzhmZjg3NmEwYTg1NzFmZmQ3OCJ9fX0=",
                                        "item.cosmetics.hats.ancient_dragon.name",
                                        "item.cosmetics.hats.ancient_dragon.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "cosmetics.astronauta"),
                        new CosmeticDefinition(Material.SOUL_SAND,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMThlNDMwNmEyYzFjZjZjNWVhOWUwMWViYmExY2ExZjU3MGQxNGE3Yzc5ZmE4ZmQxNjI1NzUwNGNjNzMxZTU2MSJ9fX0=",
                                        "item.cosmetics.hats.immortal_wither.name",
                                        "item.cosmetics.hats.immortal_wither.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "cosmetics.astronauta"),
                        new CosmeticDefinition(Material.MOSSY_COBBLESTONE,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvODUwOGZjNWNjYTlhYjY4ZjM2YzMyNTk4MGNkMDVjYmE5ODI0YThhNWQ4OGVhZTY2MmRkMjllOGU3Y2JlODIzMyJ9fX0=",
                                        "item.cosmetics.hats.warden_skull.name",
                                        "item.cosmetics.hats.warden_skull.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "cosmetics.astronauta"),
                        new CosmeticDefinition(Material.PRISMARINE_CRYSTALS,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMzk3NTQ4MGU1MGRhYzc0OTY4OTVkYzdjZTMxMzFjZTUxNjNhYjEwMGVlOWI0OWQ1ODZmMjZhY2RlOTk2YWRlMSJ9fX0=",
                                        "item.cosmetics.hats.apocalypse_crystal.name",
                                        "item.cosmetics.hats.apocalypse_crystal.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "cosmetics.astronauta"),
                        new CosmeticDefinition(Material.GOLD_BLOCK,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvODNlODE3NmE4N2Q5YThmY2NkZTM0OGI5NGRlZjlmN2I0MzE4ZGVjNzk2Njg3OTA1MDNlMDZlZDM0NjRlM2Q2ZCJ9fX0=",
                                        "item.cosmetics.hats.eternal_totem.name",
                                        "item.cosmetics.hats.eternal_totem.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "cosmetics.astronauta"),
                        new CosmeticDefinition(Material.DIAMOND_SWORD,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNTBkZmM4YTM1NjNiZjk5NmY1YzFiNzRiMGIwMTViMmNjZWIyZDA0Zjk0YmJjZGFmYjIyOTlkOGE1OTc5ZmFjMSJ9fX0=",
                                        "item.cosmetics.hats.void_sword.name",
                                        "item.cosmetics.hats.void_sword.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "cosmetics.astronauta"),
                        new CosmeticDefinition(Material.GHAST_TEAR,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZjU2MjM5YzU3ODI1NGUxYzBlM2E2NzI1NzQ2Mzc3YTFiNDk0OWIwZmM1YzczMmE3ZmE4ZTMxNmYyYzc3YmEyNCJ9fX0=",
                                        "item.cosmetics.hats.storm_aura.name",
                                        "item.cosmetics.hats.storm_aura.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "cosmetics.astronauta"),
                        new CosmeticDefinition(Material.NETHER_STAR,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNGMwZDNkYWM1MjVlODQzZjJmY2ZhYjQxNTdhNTczNjBkNjllY2M3M2JhMmY4MjgyNzQxZWQ4NmE2Mzg5NDlhYiJ9fX0=",
                                        "item.cosmetics.hats.cosmos_stars.name",
                                        "item.cosmetics.hats.cosmos_stars.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "cosmetics.astronauta"),
                        new CosmeticDefinition(Material.SEA_LANTERN,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNjg2MmE3ODRmN2ExMWU3ZTg5NzAyYTNkODAxMDEzZDNiNWYyNmYzYTlhYzQ3NGI5YjdlNjQwMzRmNTcyNmM0MCJ9fX0=",
                                        "item.cosmetics.hats.celestial_moon.name",
                                        "item.cosmetics.hats.celestial_moon.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "cosmetics.astronauta"),
                        new CosmeticDefinition(Material.MAGMA_CREAM,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTFkOWJkNTM2YmNhZjAxYjFhYWYzYjY3N2EwYTJjMTQyNmZhMjEyMGE3YzNjZmY5MDBmODQyNDJjYjUyMTg4ZCJ9fX0=",
                                        "item.cosmetics.hats.final_judgment_sun.name",
                                        "item.cosmetics.hats.final_judgment_sun.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "cosmetics.astronauta"),
                        new CosmeticDefinition(Material.DIAMOND,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZTBhMTA2ZmU5MDQxYTg1OGNjZjQxNDBiYmI5ZGI2YzJhZjNiNTI1OTI2MTNhNzRkMDhhZmM2ZWQ2YmFhNDExYSJ9fX0=",
                                        "item.cosmetics.hats.eternity_diamond.name",
                                        "item.cosmetics.hats.eternity_diamond.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "cosmetics.astronauta"),
                        new CosmeticDefinition(Material.OBSIDIAN,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYmYwYzc3YzE5MmVkZTJkNGRjMjQ0ZTlkZWYxYzE3MmZjY2Q3MTI3YTQ1MzFjOTk1ZDc0OGI1MWRhZTM0MDMwMCJ9fX0=",
                                        "item.cosmetics.hats.netherite_core.name",
                                        "item.cosmetics.hats.netherite_core.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "cosmetics.astronauta"),
                        new CosmeticDefinition(Material.ARMOR_STAND,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMzgzNjU5MTUzNWY1YjI0Mzc3YzUxMjA3Nzk5YmVjZWVhNmYwOTQ1ZWNmZDdlYjA4MDg0ZWYxNzMwZWNlYjk1In19fQ==",
                                        "item.cosmetics.hats.destiny_statue.name",
                                        "item.cosmetics.hats.destiny_statue.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "cosmetics.astronauta"),
                        new CosmeticDefinition(Material.GOLD_HELMET,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOTFiMGE1YmJjNjk3YzBjNDJhNmNmMWI5YzRjNDQzNWIwNzMyMmZjZTViYjI3ZDgyYjY5MzA4NDNlNWFiN2EwOSJ9fX0=",
                                        "item.cosmetics.hats.jeweled_crown.name",
                                        "item.cosmetics.hats.jeweled_crown.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "cosmetics.comandante"),
                        new CosmeticDefinition(Material.MAGMA_CREAM,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZWY3M2UwM2RjM2YyNzUyMTExMzEyNzMwMjU2OTgyNWIxZDFhOTI0NGEwZGUyNzJjMTBlYjllOTAxM2NiMGM0MCJ9fX0=",
                                        "item.cosmetics.hats.flaming_skull.name",
                                        "item.cosmetics.hats.flaming_skull.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "cosmetics.comandante"),
                        new CosmeticDefinition(Material.BLAZE_ROD,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZjcwZDdhOGZlZTFkOWUzNmY0MGE5MWRjYzkxODQ4ZTY0MTBhOTVmZjIwNjdlNDE2ZmM4ZmZhZGExMjhiYzUxOSJ9fX0=",
                                        "item.cosmetics.hats.blaze_head.name",
                                        "item.cosmetics.hats.blaze_head.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "cosmetics.comandante"),
                        new CosmeticDefinition(Material.ENDER_PEARL,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOTEzYzljZGRhMGEzMDIzMDMyNzUzNTEwNjBhOGI0NDk5YTcxMTZiMjA0NTg2YWE5OTZjNDA0NDZmN2IzODU3YiJ9fX0=",
                                        "item.cosmetics.hats.enderman_head.name",
                                        "item.cosmetics.hats.enderman_head.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "cosmetics.comandante"),
                        new CosmeticDefinition(Material.SLIME_BALL,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNmJmMDM3NGU0ZDBkYzc3NDRkN2VkODFjNDA0M2I5OGNiZTcyY2JlNzIwYmE4NmY2ZDNkYzEzMWZkYmE2MjY2NCJ9fX0=",
                                        "item.cosmetics.hats.slime_head.name",
                                        "item.cosmetics.hats.slime_head.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "cosmetics.comandante"),
                        new CosmeticDefinition(Material.TNT,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYzAzZmE2NTdmMGM4NDhlYzZiYTg4NjlmZGU1MzIyMTlhYWFlNzRiZjgwODhmMzdlM2QwM2ExZDFhYzYwNzNkNyJ9fX0=",
                                        "item.cosmetics.hats.stylized_creeper.name",
                                        "item.cosmetics.hats.stylized_creeper.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "cosmetics.comandante"),
                        new CosmeticDefinition(Material.DIAMOND_HELMET,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNDZlNDhhNmVmZjMxOGRjZGE1N2Q1ZDc2YTliMjY1NmJlMjU5NzNlM2Q0NzJiNmQyZTQ0NmE4ZTYwZjYwYTc4YSJ9fX0=",
                                        "item.cosmetics.hats.legendary_helmet.name",
                                        "item.cosmetics.hats.legendary_helmet.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "cosmetics.comandante"),
                        new CosmeticDefinition(Material.IRON_HELMET,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZeb1YTdhM2U4MzlhNzg5MWFlZTk5MWNlNTJjNmQ4NWZkYzdiNGQwMDFlZjY3NWIyNTY0N2I0NjA3NDMzYTFjNCJ9fX0=",
                                        "item.cosmetics.hats.futuristic_helmet.name",
                                        "item.cosmetics.hats.futuristic_helmet.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "cosmetics.comandante"),
                        new CosmeticDefinition(Material.REDSTONE_BLOCK,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMWEwZmZiMTZmZTkxN2ZhOTU4ODcwYTQ1MmZmMjgxOWMyMmNkMTQyMWFmYjgwMGY3NjZkODZjMzg5NWVkODY4In19fQ==",
                                        "item.cosmetics.hats.robot_head.name",
                                        "item.cosmetics.hats.robot_head.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "cosmetics.comandante"),
                        new CosmeticDefinition(Material.EMERALD,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvODBlOTc4NDBjMjU1ZmJjZDNlMjcxYWNkYWM2ZTQ4MDM4MjBlOWNlYzMyMjY4MGIzZTljZDUzMGVlNDljOTcwZCJ9fX0=",
                                        "item.cosmetics.hats.alien_head.name",
                                        "item.cosmetics.hats.alien_head.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "cosmetics.comandante"),
                        new CosmeticDefinition(Material.NETHER_BRICK,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYzQ0NDhkMzlmNDgxMDYzNDQ1ODAxMjhjM2FlOTBlOGNhZmUwM2I5NjEzNTVhMjA2OTU1YWQ5YzljZGUxZWI5OCJ9fX0=",
                                        "item.cosmetics.hats.demon_horns.name",
                                        "item.cosmetics.hats.demon_horns.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "cosmetics.comandante"),
                        new CosmeticDefinition(Material.MUTTON,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMzlhMzM3ZGNjYjFjMmIwYzViMGE5N2RjZDMyM2FkN2U2NTc0MmEyMDhmNGE2MWI3NmY5OGYyNDJjNmQyN2NlYiJ9fX0=",
                                        "item.cosmetics.hats.ram_horns.name",
                                        "item.cosmetics.hats.ram_horns.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "cosmetics.comandante"),
                        new CosmeticDefinition(Material.COAL_BLOCK,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYzI3OWU2NDFjMTU3MDQzZDRmYjc3ZDQ1ZjRmNDZhNDY0Mjk3Y2YwZTM3NjdiZjU1MDFmODk5OGMyYmQwZjljMyJ9fX0=",
                                        "item.cosmetics.hats.dark_aura.name",
                                        "item.cosmetics.hats.dark_aura.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "cosmetics.comandante"),
                        new CosmeticDefinition(Material.PACKED_ICE,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZmRhMDE3ODM3ZDlkMWUwNzY1NmQ5Zjg2NWI3OWYzZTg2MmU0NDA5ZDQ2NDE0ZDM5MGVmZGRkNTgzODUwOTcwYSJ9fX0=",
                                        "item.cosmetics.hats.ice_aura.name",
                                        "item.cosmetics.hats.ice_aura.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "cosmetics.comandante"),
                        new CosmeticDefinition(Material.WEB,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYWUwMzNlYWU2Y2ZjNmVmZDZlZDA3MDA2MDQ2NzU4ZTY3ZjUzMzRjMzg1MzVjNTViZTU2YmNkNGJiN2YyNWZkOSJ9fX0=",
                                        "item.cosmetics.hats.floating_cloud.name",
                                        "item.cosmetics.hats.floating_cloud.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "cosmetics.comandante"),
                        new CosmeticDefinition(Material.EYE_OF_ENDER,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNWQxZjM4MjI2MmRiNmUxYTVjMDk1MDQ5Zjk5YTk5NDZmMDg3ZjdkNzgyYzFjYTI1ZDA4NzNlYmY1NjdlNzliZSJ9fX0=",
                                        "item.cosmetics.hats.eye_of_ender.name",
                                        "item.cosmetics.hats.eye_of_ender.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "cosmetics.comandante"),
                        new CosmeticDefinition(Material.GOLD_INGOT,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNDFiNWZkZWZmZmZmYTcwODM4MWU3MGYzNTAzYTI3NTc3MmI0NTI5NmNmOWYxNjI1YTg3ZWRjNmI2MjU0OWVmNiJ9fX0=",
                                        "item.cosmetics.hats.floating_gold_block.name",
                                        "item.cosmetics.hats.floating_gold_block.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "cosmetics.comandante"),
                        new CosmeticDefinition(Material.ENDER_CHEST,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNTg4MTQ5ZTU2Y2RlMDJlZWU2MjA5ODI4ODRiODkzNjM0NzU2YmU5MTQxZjJlMjc3N2I1MWNiMGE2NmMzMWRjZSJ9fX0=",
                                        "item.cosmetics.hats.ender_chest.name",
                                        "item.cosmetics.hats.ender_chest.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "cosmetics.comandante"),
                        new CosmeticDefinition(Material.ENCHANTED_BOOK,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvN2VlYTM0NTkwOGQxN2RjNDQ5NjdkMWRjZTQyOGYyMmYyYjE5Mzk3MzcwYWJlYjc3YmRjMTJlMmRkMWNiNiJ9fX0=",
                                        "item.cosmetics.hats.magic_book.name",
                                        "item.cosmetics.hats.magic_book.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "cosmetics.comandante"),
                        new CosmeticDefinition(Material.WATCH,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYTA3NzM1YTM2ODZjYTNjNGQxOGZmY2IyNzMxYWUwOTAwZTc5YzhiMWQyNDkyZDZkMGMxYzJiOWI3N2Q2NTY4ZSJ9fX0=",
                                        "item.cosmetics.hats.floating_clock.name",
                                        "item.cosmetics.hats.floating_clock.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "cosmetics.comandante"),
                        new CosmeticDefinition(Material.GLOWSTONE,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYjUyMmNhYzQ4ZDExNTFiMGE2ZWViYjcyZmFlMjY2MjZjMzk0ZmRjNjJkNWIyMDY0YTY5MjY2ZTc5NmEyMDI2OCJ9fX0=",
                                        "item.cosmetics.hats.magic_hourglass.name",
                                        "item.cosmetics.hats.magic_hourglass.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "cosmetics.comandante"),
                        new CosmeticDefinition(Material.RECORD_11,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNWNmZjgzMmVmMzgyOGNlNzIxNWMzNmU5MzdhMTgzNjI3ODk4ZTJhMDI3Yzc0NDZjMjhjNjVlYzU4ZDM0NDBlYyJ9fX0=",
                                        "item.cosmetics.hats.floating_music_disc.name",
                                        "item.cosmetics.hats.floating_music_disc.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "cosmetics.comandante"),
                        new CosmeticDefinition(Material.NOTE_BLOCK,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvN2UxMDEwNzAyMTMxMTI0NmU0YzI3MTkzZWJlYWVjM2NkMDY0YmRiODZkNjJkMjlhZjA3YjdmYTQ5NjgyYzcifX19",
                                        "item.cosmetics.hats.animated_music_notes.name",
                                        "item.cosmetics.hats.animated_music_notes.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "cosmetics.comandante"),
                        new CosmeticDefinition(Material.COAL,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYjQxODc4NTI2N2U4NGNiYTdmYjU2ZTUxYWQ5YjVmZTJlZWNkZWU4NDNlYzBlZDUyMzgzNzVkYzNkNjljYzI5MiJ9fX0=",
                                        "item.cosmetics.hats.classic_top_hat.name",
                                        "item.cosmetics.hats.classic_top_hat.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "cosmetics.galactico"),
                        new CosmeticDefinition(Material.LEATHER,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNGJkODUxZjkwNTExMGI1M2NlMWFmMjhiZWRhZmEzNmQ5MjdhOWQzZTQ4YWJiZWI2Yjg4NDBkMzZkMDdjYzYwIn19fQ==",
                                        "item.cosmetics.hats.fedora_hat.name",
                                        "item.cosmetics.hats.fedora_hat.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "cosmetics.galactico"),
                        new CosmeticDefinition(Material.BLAZE_POWDER,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZGYyYjM3NjE3MmRhNGI5OWZkYWU0YmM1ZDkxZWIyOGY5MDIwZTY5MjYzNjRiNDQ0NWE0ZmZhYTI2YmIxMGI5OSJ9fX0=",
                                        "item.cosmetics.hats.wizard_hat.name",
                                        "item.cosmetics.hats.wizard_hat.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "cosmetics.galactico"),
                        new CosmeticDefinition(Material.WHEAT,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZDU2Y2ZlYmVkOTM2ZmE0ODE4M2JkODI3ZGM0OGM4MDk4YjUyNDUyZTk3ZWUzMDYwYzU0Zjg4YTdjZGE4NDk4ZiJ9fX0=",
                                        "item.cosmetics.hats.straw_hat.name",
                                        "item.cosmetics.hats.straw_hat.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "cosmetics.galactico"),
                        new CosmeticDefinition(Material.CHAINMAIL_HELMET,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZmIwMjkyNDQwNDJlZTY5NDFkMDEwNzU1ZTMwYWI1ZjRkMDk1YTMwZmE4MGZmNThiYmE2N2U4NWNhNWI4OTU3ZCJ9fX0=",
                                        "item.cosmetics.hats.knight_helmet.name",
                                        "item.cosmetics.hats.knight_helmet.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "cosmetics.galactico"),
                        new CosmeticDefinition(Material.BONE,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMWZjYTkwMjZiNjExODhjYTNlM2FmMTc3NzA3ODA3NzcxZTBjMmM2NDlhY2YyZjRjYWViNzUyMThkNTQ0NDIyMCJ9fX0=",
                                        "item.cosmetics.hats.pirate_hat.name",
                                        "item.cosmetics.hats.pirate_hat.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "cosmetics.galactico"),
                        new CosmeticDefinition(Material.BOAT,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNGI4YWU0OGVlMTcwY2RiMzRjNjU4MjY2ODJhOTRkMjhiNDViZmU1ODk0MjliYjdiMjRjMDkxYzUzNzBiNWE5NiJ9fX0=",
                                        "item.cosmetics.hats.captain_hat.name",
                                        "item.cosmetics.hats.captain_hat.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "cosmetics.galactico"),
                        new CosmeticDefinition(Material.LEATHER_HELMET,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOTdjODc1ZDIzM2UwYzJmYjFmODRjYjYzZWQ3YWZjMGU1ZDcxZWZjYzNkODRiZjgxYTNiNTEyZDBiZTFlOWJmOCJ9fX0=",
                                        "item.cosmetics.hats.cowboy_hat.name",
                                        "item.cosmetics.hats.cowboy_hat.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "cosmetics.galactico"),
                        new CosmeticDefinition(Material.HAY_BLOCK,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNWZkMjdhMDBkOGI1MDRmOTMyYTE1YzI1ZTE0YmUzOWY4ODU2YTU1NGQ1ODVmMWY3MjdiMGI3OWMyYmE2YjkyYiJ9fX0=",
                                        "item.cosmetics.hats.farmer_hat.name",
                                        "item.cosmetics.hats.farmer_hat.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "cosmetics.galactico"),
                        new CosmeticDefinition(Material.CAKE,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYjZmOGM5YjMzNmIzZjM5YzMyMzBjOTkwMmNhMGRiOTRhMzAwNzdlM2JjYjU5ZTA0ZjUxOWQ3MzdiYjIxM2QyZCJ9fX0=",
                                        "item.cosmetics.hats.chef_hat.name",
                                        "item.cosmetics.hats.chef_hat.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "cosmetics.galactico"),
                        new CosmeticDefinition(Material.FIREWORK,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYTllMGY5ODUxZjAxOTUyYmRlZDgzNmQyM2Q3ZTc3YWY5ZTI4YTIzYzE1NDdhZDczM2VjZTFiMzdhY2U1NTM1NiJ9fX0=",
                                        "item.cosmetics.hats.birthday_hat.name",
                                        "item.cosmetics.hats.birthday_hat.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "cosmetics.galactico"),
                        new CosmeticDefinition(Material.SNOW_BALL,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNTAzNTFkOTJiMWU0ZjVkODM2MDUzODU5MGU2MDk4OTViZDI4M2IwNDc2Zjc0NDIzNjE2NTk3N2Y1YWIyOTllYiJ9fX0=",
                                        "item.cosmetics.hats.santa_hat.name",
                                        "item.cosmetics.hats.santa_hat.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "cosmetics.galactico"),
                        new CosmeticDefinition(Material.PUMPKIN,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZDk0NzM4YTg4Njc4ZDAwNDdmNzMwZGNjZGExODkxMGEwYjNkYmJhMjJhN2I3NDRjZjE2MTUxNDYyNjY3NjJhNiJ9fX0=",
                                        "item.cosmetics.hats.halloween_pumpkin.name",
                                        "item.cosmetics.hats.halloween_pumpkin.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "cosmetics.galactico"),
                        new CosmeticDefinition(Material.GLASS_BOTTLE,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZGFjZmY3NGU2N2YxNDhlMmVmOGM1MmZiM2E3N2UwYWQ3MGNmNmMyYmUzZmNlODU3MWYzZWNjNmY3MTAwOTg2NSJ9fX0=",
                                        "item.cosmetics.hats.floating_sunglasses.name",
                                        "item.cosmetics.hats.floating_sunglasses.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "cosmetics.galactico"),
                        new CosmeticDefinition(Material.SHEARS,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvM2E1MTMzYzFlNDAwODQyNWFkYjE0NTBlYjhmNmU4YjZhNGRiNDY1OTI1OWRmMjNlYWQ3ODc0MjU2ZjhjYmM0NyJ9fX0=",
                                        "item.cosmetics.hats.floating_mustache.name",
                                        "item.cosmetics.hats.floating_mustache.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "cosmetics.galactico"),
                        new CosmeticDefinition(Material.GOLD_NUGGET,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNDgwMjE2NDhiMjY5Nzk1NGE2OWEyMjZmNjE3MmU3OTA2NDc5OTk1NmNjMTkwYTA2OGY2MzhkMTZiZjhmNzMzNCJ9fX0=",
                                        "item.cosmetics.hats.monocle.name",
                                        "item.cosmetics.hats.monocle.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "cosmetics.galactico"),
                        new CosmeticDefinition(Material.INK_SACK,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvODYyMDRmM2NlMThhMzY1ZTljNzQxMzFmMWNiNWFjNjIwYTFiYjMzMGQxNGU4YjQ0ZDAxMTNlODg2NmMyZTQxNiJ9fX0=",
                                        "item.cosmetics.hats.ninja_mask.name",
                                        "item.cosmetics.hats.ninja_mask.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "cosmetics.galactico"),
                        new CosmeticDefinition(Material.REDSTONE,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvM2Y4YjJlZmM1OGJkNDVjNDQ3NGNmZmMzYTMyYmNiMTdmY2Q1NzQzM2M4OTkzZmUzNWRlZTZiMWFkOTA0NWVkMCJ9fX0=",
                                        "item.cosmetics.hats.samurai_mask.name",
                                        "item.cosmetics.hats.samurai_mask.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "cosmetics.galactico"),
                        new CosmeticDefinition(Material.SPIDER_EYE,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNmUzN2RkNzYwZGRmNTFhNjgwZmUxYTA1MjI5Mjc2Y2Q2OTYyN2JkNjcyYTQ4OWJlZWJhODk0YjA0YTVhNDVkZSJ9fX0=",
                                        "item.cosmetics.hats.gas_mask.name",
                                        "item.cosmetics.hats.gas_mask.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "cosmetics.galactico"),
                        new CosmeticDefinition(Material.STRING,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYjk1ZjUyYmNiNjk4NGIyOWQ1MmZjMGE5NDRjMTdiZDdhOGJiMGMxYTRhZWI1OGY3ZjM2NmRiNDUzZmViMjRlZiJ9fX0=",
                                        "item.cosmetics.hats.cat_ears.name",
                                        "item.cosmetics.hats.cat_ears.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "cosmetics.galactico"),
                        new CosmeticDefinition(Material.RABBIT_FOOT,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMWMzNDE4MGI3ZGU3MWY4YWI2NDVjMDk5ZGEwMTkwMzk1OTU3ZDVmMGEwM2RjNmRlNGJmYmE5Y2I0MjAyNTNlMiJ9fX0=",
                                        "item.cosmetics.hats.bunny_ears.name",
                                        "item.cosmetics.hats.bunny_ears.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "cosmetics.galactico"),
                        new CosmeticDefinition(Material.SPONGE,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNjliZGFlNTFmNTc2YjIzYTZmMGQyNjk1ZWQxZmQ1NzM5ODEyYzNiYTgzMjUyZjBjODc2ODQ0ZDI4YTEzYyJ9fX0=",
                                        "item.cosmetics.hats.banana_hat.name",
                                        "item.cosmetics.hats.banana_hat.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "cosmetics.galactico"),
                        new CosmeticDefinition(Material.GOLDEN_APPLE,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMjI4NjhlYzZkYmRiYjZiZWNmNjk4ZGExMzZlN2E2Y2QyOGUxOTMxNDc5NmNlMjZhM2Y2N2Q2YWI2NTZlYjIxOSJ9fX0=",
                                        "item.cosmetics.hats.golden_apple_hat.name",
                                        "item.cosmetics.hats.golden_apple_hat.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "cosmetics.galactico"),
                        new CosmeticDefinition(Material.RED_MUSHROOM,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNzMyZGJkNjYxMmU5ZDNmNDI5NDdiNWNhODc4NWJmYjMzNDI1OGYzY2ViODNhZDY5YTVjZGVlYmVhNGNkNjUifX19",
                                        "item.cosmetics.hats.red_mushroom_hat.name",
                                        "item.cosmetics.hats.red_mushroom_hat.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "cosmetics.galactico"),
                        new CosmeticDefinition(Material.BROWN_MUSHROOM,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNDQwZDZlMDQ5NDRkYTVlNjU2YTNlOWYwMDMxNDIzYWFkMDI1MTQxOGMzZjQ2NTc2N2QzMjIxYjkwM2MzZGQyOSJ9fX0=",
                                        "item.cosmetics.hats.blue_mushroom_hat.name",
                                        "item.cosmetics.hats.blue_mushroom_hat.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "cosmetics.galactico"),
                        new CosmeticDefinition(Material.YELLOW_FLOWER,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNTVjNWEzMzM4YjliMmIxN2YwZmNlYTM0NTg0YjEzNzBlZmM5YjViMjc5MjM5MDIyOTRmMDMwOTkxNTUyMTVmYyJ9fX0=",
                                        "item.cosmetics.hats.floating_flower.name",
                                        "item.cosmetics.hats.floating_flower.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "cosmetics.galactico"),
                        new CosmeticDefinition(Material.RED_ROSE,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZDNjODY0MjNmYTI3OTU0ZjQ5ZDUzNGEzYWZkMTk4ZGZmN2U0MDViMDUxNTA0ZTkxOGIxY2M2ZWM1NDA0OGQ5NiJ9fX0=",
                                        "item.cosmetics.hats.flower_crown.name",
                                        "item.cosmetics.hats.flower_crown.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "cosmetics.galactico"),
                        new CosmeticDefinition(Material.TRAPPED_CHEST,
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZDFjM2U4N2YzMDI5MDA0NWQwMTk1MDZjODA1ODM0YmE5NzFmNWFlZWMwZDdkMDUwNTI2MWYzMTRhNTQ2NTYzOCJ9fX0=",
                                        "item.cosmetics.hats.floating_gift.name",
                                        "item.cosmetics.hats.floating_gift.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "cosmetics.galactico"));

        private static final java.util.List<CosmeticDefinition> CLOTHES = java.util.Arrays.asList(
                        
                        new CosmeticDefinition(org.bukkit.Color.GRAY, "item.cosmetics.clothes.citizen.name",
                                        "item.cosmetics.clothes.citizen.lore", true,
                                        com.blockrealm.utilities.utils.Group.MEMBRO,
                                        ""), 
                        new CosmeticDefinition(org.bukkit.Color.fromRGB(160, 82, 45),
                                        "item.cosmetics.clothes.peasant.name",
                                        "item.cosmetics.clothes.peasant.lore",
                                        true,
                                        com.blockrealm.utilities.utils.Group.MEMBRO, ""), 
                        new CosmeticDefinition(org.bukkit.Color.fromRGB(173, 216, 230),
                                        "item.cosmetics.clothes.apprentice.name",
                                        "item.cosmetics.clothes.apprentice.lore",
                                        true, com.blockrealm.utilities.utils.Group.MEMBRO, ""), 

                        
                        new CosmeticDefinition(org.bukkit.Color.fromRGB(20, 0, 30),
                                        "item.cosmetics.clothes.eclipse.name",
                                        "item.cosmetics.clothes.eclipse.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA,
                                        "cosmetics.astronauta"),
                        new CosmeticDefinition(org.bukkit.Color.fromRGB(100, 0, 200),
                                        "item.cosmetics.clothes.supernova.name",
                                        "item.cosmetics.clothes.supernova.lore",
                                        true, com.blockrealm.utilities.utils.Group.ASTRONAUTA,
                                        "cosmetics.astronauta"),
                        new CosmeticDefinition(org.bukkit.Color.fromRGB(0, 0, 100),
                                        "item.cosmetics.clothes.horizon.name",
                                        "item.cosmetics.clothes.horizon.lore",
                                        true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "cosmetics.astronauta"),
                        new CosmeticDefinition(org.bukkit.Color.fromRGB(0, 0, 0),
                                        "item.cosmetics.clothes.singularity.name",
                                        "item.cosmetics.clothes.singularity.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "cosmetics.astronauta"),
                        new CosmeticDefinition(org.bukkit.Color.fromRGB(60, 0, 80),
                                        "item.cosmetics.clothes.emperor.name",
                                        "item.cosmetics.clothes.emperor.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "cosmetics.astronauta"),
                        new CosmeticDefinition(org.bukkit.Color.WHITE, "item.cosmetics.clothes.rainbow.name",
                                        "item.cosmetics.clothes.rainbow.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "cosmetics.astronauta"),

                        
                        new CosmeticDefinition(org.bukkit.Color.fromRGB(135, 206, 250),
                                        "item.cosmetics.clothes.nebula.name",
                                        "item.cosmetics.clothes.nebula.lore",
                                        true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "cosmetics.comandante"), 
                        new CosmeticDefinition(org.bukkit.Color.fromRGB(64, 64, 64),
                                        "item.cosmetics.clothes.void_guardian.name",
                                        "item.cosmetics.clothes.void_guardian.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "cosmetics.comandante"), 
                                                                                                                  
                        new CosmeticDefinition(org.bukkit.Color.fromRGB(240, 248, 255),
                                        "item.cosmetics.clothes.explorer.name",
                                        "item.cosmetics.clothes.explorer.lore",
                                        true, com.blockrealm.utilities.utils.Group.COMANDANTE,
                                        "cosmetics.comandante"), 
                        new CosmeticDefinition(org.bukkit.Color.fromRGB(0, 191, 255),
                                        "item.cosmetics.clothes.plasma.name",
                                        "item.cosmetics.clothes.plasma.lore",
                                        true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "cosmetics.comandante"), 
                        new CosmeticDefinition(org.bukkit.Color.fromRGB(192, 192, 192),
                                        "item.cosmetics.clothes.moon_orbit.name",
                                        "item.cosmetics.clothes.moon_orbit.lore",
                                        true, com.blockrealm.utilities.utils.Group.COMANDANTE,
                                        "cosmetics.comandante"), 
                                                                 

                        
                        new CosmeticDefinition(org.bukkit.Color.fromRGB(139, 69, 19),
                                        "item.cosmetics.clothes.adventurer.name",
                                        "item.cosmetics.clothes.adventurer.lore",
                                        true, com.blockrealm.utilities.utils.Group.GALACTICO,
                                        "cosmetics.galactico"), 
                        new CosmeticDefinition(org.bukkit.Color.fromRGB(0, 100, 0),
                                        "item.cosmetics.clothes.hunter.name",
                                        "item.cosmetics.clothes.hunter.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "cosmetics.galactico"), 
                        new CosmeticDefinition(org.bukkit.Color.fromRGB(139, 0, 0),
                                        "item.cosmetics.clothes.mercenary.name",
                                        "item.cosmetics.clothes.mercenary.lore",
                                        true, com.blockrealm.utilities.utils.Group.GALACTICO,
                                        "cosmetics.galactico"), 
                        new CosmeticDefinition(org.bukkit.Color.fromRGB(245, 245, 220),
                                        "item.cosmetics.clothes.traveler.name",
                                        "item.cosmetics.clothes.traveler.lore",
                                        true, com.blockrealm.utilities.utils.Group.GALACTICO,
                                        "cosmetics.galactico"), 
                        new CosmeticDefinition(org.bukkit.Color.fromRGB(210, 105, 30),
                                        "item.cosmetics.clothes.artisan.name",
                                        "item.cosmetics.clothes.artisan.lore",
                                        true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "cosmetics.galactico") 
        );

        public java.util.List<CosmeticDefinition> getDefinitions(String key) {
                if (key.contains("hats"))
                        return HATS;
                if (key.contains("clothes"))
                        return CLOTHES;
                if (key.contains("medals"))
                        return MEDALS;
                if (key.contains("particles"))
                        return PARTICLES;
                
                if (key.contains("pets")) {
                        return new java.util.ArrayList<>(VANILLA_PETS);
                }
                
                if (key.contains("companions")) {
                        return new java.util.ArrayList<>(CUSTOM_PETS);
                }
                if (key.contains("morphs"))
                        return MORPHS;
                if (key.contains("gadgets"))
                        return GADGETS;
                if (key.contains("mounts"))
                        return MOUNTS;
                if (key.contains("miniatures"))
                        return MINIATURES;
                return new java.util.ArrayList<>();
        }

        private static final java.util.List<CosmeticDefinition> GADGETS = java.util.Arrays.asList(
                        
                        new CosmeticDefinition(Material.SNOW_BALL, "item.cosmetics.gadgets.snowgun.name",
                                        "item.cosmetics.gadgets.snowgun.lore", true, null, "gadgets.snowgun"),
                        new CosmeticDefinition(Material.FISHING_ROD,
                                        "item.cosmetics.gadgets.grapplinghook.name",
                                        "item.cosmetics.gadgets.grapplinghook.lore", true, null,
                                        "gadgets.grapplinghook"),

                        
                        new CosmeticDefinition(Material.FIREWORK, "item.cosmetics.gadgets.firework.name",
                                        "item.cosmetics.gadgets.firework.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "gadgets.firework"),
                        new CosmeticDefinition(Material.INK_SACK, "item.cosmetics.gadgets.poopbomb.name",
                                        "item.cosmetics.gadgets.poopbomb.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "gadgets.poopbomb"),
                        new CosmeticDefinition(Material.SLIME_BALL, "item.cosmetics.gadgets.tnt.name",
                                        "item.cosmetics.gadgets.tnt.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "gadgets.tnt"),
                        new CosmeticDefinition(Material.WOOL, "item.cosmetics.gadgets.trampoline.name",
                                        "item.cosmetics.gadgets.trampoline.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "gadgets.trampoline"),
                        new CosmeticDefinition(Material.CLAY_BALL,
                                        "item.cosmetics.gadgets.threeplayerball.name",
                                        "item.cosmetics.gadgets.threeplayerball.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "gadgets.threeplayerball"),
                        new CosmeticDefinition(Material.RED_ROSE, "item.cosmetics.gadgets.flowerpatch.name",
                                        "item.cosmetics.gadgets.flowerpatch.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "gadgets.flowerpatch"),

                        
                        new CosmeticDefinition(Material.LEATHER_CHESTPLATE,
                                        "item.cosmetics.gadgets.discostand.name",
                                        "item.cosmetics.gadgets.discostand.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "gadgets.discostand"),
                        new CosmeticDefinition(Material.IRON_SWORD, "item.cosmetics.gadgets.fencingstand.name",
                                        "item.cosmetics.gadgets.fencingstand.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "gadgets.fencingstand"),
                        new CosmeticDefinition(Material.WOOD_STAIRS, "item.cosmetics.gadgets.miniparkour.name",
                                        "item.cosmetics.gadgets.miniparkour.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "gadgets.miniparkour"),
                        new CosmeticDefinition(Material.REDSTONE_BLOCK,
                                        "item.cosmetics.gadgets.minirocket.name",
                                        "item.cosmetics.gadgets.minirocket.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "gadgets.minirocket"),
                        new CosmeticDefinition(Material.FIREBALL, "item.cosmetics.gadgets.meteorshower.name",
                                        "item.cosmetics.gadgets.meteorshower.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "gadgets.meteorshower"),
                        new CosmeticDefinition(Material.HOPPER, "item.cosmetics.gadgets.blocktornado.name",
                                        "item.cosmetics.gadgets.blocktornado.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "gadgets.blocktornado"),

                        
                        new CosmeticDefinition(Material.SKULL_ITEM, "item.cosmetics.gadgets.illusoryclone.name",
                                        "item.cosmetics.gadgets.illusoryclone.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "gadgets.illusoryclone"),
                        new CosmeticDefinition(Material.NETHER_STAR,
                                        "item.cosmetics.gadgets.constellation.name",
                                        "item.cosmetics.gadgets.constellation.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "gadgets.constellation"),
                        new CosmeticDefinition(Material.GOLD_BLOCK,
                                        "item.cosmetics.gadgets.floatingthrone.name",
                                        "item.cosmetics.gadgets.floatingthrone.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "gadgets.floatingthrone"),
                        new CosmeticDefinition(Material.ENDER_PORTAL_FRAME,
                                        "item.cosmetics.gadgets.cosmicportal.name",
                                        "item.cosmetics.gadgets.cosmicportal.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "gadgets.cosmicportal"),
                        new CosmeticDefinition(
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNjA5MDc5ODUxNmJhMGNkODc0ZDgwZDczZjJiY2Y5MmQ3MmIwZjMxMTJmZjk1NzY5MzdlODZmMzgyNzk5NWNhNSJ9fX0=",
                                        "item.cosmetics.gadgets.floatingcompanion.name",
                                        "item.cosmetics.gadgets.floatingcompanion.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO,
                                        "gadgets.floatingcompanion"),
                        new CosmeticDefinition(Material.GOLD_HELMET,
                                        "item.cosmetics.gadgets.floatingcrown.name",
                                        "item.cosmetics.gadgets.floatingcrown.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "gadgets.floatingcrown"),
                        new CosmeticDefinition(Material.ROTTEN_FLESH,
                                        "item.cosmetics.gadgets.graveyardrising.name",
                                        "item.cosmetics.gadgets.graveyardrising.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "gadgets.graveyardrising"));

        private static final java.util.List<CosmeticDefinition> MOUNTS = java.util.Arrays.asList(
                        
                        new CosmeticDefinition(Material.SADDLE, "item.cosmetics.mounts.walking_horse.name",
                                        "item.cosmetics.mounts.walking_horse.lore", true, null,
                                        "mounts.walking_horse"),
                        
                        new CosmeticDefinition(Material.SUGAR, "item.cosmetics.mounts.racing_horse.name",
                                        "item.cosmetics.mounts.racing_horse.lore", true, null,
                                        "mounts.racing_horse"),
                        
                        new CosmeticDefinition(Material.CHEST, "item.cosmetics.mounts.donkey.name",
                                        "item.cosmetics.mounts.donkey.lore", true, null, "mounts.donkey"),
                        
                        new CosmeticDefinition(Material.WHEAT, "item.cosmetics.mounts.mule.name",
                                        "item.cosmetics.mounts.mule.lore", true, null, "mounts.mule"),

                        
                        
                        new CosmeticDefinition(Material.BONE, "item.cosmetics.mounts.skeleton_horse.name",
                                        "item.cosmetics.mounts.skeleton_horse.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "mounts.skeleton_horse"),
                        
                        new CosmeticDefinition(Material.ROTTEN_FLESH, "item.cosmetics.mounts.zombie_horse.name",
                                        "item.cosmetics.mounts.zombie_horse.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "mounts.zombie_horse"),

                        
                        
                        new CosmeticDefinition(Material.PORK, "item.cosmetics.mounts.pig.name",
                                        "item.cosmetics.mounts.pig.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "mounts.pig"),
                        
                        new CosmeticDefinition(Material.LEATHER, "item.cosmetics.mounts.cow.name",
                                        "item.cosmetics.mounts.cow.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "mounts.cow"),
                        
                        new CosmeticDefinition(Material.RED_MUSHROOM, "item.cosmetics.mounts.mooshroom.name",
                                        "item.cosmetics.mounts.mooshroom.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "mounts.mooshroom"),

                        
                        
                        new CosmeticDefinition(Material.WOOL, "item.cosmetics.mounts.sheep_white.name",
                                        "item.cosmetics.mounts.sheep_white.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "mounts.sheep_white"),
                        
                        new CosmeticDefinition(Material.WOOL, 6, "item.cosmetics.mounts.sheep_pink.name",
                                        "item.cosmetics.mounts.sheep_pink.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "mounts.sheep_pink"),
                        
                        new CosmeticDefinition(Material.BONE, "item.cosmetics.mounts.wolf.name",
                                        "item.cosmetics.mounts.wolf.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "mounts.wolf"),
                        
                        new CosmeticDefinition(Material.RAW_FISH, "item.cosmetics.mounts.ocelot.name",
                                        "item.cosmetics.mounts.ocelot.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "mounts.ocelot"),

                        
                        
                        new CosmeticDefinition(Material.EMERALD, "item.cosmetics.mounts.villager.name",
                                        "item.cosmetics.mounts.villager.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "mounts.villager"),
                        
                        new CosmeticDefinition(Material.FLINT, "item.cosmetics.mounts.bat.name",
                                        "item.cosmetics.mounts.bat.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "mounts.bat"),

                        
                        
                        new CosmeticDefinition(Material.INK_SACK, "item.cosmetics.mounts.squid.name",
                                        "item.cosmetics.mounts.squid.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "mounts.squid"),
                        
                        new CosmeticDefinition(Material.ENDER_PEARL, "item.cosmetics.mounts.enderman.name",
                                        "item.cosmetics.mounts.enderman.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "mounts.enderman"),

                        
                        
                        new CosmeticDefinition(Material.FEATHER, "item.cosmetics.mounts.chicken.name",
                                        "item.cosmetics.mounts.chicken.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "mounts.chicken"),
                        
                        new CosmeticDefinition(Material.RABBIT_FOOT, "item.cosmetics.mounts.rabbit.name",
                                        "item.cosmetics.mounts.rabbit.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "mounts.rabbit"),
                        
                        new CosmeticDefinition(Material.IRON_BLOCK, "item.cosmetics.mounts.iron_golem.name",
                                        "item.cosmetics.mounts.iron_golem.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "mounts.iron_golem"),
                        
                        new CosmeticDefinition(Material.SNOW_BALL, "item.cosmetics.mounts.snow_golem.name",
                                        "item.cosmetics.mounts.snow_golem.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "mounts.snow_golem"));

        private static final java.util.List<CosmeticDefinition> VANILLA_PETS = java.util.Arrays.asList(
                        
                        new CosmeticDefinition(Material.MONSTER_EGG, 100, "item.cosmetics.pets.horse.name",
                                        "item.cosmetics.pets.horse.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA,
                                        "pets.horse"),
                        new CosmeticDefinition(Material.MONSTER_EGG, 99, "item.cosmetics.pets.irongolem.name",
                                        "item.cosmetics.pets.irongolem.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA,
                                        "pets.irongolem"),
                        new CosmeticDefinition(Material.PUMPKIN, 0, "item.cosmetics.pets.snowgolem.name",
                                        "item.cosmetics.pets.snowgolem.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA,
                                        "pets.snowgolem"),
                        new CosmeticDefinition(Material.MONSTER_EGG, 120, "item.cosmetics.pets.villager.name",
                                        "item.cosmetics.pets.villager.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA,
                                        "pets.villager"),
                        new CosmeticDefinition(Material.MONSTER_EGG, 96, "item.cosmetics.pets.mooshroom.name",
                                        "item.cosmetics.pets.mooshroom.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA,
                                        "pets.mooshroom"),

                        
                        new CosmeticDefinition(Material.MONSTER_EGG, 95, "item.cosmetics.pets.wolf.name",
                                        "item.cosmetics.pets.wolf.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE,
                                        "pets.wolf"),
                        new CosmeticDefinition(Material.MONSTER_EGG, 98, "item.cosmetics.pets.ocelot.name",
                                        "item.cosmetics.pets.ocelot.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE,
                                        "pets.ocelot"),
                        new CosmeticDefinition(Material.MONSTER_EGG, 65, "item.cosmetics.pets.bat.name",
                                        "item.cosmetics.pets.bat.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE,
                                        "pets.bat"),

                        
                        new CosmeticDefinition(Material.MONSTER_EGG, 90, "item.cosmetics.pets.pig.name",
                                        "item.cosmetics.pets.pig.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO,
                                        "pets.pig"),
                        new CosmeticDefinition(Material.MONSTER_EGG, 92, "item.cosmetics.pets.cow.name",
                                        "item.cosmetics.pets.cow.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO,
                                        "pets.cow"),
                        new CosmeticDefinition(Material.MONSTER_EGG, 91, "item.cosmetics.pets.sheep.name",
                                        "item.cosmetics.pets.sheep.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO,
                                        "pets.sheep"),
                        new CosmeticDefinition(Material.MONSTER_EGG, 93, "item.cosmetics.pets.chicken.name",
                                        "item.cosmetics.pets.chicken.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO,
                                        "pets.chicken"),
                        new CosmeticDefinition(Material.MONSTER_EGG, 101, "item.cosmetics.pets.rabbit.name",
                                        "item.cosmetics.pets.rabbit.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO,
                                        "pets.rabbit"),

                        
                        new CosmeticDefinition(Material.MONSTER_EGG, 51, "item.cosmetics.pets.skeleton.name",
                                        "item.cosmetics.pets.skeleton.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "pets.skeleton"),
                        new CosmeticDefinition(Material.MONSTER_EGG, 54, "item.cosmetics.pets.zombie.name",
                                        "item.cosmetics.pets.zombie.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "pets.zombie"),
                        new CosmeticDefinition(Material.MONSTER_EGG, 50, "item.cosmetics.pets.creeper.name",
                                        "item.cosmetics.pets.creeper.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "pets.creeper"),
                        new CosmeticDefinition(Material.MONSTER_EGG, 58, "item.cosmetics.pets.enderman.name",
                                        "item.cosmetics.pets.enderman.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "pets.enderman"),
                        new CosmeticDefinition(Material.MONSTER_EGG, 94, "item.cosmetics.pets.squid.name",
                                        "item.cosmetics.pets.squid.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "pets.squid"),
                        new CosmeticDefinition(Material.MONSTER_EGG, 68, "item.cosmetics.pets.guardian.name",
                                        "item.cosmetics.pets.guardian.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "pets.guardian"),
                        new CosmeticDefinition(Material.MONSTER_EGG, 56, "item.cosmetics.pets.ghast.name",
                                        "item.cosmetics.pets.ghast.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "pets.ghast"),
                        new CosmeticDefinition(Material.NETHER_STAR, "item.cosmetics.pets.wither.name",
                                        "item.cosmetics.pets.wither.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "pets.wither"),
                        new CosmeticDefinition(Material.MONSTER_EGG, 52, "item.cosmetics.pets.spider.name",
                                        "item.cosmetics.pets.spider.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "pets.spider"),
                        new CosmeticDefinition(Material.MONSTER_EGG, 59, "item.cosmetics.pets.cavespider.name",
                                        "item.cosmetics.pets.cavespider.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "pets.cavespider"),
                        new CosmeticDefinition(Material.MONSTER_EGG, 55, "item.cosmetics.pets.slime.name",
                                        "item.cosmetics.pets.slime.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "pets.slime"),
                        new CosmeticDefinition(Material.MONSTER_EGG, 62, "item.cosmetics.pets.magmacube.name",
                                        "item.cosmetics.pets.magmacube.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "pets.magmacube"),
                        new CosmeticDefinition(Material.MONSTER_EGG, 66, "item.cosmetics.pets.witch.name",
                                        "item.cosmetics.pets.witch.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "pets.witch"),
                        new CosmeticDefinition(Material.MONSTER_EGG, 60, "item.cosmetics.pets.silverfish.name",
                                        "item.cosmetics.pets.silverfish.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "pets.silverfish"),
                        new CosmeticDefinition(Material.MONSTER_EGG, 67, "item.cosmetics.pets.endermite.name",
                                        "item.cosmetics.pets.endermite.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "pets.endermite"),
                        new CosmeticDefinition(Material.MONSTER_EGG, 61, "item.cosmetics.pets.blaze.name",
                                        "item.cosmetics.pets.blaze.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "pets.blaze"),
                        new CosmeticDefinition(Material.MONSTER_EGG, 57, "item.cosmetics.pets.pigzombie.name",
                                        "item.cosmetics.pets.pigzombie.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "pets.pigzombie"));

        private static final java.util.List<CosmeticDefinition> CUSTOM_PETS = java.util.Arrays.asList(
                        new CosmeticDefinition(
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZjQ0YzhiN2UzNTUzZTczYzJhNzNjYTk0NmVlZWQxNzQ2M2IxZTdjYWIwY2Y1NjI5NTFiNzhjZDlkNGNkZDUifX19",
                                        "item.cosmetics.pets.giraffe.name",
                                        "item.cosmetics.pets.giraffe.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA,
                                        "pets.giraffe"),
                        new CosmeticDefinition(
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZGI2NTExOWMwN2E3NjU2NDYzN2JjMDI3MGU1YTJmZWJkOTI3OTIzYWFiNjA4MWE1YzhhNDgyOWRmMmZiMDI1OSJ9fX0=",
                                        "item.cosmetics.pets.crocodile.name",
                                        "item.cosmetics.pets.crocodile.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA,
                                        "pets.crocodile"),
                        new CosmeticDefinition(
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOWIyMmIyNjliYmI2YWRlMDk5NTQ1YTJlZGNhNmFiMGQxNzNiZTY5ZGNhZDEzMTViZThhN2VmNzY0MmUwZjI3MiJ9fX0=",
                                        "item.cosmetics.pets.bee.name",
                                        "item.cosmetics.pets.bee.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA,
                                        "pets.bee"),
                        new CosmeticDefinition(
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYTdkODRmN2E3YjJiY2JlNmJkZDIyOTAxNWRiODAwNDM5ZWQyMzUzNmI1NDVkNWUxYjlmNzAwNmY0NzI4MjVhNiJ9fX0=",
                                        "item.cosmetics.pets.penguin.name",
                                        "item.cosmetics.pets.penguin.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA,
                                        "pets.penguin"),
                        new CosmeticDefinition(
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNzZjNjhlODJhZDMyMmU1OWZhNDUwN2M0YTM4MWIxNmEwMzRmMDI2ZmRkNmQ3OTNiYTZkMGFkNDFlNjUwZGYyMCJ9fX0=",
                                        "item.cosmetics.pets.bb8.name",
                                        "item.cosmetics.pets.bb8.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA,
                                        "pets.bb8"),
                        new CosmeticDefinition(
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYWY1MGZjNDBjYmZmZWFhYThkY2MxMjc0YzE4NjcxYjU1MmU3MzY0OGY2YjIzMzZlMTMwNTc2MDYxNDFkNDdmIn19fQ==",
                                        "item.cosmetics.pets.mario.name",
                                        "item.cosmetics.pets.mario.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA,
                                        "pets.mario"),
                        new CosmeticDefinition(
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYTEwOTFjZTZlNTU5YzI2YmU3N2VlNjA0NTZiNjIxMjI5OTBmOTUxOWY1MTRiMTFkZjM1NjQxNDljMjcyOWQwNSJ9fX0=",
                                        "item.cosmetics.pets.camel.name",
                                        "item.cosmetics.pets.camel.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA,
                                        "pets.camel"),
                        new CosmeticDefinition(
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTlmODViZjMxNGI5Y2Q1MjE4NDU1NWNmNGRkZDcxYzk3NTUyYWQyMzdhNjc0NjA5NmIzMzQ1NWMyMjE3NDEifX19",
                                        "item.cosmetics.pets.steve.name",
                                        "item.cosmetics.pets.steve.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA,
                                        "pets.steve"),
                        new CosmeticDefinition(
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNTFiNGIyMDE4OWQ5MDJiYzZjM2ZhYmUyM2Q5ZjU3ODY5N2Y1NDRjZjQxNTMxNzc4NzM3NDExODM5M2RhNCJ9fX0=",
                                        "item.cosmetics.pets.cobra.name",
                                        "item.cosmetics.pets.cobra.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA,
                                        "pets.cobra"),
                        new CosmeticDefinition(
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZGEzMjE2ZGE1NGU3MzY4ZmI0MGI3MjEyMzlhZDk1ZTA3ZWY0Zjk3ZDkzZjFjNDJmZjMxOWJhYjlhNTM4ODJhZiJ9fX0=",
                                        "item.cosmetics.pets.owl.name",
                                        "item.cosmetics.pets.owl.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA,
                                        "pets.owl"));

        private static final java.util.List<CosmeticDefinition> PARTICLES = java.util.Arrays.asList(
                        
                        new CosmeticDefinition(Material.NOTE_BLOCK, "item.cosmetics.particles.note.name",
                                        "item.cosmetics.particles.note.lore", true, null, "particles.note"),
                        new CosmeticDefinition(Material.RED_ROSE, "item.cosmetics.particles.heart.name",
                                        "item.cosmetics.particles.heart.lore", true, null, "particles.heart"),
                        new CosmeticDefinition(Material.SLIME_BALL, "item.cosmetics.particles.slime.name",
                                        "item.cosmetics.particles.slime.lore", true, null, "particles.slime"),

                        
                        new CosmeticDefinition(Material.GOLD_BLOCK, "item.cosmetics.particles.halo.name",
                                        "item.cosmetics.particles.halo.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "particles.halo"),
                        new CosmeticDefinition(Material.BEACON, "item.cosmetics.particles.helix.name",
                                        "item.cosmetics.particles.helix.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "particles.helix"),
                        new CosmeticDefinition(Material.SEA_LANTERN, "item.cosmetics.particles.ring.name",
                                        "item.cosmetics.particles.ring.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "particles.ring"),
                        new CosmeticDefinition(Material.NETHER_STAR, "item.cosmetics.particles.star.name",
                                        "item.cosmetics.particles.star.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "particles.star"),
                        new CosmeticDefinition(Material.FIREBALL, "item.cosmetics.particles.sphere.name",
                                        "item.cosmetics.particles.sphere.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "particles.sphere"),
                        new CosmeticDefinition(Material.DIAMOND, "item.cosmetics.particles.aurora.name",
                                        "item.cosmetics.particles.aurora.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "particles.aurora"),
                        new CosmeticDefinition(Material.EMERALD_BLOCK, "item.cosmetics.particles.tornado.name",
                                        "item.cosmetics.particles.tornado.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "particles.tornado"),
                        new CosmeticDefinition(Material.OBSIDIAN, "item.cosmetics.particles.vortex.name",
                                        "item.cosmetics.particles.vortex.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "particles.vortex"),
                        new CosmeticDefinition(Material.PRISMARINE_SHARD, "item.cosmetics.particles.rain.name",
                                        "item.cosmetics.particles.rain.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "particles.rain"),
                        new CosmeticDefinition(Material.ENDER_CHEST, "item.cosmetics.particles.wings.name",
                                        "item.cosmetics.particles.wings.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "particles.wings"),
                        new CosmeticDefinition(Material.EYE_OF_ENDER, "item.cosmetics.particles.eye.name",
                                        "item.cosmetics.particles.eye.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "particles.eye"),
                        new CosmeticDefinition(Material.SKULL_ITEM, "item.cosmetics.particles.mob.name",
                                        "item.cosmetics.particles.mob.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "particles.mob"),
                        new CosmeticDefinition(Material.ANVIL, "item.cosmetics.particles.heavy.name",
                                        "item.cosmetics.particles.heavy.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "particles.heavy"),

                        
                        new CosmeticDefinition(Material.ENCHANTMENT_TABLE,
                                        "item.cosmetics.particles.enchant.name",
                                        "item.cosmetics.particles.enchant.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "particles.enchant"),
                        new CosmeticDefinition(Material.ENDER_PORTAL_FRAME,
                                        "item.cosmetics.particles.portal.name",
                                        "item.cosmetics.particles.portal.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "particles.portal"),
                        new CosmeticDefinition(Material.BLAZE_ROD, "item.cosmetics.particles.endrod.name",
                                        "item.cosmetics.particles.endrod.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "particles.endrod"),
                        new CosmeticDefinition(Material.POTION, "item.cosmetics.particles.spell.name",
                                        "item.cosmetics.particles.spell.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "particles.spell"),
                        new CosmeticDefinition(Material.EXP_BOTTLE, "item.cosmetics.particles.witch.name",
                                        "item.cosmetics.particles.witch.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "particles.witch"),
                        new CosmeticDefinition(Material.GHAST_TEAR, "item.cosmetics.particles.magic.name",
                                        "item.cosmetics.particles.magic.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "particles.magic"),
                        new CosmeticDefinition(Material.DRAGON_EGG,
                                        "item.cosmetics.particles.dragonbreath.name",
                                        "item.cosmetics.particles.dragonbreath.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "particles.dragonbreath"),
                        new CosmeticDefinition(Material.EMERALD_ORE, "item.cosmetics.particles.totem.name",
                                        "item.cosmetics.particles.totem.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "particles.totem"),
                        new CosmeticDefinition(Material.GOLDEN_APPLE, "item.cosmetics.particles.damage.name",
                                        "item.cosmetics.particles.damage.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "particles.damage"),
                        new CosmeticDefinition(Material.GLOWSTONE_DUST, "item.cosmetics.particles.light.name",
                                        "item.cosmetics.particles.light.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "particles.light"),

                        
                        new CosmeticDefinition(Material.BLAZE_POWDER, "item.cosmetics.particles.flame.name",
                                        "item.cosmetics.particles.flame.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "particles.flame"),
                        new CosmeticDefinition(Material.ICE, "item.cosmetics.particles.cloud.name",
                                        "item.cosmetics.particles.cloud.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "particles.cloud"),
                        new CosmeticDefinition(Material.INK_SACK, "item.cosmetics.particles.ink.name",
                                        "item.cosmetics.particles.ink.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "particles.ink"),
                        new CosmeticDefinition(Material.FLINT, "item.cosmetics.particles.shadow.name",
                                        "item.cosmetics.particles.shadow.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "particles.shadow"),
                        new CosmeticDefinition(Material.EMERALD, "item.cosmetics.particles.happy.name",
                                        "item.cosmetics.particles.happy.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "particles.happy"),
                        new CosmeticDefinition(Material.SOUL_SAND, "item.cosmetics.particles.souls.name",
                                        "item.cosmetics.particles.souls.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "particles.souls"),
                        new CosmeticDefinition(Material.MAGMA_CREAM, "item.cosmetics.particles.magma.name",
                                        "item.cosmetics.particles.magma.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "particles.magma"),
                        new CosmeticDefinition(Material.SAND, "item.cosmetics.particles.sand.name",
                                        "item.cosmetics.particles.sand.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "particles.sand"),
                        new CosmeticDefinition(Material.WOOL, "item.cosmetics.particles.redstone.name",
                                        "item.cosmetics.particles.redstone.lore", true,
                                        Group.GALACTICO, "particles.redstone"),
                        new CosmeticDefinition(Material.WATER_LILY, "item.cosmetics.particles.swamp.name",
                                        "item.cosmetics.particles.swamp.lore", true,
                                        Group.GALACTICO, "particles.swamp"),
                        
                        new CosmeticDefinition(Material.IRON_SWORD, "item.cosmetics.particles.crit.name",
                                        "item.cosmetics.particles.crit.lore", true,
                                        Group.GALACTICO, "particles.crit"),
                        new CosmeticDefinition(Material.WEB, "item.cosmetics.particles.smoke.name",
                                        "item.cosmetics.particles.smoke.lore", true,
                                        Group.GALACTICO, "particles.smoke"),
                        new CosmeticDefinition(Material.WATER_BUCKET, "item.cosmetics.particles.splash.name",
                                        "item.cosmetics.particles.splash.lore", true,
                                        Group.GALACTICO, "particles.splash"),
                        new CosmeticDefinition(Material.FIREWORK, "item.cosmetics.particles.sparks.name",
                                        "item.cosmetics.particles.sparks.lore", true,
                                        Group.GALACTICO, "particles.sparks"),
                        new CosmeticDefinition(Material.SNOW_BALL, "item.cosmetics.particles.snow.name",
                                        "item.cosmetics.particles.snow.lore", true,
                                        Group.GALACTICO, "particles.snow"),
                        new CosmeticDefinition(Material.LAVA_BUCKET, "item.cosmetics.particles.lava.name",
                                        "item.cosmetics.particles.lava.lore", true,
                                        Group.GALACTICO, "particles.lava"),
                        new CosmeticDefinition(Material.BOOKSHELF, "item.cosmetics.particles.glyph.name",
                                        "item.cosmetics.particles.glyph.lore", true,
                                        Group.GALACTICO, "particles.glyph"));

        private static final java.util.List<CosmeticDefinition> MINIATURES = java.util.Arrays.asList(
                        
                        new CosmeticDefinition(
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNTU3N2M0ZGUxZjUxYTcwNzIyMDIzZTg1NmI1NDNjZDU3MGYxZDBlZTZiOWQxNjdiNTkwMjhjZTFiYzkyZTQ1OCJ9fX0=",
                                        "item.cosmetics.miniatures.earth.name",
                                        "item.cosmetics.miniatures.earth.lore", true,
                                        Group.ASTRONAUTA, "miniatures.earth"),
                        new CosmeticDefinition(
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTFkOWJkNTM2YmNhZjAxYjFhYWYzYjY3N2EwYTJjMTQyNmZhMjEyMGE3YzNjZmY5MDBmODQyNDJjYjUyMTg4ZCJ9fX0=",
                                        "item.cosmetics.miniatures.sun.name",
                                        "item.cosmetics.miniatures.sun.lore", true,
                                        Group.ASTRONAUTA, "miniatures.sun"),
                        new CosmeticDefinition(
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNjQyZGI2OGIyYjNjYzY4NmFkYTcwNjg3N2NkNzM1NTQ2NDdlMWM2Y2I2MWM2MDA4NWVkZTgxZGZlNjM2OWNiNiJ9fX0=",
                                        "item.cosmetics.miniatures.moon.name",
                                        "item.cosmetics.miniatures.moon.lore", true,
                                        Group.ASTRONAUTA, "miniatures.moon"),
                        new CosmeticDefinition(
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYTFhMzZjYjkzZDAxNjc1YzQ2MjJkZDVjOGQ4NzIxMTA5MTFlYzEyYzM3MmU4OWFmYThiYTAzODYyODY3ZjZmYiJ9fX0=",
                                        "item.cosmetics.miniatures.ghast.name",
                                        "item.cosmetics.miniatures.ghast.lore", true,
                                        Group.ASTRONAUTA, "miniatures.ghast"),
                        new CosmeticDefinition(
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNmJmMDM3NGU0ZDBkYzc3NDRkN2VkODFjNDA0M2I5OGNiZTcyY2ViNzIwYmE4NmY2ZDNkYzEzMWZkYmE2MjY2NCJ9fX0=",
                                        "item.cosmetics.miniatures.slime.name",
                                        "item.cosmetics.miniatures.slime.lore", true,
                                        Group.ASTRONAUTA, "miniatures.slime"),
                        new CosmeticDefinition(
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYzAzZmE2NTdmMGM4NDhlYzZiYTg4NjlmZGU1MzIyMTlhYWFlNzRiZjgwODhmMzdlM2QwM2ExZDFhYzYwNzNkNyJ9fX0=",
                                        "item.cosmetics.miniatures.creeper.name",
                                        "item.cosmetics.miniatures.creeper.lore", true,
                                        Group.ASTRONAUTA, "miniatures.creeper"),
                        new CosmeticDefinition(
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTYyZjUzZWQ0OTczZDIxN2MzYzcwZWVhYTcwNmFhYjg3MjJhYmJkZDdiYTU3MjE4YTc2NTM4MTBkZGUwYzNmZSJ9fX0=",
                                        "item.cosmetics.miniatures.zombie.name",
                                        "item.cosmetics.miniatures.zombie.lore", true,
                                        Group.ASTRONAUTA, "miniatures.zombie"),
                        new CosmeticDefinition(
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNTlkMjJhY2M1YWE4MGNkOTZiOTdiYTY4YjFkNjc2NDAzMGQ4NzAzNmU2MDVkMGIyMTUzOGVlNjIzOWYxZjQxNCJ9fX0=",
                                        "item.cosmetics.miniatures.enderman.name",
                                        "item.cosmetics.miniatures.enderman.lore", true,
                                        Group.ASTRONAUTA, "miniatures.enderman"),
                        new CosmeticDefinition(
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOGU2ZTZlM2FiZWVhMjI5Nzc0Y2JlY2ZmYTZhNjY2M2U1MjMyOGZjYjA0YzAwYjMyNTNmYTBjNTljMGVkNWJhNSJ9fX0=",
                                        "item.cosmetics.miniatures.phantom.name",
                                        "item.cosmetics.miniatures.phantom.lore", true,
                                        Group.ASTRONAUTA, "miniatures.phantom"),
                        new CosmeticDefinition(
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNzM3NjIzZjc5ZjdlYjRmM2Y4MGRhNjViNjUyY2M0NGIyMTQ4ZWVhNDFmOWZmZTJlODZhMjNiZGY0OWFiNzdiMSJ9fX0=",
                                        "item.cosmetics.miniatures.blaze.name",
                                        "item.cosmetics.miniatures.blaze.lore", true,
                                        Group.ASTRONAUTA, "miniatures.blaze"),
                        new CosmeticDefinition(
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNWI0YzQzMmU1ZTY3ZGM4MzlmOGFhYzViMGJiYjAyNGMyMDNlNGNmZGMxYTMyZmE0MTcxMmJmYmQzNzYwNmY2MiJ9fX0=",
                                        "item.cosmetics.miniatures.eye.name",
                                        "item.cosmetics.miniatures.eye.lore", true,
                                        Group.ASTRONAUTA, "miniatures.eye"),

                        
                        new CosmeticDefinition(
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZDQ1NTg2MDY1ZjAyZTg1NTMwMTI1ZjQ2NmRmMTA3YzFjOGQzZTE0MzEwMTAzMmMyYjQ3ODA3MTE1YmJkYTJmMCJ9fX0=",
                                        "item.cosmetics.miniatures.youtube.name",
                                        "item.cosmetics.miniatures.youtube.lore", true,
                                        Group.COMANDANTE, "miniatures.youtube"),
                        new CosmeticDefinition(
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZWQyYjA1YWJlNDk3NmMwYWYxZjU0YjhkMzRlNjU2ZDE0MzgzMTc0ZmY1YzZlYmE2MTNhOGE4NDA1NDk4Y2IxNSJ9fX0=",
                                        "item.cosmetics.miniatures.twitch.name",
                                        "item.cosmetics.miniatures.twitch.lore", true,
                                        Group.COMANDANTE, "miniatures.twitch"),
                        new CosmeticDefinition(
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZTY2ZjY1Mzc4NjE2YjkzYjBjZGFiNDM1MDdlNzk3M2E3ODUwNjcxNzY4MGIyMTlkYjFlZmQ2NzI1MzVjYzNkNiJ9fX0=",
                                        "item.cosmetics.miniatures.toad.name",
                                        "item.cosmetics.miniatures.toad.lore", true,
                                        Group.COMANDANTE, "miniatures.toad"),
                        new CosmeticDefinition(
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNDk2ODI4YWYxYmUzZmRhMDk4NzkyZWRhZjlkMzJmY2VjOTMwY2QxNjVmODdiYzhlN2YxODFkZDFlNmQ0YzMwZCJ9fX0=",
                                        "item.cosmetics.miniatures.mario.name",
                                        "item.cosmetics.miniatures.mario.lore", true,
                                        Group.COMANDANTE, "miniatures.mario"),
                        new CosmeticDefinition(
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMjZiZThlODczYjgxODA1YzMxZjJhN2VhMTExZjVhNjExYmI4Y2NmYzlkNzY4ODFhN2Y3YWYwM2JjMWUyYjI3NyJ9fX0=",
                                        "item.cosmetics.miniatures.yoshi.name",
                                        "item.cosmetics.miniatures.yoshi.lore", true,
                                        Group.COMANDANTE, "miniatures.yoshi"),
                        new CosmeticDefinition(
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNTBmZTRkYjM4YjkxZjRkYTg1YWYzMDZhN2Y4YWQ3YTM5ZGE1ZTA4Y2Y2OThmZjRkYjEyODY5NzZiMTk4MzVjYiJ9fX0=",
                                        "item.cosmetics.miniatures.pikachu.name",
                                        "item.cosmetics.miniatures.pikachu.lore", true,
                                        Group.COMANDANTE, "miniatures.pikachu"),
                        new CosmeticDefinition(
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZDc5M2ZiMDA2MThlMmE0ZTkyNmJhMzE0NjhjODllZWViN2I0NDc0Yzg4NGNkNGQ0MzI3YmQzNDZiNGRjMzBlZiJ9fX0=",
                                        "item.cosmetics.miniatures.charizard.name",
                                        "item.cosmetics.miniatures.charizard.lore", true,
                                        Group.COMANDANTE, "miniatures.charizard"),
                        new CosmeticDefinition(
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNmI5YTUzMjgxMWFmZWY2NmJkMWJhN2UwODk0Njk5NGY0MjJmOGNjNmIxNGM1NTM0ODYxNzc3Mjg0YWExOWNjMCJ9fX0=",
                                        "item.cosmetics.miniatures.plankton.name",
                                        "item.cosmetics.miniatures.plankton.lore", true,
                                        Group.COMANDANTE, "miniatures.plankton"),
                        new CosmeticDefinition(
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYjAyMDc4MGNmNzk5NDE2ODQyYzcyMGJmZTkyZDllNTllZDEyNTcyNGFiOTk4ZWY2ZWQwOTFhNzI1ODBmZDRjZCJ9fX0=",
                                        "item.cosmetics.miniatures.penguin.name",
                                        "item.cosmetics.miniatures.penguin.lore", true,
                                        Group.COMANDANTE, "miniatures.penguin"),
                        new CosmeticDefinition(
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOTFhOGY5NjViY2VlNjdmZWExMzE2YmYwODQ2Y2YxMjNkNmI4MmE2MWFjZTJlN2Y2MmZjOGU1N2Y5ZWI1OTZmYSJ9fX0=",
                                        "item.cosmetics.miniatures.nerd.name",
                                        "item.cosmetics.miniatures.nerd.lore", true,
                                        Group.COMANDANTE, "miniatures.nerd"),
                        new CosmeticDefinition(
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvY2U2MTg5OTY1YzBjNmQzMzQ1NzA4ZjlmNzk3NWVmZjdiNGY1MDlhMTQ0NjliZjI5ZGUzNDM4NTc5MTY5ZDg5MyJ9fX0=",
                                        "item.cosmetics.miniatures.robot.name",
                                        "item.cosmetics.miniatures.robot.lore", true,
                                        Group.COMANDANTE, "miniatures.robot"),

                        
                        new CosmeticDefinition(
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZTgyYjQxZjY3YjMzNzE0NWM1ZWI4M2I5ZTAwMTU1NzQ4MDE2MGE1NWU5MWVmODYzZWIwYmYwNTU3Mzg0MmNlMSJ9fX0=",
                                        "item.cosmetics.miniatures.dragon.name",
                                        "item.cosmetics.miniatures.dragon.lore", true,
                                        Group.GALACTICO, "miniatures.dragon"),
                        new CosmeticDefinition(
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOGNkOTE3NGVkMTMwODdjYmIxMzM5MWE3ZjMyZGQyNmFkNjU4YTA5MTYyNmZjZWUyZWZkM2JhNDJiZWYwYTVkYSJ9fX0=",
                                        "item.cosmetics.miniatures.warden.name",
                                        "item.cosmetics.miniatures.warden.lore", true,
                                        Group.GALACTICO, "miniatures.warden"),
                        new CosmeticDefinition(
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZThjNjRlYzliMWZhYzZjZWEwNjczNmU3ZDMzZmEyNTA1NmE3MjcxODkxNTAzOTlmZDFmZjRmYjE5ZjU5MDZkMSJ9fX0=",
                                        "item.cosmetics.miniatures.freddy.name",
                                        "item.cosmetics.miniatures.freddy.lore", true,
                                        Group.GALACTICO, "miniatures.freddy"),
                        new CosmeticDefinition(
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvODdjZGUyN2IzN2Y1OWFhM2M0Zjk4ZDc0Mzc5OTA3NWY4YzA5MjU0YmQ4Y2I1MWQyZDliNTA1YjE2MTgxYmJkNSJ9fX0=",
                                        "item.cosmetics.miniatures.chica.name",
                                        "item.cosmetics.miniatures.chica.lore", true,
                                        Group.GALACTICO, "miniatures.chica"),
                        new CosmeticDefinition(
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTQwZGNkMjYwOWIxMWRmYWE2NTdjNzdiZmZjMGNmMTQ5YTYwNjFhYjExOTViOGNjNDQzNTUxMmQ3YWFhNTZjNCJ9fX0=",
                                        "item.cosmetics.miniatures.bonnie.name",
                                        "item.cosmetics.miniatures.bonnie.lore", true,
                                        Group.GALACTICO, "miniatures.bonnie"),
                        new CosmeticDefinition(
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvY2Q2MmJjZjVmYzBkMmViNDc2YzkyNGI2N2IxMWZjMmQyNzA0M2E0MDQxODVhYmNmN2JiNzE0MGU3MTk0YjQ2MSJ9fX0=",
                                        "item.cosmetics.miniatures.foxy.name",
                                        "item.cosmetics.miniatures.foxy.lore", true,
                                        Group.GALACTICO, "miniatures.foxy"),
                        new CosmeticDefinition(
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMjc5OGZiNWNmOWE2OGM2ZTU3ODA4NzhkMGY5Mjc4YjE3NWRkOWViM2JjOTAzMDNjODAyYzM1NjI4ZWI3ZWQwNCJ9fX0=",
                                        "item.cosmetics.miniatures.sonic.name",
                                        "item.cosmetics.miniatures.sonic.lore", true,
                                        Group.GALACTICO, "miniatures.sonic"),
                        new CosmeticDefinition(
                                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOWE0NjQ3NWQ1ZGNjODE1ZjZjNWYyODU5ZWRiYjEwNjExZjNlODYxYzBlYjE0ZjA4ODE2MWIzYzBjY2IyYjBkOSJ9fX0=",
                                        "item.cosmetics.miniatures.brasil.name",
                                        "item.cosmetics.miniatures.brasil.lore", true,
                                        Group.GALACTICO, "miniatures.brasil"));

        private static final java.util.List<CosmeticDefinition> MORPHS = java.util.Arrays.asList(
                        
                        new CosmeticDefinition(Material.MONSTER_EGG, 96, "item.cosmetics.morphs.mooshroom.name",
                                        "item.cosmetics.morphs.mooshroom.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "morphs.mooshroom"),
                        new CosmeticDefinition(Material.MONSTER_EGG, 120, "item.cosmetics.morphs.villager.name",
                                        "item.cosmetics.morphs.villager.lore", true,
                                        com.blockrealm.utilities.utils.Group.ASTRONAUTA, "morphs.villager"),

                        
                        new CosmeticDefinition(Material.MONSTER_EGG, 95, "item.cosmetics.morphs.wolf.name",
                                        "item.cosmetics.morphs.wolf.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "morphs.wolf"),
                        new CosmeticDefinition(Material.MONSTER_EGG, 98, "item.cosmetics.morphs.ocelot.name",
                                        "item.cosmetics.morphs.ocelot.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "morphs.ocelot"),
                        new CosmeticDefinition(Material.MONSTER_EGG, 65, "item.cosmetics.morphs.bat.name",
                                        "item.cosmetics.morphs.bat.lore", true,
                                        com.blockrealm.utilities.utils.Group.COMANDANTE, "morphs.bat"),

                        
                        new CosmeticDefinition(Material.MONSTER_EGG, 90, "item.cosmetics.morphs.pig.name",
                                        "item.cosmetics.morphs.pig.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "morphs.pig"),
                        new CosmeticDefinition(Material.MONSTER_EGG, 92, "item.cosmetics.morphs.cow.name",
                                        "item.cosmetics.morphs.cow.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "morphs.cow"),
                        new CosmeticDefinition(Material.MONSTER_EGG, 91, "item.cosmetics.morphs.sheep.name",
                                        "item.cosmetics.morphs.sheep.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "morphs.sheep"),
                        new CosmeticDefinition(Material.MONSTER_EGG, 93, "item.cosmetics.morphs.chicken.name",
                                        "item.cosmetics.morphs.chicken.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "morphs.chicken"),
                        new CosmeticDefinition(Material.MONSTER_EGG, 101, "item.cosmetics.morphs.rabbit.name",
                                        "item.cosmetics.morphs.rabbit.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "morphs.rabbit"),
                        
                        new CosmeticDefinition(Material.MONSTER_EGG, 54, "item.cosmetics.morphs.zombie.name",
                                        "item.cosmetics.morphs.zombie.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "morphs.zombie"),
                        new CosmeticDefinition(Material.MONSTER_EGG, 51, "item.cosmetics.morphs.skeleton.name",
                                        "item.cosmetics.morphs.skeleton.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "morphs.skeleton"),
                        new CosmeticDefinition(Material.MONSTER_EGG, 50, "item.cosmetics.morphs.creeper.name",
                                        "item.cosmetics.morphs.creeper.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "morphs.creeper"),
                        new CosmeticDefinition(Material.MONSTER_EGG, 52, "item.cosmetics.morphs.spider.name",
                                        "item.cosmetics.morphs.spider.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "morphs.spider"),
                        new CosmeticDefinition(Material.MONSTER_EGG, 58, "item.cosmetics.morphs.enderman.name",
                                        "item.cosmetics.morphs.enderman.lore", true,
                                        com.blockrealm.utilities.utils.Group.GALACTICO, "morphs.enderman"));

        public String getMedalIcon(Player player, String medalKeyName) {
                for (CosmeticDefinition def : MEDALS) {
                        if (def.permission.equals(medalKeyName))
                                return def.chatIcon;
                }
                return "";
        }

        public void openCosmeticsCategory(Player player, String categoryKey, int page) {
                try {
                        String title = getMsg(player, categoryKey);
                        if (page > 0)
                                title += " (P" + (page + 1) + ")";

                        Inventory gui = Bukkit.createInventory(null, 54,
                                        ChatColor.translateAlternateColorCodes('&', title));

                        com.blockrealm.utilities.database.PlayerData data = com.blockrealm.lobby.LobbyPlugin
                                        .getInstance()
                                        .getPlayerRepository()
                                        .getPlayer(player.getUniqueId());
                        com.blockrealm.utilities.utils.Group playerGroup = (data != null) ? data.getGroup()
                                        : com.blockrealm.utilities.utils.Group.MEMBRO;

                        java.util.List<CosmeticDefinition> items = getDefinitions(categoryKey);

                        if (!items.isEmpty()) {
                                int itemsPerPage = 21;
                                int startIndex = page * itemsPerPage;
                                int endIndex = Math.min(startIndex + itemsPerPage, items.size());

                                int[] slots = {
                                                10, 11, 12, 13, 14, 15, 16,
                                                19, 20, 21, 22, 23, 24, 25,
                                                28, 29, 30, 31, 32, 33, 34
                                };

                                for (int i = startIndex; i < endIndex; i++) {
                                        try {
                                                CosmeticDefinition def = items.get(i);
                                                int slotIndex = i - startIndex;
                                                if (slotIndex < slots.length) {
                                                        ItemStack item;
                                                        if (def.isKey && def.texture != null) {
                                                                item = createCosmeticItem(player, playerGroup,
                                                                                def.texture,
                                                                                getMsg(player, def.name),
                                                                                getMsg(player, def.lore), def.group,
                                                                                def.permission);
                                                        } else if (def.data != 0) {
                                                                item = createCosmeticItem(player, playerGroup,
                                                                                new ItemStack(def.material, 1,
                                                                                                def.data),
                                                                                def.isKey ? getMsg(player, def.name)
                                                                                                : def.name,
                                                                                def.isKey ? getMsg(player, def.lore)
                                                                                                : def.lore,
                                                                                def.group, def.permission);
                                                        } else if (def.color != null) {
                                                                
                                                                item = createColoredCosmeticItem(player, playerGroup,
                                                                                def.color,
                                                                                def.isKey ? getMsg(player, def.name)
                                                                                                : def.name,
                                                                                def.isKey ? getMsg(player, def.lore)
                                                                                                : def.lore,
                                                                                def.group, def.permission);
                                                        } else {
                                                                item = createCosmeticItem(player, playerGroup,
                                                                                def.material,
                                                                                def.isKey ? getMsg(player, def.name)
                                                                                                : def.name,
                                                                                def.isKey ? getMsg(player, def.lore)
                                                                                                : def.lore,
                                                                                def.group, def.permission);
                                                        }
                                                        gui.setItem(slots[slotIndex], item);
                                                }
                                        } catch (Exception e) {
                                                e.printStackTrace();
                                        }
                                }

                                if (page > 0) {
                                        ItemStack prev = createItem(Material.ARROW, "&aPÃ¡gina Anterior", "");
                                        gui.setItem(45, prev);
                                }
                                if (endIndex < items.size()) {
                                        ItemStack next = createItem(Material.ARROW, "&aPrÃ³xima PÃ¡gina", "");
                                        gui.setItem(53, next);
                                }
                        }

                        ItemStack back = createItem(Material.ARROW, getMsg(player, "item.back.name"),
                                        "&7Voltar ao menu de cosmÃ©ticos.");
                        gui.setItem(49, back);

                        if (categoryKey.contains("hats") || categoryKey.contains("clothes")
                                        || categoryKey.contains("medals")
                                        || categoryKey.contains("particles")
                                        || categoryKey.contains("pets")
                                        || categoryKey.contains("companions")
                                        || categoryKey.contains("morphs")
                                        || categoryKey.contains("miniatures")) {
                                ItemStack remove = createItem(Material.BARRIER,
                                                getMsg(player, "item.remove.name"),
                                                getMsg(player, "item.remove.lore"));
                                gui.setItem(50, remove);
                        }

                        player.openInventory(gui);
                } catch (Exception e) {
                        e.printStackTrace();
                }
        }

        public void openCapesMenu(Player player) {
                Inventory gui = Bukkit.createInventory(null, 45,
                                ChatColor.translateAlternateColorCodes('&',
                                                getMsg(player, "menu.cosmetics.capes.title")));

                gui.setItem(11, getCapeItem(player, "dragon"));
                gui.setItem(12, getCapeItem(player, "creeper"));
                gui.setItem(13, getCapeItem(player, "mojang"));
                gui.setItem(14, getCapeItem(player, "globe"));
                gui.setItem(15, getCapeItem(player, "sun"));
                gui.setItem(22, getCapeItem(player, "void"));

                
                ItemStack remove = createItem(Material.BARRIER, getMsg(player, "item.remove.name"),
                                getMsg(player, "item.remove.lore"));
                gui.setItem(31, remove);

                
                ItemStack back = createItem(Material.ARROW, getMsg(player, "item.back.name"),
                                getMsg(player, "item.back.to_profile.lore"));
                gui.setItem(36, back);

                player.openInventory(gui);
        }

        public void unequipCape(Player player) {
                unequipCape(player, false);
        }

        public void unequipCape(Player player, boolean silent) {
                player.getInventory().setHelmet(null); 
                
                
                
                
                
                
                
                
                restoreCosmetics(player); 
                                          
                                          

                
                Bukkit.getScheduler().runTaskAsynchronously(com.blockrealm.lobby.LobbyPlugin.getInstance(),
                                () -> {
                                        com.blockrealm.lobby.LobbyPlugin.getInstance().getPlayerRepository()
                                                        .updateCape(
                                                                        player.getUniqueId(),
                                                                        null);
                                        
                                        Bukkit.getScheduler().runTask(
                                                        com.blockrealm.lobby.LobbyPlugin.getInstance(), () -> {
                                                                player.getInventory().setHelmet(null); 
                                                                                                       
                                                                restoreCosmetics(player); 
                                                                                          
                                                                player.playSound(player.getLocation(),
                                                                                org.bukkit.Sound.ORB_PICKUP,
                                                                                1.0f, 0.5f);
                                                                if (!silent) {
                                                                        player.sendMessage(
                                                                                        ChatColor.translateAlternateColorCodes(
                                                                                                        '&',
                                                                                                        getMsg(player, "msg.cosmetics.removed")));
                                                                }
                                                        });
                                });
        }

        public void unequipCosmetic(Player player, String categoryKey) {
                unequipCosmetic(player, categoryKey, false);
        }

        public void unequipCosmetic(Player player, String categoryKey, boolean silent) {
                if (categoryKey.contains("hats")) {
                        Bukkit.getScheduler().runTaskAsynchronously(
                                        com.blockrealm.lobby.LobbyPlugin.getInstance(),
                                        () -> {
                                                com.blockrealm.lobby.LobbyPlugin.getInstance()
                                                                .getPlayerRepository()
                                                                .updateCosmetic(player.getUniqueId(), null);
                                                Bukkit.getScheduler().runTask(
                                                                com.blockrealm.lobby.LobbyPlugin.getInstance(),
                                                                () -> {
                                                                        player.getInventory().setHelmet(null);
                                                                        
                                                                        
                                                                        
                                                                        restoreCosmetics(player);
                                                                        player.playSound(player.getLocation(),
                                                                                        org.bukkit.Sound.ORB_PICKUP,
                                                                                        1.0f, 0.5f);
                                                                        if (!silent) {
                                                                                player.sendMessage(ChatColor
                                                                                                .translateAlternateColorCodes(
                                                                                                                '&',
                                                                                                                getMsg(player, "msg.cosmetics.removed")));
                                                                        }
                                                                });
                                        });
                } else if (categoryKey.contains("clothes")) {
                        Bukkit.getScheduler().runTaskAsynchronously(
                                        com.blockrealm.lobby.LobbyPlugin.getInstance(),
                                        () -> {
                                                com.blockrealm.lobby.LobbyPlugin.getInstance()
                                                                .getPlayerRepository()
                                                                .updateClothes(player.getUniqueId(), null);
                                                Bukkit.getScheduler().runTask(
                                                                com.blockrealm.lobby.LobbyPlugin.getInstance(),
                                                                () -> {
                                                                        player.getInventory()
                                                                                        .setChestplate(null);
                                                                        player.getInventory().setLeggings(null);
                                                                        player.getInventory().setBoots(null);
                                                                        player.playSound(player.getLocation(),
                                                                                        org.bukkit.Sound.ORB_PICKUP,
                                                                                        1.0f, 0.5f);
                                                                        if (!silent) {
                                                                                player.sendMessage(ChatColor
                                                                                                .translateAlternateColorCodes(
                                                                                                                '&',
                                                                                                                getMsg(player, "msg.cosmetics.removed")));
                                                                        }
                                                                });
                                        });
                } else if (categoryKey.contains("medals")) {
                        Bukkit.getScheduler().runTaskAsynchronously(
                                        com.blockrealm.lobby.LobbyPlugin.getInstance(),
                                        () -> {
                                                com.blockrealm.lobby.LobbyPlugin.getInstance()
                                                                .getPlayerRepository()
                                                                .updateMedal(player.getUniqueId(), null);
                                                Bukkit.getScheduler().runTask(
                                                                com.blockrealm.lobby.LobbyPlugin.getInstance(),
                                                                () -> {
                                                                        player.playSound(player.getLocation(),
                                                                                        org.bukkit.Sound.ORB_PICKUP,
                                                                                        1.0f, 0.5f);
                                                                        if (!silent) {
                                                                                player.sendMessage(ChatColor
                                                                                                .translateAlternateColorCodes(
                                                                                                                '&',
                                                                                                                getMsg(player, "msg.cosmetics.removed")));
                                                                        }
                                                                });
                                        });
                } else if (categoryKey.contains("particles")) {
                        Bukkit.getScheduler().runTaskAsynchronously(
                                        com.blockrealm.lobby.LobbyPlugin.getInstance(),
                                        () -> {
                                                com.blockrealm.lobby.LobbyPlugin.getInstance()
                                                                .getPlayerRepository()
                                                                .updateParticle(player.getUniqueId(), null);
                                                Bukkit.getScheduler().runTask(
                                                                com.blockrealm.lobby.LobbyPlugin.getInstance(),
                                                                () -> {
                                                                        player.playSound(player.getLocation(),
                                                                                        org.bukkit.Sound.ORB_PICKUP,
                                                                                        1.0f, 0.5f);
                                                                        if (!silent) {
                                                                                player.sendMessage(ChatColor
                                                                                                .translateAlternateColorCodes(
                                                                                                                '&',
                                                                                                                getMsg(player, "msg.cosmetics.removed")));
                                                                        }
                                                                });
                                        });
                } else if (categoryKey.contains("pets") || categoryKey.contains("companions")) {
                        com.blockrealm.lobby.LobbyPlugin.getInstance().getPetManager().removePet(player);
                        Bukkit.getScheduler().runTaskAsynchronously(
                                        com.blockrealm.lobby.LobbyPlugin.getInstance(),
                                        () -> {
                                                com.blockrealm.lobby.LobbyPlugin.getInstance()
                                                                .getPlayerRepository()
                                                                .updatePet(player.getUniqueId(), null, null);
                                        });
                        if (!silent) {
                                player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                                                getMsg(player, "msg.cosmetics.removed")));
                        }
                        player.playSound(player.getLocation(), org.bukkit.Sound.ORB_PICKUP, 1.0f, 0.5f);
                } else if (categoryKey.contains("morphs")) {
                        com.blockrealm.lobby.LobbyPlugin.getInstance().getMorphManager().unmorphPlayer(player);
                        Bukkit.getScheduler().runTaskAsynchronously(
                                        com.blockrealm.lobby.LobbyPlugin.getInstance(),
                                        () -> {
                                                com.blockrealm.lobby.LobbyPlugin.getInstance()
                                                                .getPlayerRepository()
                                                                .updateMorph(player.getUniqueId(), null);
                                        });
                        player.playSound(player.getLocation(), org.bukkit.Sound.ORB_PICKUP, 1.0f, 0.5f);
                        if (!silent) {
                                player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                                                getMsg(player, "msg.cosmetics.removed")));
                        }
                } else if (categoryKey.contains("miniatures")) {
                        com.blockrealm.lobby.LobbyPlugin.getInstance().getMiniatureManager().removeMiniature(player);
                        Bukkit.getScheduler().runTaskAsynchronously(
                                        com.blockrealm.lobby.LobbyPlugin.getInstance(),
                                        () -> {
                                                com.blockrealm.lobby.LobbyPlugin.getInstance()
                                                                .getPlayerRepository()
                                                                .updateMiniature(player.getUniqueId(), null);
                                        });
                        player.playSound(player.getLocation(), org.bukkit.Sound.ORB_PICKUP, 1.0f, 0.5f);
                        if (!silent) {
                                player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                                                getMsg(player, "msg.cosmetics.removed")));
                        }
                }
        }

        private ItemStack getCapeItem(Player player, String capeId) {
                com.blockrealm.utilities.utils.Group group = com.blockrealm.utilities.utils.Group.ASTRONAUTA;
                String permission = "cosmetics.capes." + capeId;
                boolean unlocked = player.hasPermission(permission);

                com.blockrealm.utilities.database.PlayerData data = com.blockrealm.lobby.LobbyPlugin.getInstance()
                                .getPlayerRepository().getPlayer(player.getUniqueId());
                com.blockrealm.utilities.utils.Group playerGroup = (data != null) ? data.getGroup()
                                : com.blockrealm.utilities.utils.Group.MEMBRO;

                if (!unlocked && playerGroup != null) {
                        unlocked = playerGroup.ordinal() <= group.ordinal();
                }

                if (!unlocked) {
                        String name = getMsg(player, "item.cosmetics.capes." + capeId + ".name");
                        String rankDisplay = group.getColor() + group.getTag() + " " + group.getName();
                        String exclusive = getMsg(player, "item.cosmetics.exclusive").replace("%rank%", rankDisplay);
                        return createItem(Material.FIREWORK_CHARGE, name,
                                        getMsg(player, "item.cosmetics.capes." + capeId + ".lore"), "", exclusive);
                }

                switch (capeId) {
                        case "dragon":
                                return createBanner(getMsg(player, "item.cosmetics.capes.dragon.name"),
                                                java.util.Arrays.asList(
                                                                getMsg(player, "item.cosmetics.capes.dragon.lore")),
                                                org.bukkit.DyeColor.BLACK,
                                                new org.bukkit.block.banner.Pattern(org.bukkit.DyeColor.RED,
                                                                org.bukkit.block.banner.PatternType.GRADIENT),
                                                new org.bukkit.block.banner.Pattern(org.bukkit.DyeColor.BLACK,
                                                                org.bukkit.block.banner.PatternType.SKULL));
                        case "creeper":
                                return createBanner(getMsg(player, "item.cosmetics.capes.creeper.name"),
                                                java.util.Arrays.asList(
                                                                getMsg(player, "item.cosmetics.capes.creeper.lore")),
                                                org.bukkit.DyeColor.LIME,
                                                new org.bukkit.block.banner.Pattern(org.bukkit.DyeColor.BLACK,
                                                                org.bukkit.block.banner.PatternType.CREEPER),
                                                new org.bukkit.block.banner.Pattern(org.bukkit.DyeColor.GREEN,
                                                                org.bukkit.block.banner.PatternType.BORDER));
                        case "mojang":
                                return createBanner(getMsg(player, "item.cosmetics.capes.mojang.name"),
                                                java.util.Arrays.asList(
                                                                getMsg(player, "item.cosmetics.capes.mojang.lore")),
                                                org.bukkit.DyeColor.RED,
                                                new org.bukkit.block.banner.Pattern(org.bukkit.DyeColor.WHITE,
                                                                org.bukkit.block.banner.PatternType.MOJANG),
                                                new org.bukkit.block.banner.Pattern(org.bukkit.DyeColor.RED,
                                                                org.bukkit.block.banner.PatternType.TRIANGLES_BOTTOM));
                        case "globe":
                                return createBanner(getMsg(player, "item.cosmetics.capes.globe.name"),
                                                java.util.Arrays.asList(
                                                                getMsg(player, "item.cosmetics.capes.globe.lore")),
                                                org.bukkit.DyeColor.BLUE,
                                                new org.bukkit.block.banner.Pattern(org.bukkit.DyeColor.GREEN,
                                                                org.bukkit.block.banner.PatternType.FLOWER));
                        case "sun":
                                return createBanner(getMsg(player, "item.cosmetics.capes.sun.name"),
                                                java.util.Arrays.asList(
                                                                getMsg(player, "item.cosmetics.capes.sun.lore")),
                                                org.bukkit.DyeColor.YELLOW,
                                                new org.bukkit.block.banner.Pattern(org.bukkit.DyeColor.ORANGE,
                                                                org.bukkit.block.banner.PatternType.CIRCLE_MIDDLE),
                                                new org.bukkit.block.banner.Pattern(org.bukkit.DyeColor.YELLOW,
                                                                org.bukkit.block.banner.PatternType.FLOWER));
                        case "void":
                                return createBanner(getMsg(player, "item.cosmetics.capes.void.name"),
                                                java.util.Arrays.asList(
                                                                getMsg(player, "item.cosmetics.capes.void.lore")),
                                                org.bukkit.DyeColor.PURPLE,
                                                new org.bukkit.block.banner.Pattern(org.bukkit.DyeColor.BLACK,
                                                                org.bukkit.block.banner.PatternType.GRADIENT_UP),
                                                new org.bukkit.block.banner.Pattern(org.bukkit.DyeColor.BLACK,
                                                                org.bukkit.block.banner.PatternType.CURLY_BORDER));
                        default:
                                return null;
                }
        }

        private ItemStack createBanner(String name, List<String> lore, org.bukkit.DyeColor baseColor,
                        org.bukkit.block.banner.Pattern... patterns) {
                ItemStack banner = new ItemStack(Material.BANNER);
                org.bukkit.inventory.meta.BannerMeta meta = (org.bukkit.inventory.meta.BannerMeta) banner
                                .getItemMeta();
                meta.setBaseColor(baseColor);
                if (patterns != null) {
                        for (org.bukkit.block.banner.Pattern p : patterns) {
                                meta.addPattern(p);
                        }
                }
                meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', name));
                List<String> coloredLore = new ArrayList<>();
                if (lore != null) {
                        for (String l : lore) {
                                coloredLore.add(ChatColor.translateAlternateColorCodes('&', l));
                        }
                }
                meta.setLore(coloredLore);
                meta.addItemFlags(ItemFlag.HIDE_POTION_EFFECTS); 
                                                                 
                
                banner.setItemMeta(meta);
                return banner;
        }

        public void equipCape(Player player, String capeId) {
                
                ItemStack banner = getCapeItem(player, capeId);

                
                if (banner != null) {
                        player.getInventory().setHelmet(banner);
                }

                
                org.bukkit.Bukkit.getScheduler().runTaskAsynchronously(
                                com.blockrealm.lobby.LobbyPlugin.getInstance(),
                                () -> {
                                        com.blockrealm.lobby.LobbyPlugin.getInstance().getPlayerRepository()
                                                        .updateCape(
                                                                        player.getUniqueId(), capeId);
                                });

                
                String nameKey = "item.cosmetics.capes." + capeId + ".name";
                String displayName = getMsg(player, nameKey);
                String msg = getMsg(player, "msg.cosmetics.selected").replace("%item%", displayName);
                player.sendMessage(ChatColor.translateAlternateColorCodes('&', msg));
                player.playSound(player.getLocation(), org.bukkit.Sound.LEVEL_UP, 1.0f, 1.0f);
                player.closeInventory();
        }

        public boolean equipCosmetic(Player player, String categoryKey, String displayName) {
                java.util.List<CosmeticDefinition> items = getDefinitions(categoryKey);
                String strippedDisplay = ChatColor.stripColor(displayName);

                for (CosmeticDefinition def : items) {
                        String defName = def.isKey ? getMsg(player, def.name) : def.name;
                        String strippedDef = ChatColor
                                        .stripColor(ChatColor.translateAlternateColorCodes('&', defName));

                        if (strippedDef.equalsIgnoreCase(strippedDisplay)) {
                                if (categoryKey.contains("pets") || categoryKey.contains("companions")) {
                                        new com.blockrealm.lobby.utils.AnvilGUI(
                                                        com.blockrealm.lobby.LobbyPlugin.getInstance())
                                                        .open(player, "Pet Name", (p, text) -> {
                                                                com.blockrealm.lobby.LobbyPlugin.getInstance()
                                                                                .getPetManager().spawnPet(
                                                                                                p,
                                                                                                def.permission, text);

                                                                
                                                                Bukkit.getScheduler().runTaskAsynchronously(
                                                                                com.blockrealm.lobby.LobbyPlugin
                                                                                                .getInstance(),
                                                                                () -> {
                                                                                        com.blockrealm.lobby.LobbyPlugin
                                                                                                        .getInstance()
                                                                                                        .getPlayerRepository()
                                                                                                        .updatePet(p.getUniqueId(),
                                                                                                                        def.permission,
                                                                                                                        text);
                                                                                });

                                                                String msg = com.blockrealm.lobby.LobbyPlugin
                                                                                .getInstance().getLanguageManager()
                                                                                .getMsg(p, "msg.cosmetics.selected")
                                                                                .replace("%item%", text);
                                                                p.sendMessage(org.bukkit.ChatColor
                                                                                .translateAlternateColorCodes('&',
                                                                                                msg));
                                                                p.playSound(p.getLocation(), org.bukkit.Sound.LEVEL_UP,
                                                                                1.0f, 2.0f);
                                                        });
                                        return true;
                                } else if (def.wearTexture != null && !def.wearTexture.isEmpty()) {
                                        ItemStack skull = createSkull(def.wearTexture, defName);
                                        player.getInventory().setHelmet(skull);

                                        
                                        Bukkit.getScheduler().runTaskAsynchronously(
                                                        com.blockrealm.lobby.LobbyPlugin.getInstance(), () -> {
                                                                com.blockrealm.lobby.LobbyPlugin.getInstance()
                                                                                .getPlayerRepository()
                                                                                .updateCosmetic(player
                                                                                                .getUniqueId(),
                                                                                                def.wearTexture);
                                                        });

                                        return true;
                                } else if (def.color != null) {
                                        

                                        String colorStr = String.valueOf(def.color.asRGB());
                                        
                                        if (def.color.equals(org.bukkit.Color.WHITE)
                                                        && def.name.contains("rainbow")) {
                                                colorStr = "RAINBOW";
                                        }

                                        ItemStack chestplate = new ItemStack(Material.LEATHER_CHESTPLATE);
                                        org.bukkit.inventory.meta.LeatherArmorMeta chestMeta = (org.bukkit.inventory.meta.LeatherArmorMeta) chestplate
                                                        .getItemMeta();
                                        chestMeta.setColor(def.color);
                                        chestplate.setItemMeta(chestMeta);

                                        ItemStack leggings = new ItemStack(Material.LEATHER_LEGGINGS);
                                        org.bukkit.inventory.meta.LeatherArmorMeta legMeta = (org.bukkit.inventory.meta.LeatherArmorMeta) leggings
                                                        .getItemMeta();
                                        legMeta.setColor(def.color);
                                        leggings.setItemMeta(legMeta);

                                        ItemStack boots = new ItemStack(Material.LEATHER_BOOTS);
                                        org.bukkit.inventory.meta.LeatherArmorMeta bootMeta = (org.bukkit.inventory.meta.LeatherArmorMeta) boots
                                                        .getItemMeta();
                                        bootMeta.setColor(def.color);
                                        boots.setItemMeta(bootMeta);

                                        player.getInventory().setChestplate(chestplate);
                                        player.getInventory().setLeggings(leggings);
                                        player.getInventory().setBoots(boots);

                                        
                                        final String finalColorStr = colorStr;
                                        Bukkit.getScheduler().runTaskAsynchronously(
                                                        com.blockrealm.lobby.LobbyPlugin.getInstance(),
                                                        () -> {
                                                                com.blockrealm.lobby.LobbyPlugin
                                                                                .getInstance()
                                                                                .getPlayerRepository()
                                                                                .updateClothes(player
                                                                                                .getUniqueId(),
                                                                                                finalColorStr);
                                                        });
                                        return true;
                                } else if (categoryKey.contains("gadgets")) {
                                        
                                        if (def.texture != null && !def.texture.isEmpty()) {
                                                player.getInventory().setItem(6,
                                                                createSkull(def.texture,
                                                                                getMsg(player, defName),
                                                                                getMsg(player, def.lore)));
                                        } else {
                                                player.getInventory().setItem(6,
                                                                createItem(def.material,
                                                                                getMsg(player, defName),
                                                                                getMsg(player, def.lore)));
                                        }
                                        player.playSound(player.getLocation(), org.bukkit.Sound.CHICKEN_EGG_POP,
                                                        1f,
                                                        1f);

                                        
                                        
                                        
                                        
                                        
                                        

                                        return true;

                                } else if (categoryKey.contains("medals")) {
                                        Bukkit.getScheduler().runTaskAsynchronously(
                                                        com.blockrealm.lobby.LobbyPlugin.getInstance(),
                                                        () -> {
                                                                com.blockrealm.lobby.LobbyPlugin.getInstance()
                                                                                .getPlayerRepository()
                                                                                .updateMedal(player
                                                                                                .getUniqueId(),
                                                                                                def.permission);
                                                                Bukkit.getScheduler().runTask(
                                                                                com.blockrealm.lobby.LobbyPlugin
                                                                                                .getInstance(),
                                                                                () -> {
                                                                                        player.playSound(player
                                                                                                        .getLocation(),
                                                                                                        org.bukkit.Sound.ORB_PICKUP,
                                                                                                        1.0f,
                                                                                                        0.5f);
                                                                                        player.sendMessage(
                                                                                                        ChatColor
                                                                                                                        .translateAlternateColorCodes(
                                                                                                                                        '&',
                                                                                                                                        getMsg(player, "msg.cosmetics.removed")));
                                                                                });
                                                        });
                                        return true;
                                } else if (categoryKey.contains("particles")) {
                                        Bukkit.getScheduler().runTaskAsynchronously(
                                                        com.blockrealm.lobby.LobbyPlugin.getInstance(),
                                                        () -> {
                                                                com.blockrealm.lobby.LobbyPlugin.getInstance()
                                                                                .getPlayerRepository()
                                                                                .updateParticle(player
                                                                                                .getUniqueId(),
                                                                                                def.name);
                                                                Bukkit.getScheduler().runTask(
                                                                                com.blockrealm.lobby.LobbyPlugin
                                                                                                .getInstance(),
                                                                                () -> {
                                                                                        player.playSound(player
                                                                                                        .getLocation(),
                                                                                                        org.bukkit.Sound.ORB_PICKUP,
                                                                                                        1.0f,
                                                                                                        0.5f);
                                                                                        player.sendMessage(
                                                                                                        ChatColor
                                                                                                                        .translateAlternateColorCodes(
                                                                                                                                        '&',
                                                                                                                                        getMsg(player, "msg.cosmetics.removed")));
                                                                                });
                                                        });
                                        return true;
                                } else if (categoryKey.contains("mounts")) {
                                        equipCosmetic(player, def.permission);
                                        return true;
                                } else if (categoryKey.contains("morphs")) {
                                        org.bukkit.entity.EntityType type = getEntityTypeFromPermission(def.permission);
                                        if (type != null) {
                                                com.blockrealm.lobby.LobbyPlugin.getInstance().getMorphManager()
                                                                .morphPlayer(player, type);

                                                
                                                Bukkit.getScheduler().runTaskAsynchronously(
                                                                com.blockrealm.lobby.LobbyPlugin.getInstance(),
                                                                () -> {
                                                                        com.blockrealm.lobby.LobbyPlugin.getInstance()
                                                                                        .getPlayerRepository()
                                                                                        .updateMorph(player
                                                                                                        .getUniqueId(),
                                                                                                        def.permission);
                                                                });

                                                player.closeInventory();
                                                return true;
                                        }
                                } else if (categoryKey.contains("miniatures")) {
                                        if (def.texture != null) {
                                                com.blockrealm.lobby.LobbyPlugin.getInstance().getMiniatureManager()
                                                                .spawnMiniature(player, def.texture);

                                                player.playSound(player.getLocation(), org.bukkit.Sound.LEVEL_UP, 1.0f,
                                                                2.0f);
                                                Bukkit.getScheduler().runTaskAsynchronously(
                                                                com.blockrealm.lobby.LobbyPlugin.getInstance(),
                                                                () -> {
                                                                        com.blockrealm.lobby.LobbyPlugin.getInstance()
                                                                                        .getPlayerRepository()
                                                                                        .updateMiniature(player
                                                                                                        .getUniqueId(),
                                                                                                        def.texture);
                                                                });
                                                player.closeInventory();
                                                return true;
                                        }
                                }
                        }
                }
                return false;
        }

        public void restoreCosmetics(Player player) {
                com.blockrealm.utilities.database.PlayerData data = com.blockrealm.lobby.LobbyPlugin.getInstance()
                                .getPlayerRepository()
                                .getPlayer(player.getUniqueId());

                if (data != null) {
                        if (data.getCurrentClothes() != null) {
                                org.bukkit.Color color = null;

                                if (data.getCurrentClothes().equalsIgnoreCase("RAINBOW")) {
                                        
                                        
                                        color = org.bukkit.Color.WHITE;
                                } else {
                                        try {
                                                int rgb = Integer.parseInt(data.getCurrentClothes());
                                                color = org.bukkit.Color.fromRGB(rgb);
                                        } catch (NumberFormatException ignored) {
                                        }
                                }

                                if (color != null) {
                                        ItemStack chestplate = new ItemStack(Material.LEATHER_CHESTPLATE);
                                        org.bukkit.inventory.meta.LeatherArmorMeta chestMeta = (org.bukkit.inventory.meta.LeatherArmorMeta) chestplate
                                                        .getItemMeta();
                                        chestMeta.setColor(color);
                                        chestplate.setItemMeta(chestMeta);

                                        ItemStack leggings = new ItemStack(Material.LEATHER_LEGGINGS);
                                        org.bukkit.inventory.meta.LeatherArmorMeta legMeta = (org.bukkit.inventory.meta.LeatherArmorMeta) leggings
                                                        .getItemMeta();
                                        legMeta.setColor(color);
                                        leggings.setItemMeta(legMeta);

                                        ItemStack boots = new ItemStack(Material.LEATHER_BOOTS);
                                        org.bukkit.inventory.meta.LeatherArmorMeta bootMeta = (org.bukkit.inventory.meta.LeatherArmorMeta) boots
                                                        .getItemMeta();
                                        bootMeta.setColor(color);
                                        boots.setItemMeta(bootMeta);

                                        player.getInventory().setChestplate(chestplate);
                                        player.getInventory().setLeggings(leggings);
                                        player.getInventory().setBoots(boots);
                                }
                        }

                        
                        if (data.getCurrentHat() != null) {
                                ItemStack skull = createSkull(data.getCurrentHat(), "§aHat");
                                player.getInventory().setHelmet(skull);
                        } else if (data.getCurrentCape() != null) {
                                
                                ItemStack banner = getCapeItem(player, data.getCurrentCape());
                                if (banner != null) {
                                        player.getInventory().setHelmet(banner);
                                }
                        }

                }
        }

        public org.bukkit.entity.EntityType getEntityTypeFromPermission(String permission) {
                if (permission == null)
                        return null;
                switch (permission.toLowerCase()) {
                        case "morphs.mooshroom":
                                return org.bukkit.entity.EntityType.MUSHROOM_COW;
                        case "morphs.villager":
                                return org.bukkit.entity.EntityType.VILLAGER;
                        case "morphs.wolf":
                                return org.bukkit.entity.EntityType.WOLF;
                        case "morphs.ocelot":
                                return org.bukkit.entity.EntityType.OCELOT;
                        case "morphs.bat":
                                return org.bukkit.entity.EntityType.BAT;
                        case "morphs.pig":
                                return org.bukkit.entity.EntityType.PIG;
                        case "morphs.cow":
                                return org.bukkit.entity.EntityType.COW;
                        case "morphs.sheep":
                                return org.bukkit.entity.EntityType.SHEEP;
                        case "morphs.chicken":
                                return org.bukkit.entity.EntityType.CHICKEN;
                        case "morphs.rabbit":
                                return org.bukkit.entity.EntityType.RABBIT;
                        case "morphs.zombie":
                                return org.bukkit.entity.EntityType.ZOMBIE;
                        case "morphs.skeleton":
                                return org.bukkit.entity.EntityType.SKELETON;
                        case "morphs.creeper":
                                return org.bukkit.entity.EntityType.CREEPER;
                        case "morphs.spider":
                                return org.bukkit.entity.EntityType.SPIDER;
                        case "morphs.enderman":
                                return org.bukkit.entity.EntityType.ENDERMAN;
                        default:
                                return null;
                }
        }

        private ItemStack createCosmeticItem(Player player, com.blockrealm.utilities.utils.Group playerGroup,
                        ItemStack stack, String name, String lore, com.blockrealm.utilities.utils.Group group,
                        String permission) {

                boolean locked = false;

                if (group != null) {
                        if (playerGroup.ordinal() > group.ordinal()) {
                                locked = true;
                        }
                }

                if (locked) {
                        stack = new ItemStack(Material.FIREWORK_CHARGE);
                }

                ItemMeta meta = stack.getItemMeta();
                if (meta == null) {
                        return stack;
                }

                List<String> loreList = new ArrayList<>();
                if (lore != null && !lore.isEmpty()) {
                        String[] lines = lore.split("\n");
                        for (String line : lines) {
                                loreList.add(ChatColor.translateAlternateColorCodes('&', line));
                        }
                }

                if (locked && group != null) {
                        String rankDisplay = group.getColor() + group.getTag() + " " + group.getName();
                        String exclusive = getMsg(player, "item.cosmetics.exclusive").replace("%rank%", rankDisplay);
                        loreList.add(""); 
                        loreList.add(ChatColor.translateAlternateColorCodes('&', exclusive));
                }

                if (locked) {
                        meta.setDisplayName(ChatColor.RED + ChatColor.translateAlternateColorCodes('&', name));
                } else {
                        meta.setDisplayName(ChatColor.GREEN + ChatColor.translateAlternateColorCodes('&', name));
                }

                meta.setLore(loreList);
                stack.setItemMeta(meta);
                return stack;
        }

        public void openPetSelectionMenu(final Player player) {
                final Inventory gui = Bukkit.createInventory(null, 27,
                                ChatColor.translateAlternateColorCodes('&',
                                                getMsg(player, "menu.pet.selection.title")));

                
                new org.bukkit.scheduler.BukkitRunnable() {
                        int ticks = 0;
                        int vanillaIndex = 0;
                        int customIndex = 0;

                        @Override
                        public void run() {
                                if (!player.isOnline() || player.getOpenInventory() == null
                                                || !checkTitle(player.getOpenInventory().getTopInventory(), player,
                                                                "menu.pet.selection.title")) {
                                        this.cancel();
                                        return;
                                }

                                if (ticks % 60 == 0) { 
                                        
                                        CosmeticDefinition vDef = VANILLA_PETS.get(vanillaIndex);
                                        ItemStack vItem = new ItemStack(vDef.material, 1, (short) vDef.data);
                                        org.bukkit.inventory.meta.ItemMeta vMeta = vItem.getItemMeta();
                                        vMeta.setDisplayName(ChatColor.translateAlternateColorCodes('&',
                                                        getMsg(player, "item.cosmetics.selection.pets.name")));
                                        java.util.List<String> vLore = new java.util.ArrayList<>();
                                        String loreV = getMsg(player, "item.cosmetics.selection.pets.lore");
                                        if (loreV != null) {
                                                for (String l : loreV.split("\n")) {
                                                        vLore.add(ChatColor.translateAlternateColorCodes('&', l));
                                                }
                                        }
                                        vMeta.setLore(vLore);
                                        vItem.setItemMeta(vMeta);
                                        gui.setItem(11, vItem);

                                        
                                        CosmeticDefinition cDef = CUSTOM_PETS.get(customIndex);
                                        ItemStack cItem = createSkull(cDef.texture,
                                                        getMsg(player, "item.cosmetics.selection.companions.name"),
                                                        getMsg(player, "item.cosmetics.selection.companions.lore"));
                                        gui.setItem(15, cItem);

                                        vanillaIndex = (vanillaIndex + 1) % VANILLA_PETS.size();
                                        customIndex = (customIndex + 1) % CUSTOM_PETS.size();
                                        player.updateInventory();
                                }
                                ticks += 20;
                        }
                }.runTaskTimer(com.blockrealm.lobby.LobbyPlugin.getInstance(), 0L, 20L); 

                player.openInventory(gui);
        }

        private boolean checkTitle(Inventory inventory, Player player, String key) {
                if (inventory == null)
                        return false;
                String expected = getMsg(player, key);
                return inventory.getTitle().equals(ChatColor.translateAlternateColorCodes('&', expected));
        }

        public boolean isSpawningMount = false;

        public void equipCosmetic(Player player, String cosmeticId) {
                
                removeMount(player);

                
                if (player.isInsideVehicle()) {
                        player.getVehicle().remove();
                }

                org.bukkit.entity.LivingEntity mount = null;
                org.bukkit.Location loc = player.getLocation();
                isSpawningMount = true;

                try {
                        switch (cosmeticId) {
                                case "mounts.walking_horse":
                                        mount = (org.bukkit.entity.Horse) loc.getWorld().spawnEntity(loc,
                                                        org.bukkit.entity.EntityType.HORSE);
                                        ((org.bukkit.entity.Horse) mount).setStyle(org.bukkit.entity.Horse.Style.NONE);
                                        ((org.bukkit.entity.Horse) mount).setColor(org.bukkit.entity.Horse.Color.BROWN);
                                        ((org.bukkit.entity.Horse) mount)
                                                        .setVariant(org.bukkit.entity.Horse.Variant.HORSE);
                                        ((org.bukkit.entity.Horse) mount).setTamed(true);
                                        ((org.bukkit.entity.Horse) mount).getInventory()
                                                        .setSaddle(new ItemStack(Material.SADDLE));
                                        break;
                                case "mounts.racing_horse":
                                        mount = (org.bukkit.entity.Horse) loc.getWorld().spawnEntity(loc,
                                                        org.bukkit.entity.EntityType.HORSE);
                                        ((org.bukkit.entity.Horse) mount)
                                                        .setStyle(org.bukkit.entity.Horse.Style.WHITE_DOTS);
                                        ((org.bukkit.entity.Horse) mount).setColor(org.bukkit.entity.Horse.Color.BLACK);
                                        ((org.bukkit.entity.Horse) mount)
                                                        .setVariant(org.bukkit.entity.Horse.Variant.HORSE);
                                        ((org.bukkit.entity.Horse) mount).setTamed(true);
                                        ((org.bukkit.entity.Horse) mount).getInventory()
                                                        .setSaddle(new ItemStack(Material.SADDLE));
                                        ((org.bukkit.entity.Horse) mount).setJumpStrength(0.7);
                                        break;
                                case "mounts.donkey":
                                        mount = (org.bukkit.entity.Horse) loc.getWorld().spawnEntity(loc,
                                                        org.bukkit.entity.EntityType.HORSE);
                                        ((org.bukkit.entity.Horse) mount)
                                                        .setVariant(org.bukkit.entity.Horse.Variant.DONKEY);
                                        ((org.bukkit.entity.Horse) mount).setTamed(true);
                                        ((org.bukkit.entity.Horse) mount).getInventory()
                                                        .setSaddle(new ItemStack(Material.SADDLE));
                                        ((org.bukkit.entity.Horse) mount).setCarryingChest(true);
                                        break;
                                case "mounts.mule":
                                        mount = (org.bukkit.entity.Horse) loc.getWorld().spawnEntity(loc,
                                                        org.bukkit.entity.EntityType.HORSE);
                                        ((org.bukkit.entity.Horse) mount)
                                                        .setVariant(org.bukkit.entity.Horse.Variant.MULE);
                                        ((org.bukkit.entity.Horse) mount).setTamed(true);
                                        ((org.bukkit.entity.Horse) mount).getInventory()
                                                        .setSaddle(new ItemStack(Material.SADDLE));
                                        break;
                                case "mounts.skeleton_horse":
                                        mount = (org.bukkit.entity.Horse) loc.getWorld().spawnEntity(loc,
                                                        org.bukkit.entity.EntityType.HORSE);
                                        ((org.bukkit.entity.Horse) mount)
                                                        .setVariant(org.bukkit.entity.Horse.Variant.UNDEAD_HORSE);
                                        ((org.bukkit.entity.Horse) mount).setTamed(true);
                                        ((org.bukkit.entity.Horse) mount).getInventory()
                                                        .setSaddle(new ItemStack(Material.SADDLE));
                                        break;
                                case "mounts.zombie_horse":
                                        mount = (org.bukkit.entity.Horse) loc.getWorld().spawnEntity(loc,
                                                        org.bukkit.entity.EntityType.HORSE);
                                        ((org.bukkit.entity.Horse) mount)
                                                        .setVariant(org.bukkit.entity.Horse.Variant.UNDEAD_HORSE);
                                        ((org.bukkit.entity.Horse) mount).setTamed(true);
                                        ((org.bukkit.entity.Horse) mount).getInventory()
                                                        .setSaddle(new ItemStack(Material.SADDLE));
                                        break;
                                case "mounts.pig":
                                        mount = (org.bukkit.entity.Pig) loc.getWorld().spawnEntity(loc,
                                                        org.bukkit.entity.EntityType.PIG);
                                        ((org.bukkit.entity.Pig) mount).setSaddle(true);
                                        break;
                                case "mounts.cow":
                                        mount = (org.bukkit.entity.Cow) loc.getWorld().spawnEntity(loc,
                                                        org.bukkit.entity.EntityType.COW);
                                        break;
                                case "mounts.mooshroom":
                                        mount = (org.bukkit.entity.MushroomCow) loc.getWorld().spawnEntity(loc,
                                                        org.bukkit.entity.EntityType.MUSHROOM_COW);
                                        break;
                                case "mounts.sheep_white":
                                        mount = (org.bukkit.entity.Sheep) loc.getWorld().spawnEntity(loc,
                                                        org.bukkit.entity.EntityType.SHEEP);
                                        ((org.bukkit.entity.Sheep) mount).setColor(org.bukkit.DyeColor.WHITE);
                                        break;
                                case "mounts.sheep_pink":
                                        mount = (org.bukkit.entity.Sheep) loc.getWorld().spawnEntity(loc,
                                                        org.bukkit.entity.EntityType.SHEEP);
                                        ((org.bukkit.entity.Sheep) mount).setColor(org.bukkit.DyeColor.PINK);
                                        break;
                                case "mounts.wolf":
                                        mount = (org.bukkit.entity.Wolf) loc.getWorld().spawnEntity(loc,
                                                        org.bukkit.entity.EntityType.WOLF);
                                        ((org.bukkit.entity.Wolf) mount).setTamed(true);
                                        ((org.bukkit.entity.Wolf) mount).setOwner(player);
                                        break;
                                case "mounts.ocelot":
                                        mount = (org.bukkit.entity.Ocelot) loc.getWorld().spawnEntity(loc,
                                                        org.bukkit.entity.EntityType.OCELOT);
                                        ((org.bukkit.entity.Ocelot) mount)
                                                        .setCatType(org.bukkit.entity.Ocelot.Type.RED_CAT);
                                        ((org.bukkit.entity.Ocelot) mount).setTamed(true);
                                        ((org.bukkit.entity.Ocelot) mount).setOwner(player);
                                        break;
                                case "mounts.villager":
                                        mount = (org.bukkit.entity.Villager) loc.getWorld().spawnEntity(loc,
                                                        org.bukkit.entity.EntityType.VILLAGER);
                                        break;
                                case "mounts.bat":
                                        mount = (org.bukkit.entity.Bat) loc.getWorld().spawnEntity(loc,
                                                        org.bukkit.entity.EntityType.BAT);
                                        break;
                                case "mounts.squid":
                                        mount = (org.bukkit.entity.Squid) loc.getWorld().spawnEntity(loc,
                                                        org.bukkit.entity.EntityType.SQUID);
                                        break;
                                case "mounts.enderman":
                                        mount = (org.bukkit.entity.Enderman) loc.getWorld().spawnEntity(loc,
                                                        org.bukkit.entity.EntityType.ENDERMAN);
                                        break;
                                case "mounts.chicken":
                                        mount = (org.bukkit.entity.Chicken) loc.getWorld().spawnEntity(loc,
                                                        org.bukkit.entity.EntityType.CHICKEN);
                                        break;
                                case "mounts.rabbit":
                                        mount = (org.bukkit.entity.Rabbit) loc.getWorld().spawnEntity(loc,
                                                        org.bukkit.entity.EntityType.RABBIT);
                                        break;
                                case "mounts.iron_golem":
                                        mount = (org.bukkit.entity.IronGolem) loc.getWorld().spawnEntity(loc,
                                                        org.bukkit.entity.EntityType.IRON_GOLEM);
                                        break;
                                case "mounts.snow_golem":
                                        mount = (org.bukkit.entity.Snowman) loc.getWorld().spawnEntity(loc,
                                                        org.bukkit.entity.EntityType.SNOWMAN);
                                        break;
                        }

                        if (mount != null) {
                                mount.setMetadata("cosmetic_mount", new org.bukkit.metadata.FixedMetadataValue(
                                                com.blockrealm.lobby.LobbyPlugin.getInstance(), true));
                                mount.setPassenger(player);
                                activeMounts.put(player.getUniqueId(), mount); 
                                player.playSound(player.getLocation(), org.bukkit.Sound.HORSE_GALLOP, 1.0f, 1.0f);
                        }
                } finally {
                        isSpawningMount = false;
                }
        }

        public void validateEquippedCosmetics(Player player) {
                com.blockrealm.utilities.database.PlayerData data = com.blockrealm.lobby.LobbyPlugin.getInstance()
                                .getPlayerRepository()
                                .getPlayer(player.getUniqueId());
                if (data == null)
                        return;

                
                checkAndRemove(player, data.getCurrentHat(), "hats", "hats");
                checkAndRemove(player, data.getCurrentClothes(), "clothes", "clothes");

                
                validateCape(player, data.getCurrentCape());

                checkAndRemove(player, data.getCurrentMedal(), "medals", "medals");
                checkAndRemove(player, data.getCurrentParticle(), "particles", "particles");

                
                checkAndRemove(player, data.getCurrentPet(), "pets", "pets");
                checkAndRemove(player, data.getCurrentPet(), "companions", "pets");

                checkAndRemove(player, data.getCurrentMiniature(), "miniatures", "miniatures");
                checkAndRemove(player, data.getCurrentMorph(), "morphs", "morphs");
        }

        private void validateCape(Player player, String capeId) {
                if (capeId == null || capeId.isEmpty())
                        return;

                com.blockrealm.utilities.utils.Group group = com.blockrealm.utilities.utils.Group.ASTRONAUTA; 
                
                String permission = "cosmetics.capes." + capeId;

                boolean hasAccess = false;

                
                if (player.hasPermission(permission)) {
                        hasAccess = true;
                }

                
                if (!hasAccess) {
                        com.blockrealm.utilities.database.PlayerData data = com.blockrealm.lobby.LobbyPlugin
                                        .getInstance()
                                        .getPlayerRepository().getPlayer(player.getUniqueId());
                        com.blockrealm.utilities.utils.Group playerGroup = (data != null) ? data.getGroup()
                                        : com.blockrealm.utilities.utils.Group.MEMBRO;

                        if (playerGroup.ordinal() <= group.ordinal()) {
                                hasAccess = true;
                        }
                }

                if (!hasAccess) {
                        unequipCape(player);
                }
        }

        private void checkAndRemove(Player player, String currentId, String listKey, String unequipCategory) {
                if (currentId == null || currentId.isEmpty())
                        return;

                java.util.Collection<CosmeticDefinition> defs = getDefinitions(listKey);
                if (defs == null)
                        return;

                boolean found = false;
                boolean hasAccess = false;

                for (CosmeticDefinition def : defs) {
                        boolean match = false;

                        
                        if (listKey.contains("hats") && def.wearTexture != null) {
                                
                                if (currentId.equals(def.wearTexture)) {
                                        match = true;
                                }
                        } else if (listKey.contains("miniatures") && def.texture != null) {
                                
                                if (currentId.equals(def.texture)) {
                                        match = true;
                                }
                        } else if (listKey.contains("clothes") && def.color != null) {
                                
                                if (currentId.equalsIgnoreCase("RAINBOW") && def.color.equals(org.bukkit.Color.WHITE)
                                                && def.name.contains("rainbow")) {
                                        match = true;
                                } else {
                                        try {
                                                int rgb = Integer.parseInt(currentId);
                                                if (def.color.asRGB() == rgb) {
                                                        match = true;
                                                }
                                        } catch (NumberFormatException ignored) {
                                        }
                                }
                        } else if (listKey.contains("particles")) {
                                
                                if (def.name.equals(currentId)) {
                                        match = true;
                                }
                        } else {
                                
                                if (def.permission != null && def.permission.equals(currentId)) {
                                        match = true;
                                }
                        }

                        if (match) {
                                found = true;

                                
                                if (player.hasPermission(def.permission)) {
                                        hasAccess = true;
                                }

                                
                                if (!hasAccess && def.group != null) {
                                        com.blockrealm.utilities.database.PlayerData pd = com.blockrealm.lobby.LobbyPlugin
                                                        .getInstance()
                                                        .getPlayerRepository().getPlayer(player.getUniqueId());
                                        if (pd != null && pd.getGroup() != null) {
                                                if (pd.getGroup().ordinal() <= def.group.ordinal()) {
                                                        hasAccess = true;
                                                }
                                        }
                                }

                                
                                if ((def.permission == null || def.permission.isEmpty()) && def.group == null)
                                        hasAccess = true;

                                break;
                        }
                }

                if (found && !hasAccess) {
                        if (unequipCategory.equals("capes"))
                                unequipCape(player, true);
                        else
                                unequipCosmetic(player, unequipCategory, true);
                }
        }
}

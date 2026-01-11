package com.blockrealm.utilities.utils;

import org.bukkit.ChatColor;

public enum Group {

    CEO("CEO", "⚡", ChatColor.LIGHT_PURPLE),
    ADMIN("Admin", "✦", ChatColor.RED),
    MODERADOR("Moderador", "✧", ChatColor.DARK_GREEN),
    AJUDANTE("Ajudante", "✩", ChatColor.YELLOW),

    INFLUENCER("Influencer", "✪", ChatColor.RED),

    ASTRONAUTA("Astronauta", "✈", ChatColor.GOLD),
    COMANDANTE("Comandante", "⚔", ChatColor.AQUA),
    GALACTICO("Galáctico", "⚛", ChatColor.GREEN),

    MEMBRO("Membro", "", ChatColor.GRAY);

    private final String name;
    private final String tag;
    private final ChatColor color;

    Group(String name, String tag, ChatColor color) {
        this.name = name;
        this.tag = tag;
        this.color = color;
    }

    public String getName() {
        return name;
    }

    public String getTag() {
        return tag;
    }

    public ChatColor getColor() {
        return color;
    }

    public String getFormattedTag() {
        if (this == MEMBRO)
            return color.toString();
        return color + tag;
    }
}

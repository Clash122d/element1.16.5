// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.enums;

import org.bukkit.ChatColor;

public enum EnglishChatColor
{
    AQUA("AQUA", 0, ChatColor.AQUA), 
    BLACK("BLACK", 1, ChatColor.BLACK), 
    BLUE("BLUE", 2, ChatColor.BLUE), 
    DARKAQUA("DARKAQUA", 3, ChatColor.DARK_AQUA), 
    DARKBLUE("DARKBLUE", 4, ChatColor.DARK_BLUE), 
    DARKGRAY("DARKGRAY", 5, ChatColor.DARK_GRAY), 
    DARKGREEN("DARKGREEN", 6, ChatColor.DARK_GREEN), 
    DARKPURPLE("DARKPURPLE", 7, ChatColor.DARK_PURPLE), 
    DARKRED("DARKRED", 8, ChatColor.DARK_RED), 
    GOLD("GOLD", 9, ChatColor.GOLD), 
    GRAY("GRAY", 10, ChatColor.GRAY), 
    GREEN("GREEN", 11, ChatColor.GREEN), 
    LIGHTPURPLE("LIGHTPURPLE", 12, ChatColor.LIGHT_PURPLE), 
    RED("RED", 13, ChatColor.RED), 
    YELLOW("YELLOW", 14, ChatColor.YELLOW), 
    WHITE("WHITE", 15, ChatColor.WHITE);
    
    private final ChatColor color;
    
    private EnglishChatColor(final String name, final int ordinal, final ChatColor color) {
        this.color = color;
    }
    
    public String getText() {
        return this.name();
    }
    
    public ChatColor getColor() {
        return this.color;
    }
    
    public static String getAllColors() {
        String buffer = "";
        EnglishChatColor[] values;
        for (int length = (values = values()).length, i = 0; i < length; ++i) {
            final EnglishChatColor c = values[i];
            buffer = String.valueOf(buffer) + c.getColor() + c.getText() + " ";
        }
        return buffer;
    }
    
    public static EnglishChatColor fromString(final String text) {
        if (text != null) {
            EnglishChatColor[] values;
            for (int length = (values = values()).length, i = 0; i < length; ++i) {
                final EnglishChatColor c = values[i];
                if (text.equalsIgnoreCase(c.name())) {
                    return c;
                }
            }
        }
        return null;
    }
    
    public static boolean isValidAliasColor(final String aliasColor) {
        return fromString(aliasColor) != null;
    }
}

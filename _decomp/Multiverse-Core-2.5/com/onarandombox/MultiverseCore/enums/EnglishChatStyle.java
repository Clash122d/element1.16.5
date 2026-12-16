// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.enums;

import org.bukkit.ChatColor;

public enum EnglishChatStyle
{
    NORMAL("NORMAL", 0, (ChatColor)null), 
    MAGIC("MAGIC", 1, ChatColor.MAGIC), 
    BOLD("BOLD", 2, ChatColor.BOLD), 
    STRIKETHROUGH("STRIKETHROUGH", 3, ChatColor.STRIKETHROUGH), 
    UNDERLINE("UNDERLINE", 4, ChatColor.UNDERLINE), 
    ITALIC("ITALIC", 5, ChatColor.ITALIC);
    
    private final ChatColor color;
    
    private EnglishChatStyle(final String name, final int ordinal, final ChatColor color) {
        this.color = color;
    }
    
    public ChatColor getColor() {
        return this.color;
    }
    
    public static EnglishChatStyle fromString(final String text) {
        if (text != null) {
            EnglishChatStyle[] values;
            for (int length = (values = values()).length, i = 0; i < length; ++i) {
                final EnglishChatStyle c = values[i];
                if (text.equalsIgnoreCase(c.name())) {
                    return c;
                }
            }
        }
        return null;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.chat.parts;

import org.bukkit.ChatColor;

public enum Style
{
    BOLD(ChatColor.BOLD, "bold"), 
    ITALIC(ChatColor.ITALIC, "italic"), 
    UNDERLINE(ChatColor.UNDERLINE, "underlined"), 
    STRIKETHROUGH(ChatColor.STRIKETHROUGH, "strikethrough"), 
    MAGIC(ChatColor.MAGIC, "obfuscated");
    
    private ChatColor bukkit;
    private String name;
    
    private Style(final ChatColor bukkit, final String name) {
        this.bukkit = bukkit;
        this.name = name;
    }
    
    public ChatColor getBukkitStyle() {
        return this.bukkit;
    }
    
    public String getName() {
        return this.name;
    }
}

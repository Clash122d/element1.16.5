// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.format;

import net.md_5.bungee.api.ChatColor;

public class ColorScheme
{
    public static final ChatColor PRIMARY;
    public static final ChatColor PRIMARY_DARK;
    public static final ChatColor SECONDARY;
    public static final String SECONDARY_BOLD;
    public static final ChatColor SECONDARY_DARK;
    public static final String ERROR;
    
    static {
        PRIMARY = ChatColor.AQUA;
        PRIMARY_DARK = ChatColor.DARK_AQUA;
        SECONDARY = ChatColor.WHITE;
        SECONDARY_BOLD = "" + ColorScheme.SECONDARY + ChatColor.BOLD;
        SECONDARY_DARK = ChatColor.GRAY;
        ERROR = "" + ChatColor.RED;
    }
}

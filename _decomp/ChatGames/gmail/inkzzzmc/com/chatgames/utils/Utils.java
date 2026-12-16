// 
// Decompiled by Procyon v0.6.0
// 

package gmail.inkzzzmc.com.chatgames.utils;

import org.bukkit.ChatColor;

public class Utils
{
    public static String color(final String s) {
        return ChatColor.translateAlternateColorCodes('&', s);
    }
    
    public static Integer getNumber(final String s) {
        try {
            return Integer.parseInt(s);
        }
        catch (final NumberFormatException e) {
            return null;
        }
    }
}

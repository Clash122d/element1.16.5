// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.adapter.comp;

import org.bukkit.ChatColor;
import me.yic.xconomy.utils.RGBColor;

public class CChat
{
    public static String translateAlternateColorCodes(final Character cha, final String str) {
        return ChatColor.translateAlternateColorCodes((char)cha, RGBColor.translateHexColorCodes(str));
    }
}

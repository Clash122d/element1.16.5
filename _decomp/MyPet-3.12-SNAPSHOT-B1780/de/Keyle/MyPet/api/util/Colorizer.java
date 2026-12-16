// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util;

import java.util.HashMap;
import java.util.Iterator;
import org.bukkit.ChatColor;
import java.util.Map;

public class Colorizer
{
    private static Map<String, String> colorCodes;
    
    public static String setColors(String text) {
        for (final String color : Colorizer.colorCodes.keySet()) {
            text = text.replaceAll("(?i)<" + color + ">", '§' + Colorizer.colorCodes.get(color));
        }
        text = text.replaceAll("(?i)<([0-9a-fk-or])>", "§$1");
        text = ChatColor.translateAlternateColorCodes('&', text);
        return text;
    }
    
    public static String stripColors(String text) {
        for (final String color : Colorizer.colorCodes.keySet()) {
            text = text.replaceAll("(?i)<" + color + ">", "");
        }
        text = text.replaceAll("(?i)<[0-9a-fk-or]>", "");
        text = ChatColor.stripColor(text);
        return text;
    }
    
    static {
        Colorizer.colorCodes = new HashMap<String, String>();
        for (final ChatColor color : ChatColor.values()) {
            Colorizer.colorCodes.put(color.name().replace("_", ""), String.valueOf(color.getChar()));
            Colorizer.colorCodes.put(color.name(), String.valueOf(color.getChar()));
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package a4.papers.chatfilter.chatfilter;

import java.util.regex.Matcher;
import org.bukkit.ChatColor;
import java.util.regex.Pattern;
import org.bukkit.Bukkit;

public class Manager
{
    ChatFilter chatFilter;
    public static final char COLOR_CHAR = '§';
    
    public Manager(final ChatFilter instance) {
        this.chatFilter = instance;
    }
    
    public boolean supported(final String string) {
        boolean statement = false;
        final String lowerCase = string.toLowerCase();
        switch (lowerCase) {
            case "hex": {
                statement = (Integer.parseInt(Bukkit.getBukkitVersion().split("[.\\-]")[1]) >= 16);
                break;
            }
            case "text-component": {
                statement = (Integer.parseInt(Bukkit.getBukkitVersion().split("[.\\-]")[1]) >= 12);
                break;
            }
        }
        return statement;
    }
    
    public static String colorStringHex(final String msg) {
        final Pattern hexPattern = Pattern.compile("&#([A-Fa-f0-9]{6})");
        final Matcher matcher = hexPattern.matcher(msg);
        final StringBuffer buffer = new StringBuffer(msg.length() + 32);
        while (matcher.find()) {
            final String group = matcher.group(1);
            matcher.appendReplacement(buffer, "§x§" + group.charAt(0) + '§' + group.charAt(1) + '§' + group.charAt(2) + '§' + group.charAt(3) + '§' + group.charAt(4) + '§' + group.charAt(5));
        }
        return ChatColor.translateAlternateColorCodes('&', matcher.appendTail(buffer).toString());
    }
}

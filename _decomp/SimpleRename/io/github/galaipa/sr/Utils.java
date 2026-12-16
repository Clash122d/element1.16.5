// 
// Decompiled by Procyon v0.6.0
// 

package io.github.galaipa.sr;

import java.util.ArrayList;
import java.util.Iterator;
import org.bukkit.Material;
import java.util.List;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import org.bukkit.ChatColor;

public class Utils
{
    static final String COLOR_CODE_REGEX = ".*[§&][0-9a-f-A-F].*";
    static final String FORMAT_CODE_REGEX = ".*[§&][l-rL-R].*";
    static final String MAGIC_CODE_REGEX = ".*[§&][kK].*";
    static final String ALL_CODE_REGEX = "[§&][0-9a-f-A-Fk-rK-R]";
    
    public static String removeColorCodes(final String string) {
        return ChatColor.stripColor(string).replaceAll("[§&][0-9a-f-A-Fk-rK-R]", "");
    }
    
    public static String formatString(final String string, final boolean overrideDefaultFormat) {
        if (!overrideDefaultFormat || string.startsWith("&r")) {
            return ChatColor.translateAlternateColorCodes('&', string);
        }
        return ChatColor.translateAlternateColorCodes('&', "&r" + string);
    }
    
    public static boolean checkPermissions(final String perm, final Player p, final ItemStack item) {
        if (perm == null) {
            return true;
        }
        if (p.hasPermission(perm)) {
            return true;
        }
        try {
            return p.hasPermission(perm + "." + item.getType().toString());
        }
        catch (final Exception e) {
            return false;
        }
    }
    
    public static boolean checkName(final List<String> blackList, final String message) {
        final List<String> blackListLowerCase = listToLowerCase(blackList);
        for (String word : message.split(" ")) {
            word = word.toLowerCase();
            word = ChatColor.stripColor(word);
            word = word.replaceAll("[^a-zA-Z0-9]+", "");
            if (blackListLowerCase.contains(word)) {
                return false;
            }
        }
        return true;
    }
    
    public static boolean checkItem(final List<String> blackList, final Player p, final ItemStack item) {
        if (p.hasPermission("sr.blacklist")) {
            return true;
        }
        if (p.hasPermission("sr.blacklist." + item.getType().toString())) {
            return true;
        }
        for (final String material : blackList) {
            if (Material.matchMaterial(material) == item.getType()) {
                return false;
            }
        }
        return true;
    }
    
    public static List<String> listToLowerCase(final List<String> list) {
        final List<String> newList = new ArrayList<String>();
        for (final String s : list) {
            newList.add(s.toLowerCase());
        }
        return newList;
    }
    
    public static String extractArgs(final int nondik, final String[] args) {
        final StringBuilder sb = new StringBuilder();
        for (int i = nondik; i < args.length; ++i) {
            sb.append(args[i]).append(" ");
        }
        String allArgs = sb.toString().trim();
        allArgs = allArgs.replace("[<3]", "\u2764");
        allArgs = allArgs.replace("[ARROW]", "\u279c");
        allArgs = allArgs.replace("[TICK]", "\u2714");
        allArgs = allArgs.replace("[X]", "\u2716");
        allArgs = allArgs.replace("[STAR]", "\u2605");
        allArgs = allArgs.replace("[POINT]", "\u25cf");
        allArgs = allArgs.replace("[FLOWER]", "\u273f");
        allArgs = allArgs.replace("[XD]", "\u263b");
        allArgs = allArgs.replace("[DANGER]", "\u26a0");
        allArgs = allArgs.replace("[MAIL]", "\u2709");
        allArgs = allArgs.replace("[ARROW2]", "\u27a4");
        allArgs = allArgs.replace("[ROUND_STAR]", "\u2730");
        allArgs = allArgs.replace("[SUIT]", "\u2666");
        allArgs = allArgs.replace("[+]", "\u2726");
        allArgs = allArgs.replace("[CIRCLE]", "\u25cf");
        allArgs = allArgs.replace("[SUN]", "\u2739");
        return allArgs;
    }
    
    protected static void setXP(final Player p, final int amount) {
        p.setExp(0.0f);
        p.setLevel(0);
        p.setTotalExperience(0);
        p.giveExp(amount);
        if (calcXPLevels(p.getLevel() + 1) == p.getTotalExperience()) {
            p.setLevel(p.getLevel() + 1);
            p.setExp(0.0f);
        }
    }
    
    protected static int calcXPLevels(final int levels) {
        int xp = 0;
        for (int i = 1; i <= levels; ++i) {
            if (i <= 16) {
                xp += 17;
            }
            else if (i > 16 && i <= 31) {
                xp += (i - 16) * 3 + 17;
            }
            else if (i > 31) {
                xp += (i - 31) * 7 + 62;
            }
        }
        return xp;
    }
    
    public static boolean isInt(final String s) {
        try {
            Integer.parseInt(s);
        }
        catch (final NumberFormatException nfe) {
            return false;
        }
        return true;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.util;

import me.realized.duels.util.reflect.ReflectionUtil;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.StringUtils;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import java.util.List;
import java.util.TreeMap;
import java.util.regex.Pattern;

public final class StringUtil
{
    private static final Pattern ALPHANUMERIC;
    private static final TreeMap<Integer, String> ROMAN_NUMERALS;
    private static final boolean COMMONS_LANG3;
    
    private StringUtil() {
    }
    
    public static String toRoman(final int number) {
        if (number <= 0) {
            return String.valueOf(number);
        }
        final int key = StringUtil.ROMAN_NUMERALS.floorKey(number);
        if (number == key) {
            return StringUtil.ROMAN_NUMERALS.get(number);
        }
        return (String)StringUtil.ROMAN_NUMERALS.get(key) + toRoman(number - key);
    }
    
    public static String fromList(final List<?> list) {
        final StringBuilder builder = new StringBuilder();
        if (list != null && !list.isEmpty()) {
            for (int i = 0; i < list.size(); ++i) {
                builder.append(list.get(i).toString()).append((i + 1 != list.size()) ? "\n" : "");
            }
        }
        return builder.toString();
    }
    
    public static String parse(final Location location) {
        return "(" + location.getBlockX() + ", " + location.getBlockY() + ", " + location.getBlockZ();
    }
    
    public static String color(final String input) {
        return ChatColor.translateAlternateColorCodes('&', input);
    }
    
    public static List<String> color(final List<String> input) {
        input.replaceAll(s -> {
            s = color(s);
            return;
        });
        return input;
    }
    
    public static boolean isAlphanumeric(final String input) {
        return StringUtil.ALPHANUMERIC.matcher(input.replace(" ", "")).matches();
    }
    
    public static String join(final Object[] array, final String separator, final int startIndex, final int endIndex) {
        if (StringUtil.COMMONS_LANG3) {
            return StringUtils.join(array, separator, startIndex, endIndex);
        }
        return org.apache.commons.lang.StringUtils.join(array, separator, startIndex, endIndex);
    }
    
    public static String join(final Collection<?> collection, final String separator) {
        if (StringUtil.COMMONS_LANG3) {
            return StringUtils.join((Iterable)collection, separator);
        }
        return org.apache.commons.lang.StringUtils.join((Collection)collection, separator);
    }
    
    public static String capitalize(final String s) {
        if (StringUtil.COMMONS_LANG3) {
            return StringUtils.capitalize(s);
        }
        return org.apache.commons.lang.StringUtils.capitalize(s);
    }
    
    public static boolean containsIgnoreCase(final String str, final String searchStr) {
        if (StringUtil.COMMONS_LANG3) {
            return StringUtils.containsIgnoreCase((CharSequence)str, (CharSequence)searchStr);
        }
        return org.apache.commons.lang.StringUtils.containsIgnoreCase(str, searchStr);
    }
    
    static {
        ALPHANUMERIC = Pattern.compile("^[a-zA-Z0-9_]+$");
        (ROMAN_NUMERALS = new TreeMap<Integer, String>()).put(1000, "M");
        StringUtil.ROMAN_NUMERALS.put(900, "CM");
        StringUtil.ROMAN_NUMERALS.put(500, "D");
        StringUtil.ROMAN_NUMERALS.put(400, "CD");
        StringUtil.ROMAN_NUMERALS.put(100, "C");
        StringUtil.ROMAN_NUMERALS.put(90, "XC");
        StringUtil.ROMAN_NUMERALS.put(50, "L");
        StringUtil.ROMAN_NUMERALS.put(40, "XL");
        StringUtil.ROMAN_NUMERALS.put(10, "X");
        StringUtil.ROMAN_NUMERALS.put(9, "IX");
        StringUtil.ROMAN_NUMERALS.put(5, "V");
        StringUtil.ROMAN_NUMERALS.put(4, "IV");
        StringUtil.ROMAN_NUMERALS.put(1, "I");
        COMMONS_LANG3 = (ReflectionUtil.getClassUnsafe(" org.apache.commons.lang3.StringUtils") != null);
    }
}

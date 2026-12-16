// 
// Decompiled by Procyon v0.6.0
// 

package ru.abstractcoder.abstractcooldown.util;

import java.util.Arrays;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.List;
import java.util.Collection;
import org.bukkit.ChatColor;

public final class ColorUtils
{
    private ColorUtils() {
    }
    
    public static String color(final String s) {
        return ChatColor.translateAlternateColorCodes('&', s);
    }
    
    public static List<String> color(final Collection<String> strings) {
        return strings.stream().map((Function<? super String, ?>)ColorUtils::color).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
    
    public static String[] color(final String[] strings) {
        return Arrays.stream(strings).map((Function<? super String, ?>)ColorUtils::color).toArray(String[]::new);
    }
}

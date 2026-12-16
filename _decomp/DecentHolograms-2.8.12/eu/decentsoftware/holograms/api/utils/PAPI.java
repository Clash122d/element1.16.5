// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.utils;

import lombok.Generated;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.List;
import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;

public final class PAPI
{
    public static boolean isAvailable() {
        return Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI");
    }
    
    public static String setPlaceholders(final Player player, final String string) {
        if (isAvailable()) {
            return PlaceholderAPI.setPlaceholders(player, string);
        }
        return string;
    }
    
    public static List<String> setPlaceholders(final Player player, final List<String> stringList) {
        if (isAvailable()) {
            return stringList.stream().map(s -> setPlaceholders(player, s)).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
        }
        return stringList;
    }
    
    public static boolean containsPlaceholders(final String string) {
        return isAvailable() && PlaceholderAPI.containsPlaceholders(string);
    }
    
    @Generated
    private PAPI() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}

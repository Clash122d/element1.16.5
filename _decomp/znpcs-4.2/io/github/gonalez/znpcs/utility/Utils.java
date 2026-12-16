// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.utility;

import org.apache.commons.lang.math.NumberUtils;
import java.lang.reflect.InvocationTargetException;
import io.github.gonalez.znpcs.cache.CacheRegistry;
import java.lang.reflect.Method;
import io.github.gonalez.znpcs.user.ZUser;
import java.lang.reflect.Field;
import java.util.concurrent.ThreadLocalRandom;
import io.github.gonalez.znpcs.configuration.ConfigurationConstants;
import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.entity.Player;
import org.bukkit.ChatColor;
import org.bukkit.Bukkit;

public final class Utils
{
    public static final int BUKKIT_VERSION;
    public static final long SECOND_INTERVAL_NANOS = 1000000000L;
    public static boolean PLACEHOLDER_SUPPORT;
    
    public static boolean versionNewer(final int version) {
        return Utils.BUKKIT_VERSION >= version;
    }
    
    public static String getBukkitPackage() {
        return Bukkit.getServer().getClass().getPackage().getName().split("\\.")[3];
    }
    
    public static String getFormattedBukkitPackage() {
        final String version = getBukkitPackage().replace("v", "").replace("R", "");
        return version.substring(2, version.length() - 2);
    }
    
    public static String toColor(final String string) {
        return ChatColor.translateAlternateColorCodes('&', string);
    }
    
    public static String getWithPlaceholders(final String string, final Player player) {
        return PlaceholderAPI.setPlaceholders(player, string).replace(ConfigurationConstants.SPACE_SYMBOL, " ");
    }
    
    public static String randomString(final int length) {
        final StringBuilder stringBuilder = new StringBuilder();
        for (int index = 0; index < length; ++index) {
            stringBuilder.append(ThreadLocalRandom.current().nextInt(0, 9));
        }
        return stringBuilder.toString();
    }
    
    public static void sendTitle(final Player player, final String title, final String subTitle) {
        player.sendTitle(toColor(title), toColor(subTitle));
    }
    
    public static void setValue(final Object fieldInstance, final String fieldName, final Object value) throws NoSuchFieldException, IllegalAccessException {
        final Field f = fieldInstance.getClass().getDeclaredField(fieldName);
        f.setAccessible(true);
        f.set(fieldInstance, value);
    }
    
    public static void setValue(final Object fieldInstance, final Object value, final Class<?> expectedType) throws NoSuchFieldException, IllegalAccessException {
        for (final Field field : fieldInstance.getClass().getDeclaredFields()) {
            if (field.getType() == expectedType) {
                setValue(fieldInstance, field.getName(), value);
            }
        }
    }
    
    public static Object getValue(final Object instance, final String fieldName) throws NoSuchFieldException, IllegalAccessException {
        final Field f = instance.getClass().getDeclaredField(fieldName);
        f.setAccessible(true);
        return f.get(instance);
    }
    
    public static void sendPackets(final ZUser user, final Object... packets) {
        try {
            for (final Object packet : packets) {
                if (packet != null) {
                    CacheRegistry.SEND_PACKET_METHOD.load().invoke(user.getPlayerConnection(), packet);
                }
            }
        }
        catch (final IllegalAccessException | InvocationTargetException e) {
            e.printStackTrace();
        }
    }
    
    static {
        Utils.PLACEHOLDER_SUPPORT = Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI");
        BUKKIT_VERSION = NumberUtils.toInt(getFormattedBukkitPackage());
    }
}

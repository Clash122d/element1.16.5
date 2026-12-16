// 
// Decompiled by Procyon v0.6.0
// 

package com.dbsoftwares.djp.spigot.utils;

import java.util.stream.Stream;
import java.util.function.Function;
import java.util.Arrays;
import net.md_5.bungee.api.chat.TextComponent;
import java.util.concurrent.atomic.AtomicInteger;
import net.md_5.bungee.api.chat.BaseComponent;
import java.util.List;
import me.clip.placeholderapi.PlaceholderAPI;
import net.md_5.bungee.api.ChatColor;
import org.bukkit.OfflinePlayer;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.CompletableFuture;
import org.bukkit.Bukkit;
import java.util.UUID;
import org.bukkit.inventory.meta.FireworkMeta;
import org.bukkit.Color;
import org.bukkit.FireworkEffect;
import org.bukkit.entity.Firework;
import org.bukkit.Location;
import java.util.Iterator;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.plugin.Plugin;
import com.dbsoftwares.djp.spigot.DonatorJoinPlus;
import org.bukkit.entity.Player;

public class SpigotUtils
{
    public static final String USER_KEY = "DJP_USER";
    
    private SpigotUtils() {
    }
    
    public static void setMetaData(final Player player, final String key, final Object value) {
        player.removeMetadata(key, (Plugin)DonatorJoinPlus.i());
        player.setMetadata(key, (MetadataValue)new FixedMetadataValue((Plugin)DonatorJoinPlus.i(), value));
    }
    
    public static Object getMetaData(final Player player, final String key) {
        return getMetaData(player, key, null);
    }
    
    public static Object getMetaData(final Player player, final String key, final Object defaultValue) {
        if (player == null) {
            return null;
        }
        for (final MetadataValue meta : player.getMetadata(key)) {
            if (meta.getOwningPlugin().getName().equalsIgnoreCase(DonatorJoinPlus.i().getName())) {
                return meta.value();
            }
        }
        return defaultValue;
    }
    
    public static boolean isVanished(final Player player) {
        for (final MetadataValue meta : player.getMetadata("vanished")) {
            if (meta.asBoolean()) {
                return true;
            }
        }
        return false;
    }
    
    public static void spawnFirework(final Location loc) {
        final Firework firework = (Firework)loc.getWorld().spawn(loc, (Class)Firework.class);
        final FireworkMeta fireworkmeta = firework.getFireworkMeta();
        final FireworkEffect.Builder builder = FireworkEffect.builder().withTrail().withFlicker().withFade(Color.GREEN).withColor(Color.WHITE).withColor(Color.YELLOW).withColor(Color.BLUE).withColor(Color.FUCHSIA).withColor(Color.PURPLE).withColor(Color.MAROON).withColor(Color.LIME).withColor(Color.ORANGE).with(FireworkEffect.Type.BALL_LARGE);
        fireworkmeta.addEffect(builder.build());
        fireworkmeta.setPower(1);
        firework.setFireworkMeta(fireworkmeta);
    }
    
    public static boolean contains(final String[] groups, final String group) {
        for (final String g : groups) {
            if (g.equalsIgnoreCase(group)) {
                return true;
            }
        }
        return false;
    }
    
    public static UUID getUuid(final String name) {
        final CompletableFuture<UUID> future = CompletableFuture.supplyAsync(() -> {
            OfflinePlayer player = (OfflinePlayer)Bukkit.getPlayer(name);
            if (player == null) {
                player = Bukkit.getOfflinePlayer(name);
            }
            return (player == null || !player.hasPlayedBefore()) ? null : player.getUniqueId();
        });
        try {
            return future.get();
        }
        catch (final InterruptedException | ExecutionException e) {
            return null;
        }
    }
    
    public static String c(final String s) {
        if (ReflectionUtils.getNumericVersion() > 160) {
            return applyColor(s);
        }
        return ChatColor.translateAlternateColorCodes('&', s);
    }
    
    private static String applyColor(final String message) {
        return ChatColor.translateAlternateColorCodes('&', message);
    }
    
    public static String formatString(final Player p, String str) {
        if (str == null || str.isEmpty()) {
            return "";
        }
        str = str.replace("%player%", p.getName());
        str = str.replace("{player}", p.getName());
        str = c(str);
        if (Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI")) {
            str = PlaceholderAPI.setPlaceholders((OfflinePlayer)p, str);
        }
        return str;
    }
    
    public static BaseComponent[] format(final Player player, final List<String> messages) {
        final AtomicInteger count = new AtomicInteger();
        return messages.stream().map(message -> {
            if (count.incrementAndGet() >= messages.size()) {
                return c(formatString(player, message));
            }
            else {
                return c(formatString(player, message));
            }
        }).map(message -> new BaseComponent[] { (BaseComponent)new TextComponent(message) }).flatMap((Function<? super Object, ? extends Stream<?>>)Arrays::stream).toArray(BaseComponent[]::new);
    }
}

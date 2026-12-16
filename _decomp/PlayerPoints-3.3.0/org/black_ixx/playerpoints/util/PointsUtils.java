// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.util;

import java.util.TreeMap;
import org.bukkit.metadata.MetadataValue;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.List;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.CommandContext;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import java.util.Collections;
import org.black_ixx.playerpoints.manager.DataManager;
import org.black_ixx.playerpoints.PlayerPoints;
import org.bukkit.Bukkit;
import java.util.UUID;
import org.black_ixx.playerpoints.models.Tuple;
import java.util.function.Consumer;
import java.text.DecimalFormatSymbols;
import java.text.DecimalFormat;
import org.black_ixx.playerpoints.manager.LocaleManager;
import org.black_ixx.playerpoints.libs.rosegarden.RosePlugin;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.NavigableMap;
import java.text.NumberFormat;

public final class PointsUtils
{
    private static NumberFormat formatter;
    private static String decimal;
    private static final NavigableMap<Long, String> suffixes;
    
    public static String formatPoints(final long points) {
        if (PointsUtils.formatter != null) {
            return PointsUtils.formatter.format(points);
        }
        return String.valueOf(points);
    }
    
    public static char getDecimalSeparator() {
        if (PointsUtils.decimal == null || PointsUtils.decimal.trim().isEmpty()) {
            return '.';
        }
        return PointsUtils.decimal.charAt(0);
    }
    
    public static String formatPointsShorthand(final long points) {
        if (points == Long.MIN_VALUE) {
            return formatPointsShorthand(-9223372036854775807L);
        }
        if (points < 0L) {
            return "-" + formatPointsShorthand(-points);
        }
        if (points < 1000L) {
            return Long.toString(points);
        }
        final Map.Entry<Long, String> entry = PointsUtils.suffixes.floorEntry(points);
        final Long divideBy = entry.getKey();
        final String suffix = entry.getValue();
        final long truncated = points / (divideBy / 10L);
        return (truncated / 10.0 + suffix).replaceFirst(Pattern.quote("."), getDecimalSeparator() + "");
    }
    
    public static void setCachedValues(final RosePlugin rosePlugin) {
        final LocaleManager localeManager = rosePlugin.getManager(LocaleManager.class);
        final String separator = localeManager.getLocaleMessage("currency-separator");
        final DecimalFormat decimalFormat = new DecimalFormat();
        final DecimalFormatSymbols symbols = decimalFormat.getDecimalFormatSymbols();
        if (!separator.isEmpty()) {
            symbols.setGroupingSeparator(separator.charAt(0));
            decimalFormat.setGroupingUsed(true);
            decimalFormat.setGroupingSize(3);
            decimalFormat.setDecimalFormatSymbols(symbols);
            PointsUtils.formatter = decimalFormat;
        }
        else {
            PointsUtils.formatter = null;
        }
        PointsUtils.suffixes.clear();
        PointsUtils.suffixes.put(1000L, localeManager.getLocaleMessage("number-abbreviation-thousands"));
        PointsUtils.suffixes.put(1000000L, localeManager.getLocaleMessage("number-abbreviation-millions"));
        PointsUtils.suffixes.put(1000000000L, localeManager.getLocaleMessage("number-abbreviation-billions"));
        PointsUtils.decimal = localeManager.getLocaleMessage("currency-decimal");
    }
    
    public static void getPlayerByName(final String name, final Consumer<Tuple<UUID, String>> callback) {
        final Player player = Bukkit.getPlayer(name);
        if (player != null) {
            callback.accept(new Tuple<UUID, String>(player.getUniqueId(), player.getName()));
            return;
        }
        final PlayerPoints plugin = PlayerPoints.getInstance();
        final DataManager dataManager = plugin.getManager(DataManager.class);
        plugin.getScheduler().runTaskAsync(() -> {
            final UUID uuid = plugin.getManager(DataManager.class).lookupCachedUUID(name);
            if (uuid != null) {
                final Tuple<UUID, String> tuple = new Tuple<UUID, String>(uuid, name);
                plugin.getScheduler().runTask(() -> callback.accept(tuple));
            }
            else {
                final OfflinePlayer offlinePlayer = Bukkit.getOfflinePlayer(name);
                if (offlinePlayer.getName() != null && offlinePlayer.hasPlayedBefore()) {
                    final Tuple<UUID, String> tuple2 = new Tuple<UUID, String>(offlinePlayer.getUniqueId(), offlinePlayer.getName());
                    final Tuple<UUID, String> tuple;
                    plugin.getScheduler().runTask(() -> callback.accept(tuple));
                    dataManager.updateCachedUsernames(Collections.singletonMap(tuple2.getFirst(), tuple2.getSecond()));
                }
                else {
                    plugin.getScheduler().runTask(() -> callback.accept(null));
                }
            }
        });
    }
    
    public static Tuple<UUID, String> getPlayerByName(final String name) {
        final Player player = Bukkit.getPlayer(name);
        if (player != null) {
            return new Tuple<UUID, String>(player.getUniqueId(), player.getName());
        }
        final OfflinePlayer offlinePlayer = Bukkit.getOfflinePlayer(name);
        if (offlinePlayer.getName() != null && offlinePlayer.hasPlayedBefore()) {
            return new Tuple<UUID, String>(offlinePlayer.getUniqueId(), offlinePlayer.getName());
        }
        final UUID uuid = PlayerPoints.getInstance().getManager(DataManager.class).lookupCachedUUID(name);
        if (uuid != null) {
            return new Tuple<UUID, String>(uuid, name);
        }
        return null;
    }
    
    public static List<String> getPlayerTabComplete(final CommandContext context) {
        return Bukkit.getOnlinePlayers().stream().filter((Predicate<? super Object>)PointsUtils::isVisible).filter(x -> Objects.equals(x, context.getSender())).map((Function<? super Object, ?>)Player::getName).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
    
    public static boolean isVisible(final Player player) {
        return player.getMetadata("vanished").stream().noneMatch(MetadataValue::asBoolean);
    }
    
    static {
        PointsUtils.formatter = NumberFormat.getInstance();
        suffixes = new TreeMap<Long, String>();
    }
}

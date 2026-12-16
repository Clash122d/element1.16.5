// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.placeholderapi;

import me.clip.placeholderapi.replacer.CharsReplacer;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.ApiStatus;
import java.util.function.Function;
import java.util.Map;
import java.util.Collection;
import com.google.common.collect.ImmutableSet;
import java.util.Set;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import me.clip.placeholderapi.util.Msg;
import java.util.regex.Matcher;
import me.clip.placeholderapi.expansion.Relational;
import org.bukkit.entity.Player;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.bukkit.OfflinePlayer;
import java.util.regex.Pattern;
import me.clip.placeholderapi.replacer.Replacer;

public final class PlaceholderAPI
{
    private static final Replacer REPLACER_PERCENT;
    private static final Replacer REPLACER_BRACKET;
    private static final Pattern PLACEHOLDER_PATTERN;
    private static final Pattern BRACKET_PLACEHOLDER_PATTERN;
    private static final Pattern RELATIONAL_PLACEHOLDER_PATTERN;
    
    private PlaceholderAPI() {
    }
    
    @NotNull
    public static String setPlaceholders(final OfflinePlayer player, @NotNull final String text) {
        return PlaceholderAPI.REPLACER_PERCENT.apply(text, player, PlaceholderAPIPlugin.getInstance().getLocalExpansionManager()::getExpansion);
    }
    
    @NotNull
    public static List<String> setPlaceholders(final OfflinePlayer player, @NotNull final List<String> text) {
        return text.stream().map(line -> setPlaceholders(player, line)).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
    
    @NotNull
    public static String setPlaceholders(final Player player, @NotNull final String text) {
        return setPlaceholders((OfflinePlayer)player, text);
    }
    
    @NotNull
    public static List<String> setPlaceholders(final Player player, @NotNull final List<String> text) {
        return setPlaceholders((OfflinePlayer)player, text);
    }
    
    @NotNull
    public static String setBracketPlaceholders(final OfflinePlayer player, @NotNull final String text) {
        return PlaceholderAPI.REPLACER_BRACKET.apply(text, player, PlaceholderAPIPlugin.getInstance().getLocalExpansionManager()::getExpansion);
    }
    
    @NotNull
    public static List<String> setBracketPlaceholders(final OfflinePlayer player, @NotNull final List<String> text) {
        return text.stream().map(line -> setBracketPlaceholders(player, line)).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
    
    public static String setBracketPlaceholders(final Player player, final String text) {
        return setBracketPlaceholders((OfflinePlayer)player, text);
    }
    
    public static List<String> setBracketPlaceholders(final Player player, final List<String> text) {
        return setPlaceholders((OfflinePlayer)player, text);
    }
    
    public static String setRelationalPlaceholders(final Player one, final Player two, String text) {
        final Matcher matcher = PlaceholderAPI.RELATIONAL_PLACEHOLDER_PATTERN.matcher(text);
        while (matcher.find()) {
            final String format = matcher.group(2);
            final int index = format.indexOf("_");
            if (index > 0) {
                if (index >= format.length()) {
                    continue;
                }
                final String identifier = format.substring(0, index).toLowerCase();
                final String params = format.substring(index + 1);
                final PlaceholderExpansion expansion = PlaceholderAPIPlugin.getInstance().getLocalExpansionManager().getExpansion(identifier);
                if (!(expansion instanceof Relational)) {
                    continue;
                }
                final String value = ((Relational)expansion).onPlaceholderRequest(one, two, params);
                if (value == null) {
                    continue;
                }
                text = text.replaceAll(Pattern.quote(matcher.group()), Matcher.quoteReplacement(value));
            }
        }
        return Msg.color(text);
    }
    
    public static List<String> setRelationalPlaceholders(final Player one, final Player two, final List<String> text) {
        return text.stream().map(line -> setRelationalPlaceholders(one, two, line)).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
    
    public static boolean isRegistered(@NotNull final String identifier) {
        return PlaceholderAPIPlugin.getInstance().getLocalExpansionManager().findExpansionByIdentifier(identifier).isPresent();
    }
    
    @NotNull
    public static Set<String> getRegisteredIdentifiers() {
        return (Set<String>)ImmutableSet.copyOf((Collection)PlaceholderAPIPlugin.getInstance().getLocalExpansionManager().getIdentifiers());
    }
    
    public static Pattern getPlaceholderPattern() {
        return PlaceholderAPI.PLACEHOLDER_PATTERN;
    }
    
    public static Pattern getBracketPlaceholderPattern() {
        return PlaceholderAPI.BRACKET_PLACEHOLDER_PATTERN;
    }
    
    public static Pattern getRelationalPlaceholderPattern() {
        return PlaceholderAPI.RELATIONAL_PLACEHOLDER_PATTERN;
    }
    
    public static boolean containsPlaceholders(final String text) {
        return text != null && PlaceholderAPI.PLACEHOLDER_PATTERN.matcher(text).find();
    }
    
    public static boolean containsBracketPlaceholders(final String text) {
        return text != null && PlaceholderAPI.BRACKET_PLACEHOLDER_PATTERN.matcher(text).find();
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "2.11.0")
    public static Map<String, PlaceholderHook> getPlaceholders() {
        return PlaceholderAPIPlugin.getInstance().getLocalExpansionManager().getExpansions().stream().collect(Collectors.toMap((Function<? super PlaceholderExpansion, ? extends String>)PlaceholderExpansion::getIdentifier, ex -> ex));
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "2.11.0")
    public static boolean registerPlaceholderHook(final Plugin plugin, final PlaceholderHook placeholderHook) {
        PlaceholderAPIPlugin.getInstance().getLogger().warning(plugin.getName() + " is attempting to register placeholders via a PlaceholderHook class which is no longer supported! Please reach out to " + plugin.getDescription().getAuthors().toString() + " and let them know that they need to update ASAP!");
        return false;
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "2.11.0")
    public static boolean registerPlaceholderHook(final String identifier, final PlaceholderHook placeholderHook) {
        PlaceholderAPIPlugin.getInstance().getLogger().warning(identifier + " is attempting to register placeholders via a PlaceholderHook class which is no longer supported!");
        return false;
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "2.11.0")
    public static boolean unregisterPlaceholderHook(final Plugin plugin) {
        PlaceholderAPIPlugin.getInstance().getLogger().warning(plugin.getName() + " is attempting to unregister placeholders via the PlaceholderAPI class which is no longer supported! Please reach out to " + plugin.getDescription().getAuthors().toString() + " and let them know that they need to update ASAP!");
        return false;
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "2.11.0")
    public static boolean unregisterPlaceholderHook(final String identifier) {
        PlaceholderAPIPlugin.getInstance().getLogger().warning(identifier + " is attempting to unregister placeholders through the PlaceholderAPI class which is no longer supported!");
        return false;
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "2.11.0")
    public static Set<String> getRegisteredPlaceholderPlugins() {
        return getRegisteredIdentifiers();
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "2.11.0")
    public static Set<String> getExternalPlaceholderPlugins() {
        return null;
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "2.11.0")
    public static String setPlaceholders(final OfflinePlayer player, final String text, final Pattern pattern, final boolean colorize) {
        return setPlaceholders(player, text);
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "2.11.0")
    public static List<String> setPlaceholders(final OfflinePlayer player, final List<String> text, final Pattern pattern, final boolean colorize) {
        return setPlaceholders(player, text);
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "2.11.0")
    public static List<String> setPlaceholders(final OfflinePlayer player, final List<String> text, final boolean colorize) {
        return setPlaceholders(player, text);
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "2.11.0")
    public static List<String> setPlaceholders(final OfflinePlayer player, final List<String> text, final Pattern pattern) {
        return setPlaceholders(player, text);
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "2.11.0")
    public static String setPlaceholders(final Player player, final String text, final boolean colorize) {
        return setPlaceholders(player, text);
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "2.11.0")
    public static List<String> setPlaceholders(final Player player, final List<String> text, final boolean colorize) {
        return setPlaceholders(player, text);
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "2.11.0")
    public static String setPlaceholders(final OfflinePlayer player, final String text, final boolean colorize) {
        return setPlaceholders(player, text);
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "2.11.0")
    public static String setPlaceholders(final OfflinePlayer player, final String text, final Pattern pattern) {
        return setPlaceholders(player, text);
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "2.11.0")
    public static List<String> setBracketPlaceholders(final OfflinePlayer player, final List<String> text, final boolean colorize) {
        return setBracketPlaceholders(player, text);
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "2.11.0")
    public static String setBracketPlaceholders(final OfflinePlayer player, final String text, final boolean colorize) {
        return setBracketPlaceholders(player, text);
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "2.11.0")
    public static String setBracketPlaceholders(final Player player, final String text, final boolean colorize) {
        return setBracketPlaceholders(player, text);
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "2.11.0")
    public static List<String> setBracketPlaceholders(final Player player, final List<String> text, final boolean colorize) {
        return setBracketPlaceholders(player, text);
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "2.11.0")
    public static String setRelationalPlaceholders(final Player one, final Player two, final String text, final boolean colorize) {
        return setRelationalPlaceholders(one, two, text);
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "2.11.0")
    public static List<String> setRelationalPlaceholders(final Player one, final Player two, final List<String> text, final boolean colorize) {
        return setRelationalPlaceholders(one, two, text);
    }
    
    static {
        REPLACER_PERCENT = new CharsReplacer(Replacer.Closure.PERCENT);
        REPLACER_BRACKET = new CharsReplacer(Replacer.Closure.BRACKET);
        PLACEHOLDER_PATTERN = Pattern.compile("[%]([^%]+)[%]");
        BRACKET_PLACEHOLDER_PATTERN = Pattern.compile("[{]([^{}]+)[}]");
        RELATIONAL_PLACEHOLDER_PATTERN = Pattern.compile("[%](rel_)([^%]+)[%]");
    }
}

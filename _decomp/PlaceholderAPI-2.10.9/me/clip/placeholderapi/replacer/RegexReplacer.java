// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.placeholderapi.replacer;

import java.util.regex.Matcher;
import org.bukkit.ChatColor;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import java.util.function.Function;
import org.jetbrains.annotations.Nullable;
import org.bukkit.OfflinePlayer;
import org.jetbrains.annotations.NotNull;
import java.util.regex.Pattern;

public final class RegexReplacer implements Replacer
{
    @NotNull
    private final Pattern pattern;
    
    public RegexReplacer(@NotNull final Closure closure) {
        this.pattern = Pattern.compile(String.format("\\%s((?<identifier>[a-zA-Z0-9]+)_)(?<parameters>[^%s%s]+)\\%s", closure.head, closure.head, closure.tail, closure.tail));
    }
    
    @NotNull
    @Override
    public String apply(@NotNull final String text, @Nullable final OfflinePlayer player, @NotNull final Function<String, PlaceholderExpansion> lookup) {
        final Matcher matcher = this.pattern.matcher(text);
        if (!matcher.find()) {
            return text;
        }
        final StringBuffer builder = new StringBuffer();
        do {
            final String identifier = matcher.group("identifier");
            final String parameters = matcher.group("parameters");
            final PlaceholderExpansion expansion = lookup.apply(identifier);
            if (expansion == null) {
                continue;
            }
            final String requested = expansion.onRequest(player, parameters);
            matcher.appendReplacement(builder, (requested != null) ? requested : matcher.group(0));
        } while (matcher.find());
        return ChatColor.translateAlternateColorCodes('&', matcher.appendTail(builder).toString());
    }
}

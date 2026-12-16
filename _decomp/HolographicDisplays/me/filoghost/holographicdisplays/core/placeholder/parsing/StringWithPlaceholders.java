// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.placeholder.parsing;

import java.util.Objects;
import org.bukkit.entity.Player;
import me.filoghost.holographicdisplays.core.placeholder.PlaceholderOccurrence;
import java.util.function.Predicate;
import java.util.Iterator;
import org.jetbrains.annotations.Nullable;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public final class StringWithPlaceholders
{
    @NotNull
    private final String string;
    @Nullable
    private final List<Part> parts;
    
    @NotNull
    public static StringWithPlaceholders of(@NotNull final String string) {
        return Parser.parse(string, false);
    }
    
    @NotNull
    public static StringWithPlaceholders withEscapes(@NotNull final String string) {
        return Parser.parse(string, true);
    }
    
    public static String addEscapes(@NotNull final String string) {
        return Parser.addEscapes(string);
    }
    
    StringWithPlaceholders(@NotNull final String string, @Nullable final List<Part> parts) {
        this.string = string;
        this.parts = parts;
    }
    
    @NotNull
    public String getString() {
        return this.string;
    }
    
    public boolean containsPlaceholders() {
        if (this.parts == null) {
            return false;
        }
        for (final Part part : this.parts) {
            if (part instanceof PlaceholderPart) {
                return true;
            }
        }
        return false;
    }
    
    public boolean anyPlaceholderMatch(final Predicate<PlaceholderOccurrence> filter) {
        if (this.parts == null) {
            return false;
        }
        for (final Part part : this.parts) {
            if (part instanceof PlaceholderPart) {
                final PlaceholderPart placeholderPart = (PlaceholderPart)part;
                if (filter.test(placeholderPart.getPlaceholderOccurrence())) {
                    return true;
                }
                continue;
            }
        }
        return false;
    }
    
    @NotNull
    public String replacePlaceholders(final Player player, final PlaceholderReplaceFunction replaceFunction) {
        return this.replace(player, replaceFunction, StringReplaceFunction.NO_REPLACEMENTS);
    }
    
    @NotNull
    public String replaceOutsidePlaceholders(final StringReplaceFunction replaceFunction) {
        return this.replace(null, PlaceholderReplaceFunction.NO_REPLACEMENTS, replaceFunction);
    }
    
    @NotNull
    private String replace(final Player player, final PlaceholderReplaceFunction placeholderReplaceFunction, final StringReplaceFunction literalPartReplaceFunction) {
        if (this.parts == null) {
            return literalPartReplaceFunction.getReplacement(this.string);
        }
        final StringBuilder output = new StringBuilder(this.string.length());
        for (final Part part : this.parts) {
            String replacement;
            if (part instanceof StringPart) {
                replacement = ((StringPart)part).getValue(literalPartReplaceFunction);
            }
            else {
                if (!(part instanceof PlaceholderPart)) {
                    throw new AssertionError();
                }
                replacement = ((PlaceholderPart)part).getValue(player, placeholderReplaceFunction);
            }
            output.append(replacement);
        }
        return output.toString();
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }
        final StringWithPlaceholders other = (StringWithPlaceholders)obj;
        return Objects.equals(this.string, other.string);
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this.string);
    }
}

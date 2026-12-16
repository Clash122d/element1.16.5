// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.placeholderapi.replacer;

import org.bukkit.ChatColor;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import java.util.function.Function;
import org.jetbrains.annotations.Nullable;
import org.bukkit.OfflinePlayer;
import org.jetbrains.annotations.NotNull;

public final class CharsReplacer implements Replacer
{
    @NotNull
    private final Closure closure;
    
    public CharsReplacer(@NotNull final Closure closure) {
        this.closure = closure;
    }
    
    @NotNull
    @Override
    public String apply(@NotNull final String text, @Nullable final OfflinePlayer player, @NotNull final Function<String, PlaceholderExpansion> lookup) {
        final char[] chars = text.toCharArray();
        final StringBuilder builder = new StringBuilder(text.length());
        final StringBuilder identifier = new StringBuilder();
        final StringBuilder parameters = new StringBuilder();
        for (int i = 0; i < chars.length; ++i) {
            final char l = chars[i];
            if (l == '&' && ++i < chars.length) {
                final char c = Character.toLowerCase(chars[i]);
                if (c != '0' && c != '1' && c != '2' && c != '3' && c != '4' && c != '5' && c != '6' && c != '7' && c != '8' && c != '9' && c != 'a' && c != 'b' && c != 'c' && c != 'd' && c != 'e' && c != 'f' && c != 'k' && c != 'l' && c != 'm' && c != 'n' && c != 'o' && c != 'r' && c != 'x') {
                    builder.append(l).append(chars[i]);
                }
                else {
                    builder.append('§');
                    if (c != 'x') {
                        builder.append(chars[i]);
                    }
                    else if (i > 1 && chars[i - 2] == '\\') {
                        builder.setLength();
                        builder.append('&').append(chars[i]);
                    }
                    else {
                        builder.append(c);
                        int j = 0;
                        while (++j <= 6 && i + j < chars.length) {
                            final char x = chars[i + j];
                            builder.append('§').append(x);
                        }
                        if (j == 7) {
                            i += 6;
                        }
                        else {
                            builder.setLength();
                        }
                    }
                }
            }
            else if (l != this.closure.head || i + 1 >= chars.length) {
                builder.append(l);
            }
            else {
                boolean identified = false;
                boolean oopsitsbad = true;
                while (++i < chars.length) {
                    final char p = chars[i];
                    if (p == ' ' && !identified) {
                        break;
                    }
                    if (p == this.closure.tail) {
                        oopsitsbad = false;
                        break;
                    }
                    if (p == '_' && !identified) {
                        identified = true;
                    }
                    else if (identified) {
                        parameters.append(p);
                    }
                    else {
                        identifier.append(p);
                    }
                }
                final String identifierString = identifier.toString().toLowerCase();
                final String parametersString = parameters.toString();
                identifier.setLength();
                parameters.setLength();
                if (oopsitsbad) {
                    builder.append(this.closure.head).append(identifierString);
                    if (identified) {
                        builder.append('_').append(parametersString);
                    }
                    builder.append(' ');
                }
                else {
                    final PlaceholderExpansion placeholder = lookup.apply(identifierString);
                    if (placeholder == null) {
                        builder.append(this.closure.head).append(identifierString);
                        if (identified) {
                            builder.append('_');
                        }
                        builder.append(parametersString).append(this.closure.tail);
                    }
                    else {
                        final String replacement = placeholder.onRequest(player, parametersString);
                        if (replacement == null) {
                            builder.append(this.closure.head).append(identifierString);
                            if (identified) {
                                builder.append('_');
                            }
                            builder.append(parametersString).append(this.closure.tail);
                        }
                        else {
                            builder.append(ChatColor.translateAlternateColorCodes('&', replacement));
                        }
                    }
                }
            }
        }
        return builder.toString();
    }
}

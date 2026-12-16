// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.command;

import net.william278.husksync.libraries.annotations.Nullable;
import java.util.List;
import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.user.CommandUser;

public interface TabProvider
{
    @Nullable
    List<String> suggest(@NotNull final CommandUser p0, @NotNull final String[] p1);
    
    @NotNull
    default List<String> getSuggestions(@NotNull final CommandUser user, @NotNull final String[] args) {
        List<String> suggestions = this.suggest(user, args);
        if (suggestions == null) {
            suggestions = List.of();
        }
        return this.filter(suggestions, args);
    }
    
    @NotNull
    default List<String> filter(@NotNull final List<String> suggestions, @NotNull final String[] args) {
        return suggestions.stream().filter(suggestion -> args.length == 0 || suggestion.toLowerCase().startsWith(args[args.length - 1].toLowerCase().trim())).toList();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.brigadier.suggestion;

import net.skinsrestorer.shadow.brigadier.exceptions.CommandSyntaxException;
import java.util.concurrent.CompletableFuture;
import net.skinsrestorer.shadow.brigadier.context.CommandContext;

@FunctionalInterface
public interface SuggestionProvider<S>
{
    CompletableFuture<Suggestions> getSuggestions(final CommandContext<S> p0, final SuggestionsBuilder p1) throws CommandSyntaxException;
}

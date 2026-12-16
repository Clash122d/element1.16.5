// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.brigadier.arguments;

import java.util.Collections;
import java.util.Collection;
import net.skinsrestorer.shadow.brigadier.suggestion.Suggestions;
import java.util.concurrent.CompletableFuture;
import net.skinsrestorer.shadow.brigadier.suggestion.SuggestionsBuilder;
import net.skinsrestorer.shadow.brigadier.context.CommandContext;
import net.skinsrestorer.shadow.brigadier.exceptions.CommandSyntaxException;
import net.skinsrestorer.shadow.brigadier.StringReader;

public interface ArgumentType<T>
{
    T parse(final StringReader p0) throws CommandSyntaxException;
    
    default <S> CompletableFuture<Suggestions> listSuggestions(final CommandContext<S> context, final SuggestionsBuilder builder) {
        return Suggestions.empty();
    }
    
    default Collection<String> getExamples() {
        return (Collection<String>)Collections.emptyList();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.suggestion;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.Suggestions;
import java.util.concurrent.CompletableFuture;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import com.mojang.brigadier.context.CommandContext;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.internal.CommandNode;
import org.apiguardian.api.API;
import com.mojang.brigadier.suggestion.SuggestionProvider;

@API(status = API.Status.INTERNAL, since = "2.0.0")
public final class CloudDelegatingSuggestionProvider<C, S> implements SuggestionProvider<S>
{
    private final BrigadierSuggestionFactory<C, S> brigadierSuggestionFactory;
    private final CommandNode<C> node;
    
    public CloudDelegatingSuggestionProvider(final BrigadierSuggestionFactory<C, S> suggestionFactory, final CommandNode<C> node) {
        this.brigadierSuggestionFactory = suggestionFactory;
        this.node = node;
    }
    
    public CompletableFuture<Suggestions> getSuggestions(final CommandContext<S> context, final SuggestionsBuilder builder) throws CommandSyntaxException {
        return this.brigadierSuggestionFactory.buildSuggestions(context, this.node.parent(), builder);
    }
}

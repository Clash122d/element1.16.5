// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion;

import java.util.concurrent.CompletionException;
import java.util.concurrent.CompletableFuture;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public interface SuggestionFactory<C, S extends Suggestion>
{
    CompletableFuture<Suggestions<C, S>> suggest(final CommandContext<C> context, final String input);
    
    CompletableFuture<Suggestions<C, S>> suggest(final C sender, final String input);
    
    default Suggestions<C, S> suggestImmediately(final C sender, final String input) {
        try {
            return this.suggest(sender, input).join();
        }
        catch (final CompletionException completionException) {
            final Throwable cause = completionException.getCause();
            if (cause instanceof RuntimeException) {
                throw (RuntimeException)cause;
            }
            throw completionException;
        }
    }
    
    default <S2 extends Suggestion> SuggestionFactory<C, S2> mapped(final SuggestionMapper<S2> mapper) {
        return new MappingSuggestionFactory<C, S2>(this, mapper);
    }
}

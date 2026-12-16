// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion;

import java.util.Arrays;
import java.util.concurrent.CompletableFuture;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
@FunctionalInterface
public interface SuggestionProvider<C>
{
    CompletableFuture<? extends Iterable<? extends Suggestion>> suggestionsFuture(final CommandContext<C> context, final CommandInput input);
    
    default <C> SuggestionProvider<C> noSuggestions() {
        return NoSuggestions.instance();
    }
    
    default <C> SuggestionProvider<C> blocking(final BlockingSuggestionProvider<C> blockingSuggestionProvider) {
        return blockingSuggestionProvider;
    }
    
    default <C> SuggestionProvider<C> blockingStrings(final BlockingSuggestionProvider.Strings<C> blockingStringsSuggestionProvider) {
        return blockingStringsSuggestionProvider;
    }
    
    default <C> SuggestionProvider<C> suggesting(final Suggestion... suggestions) {
        return suggesting(Arrays.asList(suggestions));
    }
    
    default <C> SuggestionProvider<C> suggestingStrings(final String... suggestions) {
        return suggestingStrings(Arrays.asList(suggestions));
    }
    
    default <C> SuggestionProvider<C> suggesting(final Iterable<? extends Suggestion> suggestions) {
        return blocking((ctx, input) -> suggestions);
    }
    
    default <C> SuggestionProvider<C> suggestingStrings(final Iterable<String> suggestions) {
        return blockingStrings((ctx, input) -> suggestions);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import java.util.Collections;
import java.util.concurrent.CompletableFuture;

final class NoSuggestions implements SuggestionProvider<Object>
{
    private static final SuggestionProvider<?> INSTANCE;
    private final CompletableFuture<? extends Iterable<? extends Suggestion>> result;
    
    private NoSuggestions() {
        this.result = CompletableFuture.completedFuture(Collections.emptyList());
    }
    
    @Override
    public CompletableFuture<? extends Iterable<? extends Suggestion>> suggestionsFuture(final CommandContext<Object> context, final CommandInput input) {
        return this.result;
    }
    
    static <C> SuggestionProvider<C> instance() {
        return (SuggestionProvider<C>)NoSuggestions.INSTANCE;
    }
    
    static {
        INSTANCE = new NoSuggestions();
    }
}

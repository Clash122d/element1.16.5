// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.aggregate;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParseResult;
import java.util.function.Function;
import java.util.concurrent.CompletionStage;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.Suggestion;
import java.util.concurrent.CompletableFuture;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.SuggestionProvider;

@API(status = API.Status.INTERNAL)
final class AggregateSuggestionProvider<C> implements SuggestionProvider<C>
{
    private final AggregateParser<C, ?> parser;
    
    AggregateSuggestionProvider(final AggregateParser<C, ?> parser) {
        this.parser = parser;
    }
    
    @Override
    public CompletableFuture<Iterable<Suggestion>> suggestionsFuture(final CommandContext<C> context, final CommandInput input) {
        final CommandInput originalInput = input.copy();
        return new ParsingInstance((CommandContext)context, input).parseComponent().thenCompose(component -> component.suggestionProvider().suggestionsFuture(context, input.skipWhitespace(1, false).copy())).thenApply(suggestions -> {
            final String prefix = originalInput.difference(input, true);
            final List<Suggestion> prefixedSuggestions = new ArrayList<Suggestion>();
            suggestions.iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Suggestion suggestion = iterator.next();
                prefixedSuggestions.add(suggestion.withSuggestion(String.format("%s%s", prefix, suggestion.suggestion())));
            }
            return prefixedSuggestions;
        });
    }
    
    private final class ParsingInstance
    {
        private final Iterator<CommandComponent<C>> components;
        private final CommandContext<C> context;
        private final CommandInput input;
        private CommandComponent<C> component;
        private int previousCursor;
        
        private ParsingInstance(final CommandContext<C> context, final CommandInput input) {
            this.components = AggregateSuggestionProvider.this.parser.components().iterator();
            this.context = context;
            this.input = input;
        }
        
        private CompletableFuture<CommandComponent<C>> parseComponent() {
            if (!this.components.hasNext()) {
                return CompletableFuture.completedFuture(this.component);
            }
            this.component = this.components.next();
            this.previousCursor = this.input.cursor();
            return this.component.parser().parseFuture(this.context, this.input.skipWhitespace(1)).thenCompose((Function<? super ArgumentParseResult<?>, ? extends CompletionStage<CommandComponent<C>>>)this::handleResult);
        }
        
        private CompletableFuture<CommandComponent<C>> handleResult(final ArgumentParseResult<?> result) {
            final boolean consumedAll = this.input.isEmpty();
            if (result.failure().isPresent() || !this.components.hasNext() || this.input.isEmpty()) {
                this.input.cursor(this.previousCursor);
            }
            if (result.failure().isPresent()) {
                return CompletableFuture.completedFuture(this.component);
            }
            result.parsedValue().ifPresent(value -> this.context.store(this.component.name(), value));
            if (consumedAll) {
                return CompletableFuture.completedFuture(this.component);
            }
            return this.parseComponent();
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion;

import java.util.stream.Stream;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;

final class MappingSuggestionFactory<C, S extends Suggestion> implements SuggestionFactory<C, S>
{
    private final SuggestionFactory<C, ?> other;
    private final SuggestionMapper<S> suggestionMapper;
    
    MappingSuggestionFactory(final SuggestionFactory<C, ?> other, final SuggestionMapper<S> suggestionMapper) {
        this.other = other;
        this.suggestionMapper = suggestionMapper;
    }
    
    @Override
    public CompletableFuture<Suggestions<C, S>> suggest(final CommandContext<C> context, final String input) {
        return this.map(this.other.suggest(context, input));
    }
    
    @Override
    public CompletableFuture<Suggestions<C, S>> suggest(final C sender, final String input) {
        return this.map(this.other.suggest(sender, input));
    }
    
    @Override
    public <S2 extends Suggestion> SuggestionFactory<C, S2> mapped(final SuggestionMapper<S2> mapper) {
        return new MappingSuggestionFactory<C, S2>(this.other, this.suggestionMapper.then(mapper));
    }
    
    private <S1 extends Suggestion> CompletableFuture<Suggestions<C, S>> map(final CompletableFuture<Suggestions<C, S1>> future) {
        return future.thenApply(suggestions -> {
            suggestions.commandContext();
            suggestions.list().stream();
            final SuggestionMapper<S> suggestionMapper = this.suggestionMapper;
            Objects.requireNonNull(suggestionMapper);
            final CommandContext<Object> ctx;
            final Stream stream;
            return Suggestions.create(ctx, (List<Suggestion>)stream.map(suggestionMapper::map).collect(Collectors.toList()), suggestions.commandInput());
        });
    }
}

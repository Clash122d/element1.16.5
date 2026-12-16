// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.internal;

import java.util.function.Consumer;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Objects;
import java.util.Collections;
import java.util.stream.Stream;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.Suggestions;
import java.util.ArrayList;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.SuggestionProcessor;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.SuggestionMapper;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution.preprocessor.CommandPreprocessingContext;
import java.util.List;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.Suggestion;

@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
public final class SuggestionContext<C, S extends Suggestion>
{
    private final List<S> suggestions;
    private final CommandPreprocessingContext<C> preprocessingContext;
    private final SuggestionMapper<S> mapper;
    private final SuggestionProcessor<C> processor;
    private final CommandContext<C> commandContext;
    
    public SuggestionContext(final SuggestionProcessor<C> processor, final CommandContext<C> commandContext, final CommandInput commandInput, final SuggestionMapper<S> mapper) {
        this.suggestions = new ArrayList<S>();
        this.processor = processor;
        this.commandContext = commandContext;
        this.preprocessingContext = CommandPreprocessingContext.of(this.commandContext, commandInput);
        this.mapper = mapper;
    }
    
    public Suggestions<C, S> makeSuggestions() {
        final Stream<S> stream = this.suggestions.stream();
        final Stream<Suggestion> processedStream = this.processor.process(this.preprocessingContext, (Stream<Suggestion>)stream);
        List<S> list;
        if (stream == processedStream) {
            list = Collections.unmodifiableList((List<? extends S>)this.suggestions);
        }
        else {
            final Stream<Suggestion> peek = processedStream.peek(obj -> Objects.requireNonNull(obj, "suggestion"));
            final SuggestionMapper<S> mapper = this.mapper;
            Objects.requireNonNull(mapper);
            list = (List<S>)Collections.unmodifiableList((List<?>)peek.map((Function<? super Suggestion, ?>)mapper::map).collect((Collector<? super Object, ?, List<? extends T>>)Collectors.toList()));
        }
        return Suggestions.create(this.commandContext, list, this.preprocessingContext.commandInput());
    }
    
    public CommandContext<C> commandContext() {
        return this.commandContext;
    }
    
    public void addSuggestions(final Iterable<? extends Suggestion> suggestions) {
        suggestions.forEach(this::addSuggestion);
    }
    
    public void addSuggestion(final Suggestion suggestion) {
        Objects.requireNonNull(suggestion, "suggestion");
        this.suggestions.add(this.mapper.map(suggestion));
    }
}

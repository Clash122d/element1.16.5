// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion;

import java.util.List;
import java.util.Arrays;
import java.util.Objects;
import java.util.stream.Stream;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution.preprocessor.CommandPreprocessingContext;
import org.apiguardian.api.API;

@FunctionalInterface
@API(status = API.Status.STABLE)
public interface SuggestionProcessor<C>
{
    default <C> SuggestionProcessor<C> passThrough() {
        return (ctx, suggestions) -> suggestions;
    }
    
    Stream<Suggestion> process(final CommandPreprocessingContext<C> context, final Stream<Suggestion> suggestions);
    
    default SuggestionProcessor<C> then(final SuggestionProcessor<C> nextProcessor) {
        Objects.requireNonNull(nextProcessor, "nextProcessor");
        return new ChainedSuggestionProcessor<C>((List<SuggestionProcessor<C>>)Arrays.asList(this, nextProcessor));
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion;

import java.util.stream.Stream;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution.preprocessor.CommandPreprocessingContext;
import java.util.Iterator;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL)
final class ChainedSuggestionProcessor<C> implements SuggestionProcessor<C>
{
    private final List<SuggestionProcessor<C>> links;
    
    ChainedSuggestionProcessor(final List<SuggestionProcessor<C>> links) {
        final List<SuggestionProcessor<C>> list = new ArrayList<SuggestionProcessor<C>>();
        flattenChain(list, links);
        this.links = Collections.unmodifiableList((List<? extends SuggestionProcessor<C>>)list);
    }
    
    private static <C> void flattenChain(final List<SuggestionProcessor<C>> into, final Collection<SuggestionProcessor<C>> links) {
        for (final SuggestionProcessor<C> link : links) {
            if (link instanceof ChainedSuggestionProcessor) {
                flattenChain((List<SuggestionProcessor<Object>>)into, (Collection<SuggestionProcessor<Object>>)((ChainedSuggestionProcessor)link).links);
            }
            else {
                into.add(link);
            }
        }
    }
    
    @Override
    public Stream<Suggestion> process(final CommandPreprocessingContext<C> context, final Stream<Suggestion> suggestions) {
        Stream<Suggestion> currentLink = suggestions;
        for (final SuggestionProcessor<C> link : this.links) {
            currentLink = link.process(context, currentLink);
        }
        return currentLink;
    }
}

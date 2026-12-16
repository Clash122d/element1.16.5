// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.stream.StreamSupport;
import java.util.concurrent.CompletableFuture;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import org.apiguardian.api.API;

@FunctionalInterface
@API(status = API.Status.STABLE)
public interface BlockingSuggestionProvider<C> extends SuggestionProvider<C>
{
    Iterable<? extends Suggestion> suggestions(final CommandContext<C> context, final CommandInput input);
    
    default CompletableFuture<? extends Iterable<? extends Suggestion>> suggestionsFuture(final CommandContext<C> context, final CommandInput input) {
        return CompletableFuture.completedFuture(this.suggestions(context, input));
    }
    
    @FunctionalInterface
    @API(status = API.Status.STABLE)
    public interface Strings<C> extends BlockingSuggestionProvider<C>
    {
        Iterable<String> stringSuggestions(final CommandContext<C> commandContext, final CommandInput input);
        
        default Iterable<Suggestion> suggestions(final CommandContext<C> context, final CommandInput input) {
            return StreamSupport.stream(this.stringSuggestions(context, input).spliterator(), false).map((Function<? super String, ?>)Suggestion::suggestion).collect((Collector<? super Object, ?, Iterable<Suggestion>>)Collectors.toList());
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion;

import java.util.List;
import java.util.function.BiFunction;
import java.util.Iterator;
import java.util.LinkedList;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.internal.CommandInputTokenizer;
import java.util.function.BiPredicate;
import java.util.Locale;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.stream.Stream;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution.preprocessor.CommandPreprocessingContext;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public final class FilteringSuggestionProcessor<C> implements SuggestionProcessor<C>
{
    private final Filter<C> filter;
    
    @API(status = API.Status.STABLE)
    public FilteringSuggestionProcessor() {
        this(Filter.partialTokenMatches(true));
    }
    
    @API(status = API.Status.STABLE)
    public FilteringSuggestionProcessor(final Filter<C> filter) {
        this.filter = filter;
    }
    
    @Override
    public Stream<Suggestion> process(final CommandPreprocessingContext<C> context, final Stream<Suggestion> suggestions) {
        String input;
        if (context.commandInput().isEmpty(true)) {
            input = "";
        }
        else {
            input = context.commandInput().skipWhitespace().remainingInput();
        }
        return suggestions.map(suggestion -> {
            final String filtered = this.filter.filter(context, suggestion.suggestion(), input);
            if (filtered == null) {
                return null;
            }
            else {
                return (Suggestion)(Suggestion)suggestion.withSuggestion(filtered);
            }
        }).filter(Objects::nonNull);
    }
    
    @API(status = API.Status.STABLE)
    @FunctionalInterface
    public interface Filter<C>
    {
        @API(status = API.Status.STABLE)
        String filter(final CommandPreprocessingContext<C> context, final String suggestion, final String input);
        
        @API(status = API.Status.STABLE)
        default Filter<C> and(final Filter<C> and) {
            return (ctx, suggestion, input) -> {
                final String filtered = this.filter(ctx, suggestion, input);
                if (filtered == null) {
                    return null;
                }
                else {
                    return and.filter(ctx, filtered, input);
                }
            };
        }
        
        @API(status = API.Status.STABLE)
        default <C> Simple<C> startsWith(final boolean ignoreCase) {
            final BiPredicate<String, String> test = ignoreCase ? ((suggestion, input) -> suggestion.toLowerCase(Locale.ROOT).startsWith(input.toLowerCase(Locale.ROOT))) : String::startsWith;
            return Simple.contextFree(test);
        }
        
        @API(status = API.Status.STABLE)
        default <C> Simple<C> contains(final boolean ignoreCase) {
            final BiPredicate<String, String> test = ignoreCase ? ((suggestion, input) -> suggestion.toLowerCase(Locale.ROOT).contains(input.toLowerCase(Locale.ROOT))) : String::contains;
            return Simple.contextFree(test);
        }
        
        @API(status = API.Status.STABLE)
        default <C> Simple<C> partialTokenMatches(final boolean ignoreCase) {
            return Simple.contextFree((suggestion, input) -> {
                final LinkedList<String> suggestionTokens = new CommandInputTokenizer(suggestion).tokenize();
                final LinkedList<String> inputTokens = new CommandInputTokenizer(input).tokenize();
                boolean passed = true;
                inputTokens.iterator();
                final Iterator iterator2;
                while (iterator2.hasNext()) {
                    String inputToken = iterator2.next();
                    if (ignoreCase) {
                        inputToken = inputToken.toLowerCase(Locale.ROOT);
                    }
                    boolean foundMatch = false;
                    final Iterator<Object> iterator = suggestionTokens.iterator();
                    while (iterator.hasNext()) {
                        final String suggestionToken = iterator.next();
                        final String suggestionTokenLower = ignoreCase ? suggestionToken.toLowerCase(Locale.ROOT) : suggestionToken;
                        if (suggestionTokenLower.contains(inputToken)) {
                            iterator.remove();
                            foundMatch = true;
                            break;
                        }
                    }
                    if (!foundMatch) {
                        passed = false;
                        break;
                    }
                }
                return passed;
            });
        }
        
        @API(status = API.Status.STABLE)
        default <C> Filter<C> contextFree(final BiFunction<String, String, String> function) {
            return (ctx, suggestion, input) -> function.apply(suggestion, input);
        }
        
        @API(status = API.Status.STABLE)
        default <C> Simple<C> simple(final Simple<C> filter) {
            return filter;
        }
        
        @API(status = API.Status.STABLE)
        @FunctionalInterface
        public interface Simple<C> extends Filter<C>
        {
            @API(status = API.Status.STABLE)
            boolean test(final CommandPreprocessingContext<C> context, final String suggestion, final String input);
            
            default String filter(final CommandPreprocessingContext<C> context, final String suggestion, final String input) {
                if (this.test(context, suggestion, input)) {
                    return suggestion;
                }
                return null;
            }
            
            @API(status = API.Status.STABLE)
            default <C> Simple<C> contextFree(final BiPredicate<String, String> test) {
                return (ctx, suggestion, input) -> test.test(suggestion, input);
            }
        }
    }
}

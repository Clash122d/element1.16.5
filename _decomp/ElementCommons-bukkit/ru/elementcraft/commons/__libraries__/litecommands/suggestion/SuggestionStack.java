// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.suggestion;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.panda_std.stream.PandaStream;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.List;
import java.util.Collections;
import java.util.Set;
import java.util.Collection;
import java.util.LinkedHashSet;

public class SuggestionStack
{
    protected final LinkedHashSet<Suggestion> suggestions;
    
    protected SuggestionStack(final Collection<Suggestion> suggestions) {
        (this.suggestions = new LinkedHashSet<Suggestion>()).addAll((Collection<?>)suggestions);
    }
    
    public Set<Suggestion> suggestions() {
        return Collections.unmodifiableSet((Set<? extends Suggestion>)this.suggestions);
    }
    
    public List<String> multilevelSuggestions() {
        return this.suggestions.stream().map((Function<? super Object, ?>)Suggestion::multilevel).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
    
    public List<String> singleSuggestion() {
        return PandaStream.of(this.suggestions).map(Suggestion::single).collect((Collector<? super String, ?, List<String>>)Collectors.toList());
    }
    
    public SuggestionStack with(final Suggestion... suggestions) {
        return this.with(Arrays.asList(suggestions));
    }
    
    public SuggestionStack with(final Collection<Suggestion> suggestions) {
        this.suggestions.addAll((Collection<?>)suggestions);
        return this;
    }
    
    public static SuggestionStack empty() {
        return new SuggestionStack((Collection<Suggestion>)Collections.emptyList());
    }
    
    public static SuggestionStack of(final Collection<Suggestion> suggestions) {
        return new SuggestionStack(suggestions);
    }
    
    public boolean isEmpty() {
        return this.suggestions.isEmpty();
    }
}

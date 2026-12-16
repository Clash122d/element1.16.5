// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.suggestion;

import java.util.Objects;
import java.util.Collections;
import java.util.Iterator;
import java.util.Arrays;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;

public class Suggestion
{
    private final List<String> multiSuggestion;
    
    private Suggestion(final List<String> multiSuggestion) {
        this.multiSuggestion = multiSuggestion;
    }
    
    public String multilevel() {
        return String.join(" ", this.multiSuggestion);
    }
    
    public List<String> multilevelList() {
        return this.multiSuggestion;
    }
    
    public String single() {
        return this.multiSuggestion.get(0);
    }
    
    public boolean isMultilevel() {
        return this.multiSuggestion.size() > 1;
    }
    
    public int lengthMultilevel() {
        return this.multiSuggestion.size();
    }
    
    public Suggestion slashLevel(final int level) {
        if (this.multiSuggestion.isEmpty()) {
            throw new UnsupportedOperationException();
        }
        return multilevel(this.multiSuggestion.subList(level, this.multiSuggestion.size()));
    }
    
    public static Suggestion multilevel(final List<String> suggestion) {
        if (suggestion.isEmpty()) {
            throw new IllegalArgumentException("Suggestion cannot be empty");
        }
        return new Suggestion(new ArrayList<String>(suggestion));
    }
    
    public static Suggestion multilevel(final String... suggestion) {
        return multilevel(Arrays.asList(suggestion));
    }
    
    public static List<Suggestion> of(final String... suggestions) {
        return of(Arrays.asList(suggestions));
    }
    
    public static List<Suggestion> of(final Iterable<String> suggestions) {
        final List<Suggestion> complete = new ArrayList<Suggestion>();
        for (final String suggestion : suggestions) {
            complete.add(of(suggestion));
        }
        return complete;
    }
    
    public static Suggestion of(final String suggestion) {
        return new Suggestion(Collections.singletonList(suggestion));
    }
    
    public static Suggestion empty() {
        return new Suggestion(Collections.emptyList());
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Suggestion)) {
            return false;
        }
        final Suggestion that = (Suggestion)obj;
        return this.multilevel().equals(that.multilevel());
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.multilevel());
    }
    
    @Override
    public String toString() {
        return this.multilevel();
    }
}

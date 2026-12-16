// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.suggestion;

import java.util.Collections;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public final class UniformSuggestionStack extends SuggestionStack
{
    private final int multilevelLength;
    
    private UniformSuggestionStack(final List<Suggestion> suggestions, final int multilevelLength) {
        super(suggestions);
        this.multilevelLength = multilevelLength;
    }
    
    public int lengthMultilevel() {
        return this.multilevelLength;
    }
    
    public boolean isMultilevel() {
        return this.multilevelLength > 1;
    }
    
    public UniformSuggestionStack slashLevel(final int level) {
        if (this.suggestions.isEmpty()) {
            return this;
        }
        final List<Suggestion> slashed = new ArrayList<Suggestion>();
        for (final Suggestion suggestion : this.suggestions) {
            slashed.add(suggestion.slashLevel(level));
        }
        return new UniformSuggestionStack(slashed, this.multilevelLength - level);
    }
    
    @Override
    public UniformSuggestionStack with(final Suggestion... suggestions) {
        return this.with(Arrays.asList(suggestions));
    }
    
    @Override
    public UniformSuggestionStack with(final Collection<Suggestion> suggestions) {
        if (this.suggestions.isEmpty()) {
            return of(suggestions);
        }
        for (final Suggestion suggestion : suggestions) {
            if (suggestion.lengthMultilevel() != this.multilevelLength) {
                throw new IllegalArgumentException("length of multi-level suggestions must be same!");
            }
        }
        this.suggestions.addAll((Collection<?>)suggestions);
        return this;
    }
    
    public static UniformSuggestionStack empty() {
        return new UniformSuggestionStack(Collections.emptyList(), 0);
    }
    
    public static UniformSuggestionStack empty(final int initialMultilevelLength) {
        return new UniformSuggestionStack(Collections.emptyList(), initialMultilevelLength);
    }
    
    public static UniformSuggestionStack of(final Collection<Suggestion> suggestions) {
        return of(suggestions, 0);
    }
    
    public static UniformSuggestionStack of(final Collection<Suggestion> suggestions, final int multilevelLength) {
        int last = (multilevelLength == 0) ? -1 : multilevelLength;
        for (final Suggestion suggestion : suggestions) {
            final int length = suggestion.lengthMultilevel();
            if (last == -1) {
                last = length;
            }
            else {
                if (last != length) {
                    throw new IllegalArgumentException("length of multi-level suggestions must be same!");
                }
                continue;
            }
        }
        if (last == -1) {
            return empty();
        }
        return new UniformSuggestionStack(new ArrayList<Suggestion>(suggestions), last);
    }
}

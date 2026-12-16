// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.suggestion;

import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import ru.elementcraft.commons.__libraries__.litecommands.command.Invocation;
import java.util.Collection;
import java.util.Iterator;

public class SuggestionMerger
{
    private final int argumentLevel;
    private SuggestionStack root;
    
    private SuggestionMerger(final int argumentLevel) {
        this.root = SuggestionStack.empty();
        this.argumentLevel = argumentLevel;
    }
    
    public SuggestionMerger append(final int route, final Suggestion suggestion) {
        if (route == this.argumentLevel) {
            this.root.with(suggestion);
            return this;
        }
        if (!suggestion.isMultilevel() || route > this.argumentLevel || route + (suggestion.lengthMultilevel() - 1) < this.argumentLevel) {
            return this;
        }
        this.append(route + 1, suggestion.slashLevel(1));
        return this;
    }
    
    public SuggestionMerger appendRoot(final SuggestionStack suggestions) {
        for (final Suggestion suggestion : suggestions.suggestions) {
            this.root.with(suggestion);
        }
        return this;
    }
    
    public SuggestionMerger append(final int route, final SuggestionStack suggestions) {
        if (route > this.argumentLevel) {
            return this;
        }
        for (final Suggestion suggestion : suggestions.suggestions()) {
            this.append(route, suggestion);
        }
        return this;
    }
    
    public SuggestionMerger append(final int route, final UniformSuggestionStack suggestions) {
        if (route == this.argumentLevel) {
            this.root.with(suggestions.suggestions());
            return this;
        }
        if (!suggestions.isMultilevel() || route > this.argumentLevel || route + (suggestions.lengthMultilevel() - 1) < this.argumentLevel) {
            return this;
        }
        this.append(route + 1, suggestions.slashLevel(1));
        return this;
    }
    
    public SuggestionStack merge() {
        return this.root;
    }
    
    public static SuggestionMerger empty(final Invocation<?> context) {
        return new SuggestionMerger(context.arguments().length);
    }
    
    public static SuggestionMerger empty(final LiteInvocation context) {
        return new SuggestionMerger(context.arguments().length);
    }
}

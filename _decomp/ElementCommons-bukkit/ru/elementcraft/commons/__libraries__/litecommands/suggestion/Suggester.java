// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.suggestion;

import java.util.Iterator;
import java.util.List;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;

public interface Suggester
{
    UniformSuggestionStack suggestion();
    
    default boolean validate(final Suggestion suggestion) {
        return false;
    }
    
    default SuggesterResult extractSuggestions(final int route, final LiteInvocation invocation) {
        final String[] rawArguments = invocation.arguments();
        final UniformSuggestionStack stack = this.suggestion();
        final int end = Math.min(route + stack.lengthMultilevel(), rawArguments.length);
        if (route > end) {
            return new SuggesterResult(stack, true);
        }
        final List<String> multilevelArguments = Arrays.asList(rawArguments).subList(route, end);
        if (multilevelArguments.isEmpty()) {
            return new SuggesterResult(stack, true);
        }
        final String multilevel = String.join(" ", multilevelArguments).toLowerCase();
        UniformSuggestionStack suggestionStack = UniformSuggestionStack.empty(stack.lengthMultilevel());
        final boolean isLast = end == rawArguments.length;
        for (final Suggestion suggestion : stack.suggestions()) {
            if ((isLast && suggestion.multilevel().toLowerCase().startsWith(multilevel)) || suggestion.multilevel().equalsIgnoreCase(multilevel)) {
                suggestionStack = suggestionStack.with(suggestion);
            }
        }
        return new SuggesterResult(suggestionStack, !suggestionStack.isEmpty() || this.validate(Suggestion.multilevel(multilevelArguments)));
    }
}

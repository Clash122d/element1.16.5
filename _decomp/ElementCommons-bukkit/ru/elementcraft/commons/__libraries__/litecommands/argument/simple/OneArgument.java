// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.simple;

import java.util.function.Function;
import java.util.function.BiFunction;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.litecommands.suggestion.Suggestion;
import java.util.List;
import ru.elementcraft.commons.__libraries__.panda_std.Result;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;

@FunctionalInterface
public interface OneArgument<T> extends MultilevelArgument<T>
{
    default Result<T, ?> parseMultilevel(final LiteInvocation invocation, final String... arguments) {
        if (arguments.length != 1) {
            throw new IllegalArgumentException();
        }
        return this.parse(invocation, arguments[0]);
    }
    
    Result<T, ?> parse(final LiteInvocation p0, final String p1);
    
    default List<Suggestion> suggest(final LiteInvocation invocation) {
        return Collections.emptyList();
    }
    
    default int countMultilevel() {
        return 1;
    }
    
    default <T> OneArgument<T> create(final BiFunction<LiteInvocation, String, Result<T, ?>> parse) {
        return new SuggestedOneArgument<T>(parse, invocation -> Collections.emptyList(), (invocation, suggestion) -> false);
    }
    
    default <T> OneArgument<T> create(final BiFunction<LiteInvocation, String, Result<T, ?>> parse, final Function<LiteInvocation, List<Suggestion>> suggest) {
        return new SuggestedOneArgument<T>(parse, suggest, (invocation, suggestion) -> false);
    }
    
    default <T> OneArgument<T> create(final BiFunction<LiteInvocation, String, Result<T, ?>> parse, final Function<LiteInvocation, List<Suggestion>> suggest, final BiFunction<LiteInvocation, Suggestion, Boolean> validate) {
        return new SuggestedOneArgument<T>(parse, suggest, validate);
    }
}

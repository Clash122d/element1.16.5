// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.simple;

import java.util.Collections;
import ru.elementcraft.commons.__libraries__.litecommands.suggestion.Suggestion;
import java.util.List;
import ru.elementcraft.commons.__libraries__.panda_std.Result;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;

public interface MultilevelArgument<T>
{
    Result<T, ?> parseMultilevel(final LiteInvocation p0, final String... p1);
    
    default List<Suggestion> suggest(final LiteInvocation invocation) {
        return Collections.emptyList();
    }
    
    default boolean validate(final LiteInvocation invocation, final Suggestion suggestion) {
        return false;
    }
    
    int countMultilevel();
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument;

import ru.elementcraft.commons.__libraries__.litecommands.command.MatchResult;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import java.lang.annotation.Annotation;

@FunctionalInterface
public interface SingleArgument<SENDER, A extends Annotation> extends SingleOrElseArgument<SENDER, A>
{
    default MatchResult orElse(final LiteInvocation invocation, final ArgumentContext<A> context) {
        return MatchResult.notMatched();
    }
}

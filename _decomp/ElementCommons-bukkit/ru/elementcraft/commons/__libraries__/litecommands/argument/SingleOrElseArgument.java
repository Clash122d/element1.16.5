// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument;

import ru.elementcraft.commons.__libraries__.litecommands.command.MatchResult;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import java.lang.annotation.Annotation;

public interface SingleOrElseArgument<SENDER, A extends Annotation> extends Argument<SENDER, A>
{
    default MatchResult match(final LiteInvocation invocation, final ArgumentContext<A> context) {
        if (context.currentArgument() + 1 > invocation.arguments().length) {
            return this.orElse(invocation, context);
        }
        return this.match(invocation, context, invocation.arguments()[context.currentArgument()]);
    }
    
    MatchResult match(final LiteInvocation p0, final ArgumentContext<A> p1, final String p2);
    
    MatchResult orElse(final LiteInvocation p0, final ArgumentContext<A> p1);
}

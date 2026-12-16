// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.flag;

import ru.elementcraft.commons.__libraries__.litecommands.command.MatchResult;
import ru.elementcraft.commons.__libraries__.litecommands.argument.ArgumentContext;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import ru.elementcraft.commons.__libraries__.litecommands.argument.SingleOrElseArgument;

public class FlagArgument<SENDER> implements SingleOrElseArgument<SENDER, Flag>
{
    @Override
    public MatchResult match(final LiteInvocation invocation, final ArgumentContext<Flag> context, final String argument) {
        if (context.annotation().value().equals(argument)) {
            return MatchResult.matched(true, 1);
        }
        return MatchResult.matched(false, 0);
    }
    
    @Override
    public MatchResult orElse(final LiteInvocation invocation, final ArgumentContext<Flag> context) {
        return MatchResult.matched(false, 0);
    }
    
    @Override
    public boolean isOptional() {
        return true;
    }
}

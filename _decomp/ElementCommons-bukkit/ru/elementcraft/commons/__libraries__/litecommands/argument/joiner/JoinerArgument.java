// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.joiner;

import java.util.List;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.litecommands.command.MatchResult;
import ru.elementcraft.commons.__libraries__.litecommands.argument.ArgumentContext;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Argument;

public class JoinerArgument<SENDER> implements Argument<SENDER, Joiner>
{
    @Override
    public MatchResult match(final LiteInvocation invocation, final ArgumentContext<Joiner> context) {
        final int currentArgument = context.currentArgument();
        if (invocation.arguments().length < currentArgument) {
            return MatchResult.notMatched();
        }
        final Joiner joiner = context.annotation();
        final List<String> args = Arrays.asList(invocation.arguments());
        final int toCut = (joiner.limit() == -1) ? args.size() : Math.min(args.size(), joiner.limit() + currentArgument);
        final List<String> toJoin = args.subList(currentArgument, toCut);
        if (toJoin.isEmpty()) {
            return MatchResult.notMatched();
        }
        return MatchResult.matched(String.join(joiner.delimiter(), toJoin), toCut);
    }
}

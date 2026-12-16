// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.block;

import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.panda_std.Option;
import ru.elementcraft.commons.__libraries__.litecommands.suggestion.Suggestion;
import java.lang.reflect.Parameter;
import java.util.List;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.panda_std.Blank;
import ru.elementcraft.commons.__libraries__.litecommands.command.MatchResult;
import ru.elementcraft.commons.__libraries__.litecommands.argument.ArgumentContext;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Argument;

public class BlockArgument<SENDER> implements Argument<SENDER, Block>
{
    @Override
    public MatchResult match(final LiteInvocation invocation, final ArgumentContext<Block> context) {
        final String[] blocks = context.annotation().value().split(" ");
        final int currentArgument = context.currentArgument();
        if (currentArgument + blocks.length > invocation.arguments().length) {
            return MatchResult.notMatched();
        }
        int i = 0;
        for (final String block : blocks) {
            if (!invocation.arguments()[currentArgument + i].equalsIgnoreCase(block)) {
                return MatchResult.notMatched();
            }
            ++i;
        }
        if (context.parameter().getType().equals(Blank.class)) {
            return MatchResult.matched((List<Object>)Collections.singletonList(Blank.BLANK), blocks.length);
        }
        return MatchResult.matched(Collections.emptyList(), blocks.length);
    }
    
    @Override
    public List<Suggestion> suggestion(final LiteInvocation invocation, final Parameter parameter, final Block annotation) {
        return Collections.singletonList(Suggestion.multilevel(annotation.value().split(" ")));
    }
    
    @Override
    public Option<String> getSchematic(final Parameter parameter, final Block annotation) {
        return Option.of(annotation.value());
    }
    
    @Override
    public boolean canHandle(final Class<?> type, final Parameter parameter) {
        return true;
    }
    
    @Override
    public boolean canHandleAssignableFrom(final Class<?> type, final Parameter parameter) {
        return true;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.simple;

import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.litecommands.suggestion.Suggestion;
import java.lang.reflect.Parameter;
import ru.elementcraft.commons.__libraries__.panda_std.Result;
import java.util.List;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.litecommands.command.MatchResult;
import ru.elementcraft.commons.__libraries__.litecommands.argument.ArgumentContext;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Arg;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Argument;

public class SimpleMultilevelArgument<SENDER, T> implements Argument<SENDER, Arg>
{
    private final MultilevelArgument<T> multilevel;
    
    public SimpleMultilevelArgument(final MultilevelArgument<T> multilevel) {
        this.multilevel = multilevel;
    }
    
    @Override
    public MatchResult match(final LiteInvocation invocation, final ArgumentContext<Arg> context) {
        final int currentArgument = context.currentArgument();
        final List<String> arguments = Arrays.asList(invocation.arguments());
        if (currentArgument + this.multilevel.countMultilevel() > arguments.size()) {
            return MatchResult.notMatched();
        }
        final List<String> argumentsToParse = arguments.subList(currentArgument, currentArgument + this.multilevel.countMultilevel());
        final Result<T, ?> parsed = this.multilevel.parseMultilevel(invocation, (String[])argumentsToParse.toArray(new String[0]));
        if (parsed.isErr()) {
            return MatchResult.notMatched(parsed.getError());
        }
        return MatchResult.matched(parsed.get(), this.multilevel.countMultilevel());
    }
    
    @Override
    public List<Suggestion> suggestion(final LiteInvocation invocation, final Parameter parameter, final Arg annotation) {
        return this.multilevel.suggest(invocation);
    }
    
    @Override
    public Class<?> getNativeClass() {
        return this.multilevel.getClass();
    }
    
    @Override
    public boolean validate(final LiteInvocation invocation, final Suggestion suggestion) {
        return this.multilevel.validate(invocation, suggestion);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.simple;

import ru.elementcraft.commons.__libraries__.litecommands.suggestion.Suggestion;
import java.util.List;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.panda_std.Result;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import java.util.function.BiFunction;

class SuggestedOneArgument<T> implements OneArgument<T>
{
    private final BiFunction<LiteInvocation, String, Result<T, ?>> parse;
    private final Function<LiteInvocation, List<Suggestion>> suggest;
    private final BiFunction<LiteInvocation, Suggestion, Boolean> validate;
    
    SuggestedOneArgument(final BiFunction<LiteInvocation, String, Result<T, ?>> parse, final Function<LiteInvocation, List<Suggestion>> suggest, final BiFunction<LiteInvocation, Suggestion, Boolean> validate) {
        this.parse = parse;
        this.suggest = suggest;
        this.validate = validate;
    }
    
    @Override
    public Result<T, ?> parse(final LiteInvocation invocation, final String argument) {
        return this.parse.apply(invocation, argument);
    }
    
    @Override
    public List<Suggestion> suggest(final LiteInvocation invocation) {
        return this.suggest.apply(invocation);
    }
    
    @Override
    public boolean validate(final LiteInvocation invocation, final Suggestion suggestion) {
        return this.validate.apply(invocation, suggestion);
    }
}

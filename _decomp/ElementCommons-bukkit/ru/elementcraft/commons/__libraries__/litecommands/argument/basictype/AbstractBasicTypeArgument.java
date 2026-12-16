// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.basictype;

import ru.elementcraft.commons.__libraries__.litecommands.suggestion.Suggestion;
import java.util.List;
import ru.elementcraft.commons.__libraries__.litecommands.command.InvalidUsage;
import ru.elementcraft.commons.__libraries__.panda_std.Result;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import java.util.function.Supplier;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.litecommands.argument.simple.OneArgument;

public abstract class AbstractBasicTypeArgument<T> implements OneArgument<T>
{
    private final Function<String, T> parser;
    private final Supplier<String[]> suggestions;
    
    protected AbstractBasicTypeArgument(final Function<String, T> parser, final Supplier<String[]> suggestions) {
        this.parser = parser;
        this.suggestions = suggestions;
    }
    
    @Override
    public Result<T, InvalidUsage> parse(final LiteInvocation invocation, final String argument) {
        return TypeUtils.parse(() -> this.parser.apply(argument));
    }
    
    @Override
    public List<Suggestion> suggest(final LiteInvocation invocation) {
        return TypeUtils.suggestion(this.parser, invocation, (String[])this.suggestions.get());
    }
    
    @Override
    public boolean validate(final LiteInvocation invocation, final Suggestion suggestion) {
        return TypeUtils.validate(this.parser, suggestion);
    }
}

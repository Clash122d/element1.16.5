// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.time;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import ru.elementcraft.commons.__libraries__.litecommands.suggestion.Suggestion;
import ru.elementcraft.commons.__libraries__.litecommands.command.InvalidUsage;
import ru.elementcraft.commons.__libraries__.panda_std.Result;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import java.util.List;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.litecommands.shared.EstimatedTemporalAmountParser;
import ru.elementcraft.commons.__libraries__.litecommands.argument.simple.MultilevelArgument;
import java.time.temporal.TemporalAmount;

public abstract class TemporalAmountArgument<T extends TemporalAmount> implements MultilevelArgument<T>
{
    private static final String MULTI_LEVEL_ARGUMENT_SEPARATOR = " ";
    private final EstimatedTemporalAmountParser<T> parser;
    private final Supplier<List<T>> suggestedTemporal;
    
    protected TemporalAmountArgument(final EstimatedTemporalAmountParser<T> parser, final Supplier<List<T>> suggestedTemporal) {
        this.parser = parser;
        this.suggestedTemporal = suggestedTemporal;
    }
    
    @Override
    public Result<T, ?> parseMultilevel(final LiteInvocation invocation, final String... arguments) {
        return this.parseTemporal(String.join(" ", (CharSequence[])arguments)).mapErr(error -> InvalidUsage.INSTANCE);
    }
    
    @Override
    public List<Suggestion> suggest(final LiteInvocation invocation) {
        return (List)this.suggestedTemporal.get().stream().map(t -> Suggestion.of(this.parser.format((T)t))).collect(Collectors.toList());
    }
    
    @Override
    public int countMultilevel() {
        return 1;
    }
    
    @Override
    public boolean validate(final LiteInvocation invocation, final Suggestion suggestion) {
        return this.parseTemporal(suggestion.multilevel()).isOk();
    }
    
    private Result<T, IllegalArgumentException> parseTemporal(final String arguments) {
        return Result.supplyThrowing(IllegalArgumentException.class, () -> this.parser.parse(arguments));
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.commands.argument;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.litecommands.suggestion.Suggestion;
import java.util.List;
import ru.elementcraft.commons.__libraries__.panda_std.Option;
import ru.elementcraft.commons.__libraries__.panda_std.Result;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import ru.elementcraft.elementmetrics.MetricType;
import ru.elementcraft.commons.__libraries__.litecommands.argument.simple.OneArgument;

public class MetricTypeArgument<MESSAGE> implements OneArgument<MetricType>
{
    private final MESSAGE typeNotFoundMessage;
    
    public MetricTypeArgument(final MESSAGE typeNotFoundMessage) {
        this.typeNotFoundMessage = typeNotFoundMessage;
    }
    
    public Result<MetricType, Object> parse(final LiteInvocation invocation, final String argument) {
        return (Result<MetricType, Object>)Option.of((Object)this.getType(argument)).toResult((Object)this.typeNotFoundMessage);
    }
    
    private MetricType getType(final String argument) {
        try {
            return MetricType.valueOf(argument.toUpperCase());
        }
        catch (final Exception e) {
            return null;
        }
    }
    
    public List<Suggestion> suggest(final LiteInvocation invocation) {
        return Arrays.stream(MetricType.values()).map((Function<? super MetricType, ?>)Enum::name).map((Function<? super Object, ?>)Suggestion::of).collect((Collector<? super Object, ?, List<Suggestion>>)Collectors.toList());
    }
}

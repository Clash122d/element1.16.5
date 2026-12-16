// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementpluginstats.commands.argument;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.litecommands.suggestion.Suggestion;
import java.util.List;
import ru.elementcraft.commons.__libraries__.panda_std.Option;
import ru.elementcraft.commons.__libraries__.panda_std.Result;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import ru.elementcraft.elementpluginstats.PluginStatsType;
import ru.elementcraft.commons.__libraries__.litecommands.argument.simple.OneArgument;

public class PluginStatsTypeArgument<MESSAGE> implements OneArgument<PluginStatsType>
{
    private final MESSAGE typeNotFoundMessage;
    
    public PluginStatsTypeArgument(final MESSAGE typeNotFoundMessage) {
        this.typeNotFoundMessage = typeNotFoundMessage;
    }
    
    public Result<PluginStatsType, Object> parse(final LiteInvocation invocation, final String argument) {
        return (Result<PluginStatsType, Object>)Option.of((Object)this.getType(argument)).toResult((Object)this.typeNotFoundMessage);
    }
    
    private PluginStatsType getType(final String argument) {
        try {
            return PluginStatsType.valueOf(argument.toUpperCase());
        }
        catch (final Exception e) {
            return null;
        }
    }
    
    public List<Suggestion> suggest(final LiteInvocation invocation) {
        return Arrays.stream(PluginStatsType.values()).map((Function<? super PluginStatsType, ?>)Enum::name).map((Function<? super Object, ?>)Suggestion::of).collect((Collector<? super Object, ?, List<Suggestion>>)Collectors.toList());
    }
}

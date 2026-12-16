// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.bukkit.tools;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import org.bukkit.entity.HumanEntity;
import ru.elementcraft.commons.__libraries__.litecommands.suggestion.Suggestion;
import java.util.List;
import ru.elementcraft.commons.__libraries__.panda_std.Option;
import ru.elementcraft.commons.__libraries__.panda_std.Result;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import org.bukkit.Server;
import ru.elementcraft.commons.__libraries__.litecommands.argument.ArgumentName;
import org.bukkit.OfflinePlayer;
import ru.elementcraft.commons.__libraries__.litecommands.argument.simple.OneArgument;

@ArgumentName("offline-player")
public class BukkitOfflinePlayerArgument<MESSAGE> implements OneArgument<OfflinePlayer>
{
    private final Server server;
    private final MESSAGE playerNotFoundMessage;
    
    public BukkitOfflinePlayerArgument(final Server server, final MESSAGE playerNotFoundMessage) {
        this.server = server;
        this.playerNotFoundMessage = playerNotFoundMessage;
    }
    
    @Override
    public Result<OfflinePlayer, Object> parse(final LiteInvocation invocation, final String argument) {
        return (Result<OfflinePlayer, Object>)Option.of(this.server.getOfflinePlayer(argument)).toResult(this.playerNotFoundMessage);
    }
    
    @Override
    public List<Suggestion> suggest(final LiteInvocation invocation) {
        return this.server.getOnlinePlayers().stream().map((Function<? super Object, ?>)HumanEntity::getName).map((Function<? super Object, ?>)Suggestion::of).collect((Collector<? super Object, ?, List<Suggestion>>)Collectors.toList());
    }
}

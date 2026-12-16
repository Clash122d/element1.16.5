// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.bukkit.tools;

import ru.elementcraft.commons.__libraries__.panda_std.Option;
import ru.elementcraft.commons.__libraries__.panda_std.Result;
import ru.elementcraft.commons.__libraries__.litecommands.command.Invocation;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import ru.elementcraft.commons.__libraries__.litecommands.contextual.Contextual;

public class BukkitOnlyPlayerContextual<MESSAGE> implements Contextual<CommandSender, Player>
{
    private final MESSAGE onlyPlayerMessage;
    
    public BukkitOnlyPlayerContextual(final MESSAGE onlyPlayerMessage) {
        this.onlyPlayerMessage = onlyPlayerMessage;
    }
    
    @Override
    public Result<Player, Object> extract(final CommandSender sender, final Invocation<CommandSender> invocation) {
        return (Result<Player, Object>)Option.of(sender).is(Player.class).toResult(this.onlyPlayerMessage);
    }
}

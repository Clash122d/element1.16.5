// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.command.commands.duels.subcommands;

import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.command.BaseCommand;

public class LobbyCommand extends BaseCommand
{
    public LobbyCommand(final DuelsPlugin plugin) {
        super(plugin, "lobby", null, null, 1, true, new String[0]);
    }
    
    @Override
    protected void execute(final CommandSender sender, final String label, final String[] args) {
        ((Player)sender).teleport(this.playerManager.getLobby());
        this.lang.sendMessage(sender, "COMMAND.duels.lobby", new Object[0]);
    }
}

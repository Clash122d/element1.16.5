// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.command.commands.duels.subcommands;

import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.command.BaseCommand;

public class SetlobbyCommand extends BaseCommand
{
    public SetlobbyCommand(final DuelsPlugin plugin) {
        super(plugin, "setlobby", null, null, 1, true, new String[] { "setspawn" });
    }
    
    @Override
    protected void execute(final CommandSender sender, final String label, final String[] args) {
        if (!this.playerManager.setLobby((Player)sender)) {
            this.lang.sendMessage(sender, "ERROR.command.lobby-save-failure", new Object[0]);
            return;
        }
        this.lang.sendMessage(sender, "COMMAND.duels.set-lobby", new Object[0]);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.command.commands.queue.subcommands;

import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.command.BaseCommand;

public class LeaveCommand extends BaseCommand
{
    public LeaveCommand(final DuelsPlugin plugin) {
        super(plugin, "leave", null, null, "duels.queue", 1, true, new String[] { "l" });
    }
    
    @Override
    protected void execute(final CommandSender sender, final String label, final String[] args) {
        if (this.queueManager.remove((Player)sender) == null) {
            this.lang.sendMessage(sender, "ERROR.queue.not-in-queue", new Object[0]);
        }
    }
}

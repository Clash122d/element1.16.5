// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.command.commands.queue;

import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import me.realized.duels.command.commands.queue.subcommands.LeaveCommand;
import me.realized.duels.command.commands.queue.subcommands.JoinCommand;
import me.realized.duels.util.command.AbstractCommand;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.command.BaseCommand;

public class QueueCommand extends BaseCommand
{
    public QueueCommand(final DuelsPlugin plugin) {
        super(plugin, "queue", "duels.queue", true);
        this.child(new JoinCommand(plugin), new LeaveCommand(plugin));
    }
    
    @Override
    protected void execute(final CommandSender sender, final String label, final String[] args) {
        final Player player = (Player)sender;
        if (this.userManager.get(player) == null) {
            this.lang.sendMessage(sender, "ERROR.data.load-failure", new Object[0]);
            return;
        }
        this.queueManager.getGui().open(player);
    }
}

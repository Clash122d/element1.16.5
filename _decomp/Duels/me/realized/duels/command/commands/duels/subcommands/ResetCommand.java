// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.command.commands.duels.subcommands;

import me.realized.duels.data.UserData;
import org.bukkit.command.CommandSender;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.command.BaseCommand;

public class ResetCommand extends BaseCommand
{
    public ResetCommand(final DuelsPlugin plugin) {
        super(plugin, "reset", "reset [name]", "Resets player's stats.", 2, false, new String[0]);
    }
    
    @Override
    protected void execute(final CommandSender sender, final String label, final String[] args) {
        final UserData user = this.userManager.get(args[1]);
        if (user == null) {
            this.lang.sendMessage(sender, "ERROR.data.not-found", "name", args[1]);
            return;
        }
        user.reset();
        this.lang.sendMessage(sender, "COMMAND.duels.reset", "name", user.getName());
    }
}

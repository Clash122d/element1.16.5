// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.command.commands.duels.subcommands;

import java.util.Collection;
import java.util.List;
import org.bukkit.command.Command;
import me.realized.duels.data.UserData;
import org.bukkit.command.CommandSender;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.command.BaseCommand;

public class ResetratingCommand extends BaseCommand
{
    public ResetratingCommand(final DuelsPlugin plugin) {
        super(plugin, "resetrating", "resetrating [name]", "Resets rating.", 2, false, new String[] { "resetr" });
    }
    
    @Override
    protected void execute(final CommandSender sender, final String label, final String[] args) {
        final UserData user = this.userManager.get(args[1]);
        if (user == null) {
            this.lang.sendMessage(sender, "ERROR.data.not-found", "name", args[1]);
            return;
        }
        user.resetRating();
        this.lang.sendMessage(sender, "COMMAND.duels.reset-rating", "name", user.getName(), "kit", "all");
    }
    
    @Override
    public List<String> onTabComplete(final CommandSender sender, final Command command, final String alias, final String[] args) {
        if (args.length == 3) {
            return this.handleTabCompletion(args[2], this.kitManager.getNames(true));
        }
        return null;
    }
}

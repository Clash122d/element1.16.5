// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.command.commands.duels.subcommands;

import java.util.Collection;
import java.util.List;
import org.bukkit.command.Command;
import me.realized.duels.util.StringUtil;
import org.bukkit.command.CommandSender;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.command.BaseCommand;

public class DeletekitCommand extends BaseCommand
{
    public DeletekitCommand(final DuelsPlugin plugin) {
        super(plugin, "deletekit", "deletekit [name]", "Deletes a kit.", 2, false, new String[0]);
    }
    
    @Override
    protected void execute(final CommandSender sender, final String label, final String[] args) {
        final String name = StringUtil.join(args, " ", 1, args.length).replace("-", " ");
        if (this.kitManager.remove(sender, name) == null) {
            this.lang.sendMessage(sender, "ERROR.kit.not-found", "name", name);
            return;
        }
        this.lang.sendMessage(sender, "COMMAND.duels.delete-kit", "name", name);
    }
    
    @Override
    public List<String> onTabComplete(final CommandSender sender, final Command command, final String alias, final String[] args) {
        if (args.length == 2) {
            return this.handleTabCompletion(args[1], this.kitManager.getNames(false));
        }
        return null;
    }
}

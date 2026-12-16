// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.commands.data;

import java.util.List;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.command.CommandExecutor;

public class MasterCommand implements CommandExecutor, TabCompleter
{
    private final SubCommand parentCommand;
    
    public boolean onCommand(final CommandSender sender, final Command command, final String label, final String[] args) {
        return this.parentCommand.routeCommand(sender, command, label, args, new PlaceholderData());
    }
    
    public List<String> onTabComplete(final CommandSender sender, final Command command, final String label, final String[] args) {
        return this.parentCommand.routeTab(sender, command, args);
    }
    
    public MasterCommand(final SubCommand parentCommand) {
        this.parentCommand = parentCommand;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.command.commands.duels.subcommands;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.List;
import org.bukkit.command.Command;
import me.realized.duels.util.Loadable;
import java.util.Collection;
import me.realized.duels.util.StringUtil;
import me.realized.duels.util.Reloadable;
import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.command.BaseCommand;

public class ReloadCommand extends BaseCommand
{
    public ReloadCommand(final DuelsPlugin plugin) {
        super(plugin, "reload", null, null, 1, false, new String[] { "rl" });
    }
    
    @Override
    protected void execute(final CommandSender sender, final String label, final String[] args) {
        if (args.length <= this.getLength()) {
            if (this.plugin.reload()) {
                sender.sendMessage(String.valueOf(ChatColor.GREEN) + "[" + this.plugin.getDescription().getFullName() + "] Reload complete.");
            }
            else {
                sender.sendMessage(String.valueOf(ChatColor.RED) + "An error occured while reloading the plugin! Please check the console for more information.");
            }
            return;
        }
        final Loadable target = this.plugin.find(args[1]);
        if (!(target instanceof Reloadable)) {
            sender.sendMessage(String.valueOf(ChatColor.RED) + "Invalid module. The following modules are available for a reload: " + StringUtil.join(this.plugin.getReloadables(), ", "));
            return;
        }
        final String name = target.getClass().getSimpleName();
        if (this.plugin.reload(target)) {
            sender.sendMessage(String.valueOf(ChatColor.GREEN) + "[" + this.plugin.getDescription().getFullName() + "] Successfully reloaded " + name);
        }
        else {
            sender.sendMessage(String.valueOf(ChatColor.RED) + "An error occured while reloading " + name + "! Please check the console for more information.");
        }
    }
    
    @Override
    public List<String> onTabComplete(final CommandSender sender, final Command command, final String alias, final String[] args) {
        if (args.length == 2) {
            return this.plugin.getReloadables().stream().filter(name -> name.toLowerCase().startsWith(args[1].toLowerCase())).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
        }
        return null;
    }
}

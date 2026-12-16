// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.command.sub;

import org.bukkit.ChatColor;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.validation.CommandException;
import org.bukkit.permissions.Permissible;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.CommandHelper;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.CommandContext;
import org.bukkit.command.CommandSender;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.ConfigurableRootCommand;

public abstract class SubCommandManager extends ConfigurableRootCommand
{
    protected abstract SubCommand getSubCommandByName(final String p0);
    
    protected abstract Iterable<? extends SubCommand> getSubCommands();
    
    @Override
    public final void execute(final CommandSender sender, final String[] args, final CommandContext context) throws CommandException {
        if (args.length == 0) {
            this.sendNoArgsMessage(context);
            return;
        }
        final String subLabel = args[0];
        final SubCommand subCommand = this.getSubCommandByName(subLabel);
        final String[] subCommandArgs = CommandHelper.getArgsFromIndex(args, 1);
        final SubCommandContext subContext = new SubCommandContext(context.getSender(), context.getRootLabel(), subCommandArgs, subCommand, subLabel);
        if (subCommand == null) {
            this.sendUnknownSubCommandMessage(subContext);
            return;
        }
        if (!subCommand.hasPermission((Permissible)sender)) {
            if (subCommand.getPermissionMessage() != null) {
                sender.sendMessage(subCommand.getPermissionMessage());
            }
            else {
                this.sendSubCommandDefaultPermissionMessage(subContext);
            }
            return;
        }
        if (subCommandArgs.length < subCommand.getMinArgs()) {
            this.sendSubCommandUsage(subContext);
            return;
        }
        subCommand.execute(subContext.getSender(), subContext.getArgs(), subContext);
    }
    
    protected Iterable<? extends SubCommand> getAccessibleSubCommands(final Permissible sender) {
        final List<SubCommand> list = new ArrayList<SubCommand>();
        for (final SubCommand subCommand : this.getSubCommands()) {
            if (subCommand.hasPermission(sender)) {
                list.add(subCommand);
            }
        }
        return list;
    }
    
    protected void sendSubCommandUsage(final SubCommandContext context) {
        final String usageText = this.getUsageText(context, context.getSubCommand());
        context.getSender().sendMessage(ChatColor.RED + "Command usage: " + usageText);
    }
    
    protected void sendSubCommandDefaultPermissionMessage(final SubCommandContext context) {
        context.getSender().sendMessage(ChatColor.RED + "You don't have permission for this sub-command.");
    }
    
    protected void sendUnknownSubCommandMessage(final SubCommandContext context) {
        context.getSender().sendMessage(ChatColor.RED + "Unknown sub-command \"" + context.getSubLabel() + "\". Use /" + context.getRootLabel() + " to see available commands.");
    }
    
    protected void sendNoArgsMessage(final CommandContext context) {
        final CommandSender sender = context.getSender();
        sender.sendMessage(ChatColor.WHITE + "/" + context.getRootLabel() + " commands:");
        for (final SubCommand subCommand : this.getAccessibleSubCommands((Permissible)sender)) {
            sender.sendMessage(ChatColor.GRAY + this.getUsageText(context, subCommand));
        }
    }
    
    protected String getUsageText(final CommandContext context, final SubCommand subCommand) {
        final String rootLabel = context.getRootLabel();
        final String usageArgs = subCommand.getUsageArgs();
        return "/" + rootLabel + " " + subCommand.getName() + ((usageArgs != null) ? (" " + usageArgs) : "");
    }
}

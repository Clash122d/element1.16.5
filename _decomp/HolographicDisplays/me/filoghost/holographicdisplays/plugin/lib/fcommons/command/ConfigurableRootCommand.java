// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.command;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.validation.CommandException;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import java.util.logging.Level;
import org.bukkit.Bukkit;
import org.bukkit.command.PluginCommand;
import org.bukkit.command.CommandExecutor;
import org.bukkit.ChatColor;
import org.bukkit.plugin.java.JavaPlugin;

public abstract class ConfigurableRootCommand extends ConfigurableCommandProperties implements RootCommand
{
    public final boolean register(final JavaPlugin plugin) {
        super.validate();
        final PluginCommand pluginCommand = plugin.getCommand(this.getName());
        if (pluginCommand == null) {
            return false;
        }
        if (this.getPermission() != null) {
            pluginCommand.setPermission(this.getPermission());
        }
        if (this.getPermissionMessage() != null) {
            pluginCommand.setPermissionMessage(this.getPermissionMessage());
        }
        else {
            pluginCommand.setPermissionMessage(ChatColor.RED + "You don't have permission for this command.");
        }
        pluginCommand.setExecutor((CommandExecutor)new BukkitCommandExecutorAdapter(this));
        return true;
    }
    
    protected void handleUnexpectedException(final CommandContext context, final Throwable t) {
        Bukkit.getLogger().log(Level.SEVERE, "Internal error while executing /" + context.getRootLabel(), t);
        context.getSender().sendMessage(ChatColor.RED + "Internal error while executing command.");
    }
    
    protected void sendExecutionErrorMessage(final CommandContext context, final String errorMessage) {
        context.getSender().sendMessage(ChatColor.RED + errorMessage);
    }
    
    private static class BukkitCommandExecutorAdapter implements CommandExecutor
    {
        private final ConfigurableRootCommand command;
        
        private BukkitCommandExecutorAdapter(final ConfigurableRootCommand command) {
            this.command = command;
        }
        
        public final boolean onCommand(final CommandSender sender, final Command bukkitCommand, final String label, final String[] args) {
            final CommandContext context = new CommandContext(sender, label, args);
            try {
                this.command.execute(context.getSender(), context.getArgs(), context);
            }
            catch (final CommandException ex) {
                this.command.sendExecutionErrorMessage(context, ex.getMessage());
            }
            catch (final Throwable t) {
                this.command.handleUnexpectedException(context, t);
            }
            return true;
        }
    }
}

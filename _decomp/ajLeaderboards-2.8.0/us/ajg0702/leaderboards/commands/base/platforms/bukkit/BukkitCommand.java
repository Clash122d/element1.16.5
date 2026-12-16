// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.commands.base.platforms.bukkit;

import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.List;
import org.bukkit.command.Command;
import org.jetbrains.annotations.NotNull;
import org.bukkit.command.CommandSender;
import us.ajg0702.leaderboards.commands.base.BaseCommand;
import org.bukkit.command.TabCompleter;
import org.bukkit.command.CommandExecutor;

public class BukkitCommand implements CommandExecutor, TabCompleter
{
    private final BaseCommand command;
    
    public BukkitCommand(final BaseCommand command) {
        this.command = command;
    }
    
    public boolean onCommand(@NotNull final CommandSender commandSender, @NotNull final Command bukkitCommand, @NotNull final String label, @NotNull final String[] args) {
        this.command.execute(new BukkitSender(commandSender), args, label);
        return true;
    }
    
    public List<String> onTabComplete(@NotNull final CommandSender commandSender, @NotNull final Command bukkitCommand, @NotNull final String s, final String[] args) {
        return this.command.autoComplete(new BukkitSender(commandSender), args);
    }
    
    public void register(final JavaPlugin plugin) {
        this.register(plugin, this.command.getName());
    }
    
    public void register(final JavaPlugin plugin, final String commandName) {
        final PluginCommand command = plugin.getCommand(commandName);
        if (command == null) {
            throw new IllegalStateException("Command not found! Is it in plugin.yml?");
        }
        command.setExecutor((CommandExecutor)this);
        command.setTabCompleter((TabCompleter)this);
        command.setAliases(command.getAliases());
        command.setDescription(command.getDescription());
    }
}

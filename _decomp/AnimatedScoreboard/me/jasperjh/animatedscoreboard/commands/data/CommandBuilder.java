// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.commands.data;

import com.google.common.collect.Maps;
import org.bukkit.command.PluginCommand;
import org.bukkit.command.TabCompleter;
import org.bukkit.command.CommandExecutor;
import org.bukkit.Bukkit;
import me.jasperjh.animatedscoreboard.AnimatedScoreboard;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

public class CommandBuilder
{
    protected final CommandBuilder parent;
    protected final String command;
    protected String permission;
    protected SubCommandExecutor executor;
    protected Map<String, CommandBuilder> subCommands;
    protected SubCommand finalProduct;
    
    public CommandBuilder parent() {
        return this.parent;
    }
    
    public CommandBuilder parent(final String parentName) {
        for (final Map.Entry<String, CommandBuilder> entry : this.subCommands.entrySet()) {
            if (entry.getKey().equalsIgnoreCase(parentName)) {
                return entry.getValue();
            }
        }
        if (this.parent != null) {
            return this.parent.parent(parentName);
        }
        return null;
    }
    
    public CommandBuilder topParent() {
        if (this.parent != null) {
            return this.parent.topParent();
        }
        return this;
    }
    
    public CommandBuilder permission(final String permission) {
        this.permission = permission;
        return this;
    }
    
    public CommandBuilder executor(final SubCommandExecutor executor) {
        this.executor = executor;
        return this;
    }
    
    public CommandBuilder argument(final String label) {
        return this.subCommands.computeIfAbsent(label.toLowerCase(), command -> new CommandBuilder(this, label));
    }
    
    public CommandBuilder arguments(final String... arguments) {
        Arrays.stream(arguments).forEach(argument -> this.subCommands.put(argument.toLowerCase(), new CommandBuilder(this, argument)));
        return this;
    }
    
    public PlaceholderCommandBuilder placeholder(final String label, final String key, final PlaceholderType<?> placeholder) {
        if (this.subCommands.containsKey(key)) {
            final CommandBuilder commandBuilder = this.subCommands.get(key);
            return (PlaceholderCommandBuilder)commandBuilder;
        }
        final PlaceholderCommandBuilder commandBuilder2 = new PlaceholderCommandBuilder(this, label, key, placeholder);
        this.subCommands.put(key, commandBuilder2);
        return commandBuilder2;
    }
    
    protected SubCommand create(final AnimatedScoreboard plugin, final boolean register) {
        if (this.finalProduct == null) {
            final SubCommand command = new SubCommand(plugin, this.command, this.permission, this.executor);
            this.subCommands.forEach((subCommand, builder) -> {
                final SubCommand sub = builder.create(plugin, false);
                sub.setParent(command);
                command.arguments.put(subCommand, sub);
                return;
            });
            if (register) {
                this.register(command);
            }
            return this.finalProduct = command;
        }
        return this.finalProduct;
    }
    
    protected void register(final SubCommand subCommand) {
        final String commandName = this.command.toLowerCase();
        final PluginCommand pluginCommand = Bukkit.getServer().getPluginCommand(commandName);
        final MasterCommand masterCommand = new MasterCommand(subCommand);
        pluginCommand.setExecutor((CommandExecutor)masterCommand);
        pluginCommand.setTabCompleter((TabCompleter)masterCommand);
    }
    
    public SubCommand build(final AnimatedScoreboard plugin, final boolean register) {
        if (this.parent != null) {
            return this.parent.build(plugin, register);
        }
        return this.create(plugin, register);
    }
    
    public static CommandBuilder builder(final String command) {
        return new CommandBuilder(null, command.toLowerCase());
    }
    
    protected CommandBuilder(final CommandBuilder parent, final String command) {
        this.subCommands = Maps.newHashMap();
        this.finalProduct = null;
        this.parent = parent;
        this.command = command;
    }
    
    public CommandBuilder getParent() {
        return this.parent;
    }
    
    public String getCommand() {
        return this.command;
    }
    
    public String getPermission() {
        return this.permission;
    }
    
    public SubCommandExecutor getExecutor() {
        return this.executor;
    }
    
    public Map<String, CommandBuilder> getSubCommands() {
        return this.subCommands;
    }
    
    public SubCommand getFinalProduct() {
        return this.finalProduct;
    }
}

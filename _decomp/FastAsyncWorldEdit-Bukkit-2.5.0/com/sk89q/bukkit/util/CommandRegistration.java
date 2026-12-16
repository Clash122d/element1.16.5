// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.bukkit.util;

import org.bukkit.help.HelpTopicFactory;
import java.util.Set;
import java.util.Map;
import java.util.ArrayList;
import org.bukkit.event.Listener;
import org.bukkit.command.SimpleCommandMap;
import org.bukkit.Bukkit;
import com.sk89q.util.ReflectionUtil;
import java.util.Iterator;
import java.util.List;
import org.bukkit.command.Command;
import org.bukkit.command.PluginIdentifiableCommand;
import org.bukkit.command.CommandMap;
import org.bukkit.command.CommandExecutor;
import org.bukkit.plugin.Plugin;

public class CommandRegistration
{
    protected final Plugin plugin;
    protected final CommandExecutor executor;
    private CommandMap serverCommandMap;
    private CommandMap fallbackCommands;
    
    public CommandRegistration(final Plugin plugin) {
        this(plugin, (CommandExecutor)plugin);
    }
    
    public CommandRegistration(final Plugin plugin, final CommandExecutor executor) {
        this.plugin = plugin;
        this.executor = executor;
    }
    
    public Plugin getCommandOwner(final String label) {
        if (this.serverCommandMap == null) {
            return null;
        }
        final Command command = this.serverCommandMap.getCommand(label);
        if (command instanceof final PluginIdentifiableCommand pluginIdentifiableCommand) {
            return pluginIdentifiableCommand.getPlugin();
        }
        return null;
    }
    
    public boolean register(final List<CommandInfo> registered) {
        final CommandMap commandMap = this.getCommandMap();
        if (registered == null || commandMap == null) {
            return false;
        }
        for (final CommandInfo command : registered) {
            final DynamicPluginCommand cmd = new DynamicPluginCommand(command.getAliases(), command.getDesc(), command.getUsage(), this.executor, command.getRegisteredWith(), this.plugin);
            cmd.setPermissions(command.getPermissions());
            commandMap.register(this.plugin.getDescription().getName(), (Command)cmd);
        }
        return true;
    }
    
    public CommandMap getCommandMap() {
        if (this.serverCommandMap != null) {
            return this.serverCommandMap;
        }
        if (this.fallbackCommands != null) {
            return this.fallbackCommands;
        }
        CommandMap commandMap = ReflectionUtil.getField(this.plugin.getServer().getPluginManager(), "commandMap");
        if (commandMap == null) {
            Bukkit.getServer().getLogger().severe(this.plugin.getDescription().getName() + ": Could not retrieve server CommandMap, using fallback instead!");
            commandMap = (this.fallbackCommands = (CommandMap)new SimpleCommandMap(Bukkit.getServer()));
            Bukkit.getServer().getPluginManager().registerEvents((Listener)new FallbackRegistrationListener(this.fallbackCommands), this.plugin);
        }
        else {
            this.serverCommandMap = commandMap;
        }
        return commandMap;
    }
    
    public boolean unregisterCommands() {
        final CommandMap commandMap = this.getCommandMap();
        final List<String> toRemove = new ArrayList<String>();
        final Map<String, Command> knownCommands = ReflectionUtil.getField(commandMap, "knownCommands");
        final Set<String> aliases = ReflectionUtil.getField(commandMap, "aliases");
        if (knownCommands == null || aliases == null) {
            return false;
        }
        final Iterator<Command> i = knownCommands.values().iterator();
        while (i.hasNext()) {
            final Command cmd = i.next();
            if (cmd instanceof DynamicPluginCommand && ((DynamicPluginCommand)cmd).getOwner().equals(this.executor)) {
                i.remove();
                for (final String alias : cmd.getAliases()) {
                    final Command aliasCmd = knownCommands.get(alias);
                    if (cmd.equals(aliasCmd)) {
                        aliases.remove(alias);
                        toRemove.add(alias);
                    }
                }
            }
        }
        for (final String string : toRemove) {
            knownCommands.remove(string);
        }
        return true;
    }
    
    static {
        Bukkit.getServer().getHelpMap().registerHelpTopicFactory((Class)DynamicPluginCommand.class, (HelpTopicFactory)new DynamicPluginCommandHelpTopic.Factory());
    }
}

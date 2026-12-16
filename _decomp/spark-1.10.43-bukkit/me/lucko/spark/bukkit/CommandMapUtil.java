// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.bukkit;

import org.bukkit.command.SimpleCommandMap;
import org.bukkit.plugin.SimplePluginManager;
import java.util.Iterator;
import org.bukkit.command.TabCompleter;
import com.google.common.base.Preconditions;
import org.bukkit.command.CommandExecutor;
import org.bukkit.plugin.Plugin;
import org.bukkit.command.Command;
import java.util.Map;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandMap;
import java.lang.reflect.Field;
import org.bukkit.command.PluginCommand;
import java.lang.reflect.Constructor;

enum CommandMapUtil
{
    private static final Constructor<PluginCommand> COMMAND_CONSTRUCTOR;
    private static final Field COMMAND_MAP_FIELD;
    private static final Field KNOWN_COMMANDS_FIELD;
    
    private static CommandMap getCommandMap() {
        try {
            return (CommandMap)CommandMapUtil.COMMAND_MAP_FIELD.get(Bukkit.getServer().getPluginManager());
        }
        catch (final Exception e) {
            throw new RuntimeException("Could not get CommandMap", e);
        }
    }
    
    private static Map<String, Command> getKnownCommandMap(final CommandMap commandMap) {
        try {
            return (Map)CommandMapUtil.KNOWN_COMMANDS_FIELD.get(commandMap);
        }
        catch (final Exception e) {
            throw new RuntimeException("Could not get known commands map", e);
        }
    }
    
    public static void registerCommand(final Plugin plugin, final CommandExecutor command, final String... aliases) {
        Preconditions.checkArgument(aliases.length != 0, (Object)"No aliases");
        final CommandMap commandMap = getCommandMap();
        final Map<String, Command> knownCommandMap = getKnownCommandMap(commandMap);
        for (final String alias : aliases) {
            try {
                final PluginCommand cmd = CommandMapUtil.COMMAND_CONSTRUCTOR.newInstance(alias, plugin);
                commandMap.register(plugin.getDescription().getName(), (Command)cmd);
                knownCommandMap.put(plugin.getDescription().getName().toLowerCase() + ":" + alias.toLowerCase(), (Command)cmd);
                knownCommandMap.put(alias.toLowerCase(), (Command)cmd);
                cmd.setLabel(alias.toLowerCase());
                cmd.setExecutor(command);
                if (command instanceof TabCompleter) {
                    cmd.setTabCompleter((TabCompleter)command);
                }
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
    }
    
    public static void unregisterCommand(final CommandExecutor command) {
        final CommandMap commandMap = getCommandMap();
        final Map<String, Command> knownCommandMap = getKnownCommandMap(commandMap);
        final Iterator<Command> iterator = knownCommandMap.values().iterator();
        while (iterator.hasNext()) {
            final Command cmd = iterator.next();
            if (cmd instanceof PluginCommand) {
                final CommandExecutor executor = ((PluginCommand)cmd).getExecutor();
                if (command != executor) {
                    continue;
                }
                cmd.unregister(commandMap);
                iterator.remove();
            }
        }
    }
    
    static {
        try {
            (COMMAND_CONSTRUCTOR = PluginCommand.class.getDeclaredConstructor(String.class, Plugin.class)).setAccessible(true);
            (COMMAND_MAP_FIELD = SimplePluginManager.class.getDeclaredField("commandMap")).setAccessible(true);
            (KNOWN_COMMANDS_FIELD = SimpleCommandMap.class.getDeclaredField("knownCommands")).setAccessible(true);
        }
        catch (final NoSuchMethodException | NoSuchFieldException e) {
            throw new ExceptionInInitializerError(e);
        }
    }
}

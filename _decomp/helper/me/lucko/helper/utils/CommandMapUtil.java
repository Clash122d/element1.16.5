// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.utils;

import org.bukkit.command.SimpleCommandMap;
import org.bukkit.plugin.SimplePluginManager;
import java.util.Iterator;
import org.bukkit.command.TabCompleter;
import com.google.common.base.Preconditions;
import org.bukkit.command.CommandExecutor;
import javax.annotation.Nonnull;
import org.bukkit.plugin.Plugin;
import org.bukkit.command.Command;
import java.util.Map;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandMap;
import java.lang.reflect.Field;
import org.bukkit.command.PluginCommand;
import java.lang.reflect.Constructor;

public final class CommandMapUtil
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
    
    private static Map<String, Command> getKnownCommandMap() {
        try {
            return (Map)CommandMapUtil.KNOWN_COMMANDS_FIELD.get(getCommandMap());
        }
        catch (final Exception e) {
            throw new RuntimeException("Could not get known commands map", e);
        }
    }
    
    @Nonnull
    public static <T extends CommandExecutor> T registerCommand(@Nonnull final Plugin plugin, @Nonnull final T command, @Nonnull final String... aliases) {
        return registerCommand(plugin, command, (String)null, null, null, aliases);
    }
    
    @Nonnull
    public static <T extends CommandExecutor> T registerCommand(@Nonnull final Plugin plugin, @Nonnull final T command, final String permission, final String permissionMessage, final String description, @Nonnull final String... aliases) {
        Preconditions.checkArgument(aliases.length != 0, (Object)"No aliases");
        for (final String alias : aliases) {
            try {
                final PluginCommand cmd = CommandMapUtil.COMMAND_CONSTRUCTOR.newInstance(alias, plugin);
                getCommandMap().register(plugin.getDescription().getName(), (Command)cmd);
                getKnownCommandMap().put(plugin.getDescription().getName().toLowerCase() + ":" + alias.toLowerCase(), (Command)cmd);
                getKnownCommandMap().put(alias.toLowerCase(), (Command)cmd);
                cmd.setLabel(alias.toLowerCase());
                if (permission != null) {
                    cmd.setPermission(permission);
                    if (permissionMessage != null) {
                        cmd.setPermissionMessage(permissionMessage);
                    }
                }
                if (description != null) {
                    cmd.setDescription(description);
                }
                cmd.setExecutor((CommandExecutor)command);
                if (command instanceof TabCompleter) {
                    cmd.setTabCompleter((TabCompleter)command);
                }
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
        return command;
    }
    
    @Nonnull
    public static <T extends CommandExecutor> T unregisterCommand(@Nonnull final T command) {
        final CommandMap map = getCommandMap();
        try {
            final Map<String, Command> knownCommands = (Map<String, Command>)CommandMapUtil.KNOWN_COMMANDS_FIELD.get(map);
            final Iterator<Command> iterator = knownCommands.values().iterator();
            while (iterator.hasNext()) {
                final Command cmd = iterator.next();
                if (cmd instanceof PluginCommand) {
                    final CommandExecutor executor = ((PluginCommand)cmd).getExecutor();
                    if (command != executor) {
                        continue;
                    }
                    cmd.unregister(map);
                    iterator.remove();
                }
            }
        }
        catch (final Exception e) {
            throw new RuntimeException("Could not unregister command", e);
        }
        return command;
    }
    
    private CommandMapUtil() {
        throw new UnsupportedOperationException("This class cannot be instantiated");
    }
    
    static {
        Constructor<PluginCommand> commandConstructor;
        try {
            commandConstructor = PluginCommand.class.getDeclaredConstructor(String.class, Plugin.class);
            commandConstructor.setAccessible(true);
        }
        catch (final NoSuchMethodException e) {
            throw new RuntimeException(e);
        }
        COMMAND_CONSTRUCTOR = commandConstructor;
        Field commandMapField;
        try {
            commandMapField = SimplePluginManager.class.getDeclaredField("commandMap");
            commandMapField.setAccessible(true);
        }
        catch (final NoSuchFieldException e2) {
            throw new RuntimeException(e2);
        }
        COMMAND_MAP_FIELD = commandMapField;
        Field knownCommandsField;
        try {
            knownCommandsField = SimpleCommandMap.class.getDeclaredField("knownCommands");
            knownCommandsField.setAccessible(true);
        }
        catch (final NoSuchFieldException e3) {
            throw new RuntimeException(e3);
        }
        KNOWN_COMMANDS_FIELD = knownCommandsField;
    }
}

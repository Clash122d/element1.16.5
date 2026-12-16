// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.utils;

import org.bukkit.command.SimpleCommandMap;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.bukkit.command.Command;
import java.lang.reflect.Field;

public final class CommandMapUtils
{
    private static final Field bukkitCommandMapField;
    private static final Field knownCommandsField;
    
    public static void registerCommand(final String prefix, final Command command) {
        registerCommand(prefix, command, false);
    }
    
    public static boolean registerCommand(final String prefix, final Command command, final boolean force) {
        boolean removed = false;
        if (force) {
            final Map<String, Command> knownCommands = getKnownCommands();
            removed |= (knownCommands.remove(command.getName()) != null);
            for (final String alias : command.getAliases()) {
                removed |= (knownCommands.remove(alias) != null);
            }
        }
        getCommandMap().register(prefix, command);
        return removed;
    }
    
    public static void unregisterCommand(final Command command) {
        final Map<String, Command> knownCommands = getKnownCommands();
        for (final Map.Entry<String, Command> entry : new HashMap(knownCommands).entrySet()) {
            if (entry.getValue().equals(command)) {
                knownCommands.remove(entry.getKey());
            }
        }
        command.unregister(getCommandMap());
    }
    
    private static CommandMap getCommandMap() {
        try {
            return (CommandMap)CommandMapUtils.bukkitCommandMapField.get(Bukkit.getServer());
        }
        catch (final IllegalAccessException e) {
            throw new IllegalStateException("Unable to access Bukkit CommandMap", e);
        }
    }
    
    private static Map<String, Command> getKnownCommands() {
        try {
            return (Map)CommandMapUtils.knownCommandsField.get(getCommandMap());
        }
        catch (final IllegalAccessException e) {
            e.printStackTrace();
            return new HashMap<String, Command>();
        }
    }
    
    static {
        try {
            (bukkitCommandMapField = Bukkit.getServer().getClass().getDeclaredField("commandMap")).setAccessible(true);
            (knownCommandsField = SimpleCommandMap.class.getDeclaredField("knownCommands")).setAccessible(true);
        }
        catch (final NoSuchFieldException e) {
            throw new IllegalStateException("Unable to access commandMap or knownCommands field", e);
        }
    }
}

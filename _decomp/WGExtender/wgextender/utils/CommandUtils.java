// 
// Decompiled by Procyon v0.6.0
// 

package wgextender.utils;

import org.bukkit.plugin.PluginManager;
import org.bukkit.Bukkit;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.bukkit.command.CommandMap;
import org.bukkit.command.Command;
import java.util.Map;

public class CommandUtils
{
    public static Map<String, Command> getCommands() throws IllegalAccessException {
        final CommandMap commandMap = getCommandMap();
        return (Map)ReflectionUtils.getField(commandMap.getClass(), "knownCommands").get(commandMap);
    }
    
    public static List<String> getCommandAliases(final String commandname) {
        try {
            final Map<String, Command> commands = getCommands();
            final Command command = commands.get(commandname);
            if (command == null) {
                return Collections.singletonList(commandname);
            }
            final ArrayList<String> aliases = new ArrayList<String>();
            for (final Map.Entry<String, Command> entry : getCommands().entrySet()) {
                if (entry.getValue() == command) {
                    aliases.add(entry.getKey());
                }
            }
            return aliases;
        }
        catch (final Throwable t) {
            return Collections.singletonList(commandname);
        }
    }
    
    public static void replaceComamnd(final Command oldcommand, final Command newcommand) throws IllegalAccessException {
        for (final Map.Entry<String, Command> entry : getCommands().entrySet()) {
            if (entry.getValue() == oldcommand) {
                entry.setValue(newcommand);
            }
        }
    }
    
    protected static CommandMap getCommandMap() throws IllegalAccessException {
        final PluginManager pm = Bukkit.getPluginManager();
        return (CommandMap)ReflectionUtils.getField(pm.getClass(), "commandMap").get(pm);
    }
}

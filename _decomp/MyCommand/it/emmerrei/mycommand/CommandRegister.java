// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand;

import java.lang.reflect.Field;
import org.bukkit.Bukkit;
import org.bukkit.plugin.SimplePluginManager;
import org.bukkit.command.CommandMap;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import org.bukkit.command.PluginCommand;
import org.bukkit.command.TabCompleter;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.Command;
import org.bukkit.plugin.Plugin;
import java.util.HashMap;
import java.util.List;

public class CommandRegister
{
    public static boolean registerCommand(final String Name, final String Permission, final String Description, final List<String> Aliases, final HashMap<Integer, List<String>> TabCompletions, final String PermissionError) {
        if (Main.instance.getCommand(Name) == null) {
            final PluginCommand command = getCommand(Name, (Plugin)Main.instance);
            command.setPermission(Permission);
            if (PermissionError != null) {
                command.setPermissionMessage(PermissionError.replace("&", "§"));
            }
            command.setDescription(Description);
            command.setAliases((List)Aliases);
            try {
                getCommandMap().register(Main.instance.getDescription().getName(), (Command)command);
            }
            catch (final Exception e) {
                return false;
            }
            Main.instance.getCommand(Name).setExecutor((CommandExecutor)Main.instance.CmdCustomExecutor);
            if (!TabCompletions.isEmpty()) {
                Main.instance.getCommand(Name).setTabCompleter((TabCompleter)Main.instance.CustomTabCompleter);
            }
            return true;
        }
        return false;
    }
    
    private static PluginCommand getCommand(final String name, final Plugin plugin) {
        PluginCommand command = null;
        try {
            final Constructor<PluginCommand> c = PluginCommand.class.getDeclaredConstructor(String.class, Plugin.class);
            c.setAccessible(true);
            command = c.newInstance(name, plugin);
        }
        catch (final SecurityException e) {
            e.printStackTrace();
        }
        catch (final IllegalArgumentException e2) {
            e2.printStackTrace();
        }
        catch (final IllegalAccessException e3) {
            e3.printStackTrace();
        }
        catch (final InstantiationException e4) {
            e4.printStackTrace();
        }
        catch (final InvocationTargetException e5) {
            e5.printStackTrace();
        }
        catch (final NoSuchMethodException e6) {
            e6.printStackTrace();
        }
        return command;
    }
    
    private static CommandMap getCommandMap() {
        CommandMap commandMap = null;
        try {
            if (Bukkit.getPluginManager() instanceof SimplePluginManager) {
                final Field f = SimplePluginManager.class.getDeclaredField("commandMap");
                f.setAccessible(true);
                commandMap = (CommandMap)f.get(Bukkit.getPluginManager());
            }
        }
        catch (final NoSuchFieldException e) {
            e.printStackTrace();
        }
        catch (final SecurityException e2) {
            e2.printStackTrace();
        }
        catch (final IllegalArgumentException e3) {
            e3.printStackTrace();
        }
        catch (final IllegalAccessException e4) {
            e4.printStackTrace();
        }
        return commandMap;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.dbsoftwares.commandapi;

import java.util.function.Consumer;
import java.util.Objects;
import java.util.Map;
import java.util.List;
import org.bukkit.command.Command;
import org.bukkit.command.CommandMap;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import org.apache.commons.lang.Validate;
import com.dbsoftwares.commandapi.command.SpigotCommand;
import com.dbsoftwares.commandapi.exception.CommandException;
import org.bukkit.Bukkit;
import java.lang.reflect.Field;

public class CommandManager
{
    private static CommandManager instance;
    private Field commandMap;
    
    private CommandManager() {
        try {
            (this.commandMap = Bukkit.getServer().getClass().getDeclaredField("commandMap")).setAccessible(true);
        }
        catch (final NoSuchFieldException e) {
            throw new CommandException("Could not find commandMap, please contact the Developer.");
        }
    }
    
    public static CommandManager getInstance() {
        return CommandManager.instance;
    }
    
    public void registerCommand(final Class<? extends SpigotCommand> clazz) {
        Validate.isTrue(clazz.getConstructors().length == 0, "No constructors available in class " + clazz.getSimpleName());
        Constructor<? extends SpigotCommand> ctor;
        try {
            ctor = clazz.getConstructor((Class<?>[])new Class[0]);
        }
        catch (final NoSuchMethodException e) {
            throw new CommandException("No default constructor (no parameters) has been found in class " + clazz.getSimpleName());
        }
        SpigotCommand command;
        try {
            command = (SpigotCommand)ctor.newInstance(new Object[0]);
        }
        catch (final InstantiationException | IllegalAccessException | InvocationTargetException e2) {
            throw new CommandException("Could not create new instance for class " + clazz.getSimpleName(), e2);
        }
        this.registerCommand(command);
    }
    
    public void registerCommand(final SpigotCommand command) {
        try {
            final CommandMap map = (CommandMap)this.commandMap.get(Bukkit.getServer());
            this.unregisterCommands(map, command.getName(), command.getAliases());
            map.register(command.getName(), "centrixcore", (Command)command);
            Bukkit.getLogger().info("DBSoftwares - CommandAPI |-> Registered command: " + command.getName() + "!");
        }
        catch (final Exception e) {
            throw new CommandException("Could not register command " + command.getName(), e);
        }
    }
    
    public void unregisterCommand(final SpigotCommand command) {
        try {
            final CommandMap map = (CommandMap)this.commandMap.get(Bukkit.getServer());
            command.unregister(map);
        }
        catch (final Exception e) {
            throw new CommandException("Could not unregister command " + command.getName(), e);
        }
    }
    
    private void unregisterCommands(final CommandMap map, final String command, final List<String> aliases) {
        try {
            Field field;
            try {
                field = map.getClass().getDeclaredField("knownCommands");
                field.setAccessible(true);
            }
            catch (final NoSuchFieldException e) {
                try {
                    field = map.getClass().getSuperclass().getDeclaredField("knownCommands");
                    field.setAccessible(true);
                }
                catch (final NoSuchFieldException e2) {
                    throw new CommandException("Could not unregister commands for " + command, e2);
                }
            }
            final Map<String, Command> commands = (Map<String, Command>)field.get(map);
            commands.remove(command);
            final Map<String, Command> obj = commands;
            Objects.requireNonNull(obj);
            aliases.forEach(obj::remove);
            field.set(map, commands);
        }
        catch (final Exception e3) {
            throw new CommandException("Could not unregister commands for " + command, e3);
        }
    }
    
    static {
        CommandManager.instance = new CommandManager();
    }
}

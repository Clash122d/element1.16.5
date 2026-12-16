// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.commands;

import java.lang.reflect.InvocationTargetException;
import org.bukkit.command.CommandSender;
import java.lang.reflect.Method;

public class CommandInvoker
{
    private final Command command;
    private final Method commandMethod;
    private final String permission;
    
    public CommandInvoker(final Command command, final Method commandMethod, final String permission) {
        this.command = command;
        this.commandMethod = commandMethod;
        this.permission = permission;
    }
    
    public void execute(final CommandSender sender, final Object command) throws CommandPermissionException, CommandExecuteException {
        if (this.permission.length() > 0 && !sender.hasPermission(this.permission)) {
            throw new CommandPermissionException("Insufficient permission.");
        }
        try {
            this.commandMethod.invoke(this.command, sender, command);
        }
        catch (final IllegalAccessException | InvocationTargetException e) {
            throw new CommandExecuteException(e.getMessage(), e.getCause());
        }
    }
}

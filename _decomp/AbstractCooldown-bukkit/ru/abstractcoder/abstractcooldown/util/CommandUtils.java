// 
// Decompiled by Procyon v0.6.0
// 

package ru.abstractcoder.abstractcooldown.util;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import org.bukkit.command.SimpleCommandMap;
import org.bukkit.Bukkit;
import java.lang.invoke.MethodHandles;
import org.bukkit.command.Command;
import org.bukkit.command.CommandMap;

public final class CommandUtils
{
    private static CommandMap commandMap;
    
    private CommandUtils() {
    }
    
    public static Command getCommandByAlias(final String alias) {
        return CommandUtils.commandMap.getCommand(alias);
    }
    
    static {
        try {
            final MethodHandle handle = MethodHandles.lookup().findVirtual(Bukkit.getServer().getClass(), "getCommandMap", MethodType.methodType(SimpleCommandMap.class));
            CommandUtils.commandMap = handle.invoke(Bukkit.getServer());
        }
        catch (final Throwable throwable) {
            throwable.printStackTrace();
        }
    }
}

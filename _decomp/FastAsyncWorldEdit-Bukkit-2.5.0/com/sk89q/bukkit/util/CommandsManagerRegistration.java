// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.bukkit.util;

import java.util.Iterator;
import java.util.Collection;
import java.util.Arrays;
import java.lang.annotation.Annotation;
import com.sk89q.minecraft.util.commands.CommandPermissions;
import java.util.Map;
import java.lang.reflect.Method;
import java.util.ArrayList;
import com.sk89q.minecraft.util.commands.Command;
import java.util.List;
import org.bukkit.command.CommandExecutor;
import org.bukkit.plugin.Plugin;
import com.sk89q.minecraft.util.commands.CommandsManager;

@Deprecated
public class CommandsManagerRegistration extends CommandRegistration
{
    protected CommandsManager<?> commands;
    
    public CommandsManagerRegistration(final Plugin plugin, final CommandsManager<?> commands) {
        super(plugin);
        this.commands = commands;
    }
    
    public CommandsManagerRegistration(final Plugin plugin, final CommandExecutor executor, final CommandsManager<?> commands) {
        super(plugin, executor);
        this.commands = commands;
    }
    
    public boolean register(final Class<?> clazz) {
        return this.registerAll(this.commands.registerAndReturn(clazz));
    }
    
    public boolean registerAll(final List<Command> registered) {
        final List<CommandInfo> toRegister = new ArrayList<CommandInfo>();
        for (final Command command : registered) {
            List<String> permissions = null;
            final Method cmdMethod = (Method)this.commands.getMethods().get(null).get(command.aliases()[0]);
            final Map<String, Method> childMethods = this.commands.getMethods().get(cmdMethod);
            if (cmdMethod != null && cmdMethod.isAnnotationPresent(CommandPermissions.class)) {
                permissions = Arrays.asList(cmdMethod.getAnnotation(CommandPermissions.class).value());
            }
            else if (cmdMethod != null && childMethods != null && !childMethods.isEmpty()) {
                permissions = new ArrayList<String>();
                for (final Method m : childMethods.values()) {
                    if (m.isAnnotationPresent(CommandPermissions.class)) {
                        permissions.addAll(Arrays.asList(m.getAnnotation(CommandPermissions.class).value()));
                    }
                }
            }
            toRegister.add(new CommandInfo(command.usage(), command.desc(), command.aliases(), this.commands, (String[])((permissions == null) ? null : ((String[])permissions.toArray(new String[permissions.size()])))));
        }
        return this.register(toRegister);
    }
}

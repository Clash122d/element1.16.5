// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.command;

import org.enginehub.piston.gen.CommandRegistration;
import org.enginehub.piston.CommandManager;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import org.enginehub.piston.gen.CommandCallListener;
import java.util.List;
import com.sk89q.worldedit.command.util.CommandPermissionsConditionGenerator;

public class CommandRegistrationHandler
{
    private static final CommandPermissionsConditionGenerator PERM_GEN;
    private final List<CommandCallListener> callListeners;
    
    public CommandRegistrationHandler(final List<CommandCallListener> callListeners) {
        this.callListeners = (List<CommandCallListener>)ImmutableList.copyOf((Collection)callListeners);
    }
    
    public <CI> void register(final CommandManager manager, final CommandRegistration<CI> registration, final CI instance) {
        registration.containerInstance(instance).commandManager(manager).listeners(this.callListeners);
        if (registration instanceof final CommandPermissionsConditionGenerator.Registration registration2) {
            registration2.commandPermissionsConditionGenerator(CommandRegistrationHandler.PERM_GEN);
        }
        registration.build();
    }
    
    static {
        PERM_GEN = new CommandPermissionsConditionGenerator();
    }
}

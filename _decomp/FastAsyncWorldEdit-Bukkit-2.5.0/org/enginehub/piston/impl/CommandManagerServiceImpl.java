// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.impl;

import org.enginehub.piston.Command;
import org.enginehub.piston.CommandManager;
import org.enginehub.piston.CommandManagerService;

public class CommandManagerServiceImpl implements CommandManagerService
{
    @Override
    public String id() {
        return "default-impl";
    }
    
    @Override
    public CommandManager newCommandManager() {
        return new CommandManagerImpl();
    }
    
    @Override
    public Command.Builder newCommand(final String name) {
        return CommandImpl.builder(name);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.connector.commands;

import com.sekwah.advancedportals.core.commands.CommandTemplate;

public abstract class CommandHandler
{
    private final CommandTemplate commandExecutor;
    
    public CommandHandler(final CommandTemplate commandExecutor) {
        this.commandExecutor = commandExecutor;
    }
}

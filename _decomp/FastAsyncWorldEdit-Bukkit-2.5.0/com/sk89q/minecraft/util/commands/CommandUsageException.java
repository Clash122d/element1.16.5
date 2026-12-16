// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.minecraft.util.commands;

public class CommandUsageException extends CommandException
{
    protected String usage;
    
    public CommandUsageException(final String message, final String usage) {
        super(message);
        this.usage = usage;
    }
    
    public String getUsage() {
        return this.usage;
    }
}

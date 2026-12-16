// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.preconditions;

import ru.cwcode.commands.Command;

public class CommandPreconditionResult
{
    Command command;
    PreconditionResult result;
    
    public CommandPreconditionResult(final Command command, final PreconditionResult result) {
        this.command = command;
        this.result = result;
    }
    
    public Command getCommand() {
        return this.command;
    }
    
    public PreconditionResult getResult() {
        return this.result;
    }
}

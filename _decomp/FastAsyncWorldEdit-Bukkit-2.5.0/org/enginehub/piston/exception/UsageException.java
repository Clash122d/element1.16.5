// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.exception;

import com.sk89q.worldedit.util.formatting.text.Component;
import org.enginehub.piston.CommandParseResult;

public class UsageException extends CommandException
{
    private final CommandParseResult commandParseResult;
    
    public UsageException(final CommandParseResult commandParseResult) {
        super(commandParseResult.getExecutionPath());
        this.commandParseResult = commandParseResult;
    }
    
    public UsageException(final Component message, final CommandParseResult commandParseResult) {
        super(message, commandParseResult.getExecutionPath());
        this.commandParseResult = commandParseResult;
    }
    
    public UsageException(final Component message, final Throwable cause, final CommandParseResult commandParseResult) {
        super(message, cause, commandParseResult.getExecutionPath());
        this.commandParseResult = commandParseResult;
    }
    
    public UsageException(final Throwable cause, final CommandParseResult commandParseResult) {
        super(cause, commandParseResult.getExecutionPath());
        this.commandParseResult = commandParseResult;
    }
    
    public CommandParseResult getCommandParseResult() {
        return this.commandParseResult;
    }
}

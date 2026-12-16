// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.command.exception;

public class CommandUsageException extends CommandException
{
    private String usage;
    private static final long serialVersionUID = -6761418114414516542L;
    
    public CommandUsageException() {
        this(null, (String)null);
    }
    
    public CommandUsageException(final String message, final String usage) {
        super(message);
        this.usage = usage;
    }
    
    public String getUsage() {
        return this.usage;
    }
    
    public void setUsage(final String usage) {
        this.usage = usage;
    }
}

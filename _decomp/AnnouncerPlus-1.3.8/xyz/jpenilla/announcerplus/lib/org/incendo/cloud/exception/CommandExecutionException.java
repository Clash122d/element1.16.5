// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public class CommandExecutionException extends IllegalArgumentException
{
    private final CommandContext<?> commandContext;
    
    @API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
    public CommandExecutionException(final Throwable cause) {
        this(cause, null);
    }
    
    @API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
    public CommandExecutionException(final Throwable cause, final CommandContext<?> commandContext) {
        super(cause);
        this.commandContext = commandContext;
    }
    
    @API(status = API.Status.STABLE)
    public CommandContext<?> context() {
        return this.commandContext;
    }
}

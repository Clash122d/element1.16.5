// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import java.util.List;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public class ArgumentParseException extends CommandParseException
{
    private final Throwable cause;
    
    @API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
    public ArgumentParseException(final Throwable throwable, final Object commandSender, final List<CommandComponent<?>> currentChain) {
        super(commandSender, currentChain);
        this.cause = throwable;
    }
    
    @Override
    public synchronized Throwable getCause() {
        return this.cause;
    }
}

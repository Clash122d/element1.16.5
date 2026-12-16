// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception;

import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import java.util.List;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public final class NoSuchCommandException extends CommandParseException
{
    private final String suppliedCommand;
    
    @API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
    public NoSuchCommandException(final Object commandSender, final List<CommandComponent<?>> currentChain, final String command) {
        super(commandSender, currentChain);
        this.suppliedCommand = command;
    }
    
    @Override
    public String getMessage() {
        final StringBuilder builder = new StringBuilder();
        for (final CommandComponent<?> commandComponent : this.currentChain()) {
            if (commandComponent == null) {
                continue;
            }
            builder.append(" ").append(commandComponent.name());
        }
        return String.format("Unrecognized command input '%s' following chain%s", this.suppliedCommand, builder.toString());
    }
    
    public String suppliedCommand() {
        return this.suppliedCommand;
    }
    
    @Override
    public synchronized Throwable fillInStackTrace() {
        return this;
    }
    
    @Override
    public synchronized Throwable initCause(final Throwable cause) {
        return this;
    }
}

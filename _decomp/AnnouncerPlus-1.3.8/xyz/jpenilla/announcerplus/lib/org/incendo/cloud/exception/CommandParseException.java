// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception;

import java.util.Collections;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import java.util.List;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public class CommandParseException extends IllegalArgumentException
{
    private final Object commandSender;
    private final List<CommandComponent<?>> currentChain;
    
    @API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
    protected CommandParseException(final Object commandSender, final List<CommandComponent<?>> currentChain) {
        this.commandSender = commandSender;
        this.currentChain = currentChain;
    }
    
    public Object commandSender() {
        return this.commandSender;
    }
    
    public List<CommandComponent<?>> currentChain() {
        return Collections.unmodifiableList((List<? extends CommandComponent<?>>)this.currentChain);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import java.util.List;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public class InvalidSyntaxException extends CommandParseException
{
    private final String correctSyntax;
    
    @API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
    public InvalidSyntaxException(final String correctSyntax, final Object commandSender, final List<CommandComponent<?>> currentChain) {
        super(commandSender, currentChain);
        this.correctSyntax = correctSyntax;
    }
    
    public String correctSyntax() {
        return this.correctSyntax;
    }
    
    @Override
    public final String getMessage() {
        return String.format("Invalid command syntax. Correct syntax is: %s", this.correctSyntax);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public final class NoCommandInLeafException extends IllegalStateException
{
    private final CommandComponent<?> commandComponent;
    
    @API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
    public NoCommandInLeafException(final CommandComponent<?> commandComponent) {
        super(String.format("Leaf node '%s' does not have associated owning command", commandComponent.name()));
        this.commandComponent = commandComponent;
    }
    
    public CommandComponent<?> commandComponent() {
        return this.commandComponent;
    }
}

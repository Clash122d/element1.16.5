// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.handling;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL)
public final class ExceptionContextFactory<C>
{
    private final ExceptionController<C> controller;
    
    public ExceptionContextFactory(final ExceptionController<C> controller) {
        this.controller = controller;
    }
    
    public <T extends Throwable> ExceptionContext<C, T> createContext(final CommandContext<C> context, final T exception) {
        return new ExceptionContext.ExceptionContextImpl<C, T>(exception, context, this.controller);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution;

import java.util.concurrent.CompletionStage;
import java.util.concurrent.CompletableFuture;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import java.util.Iterator;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL)
final class MulticastDelegateFutureCommandExecutionHandler<C> implements CommandExecutionHandler.FutureCommandExecutionHandler<C>
{
    private final List<CommandExecutionHandler<C>> handlers;
    
    MulticastDelegateFutureCommandExecutionHandler(final List<CommandExecutionHandler<C>> handlers) {
        final List<CommandExecutionHandler<C>> unwrappedHandlers = new ArrayList<CommandExecutionHandler<C>>();
        for (final CommandExecutionHandler<C> handler : handlers) {
            if (handler instanceof MulticastDelegateFutureCommandExecutionHandler) {
                unwrappedHandlers.addAll(((MulticastDelegateFutureCommandExecutionHandler)handler).handlers);
            }
            else {
                unwrappedHandlers.add(handler);
            }
        }
        this.handlers = Collections.unmodifiableList((List<? extends CommandExecutionHandler<C>>)unwrappedHandlers);
    }
    
    @Override
    public CompletableFuture<Void> executeFuture(final CommandContext<C> commandContext) {
        CompletableFuture<Void> composedHandler = null;
        if (this.handlers.isEmpty()) {
            composedHandler = CompletableFuture.completedFuture((Void)null);
        }
        else {
            for (final CommandExecutionHandler<C> handler : this.handlers) {
                if (composedHandler == null) {
                    composedHandler = handler.executeFuture(commandContext);
                }
                else {
                    composedHandler = composedHandler.thenCompose(ignore -> handler.executeFuture(commandContext));
                }
            }
        }
        return composedHandler;
    }
}

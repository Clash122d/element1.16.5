// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution;

import java.util.concurrent.CompletableFuture;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import java.util.List;
import org.apiguardian.api.API;

@FunctionalInterface
@API(status = API.Status.STABLE)
public interface CommandExecutionHandler<C>
{
    @API(status = API.Status.STABLE)
    default <C> CommandExecutionHandler<C> noOpCommandExecutionHandler() {
        return (CommandExecutionHandler<C>)NullCommandExecutionHandler.INSTANCE;
    }
    
    @API(status = API.Status.STABLE)
    default <C> CommandExecutionHandler<C> delegatingExecutionHandler(final List<CommandExecutionHandler<C>> handlers) {
        return new MulticastDelegateFutureCommandExecutionHandler<C>(handlers);
    }
    
    void execute(final CommandContext<C> commandContext);
    
    @API(status = API.Status.STABLE)
    default CompletableFuture<Void> executeFuture(final CommandContext<C> commandContext) {
        final CompletableFuture<Void> future = new CompletableFuture<Void>();
        try {
            this.execute(commandContext);
            future.complete(null);
        }
        catch (final Throwable throwable) {
            future.completeExceptionally(throwable);
        }
        return future;
    }
    
    @FunctionalInterface
    @API(status = API.Status.STABLE)
    public interface FutureCommandExecutionHandler<C> extends CommandExecutionHandler<C>
    {
        default void execute(final CommandContext<C> commandContext) {
            throw new UnsupportedOperationException("execute should not be called on FutureCommandExecutionHandlers, call executeFuture instead.");
        }
        
        CompletableFuture<Void> executeFuture(final CommandContext<C> commandContext);
    }
}

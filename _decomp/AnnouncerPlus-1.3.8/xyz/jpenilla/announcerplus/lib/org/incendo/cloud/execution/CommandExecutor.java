// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import java.util.function.Consumer;
import java.util.concurrent.CompletableFuture;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public interface CommandExecutor<C>
{
    default CompletableFuture<CommandResult<C>> executeCommand(final C commandSender, final String input) {
        return this.executeCommand(commandSender, input, context -> {});
    }
    
    CompletableFuture<CommandResult<C>> executeCommand(final C commandSender, final String input, final Consumer<CommandContext<C>> contextConsumer);
    
    ExecutionCoordinator<C> executionCoordinator();
}

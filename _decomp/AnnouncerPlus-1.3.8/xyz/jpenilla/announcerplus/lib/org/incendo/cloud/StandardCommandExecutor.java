// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.util.CompletableFutures;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.services.State;
import java.util.concurrent.CompletionException;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.handling.ExceptionController;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution.CommandResult;
import java.util.concurrent.CompletableFuture;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import java.util.function.Consumer;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContextFactory;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution.ExecutionCoordinator;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution.CommandExecutor;

final class StandardCommandExecutor<C> implements CommandExecutor<C>
{
    private final CommandManager<C> commandManager;
    private final ExecutionCoordinator<C> executionCoordinator;
    private final CommandContextFactory<C> commandContextFactory;
    
    StandardCommandExecutor(final CommandManager<C> commandManager, final ExecutionCoordinator<C> executionCoordinator, final CommandContextFactory<C> commandContextFactory) {
        this.commandManager = commandManager;
        this.executionCoordinator = executionCoordinator;
        this.commandContextFactory = commandContextFactory;
    }
    
    @Override
    public CompletableFuture<CommandResult<C>> executeCommand(final C commandSender, final String input, final Consumer<CommandContext<C>> contextConsumer) {
        final CommandContext<C> context = this.commandContextFactory.create(false, commandSender);
        contextConsumer.accept(context);
        final CommandInput commandInput = CommandInput.of(input);
        return this.executeCommand(context, commandInput).whenComplete((result, throwable) -> {
            if (throwable != null) {
                try {
                    this.commandManager.exceptionController().handleException(context, ExceptionController.unwrapCompletionException(throwable));
                }
                catch (final RuntimeException runtimeException) {
                    throw runtimeException;
                }
                catch (final Throwable e) {
                    throw new CompletionException(e);
                }
            }
        });
    }
    
    private CompletableFuture<CommandResult<C>> executeCommand(final CommandContext<C> context, final CommandInput commandInput) {
        context.store("__raw_input__", commandInput.copy());
        try {
            if (this.commandManager.preprocessContext(context, commandInput) == State.ACCEPTED) {
                return this.executionCoordinator().coordinateExecution(this.commandManager.commandTree(), context, commandInput);
            }
        }
        catch (final Exception e) {
            return CompletableFutures.failedFuture(e);
        }
        return CompletableFuture.completedFuture((CommandResult<C>)null);
    }
    
    @Override
    public ExecutionCoordinator<C> executionCoordinator() {
        return this.executionCoordinator;
    }
}

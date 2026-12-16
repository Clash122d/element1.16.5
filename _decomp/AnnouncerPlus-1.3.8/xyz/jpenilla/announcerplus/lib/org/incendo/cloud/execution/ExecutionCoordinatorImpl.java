// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution;

import java.util.concurrent.CompletionStage;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.Suggestions;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.Suggestion;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.SuggestionMapper;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.CommandExecutionException;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.CommandParseException;
import java.util.concurrent.CompletionException;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.Command;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.tuple.Pair;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.services.State;
import java.util.concurrent.CompletableFuture;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CommandTree;
import java.util.concurrent.Semaphore;
import java.util.concurrent.Executor;
import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
final class ExecutionCoordinatorImpl<C> implements ExecutionCoordinator<C>
{
    static final Executor NON_SCHEDULING_EXECUTOR;
    private final Executor parsingExecutor;
    private final Executor suggestionsExecutor;
    private final Executor defaultExecutionExecutor;
    private final Semaphore executionLock;
    
    ExecutionCoordinatorImpl(final Executor parsingExecutor, final Executor suggestionsExecutor, final Executor defaultExecutionExecutor, final boolean syncExecution) {
        this.parsingExecutor = orRunNow(parsingExecutor);
        this.suggestionsExecutor = orRunNow(suggestionsExecutor);
        this.defaultExecutionExecutor = orRunNow(defaultExecutionExecutor);
        this.executionLock = (syncExecution ? new Semaphore(1) : null);
    }
    
    private static Executor orRunNow(final Executor e) {
        return (e == null) ? ExecutionCoordinator.nonSchedulingExecutor() : e;
    }
    
    @Override
    public CompletableFuture<CommandResult<C>> coordinateExecution(final CommandTree<C> commandTree, final CommandContext<C> commandContext, final CommandInput commandInput) {
        return commandTree.parse(commandContext, commandInput, this.parsingExecutor).thenApplyAsync(command -> {
            final boolean passedPostprocessing = commandTree.commandManager().postprocessContext(commandContext, command) == State.ACCEPTED;
            return Pair.of(command, passedPostprocessing);
        }, this.parsingExecutor).thenComposeAsync(preprocessResult -> {
            if (!preprocessResult.second()) {
                return CompletableFuture.completedFuture(CommandResult.of((CommandContext<Object>)commandContext));
            }
            else {
                if (this.executionLock != null) {
                    try {
                        this.executionLock.acquire();
                    }
                    catch (final InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
                CompletableFuture<CommandResult<C>> commandResultFuture = null;
                try {
                    commandResultFuture = preprocessResult.first().commandExecutionHandler().executeFuture(commandContext).exceptionally(exception -> {
                        Throwable workingException;
                        if (exception instanceof CompletionException) {
                            workingException = exception.getCause();
                        }
                        else {
                            workingException = exception;
                        }
                        if (workingException instanceof CommandParseException) {
                            throw (CommandParseException)workingException;
                        }
                        else if (workingException instanceof CommandExecutionException) {
                            throw (CommandExecutionException)workingException;
                        }
                        else {
                            throw new CommandExecutionException(workingException, commandContext);
                        }
                    }).thenApply(v -> CommandResult.of((CommandContext<Object>)commandContext));
                }
                finally {
                    if (this.executionLock != null) {
                        if (commandResultFuture != null) {
                            commandResultFuture.whenComplete(($, $$) -> this.executionLock.release());
                        }
                        else {
                            this.executionLock.release();
                        }
                    }
                }
                return (CompletableFuture<CommandResult<Object>>)commandResultFuture;
            }
        }, this.defaultExecutionExecutor);
    }
    
    @Override
    public <S extends Suggestion> CompletableFuture<Suggestions<C, S>> coordinateSuggestions(final CommandTree<C> commandTree, final CommandContext<C> context, final CommandInput commandInput, final SuggestionMapper<S> mapper) {
        return commandTree.getSuggestions(context, commandInput, mapper, this.suggestionsExecutor);
    }
    
    static {
        NON_SCHEDULING_EXECUTOR = new NonSchedulingExecutor();
    }
    
    private static final class NonSchedulingExecutor implements Executor
    {
        @Override
        public void execute(final Runnable command) {
            command.run();
        }
    }
}

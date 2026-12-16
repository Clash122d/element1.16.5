// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution;

import java.util.concurrent.ForkJoinPool;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.Suggestions;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.Suggestion;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.SuggestionMapper;
import java.util.concurrent.CompletableFuture;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CommandTree;
import java.util.concurrent.Executor;
import org.checkerframework.dataflow.qual.Pure;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public interface ExecutionCoordinator<C>
{
    @Pure
    default <C> Builder<C> builder() {
        return new ExecutionCoordinatorBuilderImpl<C>();
    }
    
    @Pure
    default <C> ExecutionCoordinator<C> simpleCoordinator() {
        return builder().build();
    }
    
    @Pure
    default <C> ExecutionCoordinator<C> coordinatorFor(final Executor executor) {
        return builder().executor(executor).build();
    }
    
    @Pure
    default <C> ExecutionCoordinator<C> asyncCoordinator() {
        return builder().commonPoolExecutor().build();
    }
    
    CompletableFuture<CommandResult<C>> coordinateExecution(final CommandTree<C> commandTree, final CommandContext<C> commandContext, final CommandInput commandInput);
    
     <S extends Suggestion> CompletableFuture<Suggestions<C, S>> coordinateSuggestions(final CommandTree<C> commandTree, final CommandContext<C> context, final CommandInput commandInput, final SuggestionMapper<S> mapper);
    
    @Pure
    default Executor nonSchedulingExecutor() {
        return ExecutionCoordinatorImpl.NON_SCHEDULING_EXECUTOR;
    }
    
    @API(status = API.Status.STABLE)
    public interface Builder<C>
    {
        default Builder<C> executor(final Executor executor) {
            return this.parsingExecutor(executor).suggestionsExecutor(executor).executionSchedulingExecutor(executor);
        }
        
        default Builder<C> commonPoolExecutor() {
            return this.executor(ForkJoinPool.commonPool());
        }
        
        Builder<C> parsingExecutor(final Executor executor);
        
        Builder<C> suggestionsExecutor(final Executor executor);
        
        Builder<C> executionSchedulingExecutor(final Executor executor);
        
        default Builder<C> synchronizeExecution() {
            return this.synchronizeExecution(true);
        }
        
        Builder<C> synchronizeExecution(final boolean synchronizeExecution);
        
        ExecutionCoordinator<C> build();
    }
}

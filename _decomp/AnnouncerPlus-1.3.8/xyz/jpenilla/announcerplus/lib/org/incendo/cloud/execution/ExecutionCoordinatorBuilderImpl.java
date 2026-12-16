// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution;

import java.util.Objects;
import java.util.concurrent.Executor;
import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
final class ExecutionCoordinatorBuilderImpl<C> implements ExecutionCoordinator.Builder<C>
{
    private Executor parsingExecutor;
    private Executor suggestionsExecutor;
    private Executor executionSchedulingExecutor;
    private boolean synchronizeExecution;
    
    ExecutionCoordinatorBuilderImpl() {
        this.synchronizeExecution = false;
    }
    
    @Override
    public ExecutionCoordinator.Builder<C> parsingExecutor(final Executor executor) {
        Objects.requireNonNull(executor, "executor");
        this.parsingExecutor = executor;
        return this;
    }
    
    @Override
    public ExecutionCoordinator.Builder<C> suggestionsExecutor(final Executor executor) {
        Objects.requireNonNull(executor, "executor");
        this.suggestionsExecutor = executor;
        return this;
    }
    
    @Override
    public ExecutionCoordinator.Builder<C> executionSchedulingExecutor(final Executor executor) {
        Objects.requireNonNull(executor, "executor");
        this.executionSchedulingExecutor = executor;
        return this;
    }
    
    @Override
    public ExecutionCoordinator.Builder<C> synchronizeExecution(final boolean synchronizeExecution) {
        this.synchronizeExecution = synchronizeExecution;
        return this;
    }
    
    @Override
    public ExecutionCoordinator<C> build() {
        return new ExecutionCoordinatorImpl<C>(this.parsingExecutor, this.suggestionsExecutor, this.executionSchedulingExecutor, this.synchronizeExecution);
    }
}

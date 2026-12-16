// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.concurrent;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function.FailableConsumer;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function.FailableSupplier;
import java.util.concurrent.Future;
import java.util.concurrent.ExecutorService;

public class BackgroundInitializer<T> extends AbstractConcurrentInitializer<T, Exception>
{
    private ExecutorService externalExecutor;
    private ExecutorService executor;
    private Future<T> future;
    
    public static <T> Builder<BackgroundInitializer<T>, T> builder() {
        return new Builder<BackgroundInitializer<T>, T>();
    }
    
    protected BackgroundInitializer() {
        this(null);
    }
    
    protected BackgroundInitializer(final ExecutorService exec) {
        this.setExternalExecutor(exec);
    }
    
    private BackgroundInitializer(final FailableSupplier<T, ConcurrentException> initializer, final FailableConsumer<T, ConcurrentException> closer, final ExecutorService exec) {
        super(initializer, closer);
        this.setExternalExecutor(exec);
    }
    
    private ExecutorService createExecutor() {
        return Executors.newFixedThreadPool(this.getTaskCount());
    }
    
    private Callable<T> createTask(final ExecutorService execDestroy) {
        return new InitializationTask(execDestroy);
    }
    
    @Override
    public T get() throws ConcurrentException {
        try {
            return this.getFuture().get();
        }
        catch (final ExecutionException execex) {
            ConcurrentUtils.handleCause(execex);
            return null;
        }
        catch (final InterruptedException iex) {
            Thread.currentThread().interrupt();
            throw new ConcurrentException(iex);
        }
    }
    
    protected final synchronized ExecutorService getActiveExecutor() {
        return this.executor;
    }
    
    public final synchronized ExecutorService getExternalExecutor() {
        return this.externalExecutor;
    }
    
    public synchronized Future<T> getFuture() {
        if (this.future == null) {
            throw new IllegalStateException("start() must be called first!");
        }
        return this.future;
    }
    
    protected int getTaskCount() {
        return 1;
    }
    
    @Override
    protected Exception getTypedException(final Exception e) {
        return new Exception(e);
    }
    
    public synchronized boolean isInitialized() {
        if (this.future == null || !this.future.isDone()) {
            return false;
        }
        try {
            this.future.get();
            return true;
        }
        catch (final CancellationException | ExecutionException | InterruptedException e) {
            return false;
        }
    }
    
    public synchronized boolean isStarted() {
        return this.future != null;
    }
    
    public final synchronized void setExternalExecutor(final ExecutorService externalExecutor) {
        if (this.isStarted()) {
            throw new IllegalStateException("Cannot set ExecutorService after start()!");
        }
        this.externalExecutor = externalExecutor;
    }
    
    public synchronized boolean start() {
        if (!this.isStarted()) {
            this.executor = this.getExternalExecutor();
            ExecutorService tempExec;
            if (this.executor == null) {
                tempExec = (this.executor = this.createExecutor());
            }
            else {
                tempExec = null;
            }
            this.future = this.executor.submit(this.createTask(tempExec));
            return true;
        }
        return false;
    }
    
    public static class Builder<I extends BackgroundInitializer<T>, T> extends AbstractBuilder<I, T, Builder<I, T>, Exception>
    {
        private ExecutorService externalExecutor;
        
        @Override
        public I get() {
            return (I)new BackgroundInitializer(this.getInitializer(), this.getCloser(), this.externalExecutor, null);
        }
        
        public Builder<I, T> setExternalExecutor(final ExecutorService externalExecutor) {
            this.externalExecutor = externalExecutor;
            return this.asThis();
        }
    }
    
    private final class InitializationTask implements Callable<T>
    {
        private final ExecutorService execFinally;
        
        InitializationTask(final ExecutorService exec) {
            this.execFinally = exec;
        }
        
        @Override
        public T call() throws Exception {
            try {
                return BackgroundInitializer.this.initialize();
            }
            finally {
                if (this.execFinally != null) {
                    this.execFinally.shutdown();
                }
            }
        }
    }
}

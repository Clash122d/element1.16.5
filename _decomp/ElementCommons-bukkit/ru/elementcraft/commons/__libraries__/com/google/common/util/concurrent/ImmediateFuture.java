// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.util.concurrent;

import ru.elementcraft.commons.__libraries__.javax.annotation.CheckForNull;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.GwtCompatible;

@ElementTypesAreNonnullByDefault
@GwtCompatible
class ImmediateFuture<V> implements ListenableFuture<V>
{
    static final ListenableFuture<?> NULL;
    private static final Logger log;
    @ParametricNullness
    private final V value;
    
    ImmediateFuture(@ParametricNullness final V value) {
        this.value = value;
    }
    
    @Override
    public void addListener(final Runnable listener, final Executor executor) {
        Preconditions.checkNotNull(listener, (Object)"Runnable was null.");
        Preconditions.checkNotNull(executor, (Object)"Executor was null.");
        try {
            executor.execute(listener);
        }
        catch (final RuntimeException e) {
            ImmediateFuture.log.log(Level.SEVERE, "RuntimeException while executing runnable " + listener + " with executor " + executor, e);
        }
    }
    
    @Override
    public boolean cancel(final boolean mayInterruptIfRunning) {
        return false;
    }
    
    @ParametricNullness
    @Override
    public V get() {
        return this.value;
    }
    
    @ParametricNullness
    @Override
    public V get(final long timeout, final TimeUnit unit) throws ExecutionException {
        Preconditions.checkNotNull(unit);
        return this.get();
    }
    
    @Override
    public boolean isCancelled() {
        return false;
    }
    
    @Override
    public boolean isDone() {
        return true;
    }
    
    @Override
    public String toString() {
        return super.toString() + "[status=SUCCESS, result=[" + this.value + "]]";
    }
    
    static {
        NULL = new ImmediateFuture<Object>(null);
        log = Logger.getLogger(ImmediateFuture.class.getName());
    }
    
    static final class ImmediateFailedFuture<V> extends TrustedFuture<V>
    {
        ImmediateFailedFuture(final Throwable thrown) {
            this.setException(thrown);
        }
    }
    
    static final class ImmediateCancelledFuture<V> extends TrustedFuture<V>
    {
        @CheckForNull
        static final ImmediateCancelledFuture<Object> INSTANCE;
        
        ImmediateCancelledFuture() {
            this.cancel(false);
        }
        
        static {
            INSTANCE = (AbstractFuture.GENERATE_CANCELLATION_CAUSES ? null : new ImmediateCancelledFuture<Object>());
        }
    }
}

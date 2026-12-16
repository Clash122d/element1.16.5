// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.internal.exception;

import me.lucko.helper.interfaces.Delegate;
import me.lucko.helper.internal.exception.types.EventHandlerException;
import me.lucko.helper.internal.exception.types.PromiseChainException;
import me.lucko.helper.internal.exception.types.SchedulerTaskException;
import org.bukkit.event.Event;
import me.lucko.helper.Events;
import me.lucko.helper.internal.exception.events.HelperExceptionEvent;
import me.lucko.helper.utils.Log;
import java.util.concurrent.atomic.AtomicBoolean;

public final class HelperExceptions
{
    private static final ThreadLocal<AtomicBoolean> NOT_TODAY_STACK_OVERFLOW_EXCEPTION;
    
    private HelperExceptions() {
    }
    
    private static void log(final InternalException exception) {
        Log.severe(exception.getMessage(), exception);
        final AtomicBoolean firing = HelperExceptions.NOT_TODAY_STACK_OVERFLOW_EXCEPTION.get();
        if (firing.compareAndSet(false, true)) {
            try {
                Events.call(new HelperExceptionEvent(exception));
            }
            finally {
                firing.set(false);
            }
        }
    }
    
    public static void reportScheduler(final Throwable throwable) {
        log(new SchedulerTaskException(throwable));
    }
    
    public static void reportPromise(final Throwable throwable) {
        log(new PromiseChainException(throwable));
    }
    
    public static void reportEvent(final Object event, final Throwable throwable) {
        log(new EventHandlerException(throwable, event));
    }
    
    public static Runnable wrapSchedulerTask(final Runnable runnable) {
        return new SchedulerWrappedRunnable(runnable);
    }
    
    static {
        NOT_TODAY_STACK_OVERFLOW_EXCEPTION = ThreadLocal.withInitial(() -> new AtomicBoolean(false));
    }
    
    private static final class SchedulerWrappedRunnable implements Runnable, Delegate<Runnable>
    {
        private final Runnable delegate;
        
        private SchedulerWrappedRunnable(final Runnable delegate) {
            this.delegate = delegate;
        }
        
        @Override
        public void run() {
            try {
                this.delegate.run();
            }
            catch (final Throwable t) {
                HelperExceptions.reportScheduler(t);
            }
        }
        
        @Override
        public Runnable getDelegate() {
            return this.delegate;
        }
    }
}

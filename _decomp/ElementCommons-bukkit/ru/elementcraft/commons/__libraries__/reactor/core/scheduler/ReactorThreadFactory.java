// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.scheduler;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.NonNull;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.function.BiConsumer;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Supplier;
import java.util.concurrent.ThreadFactory;

class ReactorThreadFactory implements ThreadFactory, Supplier<String>, Thread.UncaughtExceptionHandler
{
    private final String name;
    private final AtomicLong counterReference;
    private final boolean daemon;
    private final boolean rejectBlocking;
    @Nullable
    private final BiConsumer<Thread, Throwable> uncaughtExceptionHandler;
    
    ReactorThreadFactory(final String name, final AtomicLong counterReference, final boolean daemon, final boolean rejectBlocking, @Nullable final BiConsumer<Thread, Throwable> uncaughtExceptionHandler) {
        this.name = name;
        this.counterReference = counterReference;
        this.daemon = daemon;
        this.rejectBlocking = rejectBlocking;
        this.uncaughtExceptionHandler = uncaughtExceptionHandler;
    }
    
    @Override
    public final Thread newThread(@NonNull final Runnable runnable) {
        final String newThreadName = this.name + "-" + this.counterReference.incrementAndGet();
        final Thread t = this.rejectBlocking ? new NonBlockingThread(runnable, newThreadName) : new Thread(runnable, newThreadName);
        if (this.daemon) {
            t.setDaemon(true);
        }
        if (this.uncaughtExceptionHandler != null) {
            t.setUncaughtExceptionHandler(this);
        }
        return t;
    }
    
    @Override
    public void uncaughtException(final Thread t, final Throwable e) {
        if (this.uncaughtExceptionHandler == null) {
            return;
        }
        this.uncaughtExceptionHandler.accept(t, e);
    }
    
    @Override
    public final String get() {
        return this.name;
    }
    
    static final class NonBlockingThread extends Thread implements NonBlocking
    {
        public NonBlockingThread(final Runnable target, final String name) {
            super(target, name);
        }
    }
}

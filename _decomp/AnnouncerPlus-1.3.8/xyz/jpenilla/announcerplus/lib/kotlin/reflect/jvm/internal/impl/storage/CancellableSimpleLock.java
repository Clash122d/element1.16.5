// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.concurrent.locks.Lock;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

public final class CancellableSimpleLock extends DefaultSimpleLock
{
    @NotNull
    private final Runnable checkCancelled;
    @NotNull
    private final Function1<InterruptedException, Unit> interruptedExceptionHandler;
    
    public CancellableSimpleLock(@NotNull final Lock lock, @NotNull final Runnable checkCancelled, @NotNull final Function1<? super InterruptedException, Unit> interruptedExceptionHandler) {
        Intrinsics.checkNotNullParameter(lock, "lock");
        Intrinsics.checkNotNullParameter(checkCancelled, "checkCancelled");
        Intrinsics.checkNotNullParameter(interruptedExceptionHandler, "interruptedExceptionHandler");
        super(lock);
        this.checkCancelled = checkCancelled;
        this.interruptedExceptionHandler = (Function1<InterruptedException, Unit>)interruptedExceptionHandler;
    }
    
    public CancellableSimpleLock(@NotNull final Runnable checkCancelled, @NotNull final Function1<? super InterruptedException, Unit> interruptedExceptionHandler) {
        Intrinsics.checkNotNullParameter(checkCancelled, "checkCancelled");
        Intrinsics.checkNotNullParameter(interruptedExceptionHandler, "interruptedExceptionHandler");
        this(new ReentrantLock(), checkCancelled, interruptedExceptionHandler);
    }
    
    @Override
    public void lock() {
        try {
            while (!this.getLock().tryLock(50L, TimeUnit.MILLISECONDS)) {
                this.checkCancelled.run();
            }
        }
        catch (final InterruptedException e) {
            this.interruptedExceptionHandler.invoke(e);
        }
    }
}

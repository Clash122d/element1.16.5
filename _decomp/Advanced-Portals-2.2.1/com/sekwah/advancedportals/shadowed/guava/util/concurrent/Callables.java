// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.guava.util.concurrent;

import com.sekwah.advancedportals.shadowed.guava.base.Supplier;
import com.sekwah.advancedportals.shadowed.guava.annotations.GwtIncompatible;
import com.sekwah.advancedportals.shadowed.guava.annotations.J2ktIncompatible;
import com.sekwah.advancedportals.shadowed.guava.base.Preconditions;
import java.util.concurrent.Callable;
import com.sekwah.advancedportals.shadowed.guava.annotations.GwtCompatible;

@ElementTypesAreNonnullByDefault
@GwtCompatible(emulated = true)
public final class Callables
{
    private Callables() {
    }
    
    public static <T> Callable<T> returning(@ParametricNullness final T value) {
        return (Callable<T>)(() -> value);
    }
    
    @J2ktIncompatible
    @GwtIncompatible
    public static <T> AsyncCallable<T> asAsyncCallable(final Callable<T> callable, final ListeningExecutorService listeningExecutorService) {
        Preconditions.checkNotNull(callable);
        Preconditions.checkNotNull(listeningExecutorService);
        return () -> listeningExecutorService.submit((Callable<Object>)callable);
    }
    
    @J2ktIncompatible
    @GwtIncompatible
    static <T> Callable<T> threadRenaming(final Callable<T> callable, final Supplier<String> nameSupplier) {
        Preconditions.checkNotNull(nameSupplier);
        Preconditions.checkNotNull(callable);
        return (Callable<T>)(() -> {
            final Thread currentThread = Thread.currentThread();
            final String oldName = currentThread.getName();
            final boolean restoreName = trySetName(nameSupplier.get(), currentThread);
            try {
                return callable.call();
            }
            finally {
                if (restoreName) {
                    trySetName(oldName, currentThread);
                }
            }
        });
    }
    
    @J2ktIncompatible
    @GwtIncompatible
    static Runnable threadRenaming(final Runnable task, final Supplier<String> nameSupplier) {
        Preconditions.checkNotNull(nameSupplier);
        Preconditions.checkNotNull(task);
        return () -> {
            final Thread currentThread = Thread.currentThread();
            final String oldName = currentThread.getName();
            final boolean restoreName = trySetName(nameSupplier.get(), currentThread);
            try {
                task.run();
            }
            finally {
                if (restoreName) {
                    trySetName(oldName, currentThread);
                }
            }
        };
    }
    
    @J2ktIncompatible
    @GwtIncompatible
    private static boolean trySetName(final String threadName, final Thread currentThread) {
        try {
            currentThread.setName(threadName);
            return true;
        }
        catch (final SecurityException e) {
            return false;
        }
    }
}

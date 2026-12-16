// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Disposables;
import java.util.Objects;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;

final class OperatorDisposables
{
    static final Disposable DISPOSED;
    
    public static <T> boolean set(final AtomicReferenceFieldUpdater<T, Disposable> updater, final T holder, @Nullable final Disposable newValue) {
        while (true) {
            final Disposable current = updater.get(holder);
            if (current == OperatorDisposables.DISPOSED) {
                if (newValue != null) {
                    newValue.dispose();
                }
                return false;
            }
            if (updater.compareAndSet(holder, current, newValue)) {
                if (current != null) {
                    current.dispose();
                }
                return true;
            }
        }
    }
    
    public static <T> boolean setOnce(final AtomicReferenceFieldUpdater<T, Disposable> updater, final T holder, final Disposable newValue, final Consumer<RuntimeException> errorCallback) {
        Objects.requireNonNull(newValue, "newValue is null");
        if (!updater.compareAndSet(holder, null, newValue)) {
            newValue.dispose();
            if (updater.get(holder) != OperatorDisposables.DISPOSED) {
                errorCallback.accept(new IllegalStateException("Disposable already pushed"));
            }
            return false;
        }
        return true;
    }
    
    public static <T> boolean replace(final AtomicReferenceFieldUpdater<T, Disposable> updater, final T holder, @Nullable final Disposable newValue) {
        while (true) {
            final Disposable current = updater.get(holder);
            if (current == OperatorDisposables.DISPOSED) {
                if (newValue != null) {
                    newValue.dispose();
                }
                return false;
            }
            if (updater.compareAndSet(holder, current, newValue)) {
                return true;
            }
        }
    }
    
    public static <T> boolean dispose(final AtomicReferenceFieldUpdater<T, Disposable> updater, final T holder) {
        Disposable current = updater.get(holder);
        final Disposable d = OperatorDisposables.DISPOSED;
        if (current != d) {
            current = updater.getAndSet(holder, d);
            if (current != d) {
                if (current != null) {
                    current.dispose();
                }
                return true;
            }
        }
        return false;
    }
    
    public static boolean validate(@Nullable final Disposable current, final Disposable next, final Consumer<RuntimeException> errorCallback) {
        if (next == null) {
            errorCallback.accept(new NullPointerException("next is null"));
            return false;
        }
        if (current != null) {
            next.dispose();
            errorCallback.accept(new IllegalStateException("Disposable already pushed"));
            return false;
        }
        return true;
    }
    
    public static <T> boolean trySet(final AtomicReferenceFieldUpdater<T, Disposable> updater, final T holder, final Disposable newValue) {
        if (!updater.compareAndSet(holder, null, newValue)) {
            if (updater.get(holder) == OperatorDisposables.DISPOSED) {
                newValue.dispose();
            }
            return false;
        }
        return true;
    }
    
    public static boolean isDisposed(final Disposable d) {
        return d == OperatorDisposables.DISPOSED;
    }
    
    static {
        DISPOSED = Disposables.disposed();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.ProtocolViolationException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;

public enum DisposableHelper implements Disposable
{
    DISPOSED;
    
    public static boolean isDisposed(final Disposable d) {
        return d == DisposableHelper.DISPOSED;
    }
    
    public static boolean set(final AtomicReference<Disposable> field, final Disposable d) {
        while (true) {
            final Disposable current = field.get();
            if (current == DisposableHelper.DISPOSED) {
                if (d != null) {
                    d.dispose();
                }
                return false;
            }
            if (field.compareAndSet(current, d)) {
                if (current != null) {
                    current.dispose();
                }
                return true;
            }
        }
    }
    
    public static boolean setOnce(final AtomicReference<Disposable> field, final Disposable d) {
        Objects.requireNonNull(d, "d is null");
        if (!field.compareAndSet(null, d)) {
            d.dispose();
            if (field.get() != DisposableHelper.DISPOSED) {
                reportDisposableSet();
            }
            return false;
        }
        return true;
    }
    
    public static boolean replace(final AtomicReference<Disposable> field, final Disposable d) {
        while (true) {
            final Disposable current = field.get();
            if (current == DisposableHelper.DISPOSED) {
                if (d != null) {
                    d.dispose();
                }
                return false;
            }
            if (field.compareAndSet(current, d)) {
                return true;
            }
        }
    }
    
    public static boolean dispose(final AtomicReference<Disposable> field) {
        Disposable current = field.get();
        final Disposable d = DisposableHelper.DISPOSED;
        if (current != d) {
            current = field.getAndSet(d);
            if (current != d) {
                if (current != null) {
                    current.dispose();
                }
                return true;
            }
        }
        return false;
    }
    
    public static boolean validate(final Disposable current, final Disposable next) {
        if (next == null) {
            RxJavaPlugins.onError(new NullPointerException("next is null"));
            return false;
        }
        if (current != null) {
            next.dispose();
            reportDisposableSet();
            return false;
        }
        return true;
    }
    
    public static void reportDisposableSet() {
        RxJavaPlugins.onError(new ProtocolViolationException("Disposable already set!"));
    }
    
    public static boolean trySet(final AtomicReference<Disposable> field, final Disposable d) {
        if (!field.compareAndSet(null, d)) {
            if (field.get() == DisposableHelper.DISPOSED) {
                d.dispose();
            }
            return false;
        }
        return true;
    }
    
    @Override
    public void dispose() {
    }
    
    @Override
    public boolean isDisposed() {
        return true;
    }
}

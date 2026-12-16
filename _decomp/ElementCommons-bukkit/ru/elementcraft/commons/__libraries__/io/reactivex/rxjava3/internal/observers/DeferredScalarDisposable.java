// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;

public class DeferredScalarDisposable<T> extends BasicIntQueueDisposable<T>
{
    private static final long serialVersionUID = -5502432239815349361L;
    protected final Observer<? super T> downstream;
    protected T value;
    static final int TERMINATED = 2;
    static final int DISPOSED = 4;
    static final int FUSED_EMPTY = 8;
    static final int FUSED_READY = 16;
    static final int FUSED_CONSUMED = 32;
    
    public DeferredScalarDisposable(final Observer<? super T> downstream) {
        this.downstream = downstream;
    }
    
    @Override
    public final int requestFusion(final int mode) {
        if ((mode & 0x2) != 0x0) {
            this.lazySet(8);
            return 2;
        }
        return 0;
    }
    
    public final void complete(final T value) {
        final int state = this.get();
        if ((state & 0x36) != 0x0) {
            return;
        }
        final Observer<? super T> a = this.downstream;
        if (state == 8) {
            this.value = value;
            this.lazySet(16);
            a.onNext(null);
        }
        else {
            this.lazySet(2);
            a.onNext(value);
        }
        if (this.get() != 4) {
            a.onComplete();
        }
    }
    
    public final void error(final Throwable t) {
        final int state = this.get();
        if ((state & 0x36) != 0x0) {
            RxJavaPlugins.onError(t);
            return;
        }
        this.lazySet(2);
        this.downstream.onError(t);
    }
    
    public final void complete() {
        final int state = this.get();
        if ((state & 0x36) != 0x0) {
            return;
        }
        this.lazySet(2);
        this.downstream.onComplete();
    }
    
    @Nullable
    @Override
    public final T poll() {
        if (this.get() == 16) {
            final T v = this.value;
            this.value = null;
            this.lazySet(32);
            return v;
        }
        return null;
    }
    
    @Override
    public final boolean isEmpty() {
        return this.get() != 16;
    }
    
    @Override
    public final void clear() {
        this.lazySet(32);
        this.value = null;
    }
    
    @Override
    public void dispose() {
        this.set(4);
        this.value = null;
    }
    
    public final boolean tryDispose() {
        return this.getAndSet(4) != 4;
    }
    
    @Override
    public final boolean isDisposed() {
        return this.get() == 4;
    }
}

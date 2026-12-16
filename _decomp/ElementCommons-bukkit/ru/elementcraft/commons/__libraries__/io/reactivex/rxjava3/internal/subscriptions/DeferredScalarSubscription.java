// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;

public class DeferredScalarSubscription<T> extends BasicIntQueueSubscription<T>
{
    private static final long serialVersionUID = -2151279923272604993L;
    protected final Subscriber<? super T> downstream;
    protected T value;
    static final int NO_REQUEST_NO_VALUE = 0;
    static final int NO_REQUEST_HAS_VALUE = 1;
    static final int HAS_REQUEST_NO_VALUE = 2;
    static final int HAS_REQUEST_HAS_VALUE = 3;
    static final int CANCELLED = 4;
    static final int FUSED_EMPTY = 8;
    static final int FUSED_READY = 16;
    static final int FUSED_CONSUMED = 32;
    
    public DeferredScalarSubscription(final Subscriber<? super T> downstream) {
        this.downstream = downstream;
    }
    
    @Override
    public final void request(final long n) {
        if (!SubscriptionHelper.validate(n)) {
            return;
        }
        while (true) {
            final int state = this.get();
            if ((state & 0xFFFFFFFE) != 0x0) {
                return;
            }
            if (state == 1) {
                if (this.compareAndSet(1, 3)) {
                    final T v = this.value;
                    if (v != null) {
                        this.value = null;
                        final Subscriber<? super T> a = this.downstream;
                        a.onNext(v);
                        if (this.get() != 4) {
                            a.onComplete();
                        }
                    }
                }
                return;
            }
            if (this.compareAndSet(0, 2)) {
                return;
            }
        }
    }
    
    public final void complete(final T v) {
        int state = this.get();
        while (state != 8) {
            if ((state & 0xFFFFFFFD) != 0x0) {
                return;
            }
            if (state == 2) {
                this.lazySet(3);
                final Subscriber<? super T> a = this.downstream;
                a.onNext(v);
                if (this.get() != 4) {
                    a.onComplete();
                }
                return;
            }
            this.value = v;
            if (this.compareAndSet(0, 1)) {
                return;
            }
            state = this.get();
            if (state == 4) {
                this.value = null;
                return;
            }
        }
        this.value = v;
        this.lazySet(16);
        final Subscriber<? super T> a = this.downstream;
        a.onNext(null);
        if (this.get() != 4) {
            a.onComplete();
        }
    }
    
    @Override
    public final int requestFusion(final int mode) {
        if ((mode & 0x2) != 0x0) {
            this.lazySet(8);
            return 2;
        }
        return 0;
    }
    
    @Nullable
    @Override
    public final T poll() {
        if (this.get() == 16) {
            this.lazySet(32);
            final T v = this.value;
            this.value = null;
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
    public void cancel() {
        this.set(4);
        this.value = null;
    }
    
    public final boolean isCancelled() {
        return this.get() == 4;
    }
    
    public final boolean tryCancel() {
        return this.getAndSet(4) != 4;
    }
}

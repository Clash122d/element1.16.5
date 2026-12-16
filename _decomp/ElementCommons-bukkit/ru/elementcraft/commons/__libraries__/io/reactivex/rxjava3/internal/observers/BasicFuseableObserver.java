// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.QueueDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;

public abstract class BasicFuseableObserver<T, R> implements Observer<T>, QueueDisposable<R>
{
    protected final Observer<? super R> downstream;
    protected Disposable upstream;
    protected QueueDisposable<T> qd;
    protected boolean done;
    protected int sourceMode;
    
    public BasicFuseableObserver(final Observer<? super R> downstream) {
        this.downstream = downstream;
    }
    
    @Override
    public final void onSubscribe(final Disposable d) {
        if (DisposableHelper.validate(this.upstream, d)) {
            this.upstream = d;
            if (d instanceof QueueDisposable) {
                this.qd = (QueueDisposable)d;
            }
            if (this.beforeDownstream()) {
                this.downstream.onSubscribe(this);
                this.afterDownstream();
            }
        }
    }
    
    protected boolean beforeDownstream() {
        return true;
    }
    
    protected void afterDownstream() {
    }
    
    @Override
    public void onError(final Throwable t) {
        if (this.done) {
            RxJavaPlugins.onError(t);
            return;
        }
        this.done = true;
        this.downstream.onError(t);
    }
    
    protected final void fail(final Throwable t) {
        Exceptions.throwIfFatal(t);
        this.upstream.dispose();
        this.onError(t);
    }
    
    @Override
    public void onComplete() {
        if (this.done) {
            return;
        }
        this.done = true;
        this.downstream.onComplete();
    }
    
    protected final int transitiveBoundaryFusion(final int mode) {
        final QueueDisposable<T> qd = this.qd;
        if (qd != null && (mode & 0x4) == 0x0) {
            final int m = qd.requestFusion(mode);
            if (m != 0) {
                this.sourceMode = m;
            }
            return m;
        }
        return 0;
    }
    
    @Override
    public void dispose() {
        this.upstream.dispose();
    }
    
    @Override
    public boolean isDisposed() {
        return this.upstream.isDisposed();
    }
    
    @Override
    public boolean isEmpty() {
        return this.qd.isEmpty();
    }
    
    @Override
    public void clear() {
        this.qd.clear();
    }
    
    @Override
    public final boolean offer(final R e) {
        throw new UnsupportedOperationException("Should not be called!");
    }
    
    @Override
    public final boolean offer(final R v1, final R v2) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}

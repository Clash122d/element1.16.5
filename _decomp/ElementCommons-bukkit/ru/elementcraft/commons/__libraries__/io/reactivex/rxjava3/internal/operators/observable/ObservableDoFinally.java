// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.QueueDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Action;

public final class ObservableDoFinally<T> extends AbstractObservableWithUpstream<T, T>
{
    final Action onFinally;
    
    public ObservableDoFinally(final ObservableSource<T> source, final Action onFinally) {
        super(source);
        this.onFinally = onFinally;
    }
    
    @Override
    protected void subscribeActual(final Observer<? super T> observer) {
        this.source.subscribe(new DoFinallyObserver<Object>((Observer<? super T>)observer, this.onFinally));
    }
    
    static final class DoFinallyObserver<T> extends BasicIntQueueDisposable<T> implements Observer<T>
    {
        private static final long serialVersionUID = 4109457741734051389L;
        final Observer<? super T> downstream;
        final Action onFinally;
        Disposable upstream;
        QueueDisposable<T> qd;
        boolean syncFused;
        
        DoFinallyObserver(final Observer<? super T> actual, final Action onFinally) {
            this.downstream = actual;
            this.onFinally = onFinally;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                if (d instanceof QueueDisposable) {
                    this.qd = (QueueDisposable)d;
                }
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            this.downstream.onNext(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.downstream.onError(t);
            this.runFinally();
        }
        
        @Override
        public void onComplete() {
            this.downstream.onComplete();
            this.runFinally();
        }
        
        @Override
        public void dispose() {
            this.upstream.dispose();
            this.runFinally();
        }
        
        @Override
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }
        
        @Override
        public int requestFusion(final int mode) {
            final QueueDisposable<T> qd = this.qd;
            if (qd != null && (mode & 0x4) == 0x0) {
                final int m = qd.requestFusion(mode);
                if (m != 0) {
                    this.syncFused = (m == 1);
                }
                return m;
            }
            return 0;
        }
        
        @Override
        public void clear() {
            this.qd.clear();
        }
        
        @Override
        public boolean isEmpty() {
            return this.qd.isEmpty();
        }
        
        @Nullable
        @Override
        public T poll() throws Throwable {
            final T v = this.qd.poll();
            if (v == null && this.syncFused) {
                this.runFinally();
            }
            return v;
        }
        
        void runFinally() {
            if (this.compareAndSet(0, 1)) {
                try {
                    this.onFinally.run();
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    RxJavaPlugins.onError(ex);
                }
            }
        }
    }
}

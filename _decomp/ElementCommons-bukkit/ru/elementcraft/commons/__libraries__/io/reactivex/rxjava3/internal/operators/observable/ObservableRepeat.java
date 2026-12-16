// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

public final class ObservableRepeat<T> extends AbstractObservableWithUpstream<T, T>
{
    final long count;
    
    public ObservableRepeat(final Observable<T> source, final long count) {
        super(source);
        this.count = count;
    }
    
    public void subscribeActual(final Observer<? super T> observer) {
        final SequentialDisposable sd = new SequentialDisposable();
        observer.onSubscribe(sd);
        final RepeatObserver<T> rs = new RepeatObserver<T>(observer, (this.count != Long.MAX_VALUE) ? (this.count - 1L) : Long.MAX_VALUE, sd, (ObservableSource<? extends T>)this.source);
        rs.subscribeNext();
    }
    
    static final class RepeatObserver<T> extends AtomicInteger implements Observer<T>
    {
        private static final long serialVersionUID = -7098360935104053232L;
        final Observer<? super T> downstream;
        final SequentialDisposable sd;
        final ObservableSource<? extends T> source;
        long remaining;
        
        RepeatObserver(final Observer<? super T> actual, final long count, final SequentialDisposable sd, final ObservableSource<? extends T> source) {
            this.downstream = actual;
            this.sd = sd;
            this.source = source;
            this.remaining = count;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            this.sd.replace(d);
        }
        
        @Override
        public void onNext(final T t) {
            this.downstream.onNext(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            final long r = this.remaining;
            if (r != Long.MAX_VALUE) {
                this.remaining = r - 1L;
            }
            if (r != 0L) {
                this.subscribeNext();
            }
            else {
                this.downstream.onComplete();
            }
        }
        
        void subscribeNext() {
            if (this.getAndIncrement() == 0) {
                int missed = 1;
                while (!this.sd.isDisposed()) {
                    this.source.subscribe(this);
                    missed = this.addAndGet(-missed);
                    if (missed == 0) {
                        return;
                    }
                }
            }
        }
    }
}

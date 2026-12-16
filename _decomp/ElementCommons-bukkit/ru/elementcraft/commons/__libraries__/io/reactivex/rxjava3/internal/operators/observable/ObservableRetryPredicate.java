// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.CompositeException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Predicate;

public final class ObservableRetryPredicate<T> extends AbstractObservableWithUpstream<T, T>
{
    final Predicate<? super Throwable> predicate;
    final long count;
    
    public ObservableRetryPredicate(final Observable<T> source, final long count, final Predicate<? super Throwable> predicate) {
        super(source);
        this.predicate = predicate;
        this.count = count;
    }
    
    public void subscribeActual(final Observer<? super T> observer) {
        final SequentialDisposable sa = new SequentialDisposable();
        observer.onSubscribe(sa);
        final RepeatObserver<T> rs = new RepeatObserver<T>(observer, this.count, this.predicate, sa, (ObservableSource<? extends T>)this.source);
        rs.subscribeNext();
    }
    
    static final class RepeatObserver<T> extends AtomicInteger implements Observer<T>
    {
        private static final long serialVersionUID = -7098360935104053232L;
        final Observer<? super T> downstream;
        final SequentialDisposable upstream;
        final ObservableSource<? extends T> source;
        final Predicate<? super Throwable> predicate;
        long remaining;
        
        RepeatObserver(final Observer<? super T> actual, final long count, final Predicate<? super Throwable> predicate, final SequentialDisposable sa, final ObservableSource<? extends T> source) {
            this.downstream = actual;
            this.upstream = sa;
            this.source = source;
            this.predicate = predicate;
            this.remaining = count;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            this.upstream.replace(d);
        }
        
        @Override
        public void onNext(final T t) {
            this.downstream.onNext(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            final long r = this.remaining;
            if (r != Long.MAX_VALUE) {
                this.remaining = r - 1L;
            }
            if (r == 0L) {
                this.downstream.onError(t);
            }
            else {
                boolean b;
                try {
                    b = this.predicate.test(t);
                }
                catch (final Throwable e) {
                    Exceptions.throwIfFatal(e);
                    this.downstream.onError(new CompositeException(new Throwable[] { t, e }));
                    return;
                }
                if (!b) {
                    this.downstream.onError(t);
                    return;
                }
                this.subscribeNext();
            }
        }
        
        @Override
        public void onComplete() {
            this.downstream.onComplete();
        }
        
        void subscribeNext() {
            if (this.getAndIncrement() == 0) {
                int missed = 1;
                while (!this.upstream.isDisposed()) {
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

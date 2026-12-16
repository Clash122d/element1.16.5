// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BooleanSupplier;

public final class ObservableRepeatUntil<T> extends AbstractObservableWithUpstream<T, T>
{
    final BooleanSupplier until;
    
    public ObservableRepeatUntil(final Observable<T> source, final BooleanSupplier until) {
        super(source);
        this.until = until;
    }
    
    public void subscribeActual(final Observer<? super T> observer) {
        final SequentialDisposable sd = new SequentialDisposable();
        observer.onSubscribe(sd);
        final RepeatUntilObserver<T> rs = new RepeatUntilObserver<T>(observer, this.until, sd, (ObservableSource<? extends T>)this.source);
        rs.subscribeNext();
    }
    
    static final class RepeatUntilObserver<T> extends AtomicInteger implements Observer<T>
    {
        private static final long serialVersionUID = -7098360935104053232L;
        final Observer<? super T> downstream;
        final SequentialDisposable upstream;
        final ObservableSource<? extends T> source;
        final BooleanSupplier stop;
        
        RepeatUntilObserver(final Observer<? super T> actual, final BooleanSupplier until, final SequentialDisposable sd, final ObservableSource<? extends T> source) {
            this.downstream = actual;
            this.upstream = sd;
            this.source = source;
            this.stop = until;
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
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            boolean b;
            try {
                b = this.stop.getAsBoolean();
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                this.downstream.onError(e);
                return;
            }
            if (b) {
                this.downstream.onComplete();
            }
            else {
                this.subscribeNext();
            }
        }
        
        void subscribeNext() {
            if (this.getAndIncrement() == 0) {
                int missed = 1;
                do {
                    this.source.subscribe(this);
                    missed = this.addAndGet(-missed);
                } while (missed != 0);
            }
        }
    }
}

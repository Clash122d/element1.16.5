// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Predicate;

public final class ObservableTakeUntilPredicate<T> extends AbstractObservableWithUpstream<T, T>
{
    final Predicate<? super T> predicate;
    
    public ObservableTakeUntilPredicate(final ObservableSource<T> source, final Predicate<? super T> predicate) {
        super(source);
        this.predicate = predicate;
    }
    
    public void subscribeActual(final Observer<? super T> observer) {
        this.source.subscribe(new TakeUntilPredicateObserver<Object>((Observer<? super T>)observer, (Predicate<? super T>)this.predicate));
    }
    
    static final class TakeUntilPredicateObserver<T> implements Observer<T>, Disposable
    {
        final Observer<? super T> downstream;
        final Predicate<? super T> predicate;
        Disposable upstream;
        boolean done;
        
        TakeUntilPredicateObserver(final Observer<? super T> downstream, final Predicate<? super T> predicate) {
            this.downstream = downstream;
            this.predicate = predicate;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                this.downstream.onSubscribe(this);
            }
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
        public void onNext(final T t) {
            if (!this.done) {
                this.downstream.onNext(t);
                boolean b;
                try {
                    b = this.predicate.test(t);
                }
                catch (final Throwable e) {
                    Exceptions.throwIfFatal(e);
                    this.upstream.dispose();
                    this.onError(e);
                    return;
                }
                if (b) {
                    this.done = true;
                    this.upstream.dispose();
                    this.downstream.onComplete();
                }
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (!this.done) {
                this.done = true;
                this.downstream.onError(t);
            }
            else {
                RxJavaPlugins.onError(t);
            }
        }
        
        @Override
        public void onComplete() {
            if (!this.done) {
                this.done = true;
                this.downstream.onComplete();
            }
        }
    }
}

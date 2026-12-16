// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Predicate;

public final class ObservableSkipWhile<T> extends AbstractObservableWithUpstream<T, T>
{
    final Predicate<? super T> predicate;
    
    public ObservableSkipWhile(final ObservableSource<T> source, final Predicate<? super T> predicate) {
        super(source);
        this.predicate = predicate;
    }
    
    public void subscribeActual(final Observer<? super T> observer) {
        this.source.subscribe(new SkipWhileObserver<Object>((Observer<? super T>)observer, (Predicate<? super T>)this.predicate));
    }
    
    static final class SkipWhileObserver<T> implements Observer<T>, Disposable
    {
        final Observer<? super T> downstream;
        final Predicate<? super T> predicate;
        Disposable upstream;
        boolean notSkipping;
        
        SkipWhileObserver(final Observer<? super T> actual, final Predicate<? super T> predicate) {
            this.downstream = actual;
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
            if (this.notSkipping) {
                this.downstream.onNext(t);
            }
            else {
                boolean b;
                try {
                    b = this.predicate.test(t);
                }
                catch (final Throwable e) {
                    Exceptions.throwIfFatal(e);
                    this.upstream.dispose();
                    this.downstream.onError(e);
                    return;
                }
                if (!b) {
                    this.notSkipping = true;
                    this.downstream.onNext(t);
                }
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            this.downstream.onComplete();
        }
    }
}

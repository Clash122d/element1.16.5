// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.CompositeException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Predicate;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;

public final class CompletableOnErrorComplete extends Completable
{
    final CompletableSource source;
    final Predicate<? super Throwable> predicate;
    
    public CompletableOnErrorComplete(final CompletableSource source, final Predicate<? super Throwable> predicate) {
        this.source = source;
        this.predicate = predicate;
    }
    
    @Override
    protected void subscribeActual(final CompletableObserver observer) {
        this.source.subscribe(new OnError(observer, this.predicate));
    }
    
    static final class OnError implements CompletableObserver
    {
        private final CompletableObserver downstream;
        private final Predicate<? super Throwable> predicate;
        
        OnError(final CompletableObserver observer, final Predicate<? super Throwable> predicate) {
            this.downstream = observer;
            this.predicate = predicate;
        }
        
        @Override
        public void onComplete() {
            this.downstream.onComplete();
        }
        
        @Override
        public void onError(final Throwable e) {
            boolean b;
            try {
                b = this.predicate.test(e);
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.downstream.onError(new CompositeException(new Throwable[] { e, ex }));
                return;
            }
            if (b) {
                this.downstream.onComplete();
            }
            else {
                this.downstream.onError(e);
            }
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            this.downstream.onSubscribe(d);
        }
    }
}

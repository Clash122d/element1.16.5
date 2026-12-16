// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.CompositeException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;

public final class CompletableDoOnEvent extends Completable
{
    final CompletableSource source;
    final Consumer<? super Throwable> onEvent;
    
    public CompletableDoOnEvent(final CompletableSource source, final Consumer<? super Throwable> onEvent) {
        this.source = source;
        this.onEvent = onEvent;
    }
    
    @Override
    protected void subscribeActual(final CompletableObserver observer) {
        this.source.subscribe(new DoOnEvent(observer));
    }
    
    final class DoOnEvent implements CompletableObserver
    {
        private final CompletableObserver observer;
        
        DoOnEvent(final CompletableObserver observer) {
            this.observer = observer;
        }
        
        @Override
        public void onComplete() {
            try {
                CompletableDoOnEvent.this.onEvent.accept(null);
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                this.observer.onError(e);
                return;
            }
            this.observer.onComplete();
        }
        
        @Override
        public void onError(Throwable e) {
            try {
                CompletableDoOnEvent.this.onEvent.accept(e);
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                e = new CompositeException(new Throwable[] { e, ex });
            }
            this.observer.onError(e);
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            this.observer.onSubscribe(d);
        }
    }
}

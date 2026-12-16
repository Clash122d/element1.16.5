// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.CompositeException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Action;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;

public final class MaybeDoOnTerminate<T> extends Maybe<T>
{
    final MaybeSource<T> source;
    final Action onTerminate;
    
    public MaybeDoOnTerminate(final MaybeSource<T> source, final Action onTerminate) {
        this.source = source;
        this.onTerminate = onTerminate;
    }
    
    @Override
    protected void subscribeActual(final MaybeObserver<? super T> observer) {
        this.source.subscribe(new DoOnTerminate(observer));
    }
    
    final class DoOnTerminate implements MaybeObserver<T>
    {
        final MaybeObserver<? super T> downstream;
        
        DoOnTerminate(final MaybeObserver<? super T> observer) {
            this.downstream = observer;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            this.downstream.onSubscribe(d);
        }
        
        @Override
        public void onSuccess(final T value) {
            try {
                MaybeDoOnTerminate.this.onTerminate.run();
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.downstream.onError(ex);
                return;
            }
            this.downstream.onSuccess(value);
        }
        
        @Override
        public void onError(Throwable e) {
            try {
                MaybeDoOnTerminate.this.onTerminate.run();
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                e = new CompositeException(new Throwable[] { e, ex });
            }
            this.downstream.onError(e);
        }
        
        @Override
        public void onComplete() {
            try {
                MaybeDoOnTerminate.this.onTerminate.run();
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.downstream.onError(ex);
                return;
            }
            this.downstream.onComplete();
        }
    }
}

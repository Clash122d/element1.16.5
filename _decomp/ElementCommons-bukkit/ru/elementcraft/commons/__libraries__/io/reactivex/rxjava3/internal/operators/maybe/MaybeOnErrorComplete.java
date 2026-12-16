// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.CompositeException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Predicate;

public final class MaybeOnErrorComplete<T> extends AbstractMaybeWithUpstream<T, T>
{
    final Predicate<? super Throwable> predicate;
    
    public MaybeOnErrorComplete(final MaybeSource<T> source, final Predicate<? super Throwable> predicate) {
        super(source);
        this.predicate = predicate;
    }
    
    @Override
    protected void subscribeActual(final MaybeObserver<? super T> observer) {
        this.source.subscribe(new OnErrorCompleteMultiObserver<Object>((MaybeObserver<? super T>)observer, this.predicate));
    }
    
    public static final class OnErrorCompleteMultiObserver<T> implements MaybeObserver<T>, SingleObserver<T>, Disposable
    {
        final MaybeObserver<? super T> downstream;
        final Predicate<? super Throwable> predicate;
        Disposable upstream;
        
        public OnErrorCompleteMultiObserver(final MaybeObserver<? super T> actual, final Predicate<? super Throwable> predicate) {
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
        public void onSuccess(final T value) {
            this.downstream.onSuccess(value);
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
        public void onComplete() {
            this.downstream.onComplete();
        }
        
        @Override
        public void dispose() {
            this.upstream.dispose();
        }
        
        @Override
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }
    }
}

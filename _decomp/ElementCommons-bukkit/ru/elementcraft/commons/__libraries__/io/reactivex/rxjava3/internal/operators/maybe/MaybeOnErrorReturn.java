// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.CompositeException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;

public final class MaybeOnErrorReturn<T> extends AbstractMaybeWithUpstream<T, T>
{
    final Function<? super Throwable, ? extends T> itemSupplier;
    
    public MaybeOnErrorReturn(final MaybeSource<T> source, final Function<? super Throwable, ? extends T> itemSupplier) {
        super(source);
        this.itemSupplier = itemSupplier;
    }
    
    @Override
    protected void subscribeActual(final MaybeObserver<? super T> observer) {
        this.source.subscribe(new OnErrorReturnMaybeObserver<Object>((MaybeObserver<? super T>)observer, (Function<? super Throwable, ? extends T>)this.itemSupplier));
    }
    
    static final class OnErrorReturnMaybeObserver<T> implements MaybeObserver<T>, Disposable
    {
        final MaybeObserver<? super T> downstream;
        final Function<? super Throwable, ? extends T> itemSupplier;
        Disposable upstream;
        
        OnErrorReturnMaybeObserver(final MaybeObserver<? super T> actual, final Function<? super Throwable, ? extends T> valueSupplier) {
            this.downstream = actual;
            this.itemSupplier = valueSupplier;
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
            T v;
            try {
                v = Objects.requireNonNull((T)this.itemSupplier.apply(e), "The itemSupplier returned a null value");
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.downstream.onError(new CompositeException(new Throwable[] { e, ex }));
                return;
            }
            this.downstream.onSuccess(v);
        }
        
        @Override
        public void onComplete() {
            this.downstream.onComplete();
        }
    }
}

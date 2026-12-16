// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.CompositeException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public final class SingleFlatMapNotification<T, R> extends Single<R>
{
    final SingleSource<T> source;
    final Function<? super T, ? extends SingleSource<? extends R>> onSuccessMapper;
    final Function<? super Throwable, ? extends SingleSource<? extends R>> onErrorMapper;
    
    public SingleFlatMapNotification(final SingleSource<T> source, final Function<? super T, ? extends SingleSource<? extends R>> onSuccessMapper, final Function<? super Throwable, ? extends SingleSource<? extends R>> onErrorMapper) {
        this.source = source;
        this.onSuccessMapper = onSuccessMapper;
        this.onErrorMapper = onErrorMapper;
    }
    
    @Override
    protected void subscribeActual(final SingleObserver<? super R> observer) {
        this.source.subscribe(new FlatMapSingleObserver<Object, Object>(observer, this.onSuccessMapper, this.onErrorMapper));
    }
    
    static final class FlatMapSingleObserver<T, R> extends AtomicReference<Disposable> implements SingleObserver<T>, Disposable
    {
        private static final long serialVersionUID = 4375739915521278546L;
        final SingleObserver<? super R> downstream;
        final Function<? super T, ? extends SingleSource<? extends R>> onSuccessMapper;
        final Function<? super Throwable, ? extends SingleSource<? extends R>> onErrorMapper;
        Disposable upstream;
        
        FlatMapSingleObserver(final SingleObserver<? super R> actual, final Function<? super T, ? extends SingleSource<? extends R>> onSuccessMapper, final Function<? super Throwable, ? extends SingleSource<? extends R>> onErrorMapper) {
            this.downstream = actual;
            this.onSuccessMapper = onSuccessMapper;
            this.onErrorMapper = onErrorMapper;
        }
        
        @Override
        public void dispose() {
            DisposableHelper.dispose(this);
            this.upstream.dispose();
        }
        
        @Override
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.get());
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
            SingleSource<? extends R> source;
            try {
                source = Objects.requireNonNull((SingleSource<? extends R>)this.onSuccessMapper.apply(value), "The onSuccessMapper returned a null SingleSource");
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.downstream.onError(ex);
                return;
            }
            if (!this.isDisposed()) {
                source.subscribe(new InnerObserver());
            }
        }
        
        @Override
        public void onError(final Throwable e) {
            SingleSource<? extends R> source;
            try {
                source = Objects.requireNonNull((SingleSource<? extends R>)this.onErrorMapper.apply(e), "The onErrorMapper returned a null SingleSource");
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.downstream.onError(new CompositeException(new Throwable[] { e, ex }));
                return;
            }
            if (!this.isDisposed()) {
                source.subscribe(new InnerObserver());
            }
        }
        
        final class InnerObserver implements SingleObserver<R>
        {
            @Override
            public void onSubscribe(final Disposable d) {
                DisposableHelper.setOnce(FlatMapSingleObserver.this, d);
            }
            
            @Override
            public void onSuccess(final R value) {
                FlatMapSingleObserver.this.downstream.onSuccess(value);
            }
            
            @Override
            public void onError(final Throwable e) {
                FlatMapSingleObserver.this.downstream.onError(e);
            }
        }
    }
}

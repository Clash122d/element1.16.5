// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public final class SingleFlatMap<T, R> extends Single<R>
{
    final SingleSource<? extends T> source;
    final Function<? super T, ? extends SingleSource<? extends R>> mapper;
    
    public SingleFlatMap(final SingleSource<? extends T> source, final Function<? super T, ? extends SingleSource<? extends R>> mapper) {
        this.mapper = mapper;
        this.source = source;
    }
    
    @Override
    protected void subscribeActual(final SingleObserver<? super R> downstream) {
        this.source.subscribe(new SingleFlatMapCallback<Object, Object>(downstream, this.mapper));
    }
    
    static final class SingleFlatMapCallback<T, R> extends AtomicReference<Disposable> implements SingleObserver<T>, Disposable
    {
        private static final long serialVersionUID = 3258103020495908596L;
        final SingleObserver<? super R> downstream;
        final Function<? super T, ? extends SingleSource<? extends R>> mapper;
        
        SingleFlatMapCallback(final SingleObserver<? super R> actual, final Function<? super T, ? extends SingleSource<? extends R>> mapper) {
            this.downstream = actual;
            this.mapper = mapper;
        }
        
        @Override
        public void dispose() {
            DisposableHelper.dispose(this);
        }
        
        @Override
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.get());
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.setOnce(this, d)) {
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onSuccess(final T value) {
            SingleSource<? extends R> o;
            try {
                o = Objects.requireNonNull((SingleSource<? extends R>)this.mapper.apply(value), "The single returned by the mapper is null");
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                this.downstream.onError(e);
                return;
            }
            if (!this.isDisposed()) {
                o.subscribe(new FlatMapSingleObserver<Object>(this, this.downstream));
            }
        }
        
        @Override
        public void onError(final Throwable e) {
            this.downstream.onError(e);
        }
        
        static final class FlatMapSingleObserver<R> implements SingleObserver<R>
        {
            final AtomicReference<Disposable> parent;
            final SingleObserver<? super R> downstream;
            
            FlatMapSingleObserver(final AtomicReference<Disposable> parent, final SingleObserver<? super R> downstream) {
                this.parent = parent;
                this.downstream = downstream;
            }
            
            @Override
            public void onSubscribe(final Disposable d) {
                DisposableHelper.replace(this.parent, d);
            }
            
            @Override
            public void onSuccess(final R value) {
                this.downstream.onSuccess(value);
            }
            
            @Override
            public void onError(final Throwable e) {
                this.downstream.onError(e);
            }
        }
    }
}

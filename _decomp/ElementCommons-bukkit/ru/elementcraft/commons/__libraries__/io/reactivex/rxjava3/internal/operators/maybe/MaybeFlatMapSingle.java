// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;

public final class MaybeFlatMapSingle<T, R> extends Maybe<R>
{
    final MaybeSource<T> source;
    final Function<? super T, ? extends SingleSource<? extends R>> mapper;
    
    public MaybeFlatMapSingle(final MaybeSource<T> source, final Function<? super T, ? extends SingleSource<? extends R>> mapper) {
        this.source = source;
        this.mapper = mapper;
    }
    
    @Override
    protected void subscribeActual(final MaybeObserver<? super R> downstream) {
        this.source.subscribe(new FlatMapMaybeObserver<Object, Object>(downstream, this.mapper));
    }
    
    static final class FlatMapMaybeObserver<T, R> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable
    {
        private static final long serialVersionUID = 4827726964688405508L;
        final MaybeObserver<? super R> downstream;
        final Function<? super T, ? extends SingleSource<? extends R>> mapper;
        
        FlatMapMaybeObserver(final MaybeObserver<? super R> actual, final Function<? super T, ? extends SingleSource<? extends R>> mapper) {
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
            SingleSource<? extends R> ss;
            try {
                ss = Objects.requireNonNull((SingleSource<? extends R>)this.mapper.apply(value), "The mapper returned a null SingleSource");
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.onError(ex);
                return;
            }
            if (!this.isDisposed()) {
                ss.subscribe(new FlatMapSingleObserver<Object>(this, this.downstream));
            }
        }
        
        @Override
        public void onError(final Throwable e) {
            this.downstream.onError(e);
        }
        
        @Override
        public void onComplete() {
            this.downstream.onComplete();
        }
    }
    
    static final class FlatMapSingleObserver<R> implements SingleObserver<R>
    {
        final AtomicReference<Disposable> parent;
        final MaybeObserver<? super R> downstream;
        
        FlatMapSingleObserver(final AtomicReference<Disposable> parent, final MaybeObserver<? super R> downstream) {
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

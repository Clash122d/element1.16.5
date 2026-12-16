// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiFunction;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;

public final class MaybeFlatMapBiSelector<T, U, R> extends AbstractMaybeWithUpstream<T, R>
{
    final Function<? super T, ? extends MaybeSource<? extends U>> mapper;
    final BiFunction<? super T, ? super U, ? extends R> resultSelector;
    
    public MaybeFlatMapBiSelector(final MaybeSource<T> source, final Function<? super T, ? extends MaybeSource<? extends U>> mapper, final BiFunction<? super T, ? super U, ? extends R> resultSelector) {
        super(source);
        this.mapper = mapper;
        this.resultSelector = resultSelector;
    }
    
    @Override
    protected void subscribeActual(final MaybeObserver<? super R> observer) {
        this.source.subscribe(new FlatMapBiMainObserver<Object, Object, Object>(observer, (Function<? super T, ? extends MaybeSource<?>>)this.mapper, (BiFunction<? super T, ?, ?>)this.resultSelector));
    }
    
    static final class FlatMapBiMainObserver<T, U, R> implements MaybeObserver<T>, Disposable
    {
        final Function<? super T, ? extends MaybeSource<? extends U>> mapper;
        final InnerObserver<T, U, R> inner;
        
        FlatMapBiMainObserver(final MaybeObserver<? super R> actual, final Function<? super T, ? extends MaybeSource<? extends U>> mapper, final BiFunction<? super T, ? super U, ? extends R> resultSelector) {
            this.inner = new InnerObserver<T, U, R>(actual, resultSelector);
            this.mapper = mapper;
        }
        
        @Override
        public void dispose() {
            DisposableHelper.dispose(this.inner);
        }
        
        @Override
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.inner.get());
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.setOnce(this.inner, d)) {
                this.inner.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onSuccess(final T value) {
            MaybeSource<? extends U> next;
            try {
                next = Objects.requireNonNull((MaybeSource<? extends U>)this.mapper.apply(value), "The mapper returned a null MaybeSource");
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.inner.downstream.onError(ex);
                return;
            }
            if (DisposableHelper.replace(this.inner, null)) {
                this.inner.value = value;
                next.subscribe(this.inner);
            }
        }
        
        @Override
        public void onError(final Throwable e) {
            this.inner.downstream.onError(e);
        }
        
        @Override
        public void onComplete() {
            this.inner.downstream.onComplete();
        }
        
        static final class InnerObserver<T, U, R> extends AtomicReference<Disposable> implements MaybeObserver<U>
        {
            private static final long serialVersionUID = -2897979525538174559L;
            final MaybeObserver<? super R> downstream;
            final BiFunction<? super T, ? super U, ? extends R> resultSelector;
            T value;
            
            InnerObserver(final MaybeObserver<? super R> actual, final BiFunction<? super T, ? super U, ? extends R> resultSelector) {
                this.downstream = actual;
                this.resultSelector = resultSelector;
            }
            
            @Override
            public void onSubscribe(final Disposable d) {
                DisposableHelper.setOnce(this, d);
            }
            
            @Override
            public void onSuccess(final U value) {
                final T t = this.value;
                this.value = null;
                R r;
                try {
                    r = Objects.requireNonNull((R)this.resultSelector.apply((Object)t, (Object)value), "The resultSelector returned a null value");
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    this.downstream.onError(ex);
                    return;
                }
                this.downstream.onSuccess(r);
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
    }
}

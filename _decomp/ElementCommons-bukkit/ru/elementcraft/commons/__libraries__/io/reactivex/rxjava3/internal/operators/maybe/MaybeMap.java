// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;

public final class MaybeMap<T, R> extends AbstractMaybeWithUpstream<T, R>
{
    final Function<? super T, ? extends R> mapper;
    
    public MaybeMap(final MaybeSource<T> source, final Function<? super T, ? extends R> mapper) {
        super(source);
        this.mapper = mapper;
    }
    
    @Override
    protected void subscribeActual(final MaybeObserver<? super R> observer) {
        this.source.subscribe(new MapMaybeObserver<Object, Object>(observer, this.mapper));
    }
    
    static final class MapMaybeObserver<T, R> implements MaybeObserver<T>, Disposable
    {
        final MaybeObserver<? super R> downstream;
        final Function<? super T, ? extends R> mapper;
        Disposable upstream;
        
        MapMaybeObserver(final MaybeObserver<? super R> actual, final Function<? super T, ? extends R> mapper) {
            this.downstream = actual;
            this.mapper = mapper;
        }
        
        @Override
        public void dispose() {
            final Disposable d = this.upstream;
            this.upstream = DisposableHelper.DISPOSED;
            d.dispose();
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
            R v;
            try {
                v = Objects.requireNonNull((R)this.mapper.apply(value), "The mapper returned a null item");
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.downstream.onError(ex);
                return;
            }
            this.downstream.onSuccess(v);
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

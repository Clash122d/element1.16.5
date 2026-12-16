// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public final class SingleMap<T, R> extends Single<R>
{
    final SingleSource<? extends T> source;
    final Function<? super T, ? extends R> mapper;
    
    public SingleMap(final SingleSource<? extends T> source, final Function<? super T, ? extends R> mapper) {
        this.source = source;
        this.mapper = mapper;
    }
    
    @Override
    protected void subscribeActual(final SingleObserver<? super R> t) {
        this.source.subscribe(new MapSingleObserver<Object, Object>(t, this.mapper));
    }
    
    static final class MapSingleObserver<T, R> implements SingleObserver<T>
    {
        final SingleObserver<? super R> t;
        final Function<? super T, ? extends R> mapper;
        
        MapSingleObserver(final SingleObserver<? super R> t, final Function<? super T, ? extends R> mapper) {
            this.t = t;
            this.mapper = mapper;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            this.t.onSubscribe(d);
        }
        
        @Override
        public void onSuccess(final T value) {
            R v;
            try {
                v = Objects.requireNonNull((R)this.mapper.apply(value), "The mapper function returned a null value.");
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                this.onError(e);
                return;
            }
            this.t.onSuccess(v);
        }
        
        @Override
        public void onError(final Throwable e) {
            this.t.onError(e);
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.BasicFuseableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import java.util.Optional;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

public final class ObservableMapOptional<T, R> extends Observable<R>
{
    final Observable<T> source;
    final Function<? super T, Optional<? extends R>> mapper;
    
    public ObservableMapOptional(final Observable<T> source, final Function<? super T, Optional<? extends R>> mapper) {
        this.source = source;
        this.mapper = mapper;
    }
    
    @Override
    protected void subscribeActual(final Observer<? super R> observer) {
        this.source.subscribe(new MapOptionalObserver<Object, Object>(observer, (Function<? super T, Optional<?>>)this.mapper));
    }
    
    static final class MapOptionalObserver<T, R> extends BasicFuseableObserver<T, R>
    {
        final Function<? super T, Optional<? extends R>> mapper;
        
        MapOptionalObserver(final Observer<? super R> downstream, final Function<? super T, Optional<? extends R>> mapper) {
            super(downstream);
            this.mapper = mapper;
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                return;
            }
            if (this.sourceMode != 0) {
                this.downstream.onNext(null);
                return;
            }
            Optional<? extends R> result;
            try {
                result = Objects.requireNonNull(this.mapper.apply(t), "The mapper returned a null Optional");
            }
            catch (final Throwable ex) {
                this.fail(ex);
                return;
            }
            if (result.isPresent()) {
                this.downstream.onNext((Object)result.get());
            }
        }
        
        @Override
        public int requestFusion(final int mode) {
            return this.transitiveBoundaryFusion(mode);
        }
        
        @Override
        public R poll() throws Throwable {
            while (true) {
                final T item = this.qd.poll();
                if (item == null) {
                    return null;
                }
                final Optional<? extends R> result = Objects.requireNonNull(this.mapper.apply(item), "The mapper returned a null Optional");
                if (result.isPresent()) {
                    return (R)result.get();
                }
            }
        }
    }
}

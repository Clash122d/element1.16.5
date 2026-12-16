// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.BasicFuseableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;

public final class ObservableMap<T, U> extends AbstractObservableWithUpstream<T, U>
{
    final Function<? super T, ? extends U> function;
    
    public ObservableMap(final ObservableSource<T> source, final Function<? super T, ? extends U> function) {
        super(source);
        this.function = function;
    }
    
    public void subscribeActual(final Observer<? super U> t) {
        this.source.subscribe(new MapObserver<Object, Object>(t, this.function));
    }
    
    static final class MapObserver<T, U> extends BasicFuseableObserver<T, U>
    {
        final Function<? super T, ? extends U> mapper;
        
        MapObserver(final Observer<? super U> actual, final Function<? super T, ? extends U> mapper) {
            super(actual);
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
            U v;
            try {
                v = Objects.requireNonNull((U)this.mapper.apply(t), "The mapper function returned a null value.");
            }
            catch (final Throwable ex) {
                this.fail(ex);
                return;
            }
            this.downstream.onNext(v);
        }
        
        @Override
        public int requestFusion(final int mode) {
            return this.transitiveBoundaryFusion(mode);
        }
        
        @Nullable
        @Override
        public U poll() throws Throwable {
            final T t = this.qd.poll();
            return (t != null) ? Objects.requireNonNull((U)this.mapper.apply(t), "The mapper function returned a null value.") : null;
        }
    }
}

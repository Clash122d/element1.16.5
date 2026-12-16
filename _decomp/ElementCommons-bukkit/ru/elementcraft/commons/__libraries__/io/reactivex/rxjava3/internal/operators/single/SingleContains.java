// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiPredicate;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public final class SingleContains<T> extends Single<Boolean>
{
    final SingleSource<T> source;
    final Object value;
    final BiPredicate<Object, Object> comparer;
    
    public SingleContains(final SingleSource<T> source, final Object value, final BiPredicate<Object, Object> comparer) {
        this.source = source;
        this.value = value;
        this.comparer = comparer;
    }
    
    @Override
    protected void subscribeActual(final SingleObserver<? super Boolean> observer) {
        this.source.subscribe(new ContainsSingleObserver(observer));
    }
    
    final class ContainsSingleObserver implements SingleObserver<T>
    {
        private final SingleObserver<? super Boolean> downstream;
        
        ContainsSingleObserver(final SingleObserver<? super Boolean> observer) {
            this.downstream = observer;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            this.downstream.onSubscribe(d);
        }
        
        @Override
        public void onSuccess(final T v) {
            boolean b;
            try {
                b = SingleContains.this.comparer.test(v, SingleContains.this.value);
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.downstream.onError(ex);
                return;
            }
            this.downstream.onSuccess(b);
        }
        
        @Override
        public void onError(final Throwable e) {
            this.downstream.onError(e);
        }
    }
}

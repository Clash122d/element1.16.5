// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.CompositeDisposable;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public final class SingleEquals<T> extends Single<Boolean>
{
    final SingleSource<? extends T> first;
    final SingleSource<? extends T> second;
    
    public SingleEquals(final SingleSource<? extends T> first, final SingleSource<? extends T> second) {
        this.first = first;
        this.second = second;
    }
    
    @Override
    protected void subscribeActual(final SingleObserver<? super Boolean> observer) {
        final AtomicInteger count = new AtomicInteger();
        final Object[] values = { null, null };
        final CompositeDisposable set = new CompositeDisposable();
        observer.onSubscribe(set);
        this.first.subscribe(new InnerObserver<Object>(0, set, values, observer, count));
        this.second.subscribe(new InnerObserver<Object>(1, set, values, observer, count));
    }
    
    static class InnerObserver<T> implements SingleObserver<T>
    {
        final int index;
        final CompositeDisposable set;
        final Object[] values;
        final SingleObserver<? super Boolean> downstream;
        final AtomicInteger count;
        
        InnerObserver(final int index, final CompositeDisposable set, final Object[] values, final SingleObserver<? super Boolean> observer, final AtomicInteger count) {
            this.index = index;
            this.set = set;
            this.values = values;
            this.downstream = observer;
            this.count = count;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            this.set.add(d);
        }
        
        @Override
        public void onSuccess(final T value) {
            this.values[this.index] = value;
            if (this.count.incrementAndGet() == 2) {
                this.downstream.onSuccess(Objects.equals(this.values[0], this.values[1]));
            }
        }
        
        @Override
        public void onError(final Throwable e) {
            final int state = this.count.getAndSet(-1);
            if (state == 0 || state == 1) {
                this.set.dispose();
                this.downstream.onError(e);
            }
            else {
                RxJavaPlugins.onError(e);
            }
        }
    }
}

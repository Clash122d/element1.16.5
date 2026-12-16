// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.schedulers.Timed;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;

public final class MaybeTimeInterval<T> extends Maybe<Timed<T>>
{
    final MaybeSource<T> source;
    final TimeUnit unit;
    final Scheduler scheduler;
    final boolean start;
    
    public MaybeTimeInterval(final MaybeSource<T> source, final TimeUnit unit, final Scheduler scheduler, final boolean start) {
        this.source = source;
        this.unit = unit;
        this.scheduler = scheduler;
        this.start = start;
    }
    
    @Override
    protected void subscribeActual(@NonNull final MaybeObserver<? super Timed<T>> observer) {
        this.source.subscribe(new TimeIntervalMaybeObserver<Object>((MaybeObserver<? super Timed<? super T>>)observer, this.unit, this.scheduler, this.start));
    }
    
    static final class TimeIntervalMaybeObserver<T> implements MaybeObserver<T>, Disposable
    {
        final MaybeObserver<? super Timed<T>> downstream;
        final TimeUnit unit;
        final Scheduler scheduler;
        final long startTime;
        Disposable upstream;
        
        TimeIntervalMaybeObserver(final MaybeObserver<? super Timed<T>> downstream, final TimeUnit unit, final Scheduler scheduler, final boolean start) {
            this.downstream = downstream;
            this.unit = unit;
            this.scheduler = scheduler;
            this.startTime = (start ? scheduler.now(unit) : 0L);
        }
        
        @Override
        public void onSubscribe(@NonNull final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onSuccess(@NonNull final T t) {
            this.downstream.onSuccess((Object)new Timed((T)t, this.scheduler.now(this.unit) - this.startTime, this.unit));
        }
        
        @Override
        public void onError(@NonNull final Throwable e) {
            this.downstream.onError(e);
        }
        
        @Override
        public void onComplete() {
            this.downstream.onComplete();
        }
        
        @Override
        public void dispose() {
            this.upstream.dispose();
        }
        
        @Override
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }
    }
}

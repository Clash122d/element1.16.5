// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import java.util.function.Function;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import java.util.stream.Collector;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.fuseable.FuseToObservable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public final class ObservableCollectWithCollectorSingle<T, A, R> extends Single<R> implements FuseToObservable<R>
{
    final Observable<T> source;
    final Collector<? super T, A, R> collector;
    
    public ObservableCollectWithCollectorSingle(final Observable<T> source, final Collector<? super T, A, R> collector) {
        this.source = source;
        this.collector = collector;
    }
    
    @Override
    public Observable<R> fuseToObservable() {
        return (Observable<R>)new ObservableCollectWithCollector((Observable<Object>)this.source, (Collector<? super Object, Object, Object>)this.collector);
    }
    
    @Override
    protected void subscribeActual(@NonNull final SingleObserver<? super R> observer) {
        A container;
        BiConsumer<A, ? super T> accumulator;
        Function<A, R> finisher;
        try {
            container = this.collector.supplier().get();
            accumulator = this.collector.accumulator();
            finisher = this.collector.finisher();
        }
        catch (final Throwable ex) {
            Exceptions.throwIfFatal(ex);
            EmptyDisposable.error(ex, observer);
            return;
        }
        this.source.subscribe(new CollectorSingleObserver<Object, Object, Object>(observer, container, accumulator, finisher));
    }
    
    static final class CollectorSingleObserver<T, A, R> implements Observer<T>, Disposable
    {
        final SingleObserver<? super R> downstream;
        final BiConsumer<A, T> accumulator;
        final Function<A, R> finisher;
        Disposable upstream;
        boolean done;
        A container;
        
        CollectorSingleObserver(final SingleObserver<? super R> downstream, final A container, final BiConsumer<A, T> accumulator, final Function<A, R> finisher) {
            this.downstream = downstream;
            this.container = container;
            this.accumulator = accumulator;
            this.finisher = finisher;
        }
        
        @Override
        public void onSubscribe(@NonNull final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                return;
            }
            try {
                this.accumulator.accept(this.container, t);
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.upstream.dispose();
                this.onError(ex);
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                RxJavaPlugins.onError(t);
            }
            else {
                this.done = true;
                this.upstream = DisposableHelper.DISPOSED;
                this.container = null;
                this.downstream.onError(t);
            }
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.upstream = DisposableHelper.DISPOSED;
            final A container = this.container;
            this.container = null;
            R result;
            try {
                result = Objects.requireNonNull(this.finisher.apply(container), "The finisher returned a null value");
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.downstream.onError(ex);
                return;
            }
            this.downstream.onSuccess(result);
        }
        
        @Override
        public void dispose() {
            this.upstream.dispose();
            this.upstream = DisposableHelper.DISPOSED;
        }
        
        @Override
        public boolean isDisposed() {
            return this.upstream == DisposableHelper.DISPOSED;
        }
    }
}

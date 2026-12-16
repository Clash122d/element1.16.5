// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.CompositeDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.fuseable.FuseToObservable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;

public final class ObservableFlatMapCompletableCompletable<T> extends Completable implements FuseToObservable<T>
{
    final ObservableSource<T> source;
    final Function<? super T, ? extends CompletableSource> mapper;
    final boolean delayErrors;
    
    public ObservableFlatMapCompletableCompletable(final ObservableSource<T> source, final Function<? super T, ? extends CompletableSource> mapper, final boolean delayErrors) {
        this.source = source;
        this.mapper = mapper;
        this.delayErrors = delayErrors;
    }
    
    @Override
    protected void subscribeActual(final CompletableObserver observer) {
        this.source.subscribe(new FlatMapCompletableMainObserver<Object>(observer, this.mapper, this.delayErrors));
    }
    
    @Override
    public Observable<T> fuseToObservable() {
        return RxJavaPlugins.onAssembly(new ObservableFlatMapCompletable((ObservableSource<Object>)this.source, (Function<? super Object, ? extends CompletableSource>)this.mapper, this.delayErrors));
    }
    
    static final class FlatMapCompletableMainObserver<T> extends AtomicInteger implements Disposable, Observer<T>
    {
        private static final long serialVersionUID = 8443155186132538303L;
        final CompletableObserver downstream;
        final AtomicThrowable errors;
        final Function<? super T, ? extends CompletableSource> mapper;
        final boolean delayErrors;
        final CompositeDisposable set;
        Disposable upstream;
        volatile boolean disposed;
        
        FlatMapCompletableMainObserver(final CompletableObserver observer, final Function<? super T, ? extends CompletableSource> mapper, final boolean delayErrors) {
            this.downstream = observer;
            this.mapper = mapper;
            this.delayErrors = delayErrors;
            this.errors = new AtomicThrowable();
            this.set = new CompositeDisposable();
            this.lazySet(1);
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T value) {
            CompletableSource cs;
            try {
                cs = Objects.requireNonNull((CompletableSource)this.mapper.apply(value), "The mapper returned a null CompletableSource");
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.upstream.dispose();
                this.onError(ex);
                return;
            }
            this.getAndIncrement();
            final InnerObserver inner = new InnerObserver();
            if (!this.disposed && this.set.add(inner)) {
                cs.subscribe(inner);
            }
        }
        
        @Override
        public void onError(final Throwable e) {
            if (this.errors.tryAddThrowableOrReport(e)) {
                if (this.delayErrors) {
                    if (this.decrementAndGet() == 0) {
                        this.errors.tryTerminateConsumer(this.downstream);
                    }
                }
                else {
                    this.disposed = true;
                    this.upstream.dispose();
                    this.set.dispose();
                    this.errors.tryTerminateConsumer(this.downstream);
                }
            }
        }
        
        @Override
        public void onComplete() {
            if (this.decrementAndGet() == 0) {
                this.errors.tryTerminateConsumer(this.downstream);
            }
        }
        
        @Override
        public void dispose() {
            this.disposed = true;
            this.upstream.dispose();
            this.set.dispose();
            this.errors.tryTerminateAndReport();
        }
        
        @Override
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }
        
        void innerComplete(final InnerObserver inner) {
            this.set.delete(inner);
            this.onComplete();
        }
        
        void innerError(final InnerObserver inner, final Throwable e) {
            this.set.delete(inner);
            this.onError(e);
        }
        
        final class InnerObserver extends AtomicReference<Disposable> implements CompletableObserver, Disposable
        {
            private static final long serialVersionUID = 8606673141535671828L;
            
            @Override
            public void onSubscribe(final Disposable d) {
                DisposableHelper.setOnce(this, d);
            }
            
            @Override
            public void onComplete() {
                FlatMapCompletableMainObserver.this.innerComplete(this);
            }
            
            @Override
            public void onError(final Throwable e) {
                FlatMapCompletableMainObserver.this.innerError(this, e);
            }
            
            @Override
            public void dispose() {
                DisposableHelper.dispose(this);
            }
            
            @Override
            public boolean isDisposed() {
                return DisposableHelper.isDisposed(this.get());
            }
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.HalfSerializer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.subjects.Subject;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.subjects.PublishSubject;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;

public final class ObservableRetryWhen<T> extends AbstractObservableWithUpstream<T, T>
{
    final Function<? super Observable<Throwable>, ? extends ObservableSource<?>> handler;
    
    public ObservableRetryWhen(final ObservableSource<T> source, final Function<? super Observable<Throwable>, ? extends ObservableSource<?>> handler) {
        super(source);
        this.handler = handler;
    }
    
    @Override
    protected void subscribeActual(final Observer<? super T> observer) {
        final Subject<Throwable> signaller = PublishSubject.create().toSerialized();
        ObservableSource<?> other;
        try {
            other = Objects.requireNonNull((ObservableSource<?>)this.handler.apply(signaller), "The handler returned a null ObservableSource");
        }
        catch (final Throwable ex) {
            Exceptions.throwIfFatal(ex);
            EmptyDisposable.error(ex, observer);
            return;
        }
        final RepeatWhenObserver<T> parent = new RepeatWhenObserver<T>(observer, signaller, (ObservableSource<T>)this.source);
        observer.onSubscribe(parent);
        other.subscribe(parent.inner);
        parent.subscribeNext();
    }
    
    static final class RepeatWhenObserver<T> extends AtomicInteger implements Observer<T>, Disposable
    {
        private static final long serialVersionUID = 802743776666017014L;
        final Observer<? super T> downstream;
        final AtomicInteger wip;
        final AtomicThrowable error;
        final Subject<Throwable> signaller;
        final InnerRepeatObserver inner;
        final AtomicReference<Disposable> upstream;
        final ObservableSource<T> source;
        volatile boolean active;
        
        RepeatWhenObserver(final Observer<? super T> actual, final Subject<Throwable> signaller, final ObservableSource<T> source) {
            this.downstream = actual;
            this.signaller = signaller;
            this.source = source;
            this.wip = new AtomicInteger();
            this.error = new AtomicThrowable();
            this.inner = new InnerRepeatObserver();
            this.upstream = new AtomicReference<Disposable>();
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            DisposableHelper.replace(this.upstream, d);
        }
        
        @Override
        public void onNext(final T t) {
            HalfSerializer.onNext(this.downstream, t, this, this.error);
        }
        
        @Override
        public void onError(final Throwable e) {
            DisposableHelper.replace(this.upstream, null);
            this.active = false;
            this.signaller.onNext(e);
        }
        
        @Override
        public void onComplete() {
            DisposableHelper.dispose(this.inner);
            HalfSerializer.onComplete(this.downstream, this, this.error);
        }
        
        @Override
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.upstream.get());
        }
        
        @Override
        public void dispose() {
            DisposableHelper.dispose(this.upstream);
            DisposableHelper.dispose(this.inner);
        }
        
        void innerNext() {
            this.subscribeNext();
        }
        
        void innerError(final Throwable ex) {
            DisposableHelper.dispose(this.upstream);
            HalfSerializer.onError(this.downstream, ex, this, this.error);
        }
        
        void innerComplete() {
            DisposableHelper.dispose(this.upstream);
            HalfSerializer.onComplete(this.downstream, this, this.error);
        }
        
        void subscribeNext() {
            if (this.wip.getAndIncrement() == 0) {
                while (!this.isDisposed()) {
                    if (!this.active) {
                        this.active = true;
                        this.source.subscribe(this);
                    }
                    if (this.wip.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }
        
        final class InnerRepeatObserver extends AtomicReference<Disposable> implements Observer<Object>
        {
            private static final long serialVersionUID = 3254781284376480842L;
            
            @Override
            public void onSubscribe(final Disposable d) {
                DisposableHelper.setOnce(this, d);
            }
            
            @Override
            public void onNext(final Object t) {
                RepeatWhenObserver.this.innerNext();
            }
            
            @Override
            public void onError(final Throwable e) {
                RepeatWhenObserver.this.innerError(e);
            }
            
            @Override
            public void onComplete() {
                RepeatWhenObserver.this.innerComplete();
            }
        }
    }
}

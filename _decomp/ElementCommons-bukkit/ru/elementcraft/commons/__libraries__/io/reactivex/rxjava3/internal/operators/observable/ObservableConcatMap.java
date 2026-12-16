// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscLinkedArrayQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.QueueDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimpleQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.observers.SerializedObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ErrorMode;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;

public final class ObservableConcatMap<T, U> extends AbstractObservableWithUpstream<T, U>
{
    final Function<? super T, ? extends ObservableSource<? extends U>> mapper;
    final int bufferSize;
    final ErrorMode delayErrors;
    
    public ObservableConcatMap(final ObservableSource<T> source, final Function<? super T, ? extends ObservableSource<? extends U>> mapper, final int bufferSize, final ErrorMode delayErrors) {
        super(source);
        this.mapper = mapper;
        this.delayErrors = delayErrors;
        this.bufferSize = Math.max(8, bufferSize);
    }
    
    public void subscribeActual(final Observer<? super U> observer) {
        if (ObservableScalarXMap.tryScalarXMapSubscribe(this.source, (Observer<? super Object>)observer, (Function<? super T, ? extends ObservableSource<?>>)this.mapper)) {
            return;
        }
        if (this.delayErrors == ErrorMode.IMMEDIATE) {
            final SerializedObserver<U> serial = new SerializedObserver<U>(observer);
            this.source.subscribe(new SourceObserver<Object, Object>(serial, this.mapper, this.bufferSize));
        }
        else {
            this.source.subscribe(new ConcatMapDelayErrorObserver<Object, Object>(observer, this.mapper, this.bufferSize, this.delayErrors == ErrorMode.END));
        }
    }
    
    static final class SourceObserver<T, U> extends AtomicInteger implements Observer<T>, Disposable
    {
        private static final long serialVersionUID = 8828587559905699186L;
        final Observer<? super U> downstream;
        final Function<? super T, ? extends ObservableSource<? extends U>> mapper;
        final InnerObserver<U> inner;
        final int bufferSize;
        SimpleQueue<T> queue;
        Disposable upstream;
        volatile boolean active;
        volatile boolean disposed;
        volatile boolean done;
        int fusionMode;
        
        SourceObserver(final Observer<? super U> actual, final Function<? super T, ? extends ObservableSource<? extends U>> mapper, final int bufferSize) {
            this.downstream = actual;
            this.mapper = mapper;
            this.bufferSize = bufferSize;
            this.inner = new InnerObserver<U>(actual, this);
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                if (d instanceof QueueDisposable) {
                    final QueueDisposable<T> qd = (QueueDisposable<T>)d;
                    final int m = qd.requestFusion(3);
                    if (m == 1) {
                        this.fusionMode = m;
                        this.queue = qd;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        this.drain();
                        return;
                    }
                    if (m == 2) {
                        this.fusionMode = m;
                        this.queue = qd;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                }
                this.queue = new SpscLinkedArrayQueue<T>(this.bufferSize);
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                return;
            }
            if (this.fusionMode == 0) {
                this.queue.offer(t);
            }
            this.drain();
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                RxJavaPlugins.onError(t);
                return;
            }
            this.done = true;
            this.dispose();
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.drain();
        }
        
        void innerComplete() {
            this.active = false;
            this.drain();
        }
        
        @Override
        public boolean isDisposed() {
            return this.disposed;
        }
        
        @Override
        public void dispose() {
            this.disposed = true;
            this.inner.dispose();
            this.upstream.dispose();
            if (this.getAndIncrement() == 0) {
                this.queue.clear();
            }
        }
        
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            while (!this.disposed) {
                if (!this.active) {
                    final boolean d = this.done;
                    T t;
                    try {
                        t = this.queue.poll();
                    }
                    catch (final Throwable ex) {
                        Exceptions.throwIfFatal(ex);
                        this.dispose();
                        this.queue.clear();
                        this.downstream.onError(ex);
                        return;
                    }
                    final boolean empty = t == null;
                    if (d && empty) {
                        this.disposed = true;
                        this.downstream.onComplete();
                        return;
                    }
                    if (!empty) {
                        ObservableSource<? extends U> o;
                        try {
                            o = Objects.requireNonNull((ObservableSource<? extends U>)this.mapper.apply(t), "The mapper returned a null ObservableSource");
                        }
                        catch (final Throwable ex2) {
                            Exceptions.throwIfFatal(ex2);
                            this.dispose();
                            this.queue.clear();
                            this.downstream.onError(ex2);
                            return;
                        }
                        this.active = true;
                        o.subscribe(this.inner);
                    }
                }
                if (this.decrementAndGet() == 0) {
                    return;
                }
            }
            this.queue.clear();
        }
        
        static final class InnerObserver<U> extends AtomicReference<Disposable> implements Observer<U>
        {
            private static final long serialVersionUID = -7449079488798789337L;
            final Observer<? super U> downstream;
            final SourceObserver<?, ?> parent;
            
            InnerObserver(final Observer<? super U> actual, final SourceObserver<?, ?> parent) {
                this.downstream = actual;
                this.parent = parent;
            }
            
            @Override
            public void onSubscribe(final Disposable d) {
                DisposableHelper.replace(this, d);
            }
            
            @Override
            public void onNext(final U t) {
                this.downstream.onNext(t);
            }
            
            @Override
            public void onError(final Throwable t) {
                this.parent.dispose();
                this.downstream.onError(t);
            }
            
            @Override
            public void onComplete() {
                this.parent.innerComplete();
            }
            
            void dispose() {
                DisposableHelper.dispose(this);
            }
        }
    }
    
    static final class ConcatMapDelayErrorObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable
    {
        private static final long serialVersionUID = -6951100001833242599L;
        final Observer<? super R> downstream;
        final Function<? super T, ? extends ObservableSource<? extends R>> mapper;
        final int bufferSize;
        final AtomicThrowable errors;
        final DelayErrorInnerObserver<R> observer;
        final boolean tillTheEnd;
        SimpleQueue<T> queue;
        Disposable upstream;
        volatile boolean active;
        volatile boolean done;
        volatile boolean cancelled;
        int sourceMode;
        
        ConcatMapDelayErrorObserver(final Observer<? super R> actual, final Function<? super T, ? extends ObservableSource<? extends R>> mapper, final int bufferSize, final boolean tillTheEnd) {
            this.downstream = actual;
            this.mapper = mapper;
            this.bufferSize = bufferSize;
            this.tillTheEnd = tillTheEnd;
            this.errors = new AtomicThrowable();
            this.observer = new DelayErrorInnerObserver<R>(actual, this);
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                if (d instanceof QueueDisposable) {
                    final QueueDisposable<T> qd = (QueueDisposable<T>)d;
                    final int m = qd.requestFusion(3);
                    if (m == 1) {
                        this.sourceMode = m;
                        this.queue = qd;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        this.drain();
                        return;
                    }
                    if (m == 2) {
                        this.sourceMode = m;
                        this.queue = qd;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                }
                this.queue = new SpscLinkedArrayQueue<T>(this.bufferSize);
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T value) {
            if (this.sourceMode == 0) {
                this.queue.offer(value);
            }
            this.drain();
        }
        
        @Override
        public void onError(final Throwable e) {
            if (this.errors.tryAddThrowableOrReport(e)) {
                this.done = true;
                this.drain();
            }
        }
        
        @Override
        public void onComplete() {
            this.done = true;
            this.drain();
        }
        
        @Override
        public boolean isDisposed() {
            return this.cancelled;
        }
        
        @Override
        public void dispose() {
            this.cancelled = true;
            this.upstream.dispose();
            this.observer.dispose();
            this.errors.tryTerminateAndReport();
        }
        
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            final Observer<? super R> downstream = this.downstream;
            final SimpleQueue<T> queue = this.queue;
            final AtomicThrowable errors = this.errors;
            while (true) {
                if (!this.active) {
                    if (this.cancelled) {
                        queue.clear();
                        return;
                    }
                    if (!this.tillTheEnd) {
                        final Throwable ex = errors.get();
                        if (ex != null) {
                            queue.clear();
                            this.cancelled = true;
                            errors.tryTerminateConsumer(downstream);
                            return;
                        }
                    }
                    final boolean d = this.done;
                    T v;
                    try {
                        v = queue.poll();
                    }
                    catch (final Throwable ex2) {
                        Exceptions.throwIfFatal(ex2);
                        this.cancelled = true;
                        this.upstream.dispose();
                        errors.tryAddThrowableOrReport(ex2);
                        errors.tryTerminateConsumer(downstream);
                        return;
                    }
                    final boolean empty = v == null;
                    if (d && empty) {
                        this.cancelled = true;
                        errors.tryTerminateConsumer(downstream);
                        return;
                    }
                    if (!empty) {
                        ObservableSource<? extends R> o;
                        try {
                            o = Objects.requireNonNull((ObservableSource<? extends R>)this.mapper.apply(v), "The mapper returned a null ObservableSource");
                        }
                        catch (final Throwable ex3) {
                            Exceptions.throwIfFatal(ex3);
                            this.cancelled = true;
                            this.upstream.dispose();
                            queue.clear();
                            errors.tryAddThrowableOrReport(ex3);
                            errors.tryTerminateConsumer(downstream);
                            return;
                        }
                        if (o instanceof Supplier) {
                            R w;
                            try {
                                w = ((Supplier)o).get();
                            }
                            catch (final Throwable ex4) {
                                Exceptions.throwIfFatal(ex4);
                                errors.tryAddThrowableOrReport(ex4);
                                continue;
                            }
                            if (w != null && !this.cancelled) {
                                downstream.onNext(w);
                                continue;
                            }
                            continue;
                        }
                        else {
                            this.active = true;
                            o.subscribe(this.observer);
                        }
                    }
                }
                if (this.decrementAndGet() == 0) {
                    return;
                }
            }
        }
        
        static final class DelayErrorInnerObserver<R> extends AtomicReference<Disposable> implements Observer<R>
        {
            private static final long serialVersionUID = 2620149119579502636L;
            final Observer<? super R> downstream;
            final ConcatMapDelayErrorObserver<?, R> parent;
            
            DelayErrorInnerObserver(final Observer<? super R> actual, final ConcatMapDelayErrorObserver<?, R> parent) {
                this.downstream = actual;
                this.parent = parent;
            }
            
            @Override
            public void onSubscribe(final Disposable d) {
                DisposableHelper.replace(this, d);
            }
            
            @Override
            public void onNext(final R value) {
                this.downstream.onNext(value);
            }
            
            @Override
            public void onError(final Throwable e) {
                final ConcatMapDelayErrorObserver<?, R> p = this.parent;
                if (p.errors.tryAddThrowableOrReport(e)) {
                    if (!p.tillTheEnd) {
                        p.upstream.dispose();
                    }
                    p.active = false;
                    p.drain();
                }
            }
            
            @Override
            public void onComplete() {
                final ConcatMapDelayErrorObserver<?, R> p = this.parent;
                p.active = false;
                p.drain();
            }
            
            void dispose() {
                DisposableHelper.dispose(this);
            }
        }
    }
}

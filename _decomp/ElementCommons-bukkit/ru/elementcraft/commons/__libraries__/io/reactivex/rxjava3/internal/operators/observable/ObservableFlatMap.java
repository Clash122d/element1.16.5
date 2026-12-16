// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.QueueDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimpleQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscArrayQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscLinkedArrayQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimplePlainQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;

public final class ObservableFlatMap<T, U> extends AbstractObservableWithUpstream<T, U>
{
    final Function<? super T, ? extends ObservableSource<? extends U>> mapper;
    final boolean delayErrors;
    final int maxConcurrency;
    final int bufferSize;
    
    public ObservableFlatMap(final ObservableSource<T> source, final Function<? super T, ? extends ObservableSource<? extends U>> mapper, final boolean delayErrors, final int maxConcurrency, final int bufferSize) {
        super(source);
        this.mapper = mapper;
        this.delayErrors = delayErrors;
        this.maxConcurrency = maxConcurrency;
        this.bufferSize = bufferSize;
    }
    
    public void subscribeActual(final Observer<? super U> t) {
        if (ObservableScalarXMap.tryScalarXMapSubscribe(this.source, (Observer<? super Object>)t, (Function<? super T, ? extends ObservableSource<?>>)this.mapper)) {
            return;
        }
        this.source.subscribe(new MergeObserver<Object, Object>(t, this.mapper, this.delayErrors, this.maxConcurrency, this.bufferSize));
    }
    
    static final class MergeObserver<T, U> extends AtomicInteger implements Disposable, Observer<T>
    {
        private static final long serialVersionUID = -2117620485640801370L;
        final Observer<? super U> downstream;
        final Function<? super T, ? extends ObservableSource<? extends U>> mapper;
        final boolean delayErrors;
        final int maxConcurrency;
        final int bufferSize;
        volatile SimplePlainQueue<U> queue;
        volatile boolean done;
        final AtomicThrowable errors;
        volatile boolean disposed;
        final AtomicReference<InnerObserver<?, ?>[]> observers;
        static final InnerObserver<?, ?>[] EMPTY;
        static final InnerObserver<?, ?>[] CANCELLED;
        Disposable upstream;
        long uniqueId;
        int lastIndex;
        Queue<ObservableSource<? extends U>> sources;
        int wip;
        
        MergeObserver(final Observer<? super U> actual, final Function<? super T, ? extends ObservableSource<? extends U>> mapper, final boolean delayErrors, final int maxConcurrency, final int bufferSize) {
            this.errors = new AtomicThrowable();
            this.downstream = actual;
            this.mapper = mapper;
            this.delayErrors = delayErrors;
            this.maxConcurrency = maxConcurrency;
            this.bufferSize = bufferSize;
            if (maxConcurrency != Integer.MAX_VALUE) {
                this.sources = new ArrayDeque<ObservableSource<? extends U>>(maxConcurrency);
            }
            this.observers = new AtomicReference<InnerObserver<?, ?>[]>(MergeObserver.EMPTY);
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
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
            ObservableSource<? extends U> p;
            try {
                p = Objects.requireNonNull((ObservableSource<? extends U>)this.mapper.apply(t), "The mapper returned a null ObservableSource");
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                this.upstream.dispose();
                this.onError(e);
                return;
            }
            if (this.maxConcurrency != Integer.MAX_VALUE) {
                synchronized (this) {
                    if (this.wip == this.maxConcurrency) {
                        this.sources.offer(p);
                        return;
                    }
                    ++this.wip;
                }
            }
            this.subscribeInner(p);
        }
        
        void subscribeInner(ObservableSource<? extends U> p) {
            while (p instanceof Supplier) {
                if (this.tryEmitScalar((Supplier)p) && this.maxConcurrency != Integer.MAX_VALUE) {
                    boolean empty = false;
                    synchronized (this) {
                        p = this.sources.poll();
                        if (p == null) {
                            --this.wip;
                            empty = true;
                        }
                    }
                    if (!empty) {
                        continue;
                    }
                    this.drain();
                }
                return;
            }
            final InnerObserver<T, U> inner = new InnerObserver<T, U>(this, this.uniqueId++);
            if (this.addInner(inner)) {
                p.subscribe(inner);
            }
        }
        
        boolean addInner(final InnerObserver<T, U> inner) {
            while (true) {
                final InnerObserver<?, ?>[] a = this.observers.get();
                if (a == MergeObserver.CANCELLED) {
                    inner.dispose();
                    return false;
                }
                final int n = a.length;
                final InnerObserver<?, ?>[] b = new InnerObserver[n + 1];
                System.arraycopy(a, 0, b, 0, n);
                b[n] = inner;
                if (this.observers.compareAndSet(a, b)) {
                    return true;
                }
            }
        }
        
        void removeInner(final InnerObserver<T, U> inner) {
            while (true) {
                final InnerObserver<?, ?>[] a = this.observers.get();
                final int n = a.length;
                int j = -1;
                for (int i = 0; i < n; ++i) {
                    if (a[i] == inner) {
                        j = i;
                        break;
                    }
                }
                if (j < 0) {
                    return;
                }
                InnerObserver<?, ?>[] b;
                if (n == 1) {
                    b = MergeObserver.EMPTY;
                }
                else {
                    b = new InnerObserver[n - 1];
                    System.arraycopy(a, 0, b, 0, j);
                    System.arraycopy(a, j + 1, b, j, n - j - 1);
                }
                if (this.observers.compareAndSet(a, b)) {
                    return;
                }
            }
        }
        
        boolean tryEmitScalar(final Supplier<? extends U> value) {
            U u;
            try {
                u = (U)value.get();
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.errors.tryAddThrowableOrReport(ex);
                this.drain();
                return true;
            }
            if (u == null) {
                return true;
            }
            if (this.get() == 0 && this.compareAndSet(0, 1)) {
                this.downstream.onNext(u);
                if (this.decrementAndGet() == 0) {
                    return true;
                }
            }
            else {
                SimplePlainQueue<U> q = this.queue;
                if (q == null) {
                    if (this.maxConcurrency == Integer.MAX_VALUE) {
                        q = new SpscLinkedArrayQueue<U>(this.bufferSize);
                    }
                    else {
                        q = new SpscArrayQueue<U>(this.maxConcurrency);
                    }
                    this.queue = q;
                }
                q.offer(u);
                if (this.getAndIncrement() != 0) {
                    return false;
                }
            }
            this.drainLoop();
            return true;
        }
        
        void tryEmit(final U value, final InnerObserver<T, U> inner) {
            if (this.get() == 0 && this.compareAndSet(0, 1)) {
                this.downstream.onNext(value);
                if (this.decrementAndGet() == 0) {
                    return;
                }
            }
            else {
                SimpleQueue<U> q = inner.queue;
                if (q == null) {
                    q = new SpscLinkedArrayQueue<U>(this.bufferSize);
                    inner.queue = q;
                }
                q.offer(value);
                if (this.getAndIncrement() != 0) {
                    return;
                }
            }
            this.drainLoop();
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                RxJavaPlugins.onError(t);
                return;
            }
            if (this.errors.tryAddThrowableOrReport(t)) {
                this.done = true;
                this.drain();
            }
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.drain();
        }
        
        @Override
        public void dispose() {
            this.disposed = true;
            if (this.disposeAll()) {
                this.errors.tryTerminateAndReport();
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.disposed;
        }
        
        void drain() {
            if (this.getAndIncrement() == 0) {
                this.drainLoop();
            }
        }
        
        void drainLoop() {
            final Observer<? super U> child = this.downstream;
            int missed = 1;
            while (!this.checkTerminate()) {
                int innerCompleted = 0;
                SimplePlainQueue<U> svq = this.queue;
                Label_0067: {
                    if (svq != null) {
                        while (!this.checkTerminate()) {
                            final U o = svq.poll();
                            if (o == null) {
                                break Label_0067;
                            }
                            child.onNext(o);
                            ++innerCompleted;
                        }
                        return;
                    }
                }
                if (innerCompleted != 0) {
                    if (this.maxConcurrency == Integer.MAX_VALUE) {
                        continue;
                    }
                    this.subscribeMore(innerCompleted);
                    innerCompleted = 0;
                }
                else {
                    final boolean d = this.done;
                    svq = this.queue;
                    final InnerObserver<?, ?>[] inner = this.observers.get();
                    final int n = inner.length;
                    int nSources = 0;
                    if (this.maxConcurrency != Integer.MAX_VALUE) {
                        synchronized (this) {
                            nSources = this.sources.size();
                        }
                    }
                    if (d && (svq == null || svq.isEmpty()) && n == 0 && nSources == 0) {
                        this.errors.tryTerminateConsumer(this.downstream);
                        return;
                    }
                    if (n != 0) {
                        int j = Math.min(n - 1, this.lastIndex);
                    Label_0408:
                        for (int i = 0; i < n; ++i) {
                            if (this.checkTerminate()) {
                                return;
                            }
                            final InnerObserver<T, U> is = (InnerObserver<T, U>)inner[j];
                            final SimpleQueue<U> q = is.queue;
                            if (q != null) {
                                while (true) {
                                    U o2;
                                    try {
                                        o2 = q.poll();
                                    }
                                    catch (final Throwable ex) {
                                        Exceptions.throwIfFatal(ex);
                                        is.dispose();
                                        this.errors.tryAddThrowableOrReport(ex);
                                        if (this.checkTerminate()) {
                                            return;
                                        }
                                        this.removeInner(is);
                                        ++innerCompleted;
                                        if (++j == n) {
                                            j = 0;
                                        }
                                        continue Label_0408;
                                    }
                                    if (o2 == null) {
                                        break;
                                    }
                                    child.onNext(o2);
                                    if (this.checkTerminate()) {
                                        return;
                                    }
                                }
                            }
                            final boolean innerDone = is.done;
                            final SimpleQueue<U> innerQueue = is.queue;
                            if (innerDone && (innerQueue == null || innerQueue.isEmpty())) {
                                this.removeInner(is);
                                ++innerCompleted;
                            }
                            if (++j == n) {
                                j = 0;
                            }
                        }
                        this.lastIndex = j;
                    }
                    if (innerCompleted != 0) {
                        if (this.maxConcurrency == Integer.MAX_VALUE) {
                            continue;
                        }
                        this.subscribeMore(innerCompleted);
                        innerCompleted = 0;
                    }
                    else {
                        missed = this.addAndGet(-missed);
                        if (missed == 0) {
                            return;
                        }
                        continue;
                    }
                }
            }
        }
        
        void subscribeMore(int innerCompleted) {
            while (innerCompleted-- != 0) {
                final ObservableSource<? extends U> p;
                synchronized (this) {
                    p = this.sources.poll();
                    if (p == null) {
                        --this.wip;
                        continue;
                    }
                }
                this.subscribeInner(p);
            }
        }
        
        boolean checkTerminate() {
            if (this.disposed) {
                return true;
            }
            final Throwable e = this.errors.get();
            if (!this.delayErrors && e != null) {
                this.disposeAll();
                this.errors.tryTerminateConsumer(this.downstream);
                return true;
            }
            return false;
        }
        
        boolean disposeAll() {
            this.upstream.dispose();
            final InnerObserver<?, ?>[] a = this.observers.getAndSet(MergeObserver.CANCELLED);
            if (a != MergeObserver.CANCELLED) {
                for (final InnerObserver<?, ?> inner : a) {
                    inner.dispose();
                }
                return true;
            }
            return false;
        }
        
        static {
            EMPTY = new InnerObserver[0];
            CANCELLED = new InnerObserver[0];
        }
    }
    
    static final class InnerObserver<T, U> extends AtomicReference<Disposable> implements Observer<U>
    {
        private static final long serialVersionUID = -4606175640614850599L;
        final long id;
        final MergeObserver<T, U> parent;
        volatile boolean done;
        volatile SimpleQueue<U> queue;
        int fusionMode;
        
        InnerObserver(final MergeObserver<T, U> parent, final long id) {
            this.id = id;
            this.parent = parent;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.setOnce(this, d) && d instanceof QueueDisposable) {
                final QueueDisposable<U> qd = (QueueDisposable<U>)d;
                final int m = qd.requestFusion(7);
                if (m == 1) {
                    this.fusionMode = m;
                    this.queue = qd;
                    this.done = true;
                    this.parent.drain();
                    return;
                }
                if (m == 2) {
                    this.fusionMode = m;
                    this.queue = qd;
                }
            }
        }
        
        @Override
        public void onNext(final U t) {
            if (this.fusionMode == 0) {
                this.parent.tryEmit(t, this);
            }
            else {
                this.parent.drain();
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.parent.errors.tryAddThrowableOrReport(t)) {
                if (!this.parent.delayErrors) {
                    this.parent.disposeAll();
                }
                this.done = true;
                this.parent.drain();
            }
        }
        
        @Override
        public void onComplete() {
            this.done = true;
            this.parent.drain();
        }
        
        public void dispose() {
            DisposableHelper.dispose(this);
        }
    }
}

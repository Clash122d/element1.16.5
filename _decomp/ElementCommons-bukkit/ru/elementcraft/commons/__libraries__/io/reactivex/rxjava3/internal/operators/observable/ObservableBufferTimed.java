// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ObservableQueueDrain;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.QueueDrainHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimplePlainQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.queue.MpscLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.QueueDrainObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.observers.SerializedObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;
import java.util.concurrent.TimeUnit;
import java.util.Collection;

public final class ObservableBufferTimed<T, U extends Collection<? super T>> extends AbstractObservableWithUpstream<T, U>
{
    final long timespan;
    final long timeskip;
    final TimeUnit unit;
    final Scheduler scheduler;
    final Supplier<U> bufferSupplier;
    final int maxSize;
    final boolean restartTimerOnMaxSize;
    
    public ObservableBufferTimed(final ObservableSource<T> source, final long timespan, final long timeskip, final TimeUnit unit, final Scheduler scheduler, final Supplier<U> bufferSupplier, final int maxSize, final boolean restartTimerOnMaxSize) {
        super(source);
        this.timespan = timespan;
        this.timeskip = timeskip;
        this.unit = unit;
        this.scheduler = scheduler;
        this.bufferSupplier = bufferSupplier;
        this.maxSize = maxSize;
        this.restartTimerOnMaxSize = restartTimerOnMaxSize;
    }
    
    @Override
    protected void subscribeActual(final Observer<? super U> t) {
        if (this.timespan == this.timeskip && this.maxSize == Integer.MAX_VALUE) {
            this.source.subscribe((Observer<? super T>)new BufferExactUnboundedObserver(new SerializedObserver<Object>((Observer<? super Collection>)t), (Supplier<Collection>)this.bufferSupplier, this.timespan, this.unit, this.scheduler));
            return;
        }
        final Scheduler.Worker w = this.scheduler.createWorker();
        if (this.timespan == this.timeskip) {
            this.source.subscribe((Observer<? super T>)new BufferExactBoundedObserver(new SerializedObserver<Object>((Observer<? super Collection>)t), (Supplier<Collection>)this.bufferSupplier, this.timespan, this.unit, this.maxSize, this.restartTimerOnMaxSize, w));
            return;
        }
        this.source.subscribe((Observer<? super T>)new BufferSkipBoundedObserver(new SerializedObserver<Object>((Observer<? super Collection>)t), (Supplier<Collection>)this.bufferSupplier, this.timespan, this.timeskip, this.unit, w));
    }
    
    static final class BufferExactUnboundedObserver<T, U extends Collection<? super T>> extends QueueDrainObserver<T, U, U> implements Runnable, Disposable
    {
        final Supplier<U> bufferSupplier;
        final long timespan;
        final TimeUnit unit;
        final Scheduler scheduler;
        Disposable upstream;
        U buffer;
        final AtomicReference<Disposable> timer;
        
        BufferExactUnboundedObserver(final Observer<? super U> actual, final Supplier<U> bufferSupplier, final long timespan, final TimeUnit unit, final Scheduler scheduler) {
            super(actual, new MpscLinkedQueue());
            this.timer = new AtomicReference<Disposable>();
            this.bufferSupplier = bufferSupplier;
            this.timespan = timespan;
            this.unit = unit;
            this.scheduler = scheduler;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                U b;
                try {
                    b = Objects.requireNonNull(this.bufferSupplier.get(), "The buffer supplied is null");
                }
                catch (final Throwable e) {
                    Exceptions.throwIfFatal(e);
                    this.dispose();
                    EmptyDisposable.error(e, this.downstream);
                    return;
                }
                this.buffer = b;
                this.downstream.onSubscribe(this);
                if (!DisposableHelper.isDisposed(this.timer.get())) {
                    final Disposable task = this.scheduler.schedulePeriodicallyDirect(this, this.timespan, this.timespan, this.unit);
                    DisposableHelper.set(this.timer, task);
                }
            }
        }
        
        @Override
        public void onNext(final T t) {
            synchronized (this) {
                final U b = this.buffer;
                if (b == null) {
                    return;
                }
                b.add(t);
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            synchronized (this) {
                this.buffer = null;
            }
            this.downstream.onError(t);
            DisposableHelper.dispose(this.timer);
        }
        
        @Override
        public void onComplete() {
            final U b;
            synchronized (this) {
                b = this.buffer;
                this.buffer = null;
            }
            if (b != null) {
                this.queue.offer((U)b);
                this.done = true;
                if (this.enter()) {
                    QueueDrainHelper.drainLoop(this.queue, (Observer<? super U>)this.downstream, false, null, this);
                }
            }
            DisposableHelper.dispose(this.timer);
        }
        
        @Override
        public void dispose() {
            DisposableHelper.dispose(this.timer);
            this.upstream.dispose();
        }
        
        @Override
        public boolean isDisposed() {
            return this.timer.get() == DisposableHelper.DISPOSED;
        }
        
        @Override
        public void run() {
            U next;
            try {
                next = Objects.requireNonNull(this.bufferSupplier.get(), "The bufferSupplier returned a null buffer");
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                this.downstream.onError(e);
                this.dispose();
                return;
            }
            final U current;
            synchronized (this) {
                current = this.buffer;
                if (current != null) {
                    this.buffer = next;
                }
            }
            if (current == null) {
                DisposableHelper.dispose(this.timer);
                return;
            }
            this.fastPathEmit(current, false, this);
        }
        
        @Override
        public void accept(final Observer<? super U> a, final U v) {
            this.downstream.onNext((Object)v);
        }
    }
    
    static final class BufferSkipBoundedObserver<T, U extends Collection<? super T>> extends QueueDrainObserver<T, U, U> implements Runnable, Disposable
    {
        final Supplier<U> bufferSupplier;
        final long timespan;
        final long timeskip;
        final TimeUnit unit;
        final Scheduler.Worker w;
        final List<U> buffers;
        Disposable upstream;
        
        BufferSkipBoundedObserver(final Observer<? super U> actual, final Supplier<U> bufferSupplier, final long timespan, final long timeskip, final TimeUnit unit, final Scheduler.Worker w) {
            super(actual, new MpscLinkedQueue());
            this.bufferSupplier = bufferSupplier;
            this.timespan = timespan;
            this.timeskip = timeskip;
            this.unit = unit;
            this.w = w;
            this.buffers = new LinkedList<U>();
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                U b;
                try {
                    b = Objects.requireNonNull(this.bufferSupplier.get(), "The buffer supplied is null");
                }
                catch (final Throwable e) {
                    Exceptions.throwIfFatal(e);
                    d.dispose();
                    EmptyDisposable.error(e, this.downstream);
                    this.w.dispose();
                    return;
                }
                this.buffers.add(b);
                this.downstream.onSubscribe(this);
                this.w.schedulePeriodically(this, this.timeskip, this.timeskip, this.unit);
                this.w.schedule(new RemoveFromBufferEmit(b), this.timespan, this.unit);
            }
        }
        
        @Override
        public void onNext(final T t) {
            synchronized (this) {
                for (final U b : this.buffers) {
                    b.add(t);
                }
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            this.done = true;
            this.clear();
            this.downstream.onError(t);
            this.w.dispose();
        }
        
        @Override
        public void onComplete() {
            final List<U> bs;
            synchronized (this) {
                bs = new ArrayList<U>((Collection<? extends U>)this.buffers);
                this.buffers.clear();
            }
            for (final U b : bs) {
                this.queue.offer((U)b);
            }
            this.done = true;
            if (this.enter()) {
                QueueDrainHelper.drainLoop(this.queue, (Observer<? super U>)this.downstream, false, this.w, this);
            }
        }
        
        @Override
        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.clear();
                this.upstream.dispose();
                this.w.dispose();
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.cancelled;
        }
        
        void clear() {
            synchronized (this) {
                this.buffers.clear();
            }
        }
        
        @Override
        public void run() {
            if (this.cancelled) {
                return;
            }
            U b;
            try {
                b = Objects.requireNonNull(this.bufferSupplier.get(), "The bufferSupplier returned a null buffer");
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                this.downstream.onError(e);
                this.dispose();
                return;
            }
            synchronized (this) {
                if (this.cancelled) {
                    return;
                }
                this.buffers.add(b);
            }
            this.w.schedule(new RemoveFromBuffer(b), this.timespan, this.unit);
        }
        
        @Override
        public void accept(final Observer<? super U> a, final U v) {
            a.onNext(v);
        }
        
        final class RemoveFromBuffer implements Runnable
        {
            private final U b;
            
            RemoveFromBuffer(final U b) {
                this.b = b;
            }
            
            @Override
            public void run() {
                synchronized (BufferSkipBoundedObserver.this) {
                    BufferSkipBoundedObserver.this.buffers.remove(this.b);
                }
                QueueDrainObserver.this.fastPathOrderedEmit(this.b, false, BufferSkipBoundedObserver.this.w);
            }
        }
        
        final class RemoveFromBufferEmit implements Runnable
        {
            private final U buffer;
            
            RemoveFromBufferEmit(final U buffer) {
                this.buffer = buffer;
            }
            
            @Override
            public void run() {
                synchronized (BufferSkipBoundedObserver.this) {
                    BufferSkipBoundedObserver.this.buffers.remove(this.buffer);
                }
                QueueDrainObserver.this.fastPathOrderedEmit(this.buffer, false, BufferSkipBoundedObserver.this.w);
            }
        }
    }
    
    static final class BufferExactBoundedObserver<T, U extends Collection<? super T>> extends QueueDrainObserver<T, U, U> implements Runnable, Disposable
    {
        final Supplier<U> bufferSupplier;
        final long timespan;
        final TimeUnit unit;
        final int maxSize;
        final boolean restartTimerOnMaxSize;
        final Scheduler.Worker w;
        U buffer;
        Disposable timer;
        Disposable upstream;
        long producerIndex;
        long consumerIndex;
        
        BufferExactBoundedObserver(final Observer<? super U> actual, final Supplier<U> bufferSupplier, final long timespan, final TimeUnit unit, final int maxSize, final boolean restartOnMaxSize, final Scheduler.Worker w) {
            super(actual, new MpscLinkedQueue());
            this.bufferSupplier = bufferSupplier;
            this.timespan = timespan;
            this.unit = unit;
            this.maxSize = maxSize;
            this.restartTimerOnMaxSize = restartOnMaxSize;
            this.w = w;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                U b;
                try {
                    b = Objects.requireNonNull(this.bufferSupplier.get(), "The buffer supplied is null");
                }
                catch (final Throwable e) {
                    Exceptions.throwIfFatal(e);
                    d.dispose();
                    EmptyDisposable.error(e, this.downstream);
                    this.w.dispose();
                    return;
                }
                this.buffer = b;
                this.downstream.onSubscribe(this);
                this.timer = this.w.schedulePeriodically(this, this.timespan, this.timespan, this.unit);
            }
        }
        
        @Override
        public void onNext(final T t) {
            U b;
            synchronized (this) {
                b = this.buffer;
                if (b == null) {
                    return;
                }
                b.add(t);
                if (b.size() < this.maxSize) {
                    return;
                }
                this.buffer = null;
                ++this.producerIndex;
            }
            if (this.restartTimerOnMaxSize) {
                this.timer.dispose();
            }
            this.fastPathOrderedEmit(b, false, this);
            try {
                b = Objects.requireNonNull(this.bufferSupplier.get(), "The buffer supplied is null");
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                this.downstream.onError(e);
                this.dispose();
                return;
            }
            synchronized (this) {
                this.buffer = b;
                ++this.consumerIndex;
            }
            if (this.restartTimerOnMaxSize) {
                this.timer = this.w.schedulePeriodically(this, this.timespan, this.timespan, this.unit);
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            synchronized (this) {
                this.buffer = null;
            }
            this.downstream.onError(t);
            this.w.dispose();
        }
        
        @Override
        public void onComplete() {
            this.w.dispose();
            final U b;
            synchronized (this) {
                b = this.buffer;
                this.buffer = null;
            }
            if (b != null) {
                this.queue.offer((U)b);
                this.done = true;
                if (this.enter()) {
                    QueueDrainHelper.drainLoop(this.queue, (Observer<? super U>)this.downstream, false, this, this);
                }
            }
        }
        
        @Override
        public void accept(final Observer<? super U> a, final U v) {
            a.onNext(v);
        }
        
        @Override
        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.upstream.dispose();
                this.w.dispose();
                synchronized (this) {
                    this.buffer = null;
                }
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.cancelled;
        }
        
        @Override
        public void run() {
            U next;
            try {
                next = Objects.requireNonNull(this.bufferSupplier.get(), "The bufferSupplier returned a null buffer");
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                this.dispose();
                this.downstream.onError(e);
                return;
            }
            final U current;
            synchronized (this) {
                current = this.buffer;
                if (current == null || this.producerIndex != this.consumerIndex) {
                    return;
                }
                this.buffer = next;
            }
            this.fastPathOrderedEmit(current, false, this);
        }
    }
}

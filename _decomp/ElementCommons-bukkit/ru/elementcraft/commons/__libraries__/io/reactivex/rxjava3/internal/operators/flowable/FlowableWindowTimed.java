// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.processors.FlowableProcessor;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.processors.UnicastProcessor;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.queue.MpscLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimplePlainQueue;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableWindowTimed<T> extends AbstractFlowableWithUpstream<T, Flowable<T>>
{
    final long timespan;
    final long timeskip;
    final TimeUnit unit;
    final Scheduler scheduler;
    final long maxSize;
    final int bufferSize;
    final boolean restartTimerOnMaxSize;
    
    public FlowableWindowTimed(final Flowable<T> source, final long timespan, final long timeskip, final TimeUnit unit, final Scheduler scheduler, final long maxSize, final int bufferSize, final boolean restartTimerOnMaxSize) {
        super(source);
        this.timespan = timespan;
        this.timeskip = timeskip;
        this.unit = unit;
        this.scheduler = scheduler;
        this.maxSize = maxSize;
        this.bufferSize = bufferSize;
        this.restartTimerOnMaxSize = restartTimerOnMaxSize;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super Flowable<T>> downstream) {
        if (this.timespan != this.timeskip) {
            this.source.subscribe(new WindowSkipSubscriber<Object>((Subscriber<? super Flowable<? super T>>)downstream, this.timespan, this.timeskip, this.unit, this.scheduler.createWorker(), this.bufferSize));
            return;
        }
        if (this.maxSize == Long.MAX_VALUE) {
            this.source.subscribe(new WindowExactUnboundedSubscriber<Object>((Subscriber<? super Flowable<? super T>>)downstream, this.timespan, this.unit, this.scheduler, this.bufferSize));
            return;
        }
        this.source.subscribe(new WindowExactBoundedSubscriber<Object>((Subscriber<? super Flowable<? super T>>)downstream, this.timespan, this.unit, this.scheduler, this.bufferSize, this.maxSize, this.restartTimerOnMaxSize));
    }
    
    static MissingBackpressureException missingBackpressureMessage(final long index) {
        return new MissingBackpressureException("Unable to emit the next window (#" + index + ") due to lack of requests. Please make sure the downstream is ready to consume windows.");
    }
    
    abstract static class AbstractWindowSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription
    {
        private static final long serialVersionUID = 5724293814035355511L;
        final Subscriber<? super Flowable<T>> downstream;
        final SimplePlainQueue<Object> queue;
        final long timespan;
        final TimeUnit unit;
        final int bufferSize;
        final AtomicLong requested;
        long emitted;
        volatile boolean done;
        Throwable error;
        Subscription upstream;
        final AtomicBoolean downstreamCancelled;
        volatile boolean upstreamCancelled;
        final AtomicInteger windowCount;
        
        AbstractWindowSubscriber(final Subscriber<? super Flowable<T>> downstream, final long timespan, final TimeUnit unit, final int bufferSize) {
            this.downstream = downstream;
            this.queue = new MpscLinkedQueue<Object>();
            this.timespan = timespan;
            this.unit = unit;
            this.bufferSize = bufferSize;
            this.requested = new AtomicLong();
            this.downstreamCancelled = new AtomicBoolean();
            this.windowCount = new AtomicInteger(1);
        }
        
        @Override
        public final void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                this.upstream = s;
                this.downstream.onSubscribe(this);
                this.createFirstWindow();
            }
        }
        
        abstract void createFirstWindow();
        
        @Override
        public final void onNext(final T t) {
            this.queue.offer(t);
            this.drain();
        }
        
        @Override
        public final void onError(final Throwable t) {
            this.error = t;
            this.done = true;
            this.drain();
        }
        
        @Override
        public final void onComplete() {
            this.done = true;
            this.drain();
        }
        
        @Override
        public final void request(final long n) {
            if (SubscriptionHelper.validate(n)) {
                BackpressureHelper.add(this.requested, n);
            }
        }
        
        @Override
        public final void cancel() {
            if (this.downstreamCancelled.compareAndSet(false, true)) {
                this.windowDone();
            }
        }
        
        final void windowDone() {
            if (this.windowCount.decrementAndGet() == 0) {
                this.cleanupResources();
                this.upstream.cancel();
                this.upstreamCancelled = true;
                this.drain();
            }
        }
        
        abstract void cleanupResources();
        
        abstract void drain();
    }
    
    static final class WindowExactUnboundedSubscriber<T> extends AbstractWindowSubscriber<T> implements Runnable
    {
        private static final long serialVersionUID = 1155822639622580836L;
        final Scheduler scheduler;
        UnicastProcessor<T> window;
        final SequentialDisposable timer;
        static final Object NEXT_WINDOW;
        final Runnable windowRunnable;
        
        WindowExactUnboundedSubscriber(final Subscriber<? super Flowable<T>> actual, final long timespan, final TimeUnit unit, final Scheduler scheduler, final int bufferSize) {
            super(actual, timespan, unit, bufferSize);
            this.scheduler = scheduler;
            this.timer = new SequentialDisposable();
            this.windowRunnable = new WindowRunnable();
        }
        
        @Override
        void createFirstWindow() {
            if (!this.downstreamCancelled.get()) {
                if (this.requested.get() != 0L) {
                    this.windowCount.getAndIncrement();
                    this.window = UnicastProcessor.create(this.bufferSize, this.windowRunnable);
                    this.emitted = 1L;
                    final FlowableWindowSubscribeIntercept<T> intercept = new FlowableWindowSubscribeIntercept<T>(this.window);
                    this.downstream.onNext(intercept);
                    this.timer.replace(this.scheduler.schedulePeriodicallyDirect(this, this.timespan, this.timespan, this.unit));
                    if (intercept.tryAbandon()) {
                        this.window.onComplete();
                    }
                    this.upstream.request(Long.MAX_VALUE);
                }
                else {
                    this.upstream.cancel();
                    this.downstream.onError(FlowableWindowTimed.missingBackpressureMessage(this.emitted));
                    this.cleanupResources();
                    this.upstreamCancelled = true;
                }
            }
        }
        
        @Override
        public void run() {
            this.queue.offer(WindowExactUnboundedSubscriber.NEXT_WINDOW);
            this.drain();
        }
        
        @Override
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            final SimplePlainQueue<Object> queue = this.queue;
            final Subscriber<? super Flowable<T>> downstream = this.downstream;
            UnicastProcessor<T> window = this.window;
            int missed = 1;
            while (true) {
                if (this.upstreamCancelled) {
                    queue.clear();
                    window = null;
                    this.window = null;
                }
                else {
                    final boolean isDone = this.done;
                    final Object o = queue.poll();
                    final boolean isEmpty = o == null;
                    if (isDone && isEmpty) {
                        final Throwable ex = this.error;
                        if (ex != null) {
                            if (window != null) {
                                window.onError(ex);
                            }
                            downstream.onError(ex);
                        }
                        else {
                            if (window != null) {
                                window.onComplete();
                            }
                            downstream.onComplete();
                        }
                        this.cleanupResources();
                        this.upstreamCancelled = true;
                        continue;
                    }
                    if (!isEmpty) {
                        if (o == WindowExactUnboundedSubscriber.NEXT_WINDOW) {
                            if (window != null) {
                                window.onComplete();
                                window = null;
                                this.window = null;
                            }
                            if (this.downstreamCancelled.get()) {
                                this.timer.dispose();
                                continue;
                            }
                            if (this.requested.get() == this.emitted) {
                                this.upstream.cancel();
                                this.cleanupResources();
                                this.upstreamCancelled = true;
                                downstream.onError(FlowableWindowTimed.missingBackpressureMessage(this.emitted));
                                continue;
                            }
                            ++this.emitted;
                            this.windowCount.getAndIncrement();
                            window = UnicastProcessor.create(this.bufferSize, this.windowRunnable);
                            this.window = window;
                            final FlowableWindowSubscribeIntercept<T> intercept = new FlowableWindowSubscribeIntercept<T>(window);
                            downstream.onNext(intercept);
                            if (!intercept.tryAbandon()) {
                                continue;
                            }
                            window.onComplete();
                            continue;
                        }
                        else {
                            if (window != null) {
                                final T item = (T)o;
                                window.onNext(item);
                                continue;
                            }
                            continue;
                        }
                    }
                }
                missed = this.addAndGet(-missed);
                if (missed == 0) {
                    break;
                }
            }
        }
        
        @Override
        void cleanupResources() {
            this.timer.dispose();
        }
        
        static {
            NEXT_WINDOW = new Object();
        }
        
        final class WindowRunnable implements Runnable
        {
            @Override
            public void run() {
                WindowExactUnboundedSubscriber.this.windowDone();
            }
        }
    }
    
    static final class WindowExactBoundedSubscriber<T> extends AbstractWindowSubscriber<T> implements Runnable
    {
        private static final long serialVersionUID = -6130475889925953722L;
        final Scheduler scheduler;
        final boolean restartTimerOnMaxSize;
        final long maxSize;
        final Scheduler.Worker worker;
        long count;
        UnicastProcessor<T> window;
        final SequentialDisposable timer;
        
        WindowExactBoundedSubscriber(final Subscriber<? super Flowable<T>> actual, final long timespan, final TimeUnit unit, final Scheduler scheduler, final int bufferSize, final long maxSize, final boolean restartTimerOnMaxSize) {
            super(actual, timespan, unit, bufferSize);
            this.scheduler = scheduler;
            this.maxSize = maxSize;
            this.restartTimerOnMaxSize = restartTimerOnMaxSize;
            if (restartTimerOnMaxSize) {
                this.worker = scheduler.createWorker();
            }
            else {
                this.worker = null;
            }
            this.timer = new SequentialDisposable();
        }
        
        @Override
        void createFirstWindow() {
            if (!this.downstreamCancelled.get()) {
                if (this.requested.get() != 0L) {
                    this.emitted = 1L;
                    this.windowCount.getAndIncrement();
                    this.window = UnicastProcessor.create(this.bufferSize, this);
                    final FlowableWindowSubscribeIntercept<T> intercept = new FlowableWindowSubscribeIntercept<T>(this.window);
                    this.downstream.onNext(intercept);
                    final Runnable boundaryTask = new WindowBoundaryRunnable(this, 1L);
                    if (this.restartTimerOnMaxSize) {
                        this.timer.replace(this.worker.schedulePeriodically(boundaryTask, this.timespan, this.timespan, this.unit));
                    }
                    else {
                        this.timer.replace(this.scheduler.schedulePeriodicallyDirect(boundaryTask, this.timespan, this.timespan, this.unit));
                    }
                    if (intercept.tryAbandon()) {
                        this.window.onComplete();
                    }
                    this.upstream.request(Long.MAX_VALUE);
                }
                else {
                    this.upstream.cancel();
                    this.downstream.onError(FlowableWindowTimed.missingBackpressureMessage(this.emitted));
                    this.cleanupResources();
                    this.upstreamCancelled = true;
                }
            }
        }
        
        @Override
        public void run() {
            this.windowDone();
        }
        
        @Override
        void cleanupResources() {
            this.timer.dispose();
            final Scheduler.Worker w = this.worker;
            if (w != null) {
                w.dispose();
            }
        }
        
        void boundary(final WindowBoundaryRunnable sender) {
            this.queue.offer(sender);
            this.drain();
        }
        
        @Override
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
            final SimplePlainQueue<Object> queue = this.queue;
            final Subscriber<? super Flowable<T>> downstream = this.downstream;
            UnicastProcessor<T> window = this.window;
            while (true) {
                if (this.upstreamCancelled) {
                    queue.clear();
                    window = null;
                    this.window = null;
                }
                else {
                    final boolean isDone = this.done;
                    final Object o = queue.poll();
                    final boolean isEmpty = o == null;
                    if (isDone && isEmpty) {
                        final Throwable ex = this.error;
                        if (ex != null) {
                            if (window != null) {
                                window.onError(ex);
                            }
                            downstream.onError(ex);
                        }
                        else {
                            if (window != null) {
                                window.onComplete();
                            }
                            downstream.onComplete();
                        }
                        this.cleanupResources();
                        this.upstreamCancelled = true;
                        continue;
                    }
                    if (!isEmpty) {
                        if (o instanceof WindowBoundaryRunnable) {
                            final WindowBoundaryRunnable boundary = (WindowBoundaryRunnable)o;
                            if (boundary.index != this.emitted && this.restartTimerOnMaxSize) {
                                continue;
                            }
                            this.count = 0L;
                            window = this.createNewWindow(window);
                            continue;
                        }
                        if (window != null) {
                            final T item = (T)o;
                            window.onNext(item);
                            final long count = this.count + 1L;
                            if (count == this.maxSize) {
                                this.count = 0L;
                                window = this.createNewWindow(window);
                            }
                            else {
                                this.count = count;
                            }
                            continue;
                        }
                        continue;
                    }
                }
                missed = this.addAndGet(-missed);
                if (missed == 0) {
                    break;
                }
            }
        }
        
        UnicastProcessor<T> createNewWindow(UnicastProcessor<T> window) {
            if (window != null) {
                window.onComplete();
                window = null;
            }
            if (this.downstreamCancelled.get()) {
                this.cleanupResources();
            }
            else {
                long emitted = this.emitted;
                if (this.requested.get() == emitted) {
                    this.upstream.cancel();
                    this.cleanupResources();
                    this.upstreamCancelled = true;
                    this.downstream.onError(FlowableWindowTimed.missingBackpressureMessage(emitted));
                }
                else {
                    emitted = (this.emitted = emitted + 1L);
                    this.windowCount.getAndIncrement();
                    window = UnicastProcessor.create(this.bufferSize, this);
                    this.window = window;
                    final FlowableWindowSubscribeIntercept<T> intercept = new FlowableWindowSubscribeIntercept<T>(window);
                    this.downstream.onNext(intercept);
                    if (this.restartTimerOnMaxSize) {
                        this.timer.update(this.worker.schedulePeriodically(new WindowBoundaryRunnable(this, emitted), this.timespan, this.timespan, this.unit));
                    }
                    if (intercept.tryAbandon()) {
                        window.onComplete();
                    }
                }
            }
            return window;
        }
        
        static final class WindowBoundaryRunnable implements Runnable
        {
            final WindowExactBoundedSubscriber<?> parent;
            final long index;
            
            WindowBoundaryRunnable(final WindowExactBoundedSubscriber<?> parent, final long index) {
                this.parent = parent;
                this.index = index;
            }
            
            @Override
            public void run() {
                this.parent.boundary(this);
            }
        }
    }
    
    static final class WindowSkipSubscriber<T> extends AbstractWindowSubscriber<T> implements Runnable
    {
        private static final long serialVersionUID = -7852870764194095894L;
        final long timeskip;
        final Scheduler.Worker worker;
        final List<UnicastProcessor<T>> windows;
        static final Object WINDOW_OPEN;
        static final Object WINDOW_CLOSE;
        
        WindowSkipSubscriber(final Subscriber<? super Flowable<T>> actual, final long timespan, final long timeskip, final TimeUnit unit, final Scheduler.Worker worker, final int bufferSize) {
            super(actual, timespan, unit, bufferSize);
            this.timeskip = timeskip;
            this.worker = worker;
            this.windows = new LinkedList<UnicastProcessor<T>>();
        }
        
        @Override
        void createFirstWindow() {
            if (!this.downstreamCancelled.get()) {
                if (this.requested.get() != 0L) {
                    this.emitted = 1L;
                    this.windowCount.getAndIncrement();
                    final UnicastProcessor<T> window = UnicastProcessor.create(this.bufferSize, this);
                    this.windows.add(window);
                    final FlowableWindowSubscribeIntercept<T> intercept = new FlowableWindowSubscribeIntercept<T>(window);
                    this.downstream.onNext(intercept);
                    this.worker.schedule(new WindowBoundaryRunnable(this, false), this.timespan, this.unit);
                    this.worker.schedulePeriodically(new WindowBoundaryRunnable(this, true), this.timeskip, this.timeskip, this.unit);
                    if (intercept.tryAbandon()) {
                        window.onComplete();
                        this.windows.remove(window);
                    }
                    this.upstream.request(Long.MAX_VALUE);
                }
                else {
                    this.upstream.cancel();
                    this.downstream.onError(FlowableWindowTimed.missingBackpressureMessage(this.emitted));
                    this.cleanupResources();
                    this.upstreamCancelled = true;
                }
            }
        }
        
        @Override
        void cleanupResources() {
            this.worker.dispose();
        }
        
        @Override
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
            final SimplePlainQueue<Object> queue = this.queue;
            final Subscriber<? super Flowable<T>> downstream = this.downstream;
            final List<UnicastProcessor<T>> windows = this.windows;
            while (true) {
                if (this.upstreamCancelled) {
                    queue.clear();
                    windows.clear();
                }
                else {
                    final boolean isDone = this.done;
                    final Object o = queue.poll();
                    final boolean isEmpty = o == null;
                    if (isDone && isEmpty) {
                        final Throwable ex = this.error;
                        if (ex != null) {
                            for (final UnicastProcessor<T> window : windows) {
                                window.onError(ex);
                            }
                            downstream.onError(ex);
                        }
                        else {
                            for (final UnicastProcessor<T> window : windows) {
                                window.onComplete();
                            }
                            downstream.onComplete();
                        }
                        this.cleanupResources();
                        this.upstreamCancelled = true;
                        continue;
                    }
                    if (!isEmpty) {
                        if (o == WindowSkipSubscriber.WINDOW_OPEN) {
                            if (this.downstreamCancelled.get()) {
                                continue;
                            }
                            long emitted = this.emitted;
                            if (this.requested.get() != emitted) {
                                emitted = (this.emitted = emitted + 1L);
                                this.windowCount.getAndIncrement();
                                final UnicastProcessor<T> window = UnicastProcessor.create(this.bufferSize, this);
                                windows.add(window);
                                final FlowableWindowSubscribeIntercept<T> intercept = new FlowableWindowSubscribeIntercept<T>(window);
                                downstream.onNext(intercept);
                                this.worker.schedule(new WindowBoundaryRunnable(this, false), this.timespan, this.unit);
                                if (!intercept.tryAbandon()) {
                                    continue;
                                }
                                window.onComplete();
                                continue;
                            }
                            this.upstream.cancel();
                            final Throwable ex2 = FlowableWindowTimed.missingBackpressureMessage(emitted);
                            for (final UnicastProcessor<T> window2 : windows) {
                                window2.onError(ex2);
                            }
                            downstream.onError(ex2);
                            this.cleanupResources();
                            this.upstreamCancelled = true;
                            continue;
                        }
                        else {
                            if (o != WindowSkipSubscriber.WINDOW_CLOSE) {
                                final T item = (T)o;
                                for (final UnicastProcessor<T> window : windows) {
                                    window.onNext(item);
                                }
                                continue;
                            }
                            if (!windows.isEmpty()) {
                                windows.remove(0).onComplete();
                                continue;
                            }
                            continue;
                        }
                    }
                }
                missed = this.addAndGet(-missed);
                if (missed == 0) {
                    break;
                }
            }
        }
        
        @Override
        public void run() {
            this.windowDone();
        }
        
        void boundary(final boolean isOpen) {
            this.queue.offer(isOpen ? WindowSkipSubscriber.WINDOW_OPEN : WindowSkipSubscriber.WINDOW_CLOSE);
            this.drain();
        }
        
        static {
            WINDOW_OPEN = new Object();
            WINDOW_CLOSE = new Object();
        }
        
        static final class WindowBoundaryRunnable implements Runnable
        {
            final WindowSkipSubscriber<?> parent;
            final boolean isOpen;
            
            WindowBoundaryRunnable(final WindowSkipSubscriber<?> parent, final boolean isOpen) {
                this.parent = parent;
                this.isOpen = isOpen;
            }
            
            @Override
            public void run() {
                this.parent.boundary(this.isOpen);
            }
        }
    }
}

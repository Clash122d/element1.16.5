// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.subjects.Subject;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.subjects.UnicastSubject;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.queue.MpscLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimplePlainQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

public final class ObservableWindowTimed<T> extends AbstractObservableWithUpstream<T, Observable<T>>
{
    final long timespan;
    final long timeskip;
    final TimeUnit unit;
    final Scheduler scheduler;
    final long maxSize;
    final int bufferSize;
    final boolean restartTimerOnMaxSize;
    
    public ObservableWindowTimed(final Observable<T> source, final long timespan, final long timeskip, final TimeUnit unit, final Scheduler scheduler, final long maxSize, final int bufferSize, final boolean restartTimerOnMaxSize) {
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
    protected void subscribeActual(final Observer<? super Observable<T>> downstream) {
        if (this.timespan != this.timeskip) {
            this.source.subscribe(new WindowSkipObserver<Object>((Observer<? super Observable<? super T>>)downstream, this.timespan, this.timeskip, this.unit, this.scheduler.createWorker(), this.bufferSize));
            return;
        }
        if (this.maxSize == Long.MAX_VALUE) {
            this.source.subscribe(new WindowExactUnboundedObserver<Object>((Observer<? super Observable<? super T>>)downstream, this.timespan, this.unit, this.scheduler, this.bufferSize));
            return;
        }
        this.source.subscribe(new WindowExactBoundedObserver<Object>((Observer<? super Observable<? super T>>)downstream, this.timespan, this.unit, this.scheduler, this.bufferSize, this.maxSize, this.restartTimerOnMaxSize));
    }
    
    abstract static class AbstractWindowObserver<T> extends AtomicInteger implements Observer<T>, Disposable
    {
        private static final long serialVersionUID = 5724293814035355511L;
        final Observer<? super Observable<T>> downstream;
        final SimplePlainQueue<Object> queue;
        final long timespan;
        final TimeUnit unit;
        final int bufferSize;
        long emitted;
        volatile boolean done;
        Throwable error;
        Disposable upstream;
        final AtomicBoolean downstreamCancelled;
        volatile boolean upstreamCancelled;
        final AtomicInteger windowCount;
        
        AbstractWindowObserver(final Observer<? super Observable<T>> downstream, final long timespan, final TimeUnit unit, final int bufferSize) {
            this.downstream = downstream;
            this.queue = new MpscLinkedQueue<Object>();
            this.timespan = timespan;
            this.unit = unit;
            this.bufferSize = bufferSize;
            this.downstreamCancelled = new AtomicBoolean();
            this.windowCount = new AtomicInteger(1);
        }
        
        @Override
        public final void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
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
        public final void dispose() {
            if (this.downstreamCancelled.compareAndSet(false, true)) {
                this.windowDone();
            }
        }
        
        @Override
        public final boolean isDisposed() {
            return this.downstreamCancelled.get();
        }
        
        final void windowDone() {
            if (this.windowCount.decrementAndGet() == 0) {
                this.cleanupResources();
                this.upstream.dispose();
                this.upstreamCancelled = true;
                this.drain();
            }
        }
        
        abstract void cleanupResources();
        
        abstract void drain();
    }
    
    static final class WindowExactUnboundedObserver<T> extends AbstractWindowObserver<T> implements Runnable
    {
        private static final long serialVersionUID = 1155822639622580836L;
        final Scheduler scheduler;
        UnicastSubject<T> window;
        final SequentialDisposable timer;
        static final Object NEXT_WINDOW;
        final Runnable windowRunnable;
        
        WindowExactUnboundedObserver(final Observer<? super Observable<T>> actual, final long timespan, final TimeUnit unit, final Scheduler scheduler, final int bufferSize) {
            super(actual, timespan, unit, bufferSize);
            this.scheduler = scheduler;
            this.timer = new SequentialDisposable();
            this.windowRunnable = new WindowRunnable();
        }
        
        @Override
        void createFirstWindow() {
            if (!this.downstreamCancelled.get()) {
                this.windowCount.getAndIncrement();
                this.window = UnicastSubject.create(this.bufferSize, this.windowRunnable);
                this.emitted = 1L;
                final ObservableWindowSubscribeIntercept<T> intercept = new ObservableWindowSubscribeIntercept<T>(this.window);
                this.downstream.onNext(intercept);
                this.timer.replace(this.scheduler.schedulePeriodicallyDirect(this, this.timespan, this.timespan, this.unit));
                if (intercept.tryAbandon()) {
                    this.window.onComplete();
                }
            }
        }
        
        @Override
        public void run() {
            this.queue.offer(WindowExactUnboundedObserver.NEXT_WINDOW);
            this.drain();
        }
        
        @Override
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            final SimplePlainQueue<Object> queue = this.queue;
            final Observer<? super Observable<T>> downstream = this.downstream;
            UnicastSubject<T> window = this.window;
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
                        if (o == WindowExactUnboundedObserver.NEXT_WINDOW) {
                            if (window != null) {
                                window.onComplete();
                                window = null;
                                this.window = null;
                            }
                            if (this.downstreamCancelled.get()) {
                                this.timer.dispose();
                                continue;
                            }
                            ++this.emitted;
                            this.windowCount.getAndIncrement();
                            window = UnicastSubject.create(this.bufferSize, this.windowRunnable);
                            this.window = window;
                            final ObservableWindowSubscribeIntercept<T> intercept = new ObservableWindowSubscribeIntercept<T>(window);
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
                WindowExactUnboundedObserver.this.windowDone();
            }
        }
    }
    
    static final class WindowExactBoundedObserver<T> extends AbstractWindowObserver<T> implements Runnable
    {
        private static final long serialVersionUID = -6130475889925953722L;
        final Scheduler scheduler;
        final boolean restartTimerOnMaxSize;
        final long maxSize;
        final Scheduler.Worker worker;
        long count;
        UnicastSubject<T> window;
        final SequentialDisposable timer;
        
        WindowExactBoundedObserver(final Observer<? super Observable<T>> actual, final long timespan, final TimeUnit unit, final Scheduler scheduler, final int bufferSize, final long maxSize, final boolean restartTimerOnMaxSize) {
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
                this.emitted = 1L;
                this.windowCount.getAndIncrement();
                this.window = UnicastSubject.create(this.bufferSize, this);
                final ObservableWindowSubscribeIntercept<T> intercept = new ObservableWindowSubscribeIntercept<T>(this.window);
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
            final Observer<? super Observable<T>> downstream = this.downstream;
            UnicastSubject<T> window = this.window;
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
        
        UnicastSubject<T> createNewWindow(UnicastSubject<T> window) {
            if (window != null) {
                window.onComplete();
                window = null;
            }
            if (this.downstreamCancelled.get()) {
                this.cleanupResources();
            }
            else {
                long emitted = this.emitted;
                emitted = (this.emitted = emitted + 1L);
                this.windowCount.getAndIncrement();
                window = UnicastSubject.create(this.bufferSize, this);
                this.window = window;
                final ObservableWindowSubscribeIntercept<T> intercept = new ObservableWindowSubscribeIntercept<T>(window);
                this.downstream.onNext(intercept);
                if (this.restartTimerOnMaxSize) {
                    this.timer.update(this.worker.schedulePeriodically(new WindowBoundaryRunnable(this, emitted), this.timespan, this.timespan, this.unit));
                }
                if (intercept.tryAbandon()) {
                    window.onComplete();
                }
            }
            return window;
        }
        
        static final class WindowBoundaryRunnable implements Runnable
        {
            final WindowExactBoundedObserver<?> parent;
            final long index;
            
            WindowBoundaryRunnable(final WindowExactBoundedObserver<?> parent, final long index) {
                this.parent = parent;
                this.index = index;
            }
            
            @Override
            public void run() {
                this.parent.boundary(this);
            }
        }
    }
    
    static final class WindowSkipObserver<T> extends AbstractWindowObserver<T> implements Runnable
    {
        private static final long serialVersionUID = -7852870764194095894L;
        final long timeskip;
        final Scheduler.Worker worker;
        final List<UnicastSubject<T>> windows;
        static final Object WINDOW_OPEN;
        static final Object WINDOW_CLOSE;
        
        WindowSkipObserver(final Observer<? super Observable<T>> actual, final long timespan, final long timeskip, final TimeUnit unit, final Scheduler.Worker worker, final int bufferSize) {
            super(actual, timespan, unit, bufferSize);
            this.timeskip = timeskip;
            this.worker = worker;
            this.windows = new LinkedList<UnicastSubject<T>>();
        }
        
        @Override
        void createFirstWindow() {
            if (!this.downstreamCancelled.get()) {
                this.emitted = 1L;
                this.windowCount.getAndIncrement();
                final UnicastSubject<T> window = UnicastSubject.create(this.bufferSize, this);
                this.windows.add(window);
                final ObservableWindowSubscribeIntercept<T> intercept = new ObservableWindowSubscribeIntercept<T>(window);
                this.downstream.onNext(intercept);
                this.worker.schedule(new WindowBoundaryRunnable(this, false), this.timespan, this.unit);
                this.worker.schedulePeriodically(new WindowBoundaryRunnable(this, true), this.timeskip, this.timeskip, this.unit);
                if (intercept.tryAbandon()) {
                    window.onComplete();
                    this.windows.remove(window);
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
            final Observer<? super Observable<T>> downstream = this.downstream;
            final List<UnicastSubject<T>> windows = this.windows;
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
                            for (final UnicastSubject<T> window : windows) {
                                window.onError(ex);
                            }
                            downstream.onError(ex);
                        }
                        else {
                            for (final UnicastSubject<T> window : windows) {
                                window.onComplete();
                            }
                            downstream.onComplete();
                        }
                        this.cleanupResources();
                        this.upstreamCancelled = true;
                        continue;
                    }
                    if (!isEmpty) {
                        if (o == WindowSkipObserver.WINDOW_OPEN) {
                            if (!this.downstreamCancelled.get()) {
                                long emitted = this.emitted;
                                emitted = (this.emitted = emitted + 1L);
                                this.windowCount.getAndIncrement();
                                final UnicastSubject<T> window = UnicastSubject.create(this.bufferSize, this);
                                windows.add(window);
                                final ObservableWindowSubscribeIntercept<T> intercept = new ObservableWindowSubscribeIntercept<T>(window);
                                downstream.onNext(intercept);
                                this.worker.schedule(new WindowBoundaryRunnable(this, false), this.timespan, this.unit);
                                if (!intercept.tryAbandon()) {
                                    continue;
                                }
                                window.onComplete();
                                continue;
                            }
                            continue;
                        }
                        else {
                            if (o != WindowSkipObserver.WINDOW_CLOSE) {
                                final T item = (T)o;
                                for (final UnicastSubject<T> window : windows) {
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
            this.queue.offer(isOpen ? WindowSkipObserver.WINDOW_OPEN : WindowSkipObserver.WINDOW_CLOSE);
            this.drain();
        }
        
        static {
            WINDOW_OPEN = new Object();
            WINDOW_CLOSE = new Object();
        }
        
        static final class WindowBoundaryRunnable implements Runnable
        {
            final WindowSkipObserver<?> parent;
            final boolean isOpen;
            
            WindowBoundaryRunnable(final WindowSkipObserver<?> parent, final boolean isOpen) {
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

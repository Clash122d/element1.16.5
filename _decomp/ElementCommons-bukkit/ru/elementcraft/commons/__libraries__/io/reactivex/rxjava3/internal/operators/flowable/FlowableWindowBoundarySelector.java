// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.queue.MpscLinkedQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimplePlainQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.processors.UnicastProcessor;
import java.util.List;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.CompositeDisposable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableWindowBoundarySelector<T, B, V> extends AbstractFlowableWithUpstream<T, Flowable<T>>
{
    final Publisher<B> open;
    final Function<? super B, ? extends Publisher<V>> closingIndicator;
    final int bufferSize;
    
    public FlowableWindowBoundarySelector(final Flowable<T> source, final Publisher<B> open, final Function<? super B, ? extends Publisher<V>> closingIndicator, final int bufferSize) {
        super(source);
        this.open = open;
        this.closingIndicator = closingIndicator;
        this.bufferSize = bufferSize;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super Flowable<T>> s) {
        this.source.subscribe(new WindowBoundaryMainSubscriber<Object, Object, Object>((Subscriber<? super Flowable<? super T>>)s, this.open, this.closingIndicator, this.bufferSize));
    }
    
    static final class WindowBoundaryMainSubscriber<T, B, V> extends AtomicInteger implements FlowableSubscriber<T>, Subscription, Runnable
    {
        private static final long serialVersionUID = 8646217640096099753L;
        final Subscriber<? super Flowable<T>> downstream;
        final Publisher<B> open;
        final Function<? super B, ? extends Publisher<V>> closingIndicator;
        final int bufferSize;
        final CompositeDisposable resources;
        final WindowStartSubscriber<B> startSubscriber;
        final List<UnicastProcessor<T>> windows;
        final SimplePlainQueue<Object> queue;
        final AtomicLong windowCount;
        final AtomicBoolean downstreamCancelled;
        final AtomicLong requested;
        long emitted;
        volatile boolean upstreamCanceled;
        volatile boolean upstreamDone;
        volatile boolean openDone;
        final AtomicThrowable error;
        Subscription upstream;
        
        WindowBoundaryMainSubscriber(final Subscriber<? super Flowable<T>> actual, final Publisher<B> open, final Function<? super B, ? extends Publisher<V>> closingIndicator, final int bufferSize) {
            this.downstream = actual;
            this.queue = new MpscLinkedQueue<Object>();
            this.open = open;
            this.closingIndicator = closingIndicator;
            this.bufferSize = bufferSize;
            this.resources = new CompositeDisposable();
            this.windows = new ArrayList<UnicastProcessor<T>>();
            this.windowCount = new AtomicLong(1L);
            this.downstreamCancelled = new AtomicBoolean();
            this.error = new AtomicThrowable();
            this.startSubscriber = new WindowStartSubscriber<B>(this);
            this.requested = new AtomicLong();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                this.upstream = s;
                this.downstream.onSubscribe(this);
                this.open.subscribe(this.startSubscriber);
                s.request(Long.MAX_VALUE);
            }
        }
        
        @Override
        public void onNext(final T t) {
            this.queue.offer(t);
            this.drain();
        }
        
        @Override
        public void onError(final Throwable t) {
            this.startSubscriber.cancel();
            this.resources.dispose();
            if (this.error.tryAddThrowableOrReport(t)) {
                this.upstreamDone = true;
                this.drain();
            }
        }
        
        @Override
        public void onComplete() {
            this.startSubscriber.cancel();
            this.resources.dispose();
            this.upstreamDone = true;
            this.drain();
        }
        
        @Override
        public void request(final long n) {
            if (SubscriptionHelper.validate(n)) {
                BackpressureHelper.add(this.requested, n);
            }
        }
        
        @Override
        public void cancel() {
            if (this.downstreamCancelled.compareAndSet(false, true)) {
                if (this.windowCount.decrementAndGet() == 0L) {
                    this.upstream.cancel();
                    this.startSubscriber.cancel();
                    this.resources.dispose();
                    this.error.tryTerminateAndReport();
                    this.upstreamCanceled = true;
                    this.drain();
                }
                else {
                    this.startSubscriber.cancel();
                }
            }
        }
        
        @Override
        public void run() {
            if (this.windowCount.decrementAndGet() == 0L) {
                this.upstream.cancel();
                this.startSubscriber.cancel();
                this.resources.dispose();
                this.error.tryTerminateAndReport();
                this.upstreamCanceled = true;
                this.drain();
            }
        }
        
        void open(final B startValue) {
            this.queue.offer(new WindowStartItem(startValue));
            this.drain();
        }
        
        void openError(final Throwable t) {
            this.upstream.cancel();
            this.resources.dispose();
            if (this.error.tryAddThrowableOrReport(t)) {
                this.upstreamDone = true;
                this.drain();
            }
        }
        
        void openComplete() {
            this.openDone = true;
            this.drain();
        }
        
        void close(final WindowEndSubscriberIntercept<T, V> what) {
            this.queue.offer(what);
            this.drain();
        }
        
        void closeError(final Throwable t) {
            this.upstream.cancel();
            this.startSubscriber.cancel();
            this.resources.dispose();
            if (this.error.tryAddThrowableOrReport(t)) {
                this.upstreamDone = true;
                this.drain();
            }
        }
        
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
            final Subscriber<? super Flowable<T>> downstream = this.downstream;
            final SimplePlainQueue<Object> queue = this.queue;
            final List<UnicastProcessor<T>> windows = this.windows;
            while (true) {
                if (this.upstreamCanceled) {
                    queue.clear();
                    windows.clear();
                }
                else {
                    final boolean isDone = this.upstreamDone;
                    final Object o = queue.poll();
                    final boolean isEmpty = o == null;
                    if (isDone && (isEmpty || this.error.get() != null)) {
                        this.terminateDownstream(downstream);
                        this.upstreamCanceled = true;
                        continue;
                    }
                    if (!isEmpty) {
                        if (o instanceof WindowStartItem) {
                            if (!this.downstreamCancelled.get()) {
                                long emitted = this.emitted;
                                if (this.requested.get() != emitted) {
                                    emitted = (this.emitted = emitted + 1L);
                                    final B startItem = (B)((WindowStartItem)o).item;
                                    Publisher<V> endSource;
                                    try {
                                        endSource = Objects.requireNonNull((Publisher<V>)this.closingIndicator.apply(startItem), "The closingIndicator returned a null Publisher");
                                    }
                                    catch (final Throwable ex) {
                                        Exceptions.throwIfFatal(ex);
                                        this.upstream.cancel();
                                        this.startSubscriber.cancel();
                                        this.resources.dispose();
                                        Exceptions.throwIfFatal(ex);
                                        this.error.tryAddThrowableOrReport(ex);
                                        this.upstreamDone = true;
                                        continue;
                                    }
                                    this.windowCount.getAndIncrement();
                                    final UnicastProcessor<T> newWindow = UnicastProcessor.create(this.bufferSize, this);
                                    final WindowEndSubscriberIntercept<T, V> endSubscriber = new WindowEndSubscriberIntercept<T, V>(this, newWindow);
                                    downstream.onNext((Object)endSubscriber);
                                    if (endSubscriber.tryAbandon()) {
                                        newWindow.onComplete();
                                    }
                                    else {
                                        windows.add(newWindow);
                                        this.resources.add(endSubscriber);
                                        endSource.subscribe(endSubscriber);
                                    }
                                }
                                else {
                                    this.upstream.cancel();
                                    this.startSubscriber.cancel();
                                    this.resources.dispose();
                                    this.error.tryAddThrowableOrReport(FlowableWindowTimed.missingBackpressureMessage(emitted));
                                    this.upstreamDone = true;
                                }
                                continue;
                            }
                            continue;
                        }
                        else {
                            if (o instanceof WindowEndSubscriberIntercept) {
                                final UnicastProcessor<T> w = (UnicastProcessor<T>)((WindowEndSubscriberIntercept)o).window;
                                windows.remove(w);
                                this.resources.delete((Disposable)o);
                                w.onComplete();
                                continue;
                            }
                            final T item = (T)o;
                            for (final UnicastProcessor<T> w2 : windows) {
                                w2.onNext(item);
                            }
                            continue;
                        }
                    }
                    else if (this.openDone && windows.size() == 0) {
                        this.upstream.cancel();
                        this.startSubscriber.cancel();
                        this.resources.dispose();
                        this.terminateDownstream(downstream);
                        this.upstreamCanceled = true;
                        continue;
                    }
                }
                missed = this.addAndGet(-missed);
                if (missed == 0) {
                    break;
                }
            }
        }
        
        void terminateDownstream(final Subscriber<?> downstream) {
            final Throwable ex = this.error.terminate();
            if (ex == null) {
                for (final UnicastProcessor<T> w : this.windows) {
                    w.onComplete();
                }
                downstream.onComplete();
            }
            else if (ex != ExceptionHelper.TERMINATED) {
                for (final UnicastProcessor<T> w : this.windows) {
                    w.onError(ex);
                }
                downstream.onError(ex);
            }
        }
        
        static final class WindowStartItem<B>
        {
            final B item;
            
            WindowStartItem(final B item) {
                this.item = item;
            }
        }
        
        static final class WindowStartSubscriber<B> extends AtomicReference<Subscription> implements FlowableSubscriber<B>
        {
            private static final long serialVersionUID = -3326496781427702834L;
            final WindowBoundaryMainSubscriber<?, B, ?> parent;
            
            WindowStartSubscriber(final WindowBoundaryMainSubscriber<?, B, ?> parent) {
                this.parent = parent;
            }
            
            @Override
            public void onSubscribe(final Subscription s) {
                if (SubscriptionHelper.setOnce(this, s)) {
                    s.request(Long.MAX_VALUE);
                }
            }
            
            @Override
            public void onNext(final B t) {
                this.parent.open(t);
            }
            
            @Override
            public void onError(final Throwable t) {
                this.parent.openError(t);
            }
            
            @Override
            public void onComplete() {
                this.parent.openComplete();
            }
            
            void cancel() {
                SubscriptionHelper.cancel(this);
            }
        }
        
        static final class WindowEndSubscriberIntercept<T, V> extends Flowable<T> implements FlowableSubscriber<V>, Disposable
        {
            final WindowBoundaryMainSubscriber<T, ?, V> parent;
            final UnicastProcessor<T> window;
            final AtomicReference<Subscription> upstream;
            final AtomicBoolean once;
            
            WindowEndSubscriberIntercept(final WindowBoundaryMainSubscriber<T, ?, V> parent, final UnicastProcessor<T> window) {
                this.parent = parent;
                this.window = window;
                this.upstream = new AtomicReference<Subscription>();
                this.once = new AtomicBoolean();
            }
            
            @Override
            public void onSubscribe(final Subscription s) {
                if (SubscriptionHelper.setOnce(this.upstream, s)) {
                    s.request(Long.MAX_VALUE);
                }
            }
            
            @Override
            public void onNext(final V t) {
                if (SubscriptionHelper.cancel(this.upstream)) {
                    this.parent.close(this);
                }
            }
            
            @Override
            public void onError(final Throwable t) {
                if (this.isDisposed()) {
                    RxJavaPlugins.onError(t);
                }
                else {
                    this.parent.closeError(t);
                }
            }
            
            @Override
            public void onComplete() {
                this.parent.close(this);
            }
            
            @Override
            public void dispose() {
                SubscriptionHelper.cancel(this.upstream);
            }
            
            @Override
            public boolean isDisposed() {
                return this.upstream.get() == SubscriptionHelper.CANCELLED;
            }
            
            @Override
            protected void subscribeActual(final Subscriber<? super T> s) {
                this.window.subscribe(s);
                this.once.set(true);
            }
            
            boolean tryAbandon() {
                return !this.once.get() && this.once.compareAndSet(false, true);
            }
        }
    }
}

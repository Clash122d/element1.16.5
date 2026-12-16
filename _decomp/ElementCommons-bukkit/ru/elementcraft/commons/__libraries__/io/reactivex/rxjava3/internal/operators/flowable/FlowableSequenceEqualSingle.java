// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimpleQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiPredicate;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.fuseable.FuseToFlowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public final class FlowableSequenceEqualSingle<T> extends Single<Boolean> implements FuseToFlowable<Boolean>
{
    final Publisher<? extends T> first;
    final Publisher<? extends T> second;
    final BiPredicate<? super T, ? super T> comparer;
    final int prefetch;
    
    public FlowableSequenceEqualSingle(final Publisher<? extends T> first, final Publisher<? extends T> second, final BiPredicate<? super T, ? super T> comparer, final int prefetch) {
        this.first = first;
        this.second = second;
        this.comparer = comparer;
        this.prefetch = prefetch;
    }
    
    public void subscribeActual(final SingleObserver<? super Boolean> observer) {
        final EqualCoordinator<T> parent = new EqualCoordinator<T>(observer, this.prefetch, this.comparer);
        observer.onSubscribe(parent);
        parent.subscribe(this.first, this.second);
    }
    
    @Override
    public Flowable<Boolean> fuseToFlowable() {
        return RxJavaPlugins.onAssembly((Flowable<Boolean>)new FlowableSequenceEqual<Object>(this.first, this.second, this.comparer, this.prefetch));
    }
    
    static final class EqualCoordinator<T> extends AtomicInteger implements Disposable, FlowableSequenceEqual.EqualCoordinatorHelper
    {
        private static final long serialVersionUID = -6178010334400373240L;
        final SingleObserver<? super Boolean> downstream;
        final BiPredicate<? super T, ? super T> comparer;
        final FlowableSequenceEqual.EqualSubscriber<T> first;
        final FlowableSequenceEqual.EqualSubscriber<T> second;
        final AtomicThrowable errors;
        T v1;
        T v2;
        
        EqualCoordinator(final SingleObserver<? super Boolean> actual, final int prefetch, final BiPredicate<? super T, ? super T> comparer) {
            this.downstream = actual;
            this.comparer = comparer;
            this.first = new FlowableSequenceEqual.EqualSubscriber<T>(this, prefetch);
            this.second = new FlowableSequenceEqual.EqualSubscriber<T>(this, prefetch);
            this.errors = new AtomicThrowable();
        }
        
        void subscribe(final Publisher<? extends T> source1, final Publisher<? extends T> source2) {
            source1.subscribe(this.first);
            source2.subscribe(this.second);
        }
        
        @Override
        public void dispose() {
            this.first.cancel();
            this.second.cancel();
            this.errors.tryTerminateAndReport();
            if (this.getAndIncrement() == 0) {
                this.first.clear();
                this.second.clear();
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.first.get() == SubscriptionHelper.CANCELLED;
        }
        
        void cancelAndClear() {
            this.first.cancel();
            this.first.clear();
            this.second.cancel();
            this.second.clear();
        }
        
        @Override
        public void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
            while (true) {
                final SimpleQueue<T> q1 = this.first.queue;
                final SimpleQueue<T> q2 = this.second.queue;
                Label_0491: {
                    if (q1 != null && q2 != null) {
                        while (!this.isDisposed()) {
                            final Throwable ex = this.errors.get();
                            if (ex != null) {
                                this.cancelAndClear();
                                this.errors.tryTerminateConsumer(this.downstream);
                                return;
                            }
                            final boolean d1 = this.first.done;
                            T a = this.v1;
                            if (a == null) {
                                try {
                                    a = q1.poll();
                                }
                                catch (final Throwable exc) {
                                    Exceptions.throwIfFatal(exc);
                                    this.cancelAndClear();
                                    this.errors.tryAddThrowableOrReport(exc);
                                    this.errors.tryTerminateConsumer(this.downstream);
                                    return;
                                }
                                this.v1 = a;
                            }
                            final boolean e1 = a == null;
                            final boolean d2 = this.second.done;
                            T b = this.v2;
                            if (b == null) {
                                try {
                                    b = q2.poll();
                                }
                                catch (final Throwable exc2) {
                                    Exceptions.throwIfFatal(exc2);
                                    this.cancelAndClear();
                                    this.errors.tryAddThrowableOrReport(exc2);
                                    this.errors.tryTerminateConsumer(this.downstream);
                                    return;
                                }
                                this.v2 = b;
                            }
                            final boolean e2 = b == null;
                            if (d1 && d2 && e1 && e2) {
                                this.downstream.onSuccess(true);
                                return;
                            }
                            if (d1 && d2 && e1 != e2) {
                                this.cancelAndClear();
                                this.downstream.onSuccess(false);
                                return;
                            }
                            if (e1) {
                                break Label_0491;
                            }
                            if (e2) {
                                break Label_0491;
                            }
                            boolean c;
                            try {
                                c = this.comparer.test((Object)a, (Object)b);
                            }
                            catch (final Throwable exc3) {
                                Exceptions.throwIfFatal(exc3);
                                this.cancelAndClear();
                                this.errors.tryAddThrowableOrReport(exc3);
                                this.errors.tryTerminateConsumer(this.downstream);
                                return;
                            }
                            if (!c) {
                                this.cancelAndClear();
                                this.downstream.onSuccess(false);
                                return;
                            }
                            this.v1 = null;
                            this.v2 = null;
                            this.first.request();
                            this.second.request();
                        }
                        this.first.clear();
                        this.second.clear();
                        return;
                    }
                    if (this.isDisposed()) {
                        this.first.clear();
                        this.second.clear();
                        return;
                    }
                    final Throwable ex = this.errors.get();
                    if (ex != null) {
                        this.cancelAndClear();
                        this.errors.tryTerminateConsumer(this.downstream);
                        return;
                    }
                }
                missed = this.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        @Override
        public void innerError(final Throwable t) {
            if (this.errors.tryAddThrowableOrReport(t)) {
                this.drain();
            }
        }
    }
}

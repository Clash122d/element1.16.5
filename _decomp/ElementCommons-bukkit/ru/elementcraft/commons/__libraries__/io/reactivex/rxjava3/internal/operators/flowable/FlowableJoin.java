// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimpleQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.CompositeDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscLinkedArrayQueue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiFunction;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;

public final class FlowableJoin<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AbstractFlowableWithUpstream<TLeft, R>
{
    final Publisher<? extends TRight> other;
    final Function<? super TLeft, ? extends Publisher<TLeftEnd>> leftEnd;
    final Function<? super TRight, ? extends Publisher<TRightEnd>> rightEnd;
    final BiFunction<? super TLeft, ? super TRight, ? extends R> resultSelector;
    
    public FlowableJoin(final Flowable<TLeft> source, final Publisher<? extends TRight> other, final Function<? super TLeft, ? extends Publisher<TLeftEnd>> leftEnd, final Function<? super TRight, ? extends Publisher<TRightEnd>> rightEnd, final BiFunction<? super TLeft, ? super TRight, ? extends R> resultSelector) {
        super(source);
        this.other = other;
        this.leftEnd = leftEnd;
        this.rightEnd = rightEnd;
        this.resultSelector = resultSelector;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super R> s) {
        final JoinSubscription<TLeft, TRight, TLeftEnd, TRightEnd, R> parent = new JoinSubscription<TLeft, TRight, TLeftEnd, TRightEnd, R>(s, this.leftEnd, this.rightEnd, this.resultSelector);
        s.onSubscribe(parent);
        final FlowableGroupJoin.LeftRightSubscriber left = new FlowableGroupJoin.LeftRightSubscriber(parent, true);
        parent.disposables.add(left);
        final FlowableGroupJoin.LeftRightSubscriber right = new FlowableGroupJoin.LeftRightSubscriber(parent, false);
        parent.disposables.add(right);
        this.source.subscribe(left);
        this.other.subscribe(right);
    }
    
    static final class JoinSubscription<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements Subscription, FlowableGroupJoin.JoinSupport
    {
        private static final long serialVersionUID = -6071216598687999801L;
        final Subscriber<? super R> downstream;
        final AtomicLong requested;
        final SpscLinkedArrayQueue<Object> queue;
        final CompositeDisposable disposables;
        final Map<Integer, TLeft> lefts;
        final Map<Integer, TRight> rights;
        final AtomicReference<Throwable> error;
        final Function<? super TLeft, ? extends Publisher<TLeftEnd>> leftEnd;
        final Function<? super TRight, ? extends Publisher<TRightEnd>> rightEnd;
        final BiFunction<? super TLeft, ? super TRight, ? extends R> resultSelector;
        final AtomicInteger active;
        int leftIndex;
        int rightIndex;
        volatile boolean cancelled;
        static final Integer LEFT_VALUE;
        static final Integer RIGHT_VALUE;
        static final Integer LEFT_CLOSE;
        static final Integer RIGHT_CLOSE;
        
        JoinSubscription(final Subscriber<? super R> actual, final Function<? super TLeft, ? extends Publisher<TLeftEnd>> leftEnd, final Function<? super TRight, ? extends Publisher<TRightEnd>> rightEnd, final BiFunction<? super TLeft, ? super TRight, ? extends R> resultSelector) {
            this.downstream = actual;
            this.requested = new AtomicLong();
            this.disposables = new CompositeDisposable();
            this.queue = new SpscLinkedArrayQueue<Object>(Flowable.bufferSize());
            this.lefts = new LinkedHashMap<Integer, TLeft>();
            this.rights = new LinkedHashMap<Integer, TRight>();
            this.error = new AtomicReference<Throwable>();
            this.leftEnd = leftEnd;
            this.rightEnd = rightEnd;
            this.resultSelector = resultSelector;
            this.active = new AtomicInteger(2);
        }
        
        @Override
        public void request(final long n) {
            if (SubscriptionHelper.validate(n)) {
                BackpressureHelper.add(this.requested, n);
            }
        }
        
        @Override
        public void cancel() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.cancelAll();
            if (this.getAndIncrement() == 0) {
                this.queue.clear();
            }
        }
        
        void cancelAll() {
            this.disposables.dispose();
        }
        
        void errorAll(final Subscriber<?> a) {
            final Throwable ex = ExceptionHelper.terminate(this.error);
            this.lefts.clear();
            this.rights.clear();
            a.onError(ex);
        }
        
        void fail(final Throwable exc, final Subscriber<?> a, final SimpleQueue<?> q) {
            Exceptions.throwIfFatal(exc);
            ExceptionHelper.addThrowable(this.error, exc);
            q.clear();
            this.cancelAll();
            this.errorAll(a);
        }
        
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
            final SpscLinkedArrayQueue<Object> q = this.queue;
            final Subscriber<? super R> a = this.downstream;
            while (!this.cancelled) {
                Throwable ex = this.error.get();
                if (ex != null) {
                    q.clear();
                    this.cancelAll();
                    this.errorAll(a);
                    return;
                }
                final boolean d = this.active.get() == 0;
                final Integer mode = q.poll();
                final boolean empty = mode == null;
                if (d && empty) {
                    this.lefts.clear();
                    this.rights.clear();
                    this.disposables.dispose();
                    a.onComplete();
                    return;
                }
                if (empty) {
                    missed = this.addAndGet(-missed);
                    if (missed == 0) {
                        return;
                    }
                    continue;
                }
                else {
                    final Object val = q.poll();
                    if (mode == JoinSubscription.LEFT_VALUE) {
                        final TLeft left = (TLeft)val;
                        final int idx = this.leftIndex++;
                        this.lefts.put(idx, left);
                        Publisher<TLeftEnd> p;
                        try {
                            p = Objects.requireNonNull((Publisher<TLeftEnd>)this.leftEnd.apply(left), "The leftEnd returned a null Publisher");
                        }
                        catch (final Throwable exc) {
                            this.fail(exc, a, q);
                            return;
                        }
                        final FlowableGroupJoin.LeftRightEndSubscriber end = new FlowableGroupJoin.LeftRightEndSubscriber(this, true, idx);
                        this.disposables.add(end);
                        p.subscribe(end);
                        ex = this.error.get();
                        if (ex != null) {
                            q.clear();
                            this.cancelAll();
                            this.errorAll(a);
                            return;
                        }
                        final long r = this.requested.get();
                        long e = 0L;
                        for (final TRight right : this.rights.values()) {
                            R w;
                            try {
                                w = Objects.requireNonNull((R)this.resultSelector.apply((Object)left, (Object)right), "The resultSelector returned a null value");
                            }
                            catch (final Throwable exc2) {
                                this.fail(exc2, a, q);
                                return;
                            }
                            if (e == r) {
                                ExceptionHelper.addThrowable(this.error, MissingBackpressureException.createDefault());
                                q.clear();
                                this.cancelAll();
                                this.errorAll(a);
                                return;
                            }
                            a.onNext(w);
                            ++e;
                        }
                        if (e == 0L) {
                            continue;
                        }
                        BackpressureHelper.produced(this.requested, e);
                    }
                    else if (mode == JoinSubscription.RIGHT_VALUE) {
                        final TRight right2 = (TRight)val;
                        final int idx = this.rightIndex++;
                        this.rights.put(idx, right2);
                        Publisher<TRightEnd> p2;
                        try {
                            p2 = Objects.requireNonNull((Publisher<TRightEnd>)this.rightEnd.apply(right2), "The rightEnd returned a null Publisher");
                        }
                        catch (final Throwable exc) {
                            this.fail(exc, a, q);
                            return;
                        }
                        final FlowableGroupJoin.LeftRightEndSubscriber end = new FlowableGroupJoin.LeftRightEndSubscriber(this, false, idx);
                        this.disposables.add(end);
                        p2.subscribe(end);
                        ex = this.error.get();
                        if (ex != null) {
                            q.clear();
                            this.cancelAll();
                            this.errorAll(a);
                            return;
                        }
                        final long r = this.requested.get();
                        long e = 0L;
                        for (final TLeft left2 : this.lefts.values()) {
                            R w;
                            try {
                                w = Objects.requireNonNull((R)this.resultSelector.apply((Object)left2, (Object)right2), "The resultSelector returned a null value");
                            }
                            catch (final Throwable exc2) {
                                this.fail(exc2, a, q);
                                return;
                            }
                            if (e == r) {
                                ExceptionHelper.addThrowable(this.error, MissingBackpressureException.createDefault());
                                q.clear();
                                this.cancelAll();
                                this.errorAll(a);
                                return;
                            }
                            a.onNext(w);
                            ++e;
                        }
                        if (e == 0L) {
                            continue;
                        }
                        BackpressureHelper.produced(this.requested, e);
                    }
                    else if (mode == JoinSubscription.LEFT_CLOSE) {
                        final FlowableGroupJoin.LeftRightEndSubscriber end2 = (FlowableGroupJoin.LeftRightEndSubscriber)val;
                        this.lefts.remove(end2.index);
                        this.disposables.remove(end2);
                    }
                    else {
                        final FlowableGroupJoin.LeftRightEndSubscriber end2 = (FlowableGroupJoin.LeftRightEndSubscriber)val;
                        this.rights.remove(end2.index);
                        this.disposables.remove(end2);
                    }
                }
            }
            q.clear();
        }
        
        @Override
        public void innerError(final Throwable ex) {
            if (ExceptionHelper.addThrowable(this.error, ex)) {
                this.active.decrementAndGet();
                this.drain();
            }
            else {
                RxJavaPlugins.onError(ex);
            }
        }
        
        @Override
        public void innerComplete(final FlowableGroupJoin.LeftRightSubscriber sender) {
            this.disposables.delete(sender);
            this.active.decrementAndGet();
            this.drain();
        }
        
        @Override
        public void innerValue(final boolean isLeft, final Object o) {
            synchronized (this) {
                this.queue.offer(isLeft ? JoinSubscription.LEFT_VALUE : JoinSubscription.RIGHT_VALUE, o);
            }
            this.drain();
        }
        
        @Override
        public void innerClose(final boolean isLeft, final FlowableGroupJoin.LeftRightEndSubscriber index) {
            synchronized (this) {
                this.queue.offer(isLeft ? JoinSubscription.LEFT_CLOSE : JoinSubscription.RIGHT_CLOSE, index);
            }
            this.drain();
        }
        
        @Override
        public void innerCloseError(final Throwable ex) {
            if (ExceptionHelper.addThrowable(this.error, ex)) {
                this.drain();
            }
            else {
                RxJavaPlugins.onError(ex);
            }
        }
        
        static {
            LEFT_VALUE = 1;
            RIGHT_VALUE = 2;
            LEFT_CLOSE = 3;
            RIGHT_CLOSE = 4;
        }
    }
}

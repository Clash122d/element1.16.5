// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimpleQueue;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.processors.UnicastProcessor;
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

public final class FlowableGroupJoin<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AbstractFlowableWithUpstream<TLeft, R>
{
    final Publisher<? extends TRight> other;
    final Function<? super TLeft, ? extends Publisher<TLeftEnd>> leftEnd;
    final Function<? super TRight, ? extends Publisher<TRightEnd>> rightEnd;
    final BiFunction<? super TLeft, ? super Flowable<TRight>, ? extends R> resultSelector;
    
    public FlowableGroupJoin(final Flowable<TLeft> source, final Publisher<? extends TRight> other, final Function<? super TLeft, ? extends Publisher<TLeftEnd>> leftEnd, final Function<? super TRight, ? extends Publisher<TRightEnd>> rightEnd, final BiFunction<? super TLeft, ? super Flowable<TRight>, ? extends R> resultSelector) {
        super(source);
        this.other = other;
        this.leftEnd = leftEnd;
        this.rightEnd = rightEnd;
        this.resultSelector = resultSelector;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super R> s) {
        final GroupJoinSubscription<TLeft, TRight, TLeftEnd, TRightEnd, R> parent = new GroupJoinSubscription<TLeft, TRight, TLeftEnd, TRightEnd, R>(s, this.leftEnd, this.rightEnd, this.resultSelector);
        s.onSubscribe(parent);
        final LeftRightSubscriber left = new LeftRightSubscriber(parent, true);
        parent.disposables.add(left);
        final LeftRightSubscriber right = new LeftRightSubscriber(parent, false);
        parent.disposables.add(right);
        this.source.subscribe(left);
        this.other.subscribe(right);
    }
    
    static final class GroupJoinSubscription<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements Subscription, JoinSupport
    {
        private static final long serialVersionUID = -6071216598687999801L;
        final Subscriber<? super R> downstream;
        final AtomicLong requested;
        final SpscLinkedArrayQueue<Object> queue;
        final CompositeDisposable disposables;
        final Map<Integer, UnicastProcessor<TRight>> lefts;
        final Map<Integer, TRight> rights;
        final AtomicReference<Throwable> error;
        final Function<? super TLeft, ? extends Publisher<TLeftEnd>> leftEnd;
        final Function<? super TRight, ? extends Publisher<TRightEnd>> rightEnd;
        final BiFunction<? super TLeft, ? super Flowable<TRight>, ? extends R> resultSelector;
        final AtomicInteger active;
        int leftIndex;
        int rightIndex;
        volatile boolean cancelled;
        static final Integer LEFT_VALUE;
        static final Integer RIGHT_VALUE;
        static final Integer LEFT_CLOSE;
        static final Integer RIGHT_CLOSE;
        
        GroupJoinSubscription(final Subscriber<? super R> actual, final Function<? super TLeft, ? extends Publisher<TLeftEnd>> leftEnd, final Function<? super TRight, ? extends Publisher<TRightEnd>> rightEnd, final BiFunction<? super TLeft, ? super Flowable<TRight>, ? extends R> resultSelector) {
            this.downstream = actual;
            this.requested = new AtomicLong();
            this.disposables = new CompositeDisposable();
            this.queue = new SpscLinkedArrayQueue<Object>(Flowable.bufferSize());
            this.lefts = new LinkedHashMap<Integer, UnicastProcessor<TRight>>();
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
            for (final UnicastProcessor<TRight> up : this.lefts.values()) {
                up.onError(ex);
            }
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
                    for (final UnicastProcessor<?> up : this.lefts.values()) {
                        up.onComplete();
                    }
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
                    if (mode == GroupJoinSubscription.LEFT_VALUE) {
                        final TLeft left = (TLeft)val;
                        final UnicastProcessor<TRight> up2 = UnicastProcessor.create();
                        final int idx = this.leftIndex++;
                        this.lefts.put(idx, up2);
                        Publisher<TLeftEnd> p;
                        try {
                            p = Objects.requireNonNull((Publisher<TLeftEnd>)this.leftEnd.apply(left), "The leftEnd returned a null Publisher");
                        }
                        catch (final Throwable exc) {
                            this.fail(exc, a, q);
                            return;
                        }
                        final LeftRightEndSubscriber end = new LeftRightEndSubscriber(this, true, idx);
                        this.disposables.add(end);
                        p.subscribe(end);
                        ex = this.error.get();
                        if (ex != null) {
                            q.clear();
                            this.cancelAll();
                            this.errorAll(a);
                            return;
                        }
                        R w;
                        try {
                            w = Objects.requireNonNull((R)this.resultSelector.apply(left, up2), "The resultSelector returned a null value");
                        }
                        catch (final Throwable exc2) {
                            this.fail(exc2, a, q);
                            return;
                        }
                        if (this.requested.get() == 0L) {
                            this.fail(MissingBackpressureException.createDefault(), a, q);
                            return;
                        }
                        a.onNext(w);
                        BackpressureHelper.produced(this.requested, 1L);
                        for (final TRight right : this.rights.values()) {
                            up2.onNext(right);
                        }
                    }
                    else if (mode == GroupJoinSubscription.RIGHT_VALUE) {
                        final TRight right2 = (TRight)val;
                        final int idx2 = this.rightIndex++;
                        this.rights.put(idx2, right2);
                        Publisher<TRightEnd> p2;
                        try {
                            p2 = Objects.requireNonNull((Publisher<TRightEnd>)this.rightEnd.apply(right2), "The rightEnd returned a null Publisher");
                        }
                        catch (final Throwable exc3) {
                            this.fail(exc3, a, q);
                            return;
                        }
                        final LeftRightEndSubscriber end2 = new LeftRightEndSubscriber(this, false, idx2);
                        this.disposables.add(end2);
                        p2.subscribe(end2);
                        ex = this.error.get();
                        if (ex != null) {
                            q.clear();
                            this.cancelAll();
                            this.errorAll(a);
                            return;
                        }
                        for (final UnicastProcessor<TRight> up3 : this.lefts.values()) {
                            up3.onNext(right2);
                        }
                    }
                    else if (mode == GroupJoinSubscription.LEFT_CLOSE) {
                        final LeftRightEndSubscriber end3 = (LeftRightEndSubscriber)val;
                        final UnicastProcessor<TRight> up2 = this.lefts.remove(end3.index);
                        this.disposables.remove(end3);
                        if (up2 == null) {
                            continue;
                        }
                        up2.onComplete();
                    }
                    else {
                        final LeftRightEndSubscriber end3 = (LeftRightEndSubscriber)val;
                        this.rights.remove(end3.index);
                        this.disposables.remove(end3);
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
        public void innerComplete(final LeftRightSubscriber sender) {
            this.disposables.delete(sender);
            this.active.decrementAndGet();
            this.drain();
        }
        
        @Override
        public void innerValue(final boolean isLeft, final Object o) {
            synchronized (this) {
                this.queue.offer(isLeft ? GroupJoinSubscription.LEFT_VALUE : GroupJoinSubscription.RIGHT_VALUE, o);
            }
            this.drain();
        }
        
        @Override
        public void innerClose(final boolean isLeft, final LeftRightEndSubscriber index) {
            synchronized (this) {
                this.queue.offer(isLeft ? GroupJoinSubscription.LEFT_CLOSE : GroupJoinSubscription.RIGHT_CLOSE, index);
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
    
    static final class LeftRightSubscriber extends AtomicReference<Subscription> implements FlowableSubscriber<Object>, Disposable
    {
        private static final long serialVersionUID = 1883890389173668373L;
        final JoinSupport parent;
        final boolean isLeft;
        
        LeftRightSubscriber(final JoinSupport parent, final boolean isLeft) {
            this.parent = parent;
            this.isLeft = isLeft;
        }
        
        @Override
        public void dispose() {
            SubscriptionHelper.cancel(this);
        }
        
        @Override
        public boolean isDisposed() {
            return this.get() == SubscriptionHelper.CANCELLED;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            SubscriptionHelper.setOnce(this, s, Long.MAX_VALUE);
        }
        
        @Override
        public void onNext(final Object t) {
            this.parent.innerValue(this.isLeft, t);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.parent.innerError(t);
        }
        
        @Override
        public void onComplete() {
            this.parent.innerComplete(this);
        }
    }
    
    static final class LeftRightEndSubscriber extends AtomicReference<Subscription> implements FlowableSubscriber<Object>, Disposable
    {
        private static final long serialVersionUID = 1883890389173668373L;
        final JoinSupport parent;
        final boolean isLeft;
        final int index;
        
        LeftRightEndSubscriber(final JoinSupport parent, final boolean isLeft, final int index) {
            this.parent = parent;
            this.isLeft = isLeft;
            this.index = index;
        }
        
        @Override
        public void dispose() {
            SubscriptionHelper.cancel(this);
        }
        
        @Override
        public boolean isDisposed() {
            return this.get() == SubscriptionHelper.CANCELLED;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            SubscriptionHelper.setOnce(this, s, Long.MAX_VALUE);
        }
        
        @Override
        public void onNext(final Object t) {
            if (SubscriptionHelper.cancel(this)) {
                this.parent.innerClose(this.isLeft, this);
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            this.parent.innerCloseError(t);
        }
        
        @Override
        public void onComplete() {
            this.parent.innerClose(this.isLeft, this);
        }
    }
    
    interface JoinSupport
    {
        void innerError(final Throwable ex);
        
        void innerComplete(final LeftRightSubscriber sender);
        
        void innerValue(final boolean isLeft, final Object o);
        
        void innerClose(final boolean isLeft, final LeftRightEndSubscriber index);
        
        void innerCloseError(final Throwable ex);
    }
}

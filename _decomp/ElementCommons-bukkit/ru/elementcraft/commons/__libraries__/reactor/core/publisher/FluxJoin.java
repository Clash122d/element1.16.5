// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.stream.Stream;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.reactor.util.concurrent.Queues;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposables;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.Map;
import java.util.function.BiPredicate;
import java.util.Queue;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;

final class FluxJoin<TLeft, TRight, TLeftEnd, TRightEnd, R> extends InternalFluxOperator<TLeft, R>
{
    final Publisher<? extends TRight> other;
    final Function<? super TLeft, ? extends Publisher<TLeftEnd>> leftEnd;
    final Function<? super TRight, ? extends Publisher<TRightEnd>> rightEnd;
    final BiFunction<? super TLeft, ? super TRight, ? extends R> resultSelector;
    
    FluxJoin(final Flux<TLeft> source, final Publisher<? extends TRight> other, final Function<? super TLeft, ? extends Publisher<TLeftEnd>> leftEnd, final Function<? super TRight, ? extends Publisher<TRightEnd>> rightEnd, final BiFunction<? super TLeft, ? super TRight, ? extends R> resultSelector) {
        super(source);
        this.other = (Publisher<? extends TRight>)Operators.toFluxOrMono((Publisher<Object>)Objects.requireNonNull((Publisher<T>)other, "other"));
        this.leftEnd = Objects.requireNonNull(leftEnd, "leftEnd");
        this.rightEnd = Objects.requireNonNull(rightEnd, "rightEnd");
        this.resultSelector = Objects.requireNonNull(resultSelector, "resultSelector");
    }
    
    @Override
    public CoreSubscriber<? super TLeft> subscribeOrReturn(final CoreSubscriber<? super R> actual) {
        final JoinSubscription<TLeft, TRight, TLeftEnd, TRightEnd, R> parent = new JoinSubscription<TLeft, TRight, TLeftEnd, TRightEnd, R>(actual, this.leftEnd, this.rightEnd, this.resultSelector);
        actual.onSubscribe(parent);
        final FluxGroupJoin.LeftRightSubscriber left = new FluxGroupJoin.LeftRightSubscriber(parent, true);
        parent.cancellations.add(left);
        final FluxGroupJoin.LeftRightSubscriber right = new FluxGroupJoin.LeftRightSubscriber(parent, false);
        parent.cancellations.add(right);
        this.source.subscribe(left);
        this.other.subscribe(right);
        return null;
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class JoinSubscription<TLeft, TRight, TLeftEnd, TRightEnd, R> implements FluxGroupJoin.JoinSupport<R>
    {
        final Queue<Object> queue;
        final BiPredicate<Object, Object> queueBiOffer;
        final Disposable.Composite cancellations;
        final Map<Integer, TLeft> lefts;
        final Map<Integer, TRight> rights;
        final Function<? super TLeft, ? extends Publisher<TLeftEnd>> leftEnd;
        final Function<? super TRight, ? extends Publisher<TRightEnd>> rightEnd;
        final BiFunction<? super TLeft, ? super TRight, ? extends R> resultSelector;
        final CoreSubscriber<? super R> actual;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<JoinSubscription> WIP;
        volatile int active;
        static final AtomicIntegerFieldUpdater<JoinSubscription> ACTIVE;
        volatile long requested;
        static final AtomicLongFieldUpdater<JoinSubscription> REQUESTED;
        volatile Throwable error;
        static final AtomicReferenceFieldUpdater<JoinSubscription, Throwable> ERROR;
        int leftIndex;
        int rightIndex;
        static final Integer LEFT_VALUE;
        static final Integer RIGHT_VALUE;
        static final Integer LEFT_CLOSE;
        static final Integer RIGHT_CLOSE;
        
        JoinSubscription(final CoreSubscriber<? super R> actual, final Function<? super TLeft, ? extends Publisher<TLeftEnd>> leftEnd, final Function<? super TRight, ? extends Publisher<TRightEnd>> rightEnd, final BiFunction<? super TLeft, ? super TRight, ? extends R> resultSelector) {
            this.actual = actual;
            this.cancellations = Disposables.composite();
            this.queue = Queues.unboundedMultiproducer().get();
            this.queueBiOffer = (BiPredicate)this.queue;
            this.lefts = new LinkedHashMap<Integer, TLeft>();
            this.rights = new LinkedHashMap<Integer, TRight>();
            this.leftEnd = leftEnd;
            this.rightEnd = rightEnd;
            this.resultSelector = resultSelector;
            JoinSubscription.ACTIVE.lazySet(this, 2);
        }
        
        @Override
        public final CoreSubscriber<? super R> actual() {
            return this.actual;
        }
        
        @Override
        public Stream<? extends Scannable> inners() {
            return Scannable.from(this.cancellations).inners();
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.requested;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.cancellations.isDisposed();
            }
            if (key == Scannable.Attr.BUFFERED) {
                return this.queue.size() / 2;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.active == 0;
            }
            if (key == Scannable.Attr.ERROR) {
                return this.error;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                Operators.addCap(JoinSubscription.REQUESTED, this, n);
            }
        }
        
        @Override
        public void cancel() {
            if (this.cancellations.isDisposed()) {
                return;
            }
            this.cancellations.dispose();
            if (JoinSubscription.WIP.getAndIncrement(this) == 0) {
                this.queue.clear();
            }
        }
        
        void errorAll(final Subscriber<?> a) {
            final Throwable ex = Exceptions.terminate(JoinSubscription.ERROR, this);
            this.lefts.clear();
            this.rights.clear();
            a.onError(ex);
        }
        
        void drain() {
            if (JoinSubscription.WIP.getAndIncrement(this) != 0) {
                return;
            }
            int missed = 1;
            final Queue<Object> q = this.queue;
            final Subscriber<? super R> a = this.actual;
            while (!this.cancellations.isDisposed()) {
                Throwable ex = this.error;
                if (ex != null) {
                    q.clear();
                    this.cancellations.dispose();
                    this.errorAll(a);
                    return;
                }
                final boolean d = this.active == 0;
                final Integer mode = q.poll();
                final boolean empty = mode == null;
                if (d && empty) {
                    this.lefts.clear();
                    this.rights.clear();
                    this.cancellations.dispose();
                    a.onComplete();
                    return;
                }
                if (empty) {
                    missed = JoinSubscription.WIP.addAndGet(this, -missed);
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
                            Exceptions.addThrowable(JoinSubscription.ERROR, this, Operators.onOperatorError(this, exc, left, this.actual.currentContext()));
                            this.errorAll(a);
                            return;
                        }
                        final FluxGroupJoin.LeftRightEndSubscriber end = new FluxGroupJoin.LeftRightEndSubscriber(this, true, idx);
                        this.cancellations.add(end);
                        p = Operators.toFluxOrMono(p);
                        p.subscribe(end);
                        ex = this.error;
                        if (ex != null) {
                            q.clear();
                            this.cancellations.dispose();
                            this.errorAll(a);
                            return;
                        }
                        final long r = this.requested;
                        long e = 0L;
                        for (final TRight right : this.rights.values()) {
                            R w;
                            try {
                                w = Objects.requireNonNull((R)this.resultSelector.apply((Object)left, (Object)right), "The resultSelector returned a null value");
                            }
                            catch (final Throwable exc2) {
                                Exceptions.addThrowable(JoinSubscription.ERROR, this, Operators.onOperatorError(this, exc2, right, this.actual.currentContext()));
                                this.errorAll(a);
                                return;
                            }
                            if (e == r) {
                                Exceptions.addThrowable(JoinSubscription.ERROR, this, Exceptions.failWithOverflow("Could not emit value due to lack of requests"));
                                q.clear();
                                this.cancellations.dispose();
                                this.errorAll(a);
                                return;
                            }
                            a.onNext(w);
                            ++e;
                        }
                        if (e == 0L) {
                            continue;
                        }
                        Operators.produced(JoinSubscription.REQUESTED, this, e);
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
                            Exceptions.addThrowable(JoinSubscription.ERROR, this, Operators.onOperatorError(this, exc, right2, this.actual.currentContext()));
                            this.errorAll(a);
                            return;
                        }
                        final FluxGroupJoin.LeftRightEndSubscriber end = new FluxGroupJoin.LeftRightEndSubscriber(this, false, idx);
                        this.cancellations.add(end);
                        p2 = Operators.toFluxOrMono(p2);
                        p2.subscribe(end);
                        ex = this.error;
                        if (ex != null) {
                            q.clear();
                            this.cancellations.dispose();
                            this.errorAll(a);
                            return;
                        }
                        final long r = this.requested;
                        long e = 0L;
                        for (final TLeft left2 : this.lefts.values()) {
                            R w;
                            try {
                                w = Objects.requireNonNull((R)this.resultSelector.apply((Object)left2, (Object)right2), "The resultSelector returned a null value");
                            }
                            catch (final Throwable exc2) {
                                Exceptions.addThrowable(JoinSubscription.ERROR, this, Operators.onOperatorError(this, exc2, left2, this.actual.currentContext()));
                                this.errorAll(a);
                                return;
                            }
                            if (e == r) {
                                Exceptions.addThrowable(JoinSubscription.ERROR, this, Exceptions.failWithOverflow("Could not emit value due to lack of requests"));
                                q.clear();
                                this.cancellations.dispose();
                                this.errorAll(a);
                                return;
                            }
                            a.onNext(w);
                            ++e;
                        }
                        if (e == 0L) {
                            continue;
                        }
                        Operators.produced(JoinSubscription.REQUESTED, this, e);
                    }
                    else if (mode == JoinSubscription.LEFT_CLOSE) {
                        final FluxGroupJoin.LeftRightEndSubscriber end2 = (FluxGroupJoin.LeftRightEndSubscriber)val;
                        this.lefts.remove(end2.index);
                        this.cancellations.remove(end2);
                    }
                    else {
                        if (mode != JoinSubscription.RIGHT_CLOSE) {
                            continue;
                        }
                        final FluxGroupJoin.LeftRightEndSubscriber end2 = (FluxGroupJoin.LeftRightEndSubscriber)val;
                        this.rights.remove(end2.index);
                        this.cancellations.remove(end2);
                    }
                }
            }
            q.clear();
        }
        
        @Override
        public void innerError(final Throwable ex) {
            if (Exceptions.addThrowable(JoinSubscription.ERROR, this, ex)) {
                JoinSubscription.ACTIVE.decrementAndGet(this);
                this.drain();
            }
            else {
                Operators.onErrorDropped(ex, this.actual.currentContext());
            }
        }
        
        @Override
        public void innerComplete(final FluxGroupJoin.LeftRightSubscriber sender) {
            this.cancellations.remove(sender);
            JoinSubscription.ACTIVE.decrementAndGet(this);
            this.drain();
        }
        
        @Override
        public void innerValue(final boolean isLeft, final Object o) {
            this.queueBiOffer.test(isLeft ? JoinSubscription.LEFT_VALUE : JoinSubscription.RIGHT_VALUE, o);
            this.drain();
        }
        
        @Override
        public void innerClose(final boolean isLeft, final FluxGroupJoin.LeftRightEndSubscriber index) {
            this.queueBiOffer.test(isLeft ? JoinSubscription.LEFT_CLOSE : JoinSubscription.RIGHT_CLOSE, index);
            this.drain();
        }
        
        @Override
        public void innerCloseError(final Throwable ex) {
            if (Exceptions.addThrowable(JoinSubscription.ERROR, this, ex)) {
                this.drain();
            }
            else {
                Operators.onErrorDropped(ex, this.actual.currentContext());
            }
        }
        
        static {
            WIP = AtomicIntegerFieldUpdater.newUpdater(JoinSubscription.class, "wip");
            ACTIVE = AtomicIntegerFieldUpdater.newUpdater(JoinSubscription.class, "active");
            REQUESTED = AtomicLongFieldUpdater.newUpdater(JoinSubscription.class, "requested");
            ERROR = AtomicReferenceFieldUpdater.newUpdater(JoinSubscription.class, Throwable.class, "error");
            LEFT_VALUE = 1;
            RIGHT_VALUE = 2;
            LEFT_CLOSE = 3;
            RIGHT_CLOSE = 4;
        }
    }
}

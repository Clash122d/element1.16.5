// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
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
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.Queue;
import java.util.function.Supplier;
import java.util.function.BiFunction;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;

final class FluxGroupJoin<TLeft, TRight, TLeftEnd, TRightEnd, R> extends InternalFluxOperator<TLeft, R>
{
    final Publisher<? extends TRight> other;
    final Function<? super TLeft, ? extends Publisher<TLeftEnd>> leftEnd;
    final Function<? super TRight, ? extends Publisher<TRightEnd>> rightEnd;
    final BiFunction<? super TLeft, ? super Flux<TRight>, ? extends R> resultSelector;
    final Supplier<? extends Queue<TRight>> processorQueueSupplier;
    
    FluxGroupJoin(final Flux<TLeft> source, final Publisher<? extends TRight> other, final Function<? super TLeft, ? extends Publisher<TLeftEnd>> leftEnd, final Function<? super TRight, ? extends Publisher<TRightEnd>> rightEnd, final BiFunction<? super TLeft, ? super Flux<TRight>, ? extends R> resultSelector, final Supplier<? extends Queue<Object>> queueSupplier, final Supplier<? extends Queue<TRight>> processorQueueSupplier) {
        super(source);
        this.other = (Publisher<? extends TRight>)Operators.toFluxOrMono((Publisher<Object>)Objects.requireNonNull((Publisher<T>)other, "other"));
        this.leftEnd = Objects.requireNonNull(leftEnd, "leftEnd");
        this.rightEnd = Objects.requireNonNull(rightEnd, "rightEnd");
        this.processorQueueSupplier = Objects.requireNonNull(processorQueueSupplier, "processorQueueSupplier");
        this.resultSelector = Objects.requireNonNull(resultSelector, "resultSelector");
    }
    
    @Override
    public CoreSubscriber<? super TLeft> subscribeOrReturn(final CoreSubscriber<? super R> actual) {
        final GroupJoinSubscription<TLeft, TRight, TLeftEnd, TRightEnd, R> parent = new GroupJoinSubscription<TLeft, TRight, TLeftEnd, TRightEnd, R>(actual, this.leftEnd, this.rightEnd, this.resultSelector, this.processorQueueSupplier);
        actual.onSubscribe(parent);
        final LeftRightSubscriber left = new LeftRightSubscriber(parent, true);
        parent.cancellations.add(left);
        final LeftRightSubscriber right = new LeftRightSubscriber(parent, false);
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
    
    static final class GroupJoinSubscription<TLeft, TRight, TLeftEnd, TRightEnd, R> implements JoinSupport<R>
    {
        final Queue<Object> queue;
        final BiPredicate<Object, Object> queueBiOffer;
        final Disposable.Composite cancellations;
        final Map<Integer, Sinks.Many<TRight>> lefts;
        final Map<Integer, TRight> rights;
        final Function<? super TLeft, ? extends Publisher<TLeftEnd>> leftEnd;
        final Function<? super TRight, ? extends Publisher<TRightEnd>> rightEnd;
        final BiFunction<? super TLeft, ? super Flux<TRight>, ? extends R> resultSelector;
        final Supplier<? extends Queue<TRight>> processorQueueSupplier;
        final CoreSubscriber<? super R> actual;
        int leftIndex;
        int rightIndex;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<GroupJoinSubscription> WIP;
        volatile int active;
        static final AtomicIntegerFieldUpdater<GroupJoinSubscription> ACTIVE;
        volatile long requested;
        static final AtomicLongFieldUpdater<GroupJoinSubscription> REQUESTED;
        volatile Throwable error;
        static final AtomicReferenceFieldUpdater<GroupJoinSubscription, Throwable> ERROR;
        static final Integer LEFT_VALUE;
        static final Integer RIGHT_VALUE;
        static final Integer LEFT_CLOSE;
        static final Integer RIGHT_CLOSE;
        
        GroupJoinSubscription(final CoreSubscriber<? super R> actual, final Function<? super TLeft, ? extends Publisher<TLeftEnd>> leftEnd, final Function<? super TRight, ? extends Publisher<TRightEnd>> rightEnd, final BiFunction<? super TLeft, ? super Flux<TRight>, ? extends R> resultSelector, final Supplier<? extends Queue<TRight>> processorQueueSupplier) {
            this.actual = actual;
            this.cancellations = Disposables.composite();
            this.processorQueueSupplier = processorQueueSupplier;
            this.queue = Queues.unboundedMultiproducer().get();
            this.queueBiOffer = (BiPredicate)this.queue;
            this.lefts = new LinkedHashMap<Integer, Sinks.Many<TRight>>();
            this.rights = new LinkedHashMap<Integer, TRight>();
            this.leftEnd = leftEnd;
            this.rightEnd = rightEnd;
            this.resultSelector = resultSelector;
            GroupJoinSubscription.ACTIVE.lazySet(this, 2);
        }
        
        @Override
        public final CoreSubscriber<? super R> actual() {
            return this.actual;
        }
        
        @Override
        public Stream<? extends Scannable> inners() {
            return Stream.concat(this.lefts.values().stream().map((Function<? super Sinks.Many<TRight>, ? extends Scannable>)Scannable::from), Scannable.from(this.cancellations).inners());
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
            return super.scanUnsafe(key);
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                Operators.addCap(GroupJoinSubscription.REQUESTED, this, n);
            }
        }
        
        @Override
        public void cancel() {
            if (this.cancellations.isDisposed()) {
                return;
            }
            this.cancellations.dispose();
            if (GroupJoinSubscription.WIP.getAndIncrement(this) == 0) {
                this.queue.clear();
            }
        }
        
        void errorAll(final Subscriber<?> a) {
            final Throwable ex = Exceptions.terminate(GroupJoinSubscription.ERROR, this);
            for (final Sinks.Many<TRight> up : this.lefts.values()) {
                up.emitError(ex, Sinks.EmitFailureHandler.FAIL_FAST);
            }
            this.lefts.clear();
            this.rights.clear();
            a.onError(ex);
        }
        
        void drain() {
            if (GroupJoinSubscription.WIP.getAndIncrement(this) != 0) {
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
                    for (final Sinks.Many<?> up : this.lefts.values()) {
                        up.emitComplete(Sinks.EmitFailureHandler.FAIL_FAST);
                    }
                    this.lefts.clear();
                    this.rights.clear();
                    this.cancellations.dispose();
                    a.onComplete();
                    return;
                }
                if (empty) {
                    missed = GroupJoinSubscription.WIP.addAndGet(this, -missed);
                    if (missed == 0) {
                        return;
                    }
                    continue;
                }
                else {
                    final Object val = q.poll();
                    if (mode == GroupJoinSubscription.LEFT_VALUE) {
                        final TLeft left = (TLeft)val;
                        final Sinks.Many<TRight> up2 = Sinks.unsafe().many().unicast().onBackpressureBuffer((Queue<TRight>)this.processorQueueSupplier.get());
                        final int idx = this.leftIndex++;
                        this.lefts.put(idx, up2);
                        Publisher<TLeftEnd> p;
                        try {
                            p = Objects.requireNonNull((Publisher<TLeftEnd>)this.leftEnd.apply(left), "The leftEnd returned a null Publisher");
                        }
                        catch (final Throwable exc) {
                            Exceptions.addThrowable(GroupJoinSubscription.ERROR, this, Operators.onOperatorError(this, exc, left, this.actual.currentContext()));
                            this.errorAll(a);
                            return;
                        }
                        final LeftRightEndSubscriber end = new LeftRightEndSubscriber(this, true, idx);
                        this.cancellations.add(end);
                        p = Operators.toFluxOrMono(p);
                        p.subscribe(end);
                        ex = this.error;
                        if (ex != null) {
                            this.cancellations.dispose();
                            q.clear();
                            this.errorAll(a);
                            return;
                        }
                        R w;
                        try {
                            w = Objects.requireNonNull((R)this.resultSelector.apply(left, up2.asFlux()), "The resultSelector returned a null value");
                        }
                        catch (final Throwable exc2) {
                            Exceptions.addThrowable(GroupJoinSubscription.ERROR, this, Operators.onOperatorError(this, exc2, up2, this.actual.currentContext()));
                            this.errorAll(a);
                            return;
                        }
                        final long r = this.requested;
                        if (r == 0L) {
                            Exceptions.addThrowable(GroupJoinSubscription.ERROR, this, Exceptions.failWithOverflow());
                            this.errorAll(a);
                            return;
                        }
                        a.onNext(w);
                        Operators.produced(GroupJoinSubscription.REQUESTED, this, 1L);
                        for (final TRight right : this.rights.values()) {
                            up2.emitNext(right, Sinks.EmitFailureHandler.FAIL_FAST);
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
                            Exceptions.addThrowable(GroupJoinSubscription.ERROR, this, Operators.onOperatorError(this, exc3, right2, this.actual.currentContext()));
                            this.errorAll(a);
                            return;
                        }
                        final LeftRightEndSubscriber end2 = new LeftRightEndSubscriber(this, false, idx2);
                        this.cancellations.add(end2);
                        p2 = Operators.toFluxOrMono(p2);
                        p2.subscribe(end2);
                        ex = this.error;
                        if (ex != null) {
                            q.clear();
                            this.cancellations.dispose();
                            this.errorAll(a);
                            return;
                        }
                        for (final Sinks.Many<TRight> up3 : this.lefts.values()) {
                            up3.emitNext(right2, Sinks.EmitFailureHandler.FAIL_FAST);
                        }
                    }
                    else if (mode == GroupJoinSubscription.LEFT_CLOSE) {
                        final LeftRightEndSubscriber end3 = (LeftRightEndSubscriber)val;
                        final Sinks.Many<TRight> up2 = this.lefts.remove(end3.index);
                        this.cancellations.remove(end3);
                        if (up2 == null) {
                            continue;
                        }
                        up2.emitComplete(Sinks.EmitFailureHandler.FAIL_FAST);
                    }
                    else {
                        if (mode != GroupJoinSubscription.RIGHT_CLOSE) {
                            continue;
                        }
                        final LeftRightEndSubscriber end3 = (LeftRightEndSubscriber)val;
                        this.rights.remove(end3.index);
                        this.cancellations.remove(end3);
                    }
                }
            }
            q.clear();
        }
        
        @Override
        public void innerError(final Throwable ex) {
            if (Exceptions.addThrowable(GroupJoinSubscription.ERROR, this, ex)) {
                GroupJoinSubscription.ACTIVE.decrementAndGet(this);
                this.drain();
            }
            else {
                Operators.onErrorDropped(ex, this.actual.currentContext());
            }
        }
        
        @Override
        public void innerComplete(final LeftRightSubscriber sender) {
            this.cancellations.remove(sender);
            GroupJoinSubscription.ACTIVE.decrementAndGet(this);
            this.drain();
        }
        
        @Override
        public void innerValue(final boolean isLeft, final Object o) {
            this.queueBiOffer.test(isLeft ? GroupJoinSubscription.LEFT_VALUE : GroupJoinSubscription.RIGHT_VALUE, o);
            this.drain();
        }
        
        @Override
        public void innerClose(final boolean isLeft, final LeftRightEndSubscriber index) {
            this.queueBiOffer.test(isLeft ? GroupJoinSubscription.LEFT_CLOSE : GroupJoinSubscription.RIGHT_CLOSE, index);
            this.drain();
        }
        
        @Override
        public void innerCloseError(final Throwable ex) {
            if (Exceptions.addThrowable(GroupJoinSubscription.ERROR, this, ex)) {
                this.drain();
            }
            else {
                Operators.onErrorDropped(ex, this.actual.currentContext());
            }
        }
        
        static {
            WIP = AtomicIntegerFieldUpdater.newUpdater(GroupJoinSubscription.class, "wip");
            ACTIVE = AtomicIntegerFieldUpdater.newUpdater(GroupJoinSubscription.class, "active");
            REQUESTED = AtomicLongFieldUpdater.newUpdater(GroupJoinSubscription.class, "requested");
            ERROR = AtomicReferenceFieldUpdater.newUpdater(GroupJoinSubscription.class, Throwable.class, "error");
            LEFT_VALUE = 1;
            RIGHT_VALUE = 2;
            LEFT_CLOSE = 3;
            RIGHT_CLOSE = 4;
        }
    }
    
    static final class LeftRightSubscriber implements InnerConsumer<Object>, Disposable
    {
        final JoinSupport<?> parent;
        final boolean isLeft;
        volatile Subscription subscription;
        static final AtomicReferenceFieldUpdater<LeftRightSubscriber, Subscription> SUBSCRIPTION;
        
        LeftRightSubscriber(final JoinSupport<?> parent, final boolean isLeft) {
            this.parent = parent;
            this.isLeft = isLeft;
        }
        
        @Override
        public void dispose() {
            Operators.terminate(LeftRightSubscriber.SUBSCRIPTION, this);
        }
        
        @Override
        public Context currentContext() {
            return this.parent.actual().currentContext();
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.subscription;
            }
            if (key == Scannable.Attr.ACTUAL) {
                return this.parent;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.isDisposed();
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
        
        @Override
        public boolean isDisposed() {
            return Operators.cancelledSubscription() == this.subscription;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.setOnce(LeftRightSubscriber.SUBSCRIPTION, this, s)) {
                s.request(Long.MAX_VALUE);
            }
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
        
        static {
            SUBSCRIPTION = AtomicReferenceFieldUpdater.newUpdater(LeftRightSubscriber.class, Subscription.class, "subscription");
        }
    }
    
    static final class LeftRightEndSubscriber implements InnerConsumer<Object>, Disposable
    {
        final JoinSupport<?> parent;
        final boolean isLeft;
        final int index;
        volatile Subscription subscription;
        static final AtomicReferenceFieldUpdater<LeftRightEndSubscriber, Subscription> SUBSCRIPTION;
        
        LeftRightEndSubscriber(final JoinSupport<?> parent, final boolean isLeft, final int index) {
            this.parent = parent;
            this.isLeft = isLeft;
            this.index = index;
        }
        
        @Override
        public void dispose() {
            Operators.terminate(LeftRightEndSubscriber.SUBSCRIPTION, this);
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.subscription;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.isDisposed();
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
        
        @Override
        public boolean isDisposed() {
            return Operators.cancelledSubscription() == this.subscription;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.setOnce(LeftRightEndSubscriber.SUBSCRIPTION, this, s)) {
                s.request(Long.MAX_VALUE);
            }
        }
        
        @Override
        public void onNext(final Object t) {
            if (Operators.terminate(LeftRightEndSubscriber.SUBSCRIPTION, this)) {
                this.parent.innerClose(this.isLeft, this);
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            this.parent.innerError(t);
        }
        
        @Override
        public void onComplete() {
            this.parent.innerClose(this.isLeft, this);
        }
        
        @Override
        public Context currentContext() {
            return this.parent.actual().currentContext();
        }
        
        static {
            SUBSCRIPTION = AtomicReferenceFieldUpdater.newUpdater(LeftRightEndSubscriber.class, Subscription.class, "subscription");
        }
    }
    
    interface JoinSupport<T> extends InnerProducer<T>
    {
        void innerError(final Throwable p0);
        
        void innerComplete(final LeftRightSubscriber p0);
        
        void innerValue(final boolean p0, final Object p1);
        
        void innerClose(final boolean p0, final LeftRightEndSubscriber p1);
        
        void innerCloseError(final Throwable p0);
    }
}

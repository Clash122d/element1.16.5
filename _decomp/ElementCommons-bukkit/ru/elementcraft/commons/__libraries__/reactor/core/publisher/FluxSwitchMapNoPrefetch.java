// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.StringJoiner;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.stream.Stream;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import java.util.function.Function;

final class FluxSwitchMapNoPrefetch<T, R> extends InternalFluxOperator<T, R>
{
    final Function<? super T, ? extends Publisher<? extends R>> mapper;
    static int INDEX_OFFSET;
    static int HAS_REQUEST_OFFSET;
    static long TERMINATED;
    static long INNER_WIP_MASK;
    static long INNER_SUBSCRIBED_MASK;
    static long INNER_COMPLETED_MASK;
    static long COMPLETED_MASK;
    static long HAS_REQUEST_MASK;
    static int MAX_HAS_REQUEST;
    
    FluxSwitchMapNoPrefetch(final Flux<? extends T> source, final Function<? super T, ? extends Publisher<? extends R>> mapper) {
        super(source);
        this.mapper = Objects.requireNonNull(mapper, "mapper");
    }
    
    @Override
    public int getPrefetch() {
        return Integer.MAX_VALUE;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super R> actual) {
        if (FluxFlatMap.trySubscribeScalarMap((Publisher<?>)this.source, (CoreSubscriber<? super Object>)actual, (Function<? super Object, ? extends Publisher<?>>)this.mapper, false, false)) {
            return null;
        }
        return new SwitchMapMain<Object, Object>(actual, this.mapper);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static long setTerminated(final SwitchMapMain<?, ?> instance) {
        while (true) {
            final long state = instance.state;
            if (state == FluxSwitchMapNoPrefetch.TERMINATED) {
                return FluxSwitchMapNoPrefetch.TERMINATED;
            }
            if (SwitchMapMain.STATE.compareAndSet(instance, state, FluxSwitchMapNoPrefetch.TERMINATED)) {
                if (instance.logger != null) {
                    instance.logger.log(instance.toString(), "std", state, FluxSwitchMapNoPrefetch.TERMINATED);
                }
                return state;
            }
        }
    }
    
    static long setMainCompleted(final SwitchMapMain<?, ?> instance) {
        while (true) {
            final long state = instance.state;
            if (state == FluxSwitchMapNoPrefetch.TERMINATED) {
                return FluxSwitchMapNoPrefetch.TERMINATED;
            }
            if ((state & FluxSwitchMapNoPrefetch.COMPLETED_MASK) == FluxSwitchMapNoPrefetch.COMPLETED_MASK) {
                return state;
            }
            final long nextState = state | FluxSwitchMapNoPrefetch.COMPLETED_MASK;
            if (SwitchMapMain.STATE.compareAndSet(instance, state, nextState)) {
                if (instance.logger != null) {
                    instance.logger.log(instance.toString(), "smc", state, nextState);
                }
                return state;
            }
        }
    }
    
    static long addRequest(final SwitchMapMain<?, ?> instance, final long previousRequested) {
        while (true) {
            final long state = instance.state;
            if (state == FluxSwitchMapNoPrefetch.TERMINATED) {
                return FluxSwitchMapNoPrefetch.TERMINATED;
            }
            final int hasRequest = hasRequest(state);
            if (hasRequest == 0 && previousRequested > 0L) {
                return state;
            }
            final long nextState = state(index(state), isWip(state), hasRequest + 1, isInnerSubscribed(state), hasMainCompleted(state), hasInnerCompleted(state));
            if (SwitchMapMain.STATE.compareAndSet(instance, state, nextState)) {
                if (instance.logger != null) {
                    instance.logger.log(instance.toString(), "adr", state, nextState);
                }
                return nextState;
            }
        }
    }
    
    static long incrementIndex(final SwitchMapMain<?, ?> instance) {
        long state = instance.state;
        if (state == FluxSwitchMapNoPrefetch.TERMINATED) {
            return FluxSwitchMapNoPrefetch.TERMINATED;
        }
        final int nextIndex = nextIndex(state);
        while (true) {
            final long nextState = state(nextIndex, isWip(state), hasRequest(state), false, false, false);
            if (SwitchMapMain.STATE.compareAndSet(instance, state, nextState)) {
                if (instance.logger != null) {
                    instance.logger.log(instance.toString(), "ini", state, nextState);
                }
                return state;
            }
            state = instance.state;
            if (state == FluxSwitchMapNoPrefetch.TERMINATED) {
                return FluxSwitchMapNoPrefetch.TERMINATED;
            }
        }
    }
    
    static long setInnerSubscribed(final SwitchMapMain<?, ?> instance, final int expectedIndex) {
        while (true) {
            final long state = instance.state;
            if (state == FluxSwitchMapNoPrefetch.TERMINATED) {
                return FluxSwitchMapNoPrefetch.TERMINATED;
            }
            final int actualIndex = index(state);
            if (expectedIndex != actualIndex) {
                return state;
            }
            final long nextState = state(expectedIndex, false, hasRequest(state), true, hasMainCompleted(state), false);
            if (SwitchMapMain.STATE.compareAndSet(instance, state, nextState)) {
                if (instance.logger != null) {
                    instance.logger.log(instance.toString(), "sns", state, nextState);
                }
                return state;
            }
        }
    }
    
    static long setWip(final SwitchMapMain<?, ?> instance, final int expectedIndex) {
        while (true) {
            final long state = instance.state;
            if (state == FluxSwitchMapNoPrefetch.TERMINATED) {
                return FluxSwitchMapNoPrefetch.TERMINATED;
            }
            final int actualIndex = index(state);
            if (expectedIndex != actualIndex) {
                return state;
            }
            final long nextState = state(expectedIndex, true, hasRequest(state), true, hasMainCompleted(state), false);
            if (SwitchMapMain.STATE.compareAndSet(instance, state, nextState)) {
                if (instance.logger != null) {
                    instance.logger.log(instance.toString(), "swp", state, nextState);
                }
                return state;
            }
        }
    }
    
    static long unsetWip(final SwitchMapMain<?, ?> instance, final int expectedIndex, final boolean isDemandFulfilled, final int expectedRequest) {
        while (true) {
            final long state = instance.state;
            if (state == FluxSwitchMapNoPrefetch.TERMINATED) {
                return FluxSwitchMapNoPrefetch.TERMINATED;
            }
            final int actualIndex = index(state);
            final int actualRequest = hasRequest(state);
            final boolean sameIndex = expectedIndex == actualIndex;
            if (isDemandFulfilled && expectedRequest < actualRequest && sameIndex) {
                return state;
            }
            final long nextState = state(actualIndex, false, (isDemandFulfilled && expectedRequest == actualRequest) ? 0 : actualRequest, isInnerSubscribed(state), hasMainCompleted(state), false);
            if (SwitchMapMain.STATE.compareAndSet(instance, state, nextState)) {
                if (instance.logger != null) {
                    instance.logger.log(instance.toString(), "uwp", state, nextState);
                }
                return state;
            }
        }
    }
    
    static long setInnerCompleted(final SwitchMapMain<?, ?> instance) {
        while (true) {
            final long state = instance.state;
            if (state == FluxSwitchMapNoPrefetch.TERMINATED) {
                return FluxSwitchMapNoPrefetch.TERMINATED;
            }
            final boolean isInnerSubscribed = isInnerSubscribed(state);
            final long nextState = state(index(state), false, hasRequest(state), isInnerSubscribed, hasMainCompleted(state), isInnerSubscribed);
            if (SwitchMapMain.STATE.compareAndSet(instance, state, nextState)) {
                if (instance.logger != null) {
                    instance.logger.log(instance.toString(), "sic", state, nextState);
                }
                return state;
            }
        }
    }
    
    static long state(final int index, final boolean wip, final int hasRequest, final boolean innerSubscribed, final boolean mainCompleted, final boolean innerCompleted) {
        return (long)index << FluxSwitchMapNoPrefetch.INDEX_OFFSET | (wip ? FluxSwitchMapNoPrefetch.INNER_WIP_MASK : 0L) | (long)Math.max(Math.min(hasRequest, FluxSwitchMapNoPrefetch.MAX_HAS_REQUEST), 0) << FluxSwitchMapNoPrefetch.HAS_REQUEST_OFFSET | (innerSubscribed ? FluxSwitchMapNoPrefetch.INNER_SUBSCRIBED_MASK : 0L) | (mainCompleted ? FluxSwitchMapNoPrefetch.COMPLETED_MASK : 0L) | (innerCompleted ? FluxSwitchMapNoPrefetch.INNER_COMPLETED_MASK : 0L);
    }
    
    static boolean isInnerSubscribed(final long state) {
        return (state & FluxSwitchMapNoPrefetch.INNER_SUBSCRIBED_MASK) == FluxSwitchMapNoPrefetch.INNER_SUBSCRIBED_MASK;
    }
    
    static boolean hasMainCompleted(final long state) {
        return (state & FluxSwitchMapNoPrefetch.COMPLETED_MASK) == FluxSwitchMapNoPrefetch.COMPLETED_MASK;
    }
    
    static boolean hasInnerCompleted(final long state) {
        return (state & FluxSwitchMapNoPrefetch.INNER_COMPLETED_MASK) == FluxSwitchMapNoPrefetch.INNER_COMPLETED_MASK;
    }
    
    static int hasRequest(final long state) {
        return (int)(state & FluxSwitchMapNoPrefetch.HAS_REQUEST_MASK) >> FluxSwitchMapNoPrefetch.HAS_REQUEST_OFFSET;
    }
    
    static int index(final long state) {
        return (int)(state >>> FluxSwitchMapNoPrefetch.INDEX_OFFSET);
    }
    
    static int nextIndex(final long state) {
        return (int)(state >>> FluxSwitchMapNoPrefetch.INDEX_OFFSET) + 1;
    }
    
    static boolean isWip(final long state) {
        return (state & FluxSwitchMapNoPrefetch.INNER_WIP_MASK) == FluxSwitchMapNoPrefetch.INNER_WIP_MASK;
    }
    
    static {
        FluxSwitchMapNoPrefetch.INDEX_OFFSET = 32;
        FluxSwitchMapNoPrefetch.HAS_REQUEST_OFFSET = 4;
        FluxSwitchMapNoPrefetch.TERMINATED = -1L;
        FluxSwitchMapNoPrefetch.INNER_WIP_MASK = 1L;
        FluxSwitchMapNoPrefetch.INNER_SUBSCRIBED_MASK = 2L;
        FluxSwitchMapNoPrefetch.INNER_COMPLETED_MASK = 4L;
        FluxSwitchMapNoPrefetch.COMPLETED_MASK = 8L;
        FluxSwitchMapNoPrefetch.HAS_REQUEST_MASK = 4294967280L;
        FluxSwitchMapNoPrefetch.MAX_HAS_REQUEST = 268435455;
    }
    
    static final class SwitchMapMain<T, R> implements InnerOperator<T, R>
    {
        @Nullable
        final StateLogger logger;
        final Function<? super T, ? extends Publisher<? extends R>> mapper;
        final CoreSubscriber<? super R> actual;
        Subscription s;
        boolean done;
        SwitchMapInner<T, R> inner;
        volatile Throwable throwable;
        static final AtomicReferenceFieldUpdater<SwitchMapMain, Throwable> THROWABLE;
        volatile long requested;
        static final AtomicLongFieldUpdater<SwitchMapMain> REQUESTED;
        volatile long state;
        static final AtomicLongFieldUpdater<SwitchMapMain> STATE;
        
        SwitchMapMain(final CoreSubscriber<? super R> actual, final Function<? super T, ? extends Publisher<? extends R>> mapper) {
            this(actual, mapper, null);
        }
        
        SwitchMapMain(final CoreSubscriber<? super R> actual, final Function<? super T, ? extends Publisher<? extends R>> mapper, @Nullable final StateLogger logger) {
            this.actual = actual;
            this.mapper = mapper;
            this.logger = logger;
        }
        
        @Override
        public final CoreSubscriber<? super R> actual() {
            return this.actual;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            final long state = this.state;
            if (key == Scannable.Attr.CANCELLED) {
                return !this.done && state == FluxSwitchMapNoPrefetch.TERMINATED;
            }
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.ERROR) {
                return this.throwable;
            }
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.requested;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public Stream<? extends Scannable> inners() {
            return Stream.of(this.inner);
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                this.actual.onSubscribe(this);
                s.request(Long.MAX_VALUE);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            final SwitchMapInner<T, R> si = this.inner;
            final boolean hasInner = si != null;
            if (!hasInner) {
                final SwitchMapInner<T, R> nsi = new SwitchMapInner<T, R>(this, this.actual, 0, this.logger);
                this.subscribeInner(t, this.inner = nsi, 0);
                return;
            }
            final int nextIndex = si.index + 1;
            final SwitchMapInner<T, R> nsi2 = new SwitchMapInner<T, R>(this, this.actual, nextIndex, this.logger);
            this.inner = nsi2;
            si.nextInner = nsi2;
            si.nextElement = t;
            final long state = FluxSwitchMapNoPrefetch.incrementIndex(this);
            if (state == FluxSwitchMapNoPrefetch.TERMINATED) {
                Operators.onDiscard(t, this.actual.currentContext());
                return;
            }
            if (FluxSwitchMapNoPrefetch.isInnerSubscribed(state)) {
                si.cancelFromParent();
                if (!FluxSwitchMapNoPrefetch.isWip(state)) {
                    final long produced = si.produced;
                    if (produced > 0L) {
                        si.produced = 0L;
                        if (this.requested != Long.MAX_VALUE) {
                            si.requested = 0L;
                            SwitchMapMain.REQUESTED.addAndGet(this, -produced);
                        }
                    }
                    this.subscribeInner(t, nsi2, nextIndex);
                }
            }
        }
        
        void subscribeInner(T nextElement, SwitchMapInner<T, R> nextInner, final int nextIndex) {
            final CoreSubscriber<? super R> actual = this.actual;
            final Context context = actual.currentContext();
            while (nextInner.index != nextIndex) {
                Operators.onDiscard(nextElement, context);
                nextElement = nextInner.nextElement;
                nextInner = nextInner.nextInner;
            }
            Publisher<? extends R> p;
            try {
                p = Objects.requireNonNull((Publisher<? extends R>)this.mapper.apply(nextElement), "The mapper returned a null publisher");
            }
            catch (final Throwable e) {
                this.onError(Operators.onOperatorError(this.s, e, nextElement, context));
                return;
            }
            p = Operators.toFluxOrMono(p);
            p.subscribe(nextInner);
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            this.done = true;
            if (!Exceptions.addThrowable(SwitchMapMain.THROWABLE, this, t)) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            final long state = FluxSwitchMapNoPrefetch.setTerminated(this);
            if (state == FluxSwitchMapNoPrefetch.TERMINATED) {
                return;
            }
            final SwitchMapInner<T, R> inner = this.inner;
            if (inner != null && FluxSwitchMapNoPrefetch.isInnerSubscribed(state)) {
                inner.cancelFromParent();
            }
            this.actual.onError(Exceptions.terminate(SwitchMapMain.THROWABLE, this));
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            final long state = FluxSwitchMapNoPrefetch.setMainCompleted(this);
            if (state == FluxSwitchMapNoPrefetch.TERMINATED) {
                return;
            }
            final SwitchMapInner<T, R> inner = this.inner;
            if (inner == null || FluxSwitchMapNoPrefetch.hasInnerCompleted(state)) {
                this.actual.onComplete();
            }
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                final long previousRequested = Operators.addCap(SwitchMapMain.REQUESTED, this, n);
                final long state = FluxSwitchMapNoPrefetch.addRequest(this, previousRequested);
                if (state == FluxSwitchMapNoPrefetch.TERMINATED) {
                    return;
                }
                if (FluxSwitchMapNoPrefetch.hasRequest(state) == 1 && FluxSwitchMapNoPrefetch.isInnerSubscribed(state) && !FluxSwitchMapNoPrefetch.hasInnerCompleted(state)) {
                    final SwitchMapInner<T, R> inner = this.inner;
                    if (inner.index == FluxSwitchMapNoPrefetch.index(state)) {
                        inner.request(n);
                    }
                }
            }
        }
        
        @Override
        public void cancel() {
            final long state = FluxSwitchMapNoPrefetch.setTerminated(this);
            if (state == FluxSwitchMapNoPrefetch.TERMINATED) {
                return;
            }
            final SwitchMapInner<T, R> inner = this.inner;
            if (inner != null && FluxSwitchMapNoPrefetch.isInnerSubscribed(state) && !FluxSwitchMapNoPrefetch.hasInnerCompleted(state) && inner.index == FluxSwitchMapNoPrefetch.index(state)) {
                inner.cancelFromParent();
            }
            if (!FluxSwitchMapNoPrefetch.hasMainCompleted(state)) {
                this.s.cancel();
                final Throwable e = Exceptions.terminate(SwitchMapMain.THROWABLE, this);
                if (e != null) {
                    Operators.onErrorDropped(e, this.actual.currentContext());
                }
            }
        }
        
        static {
            THROWABLE = AtomicReferenceFieldUpdater.newUpdater(SwitchMapMain.class, Throwable.class, "throwable");
            REQUESTED = AtomicLongFieldUpdater.newUpdater(SwitchMapMain.class, "requested");
            STATE = AtomicLongFieldUpdater.newUpdater(SwitchMapMain.class, "state");
        }
    }
    
    static final class SwitchMapInner<T, R> implements InnerConsumer<R>
    {
        @Nullable
        final StateLogger logger;
        final SwitchMapMain<T, R> parent;
        final CoreSubscriber<? super R> actual;
        final int index;
        Subscription s;
        long produced;
        long requested;
        boolean done;
        T nextElement;
        SwitchMapInner<T, R> nextInner;
        
        SwitchMapInner(final SwitchMapMain<T, R> parent, final CoreSubscriber<? super R> actual, final int index, @Nullable final StateLogger logger) {
            this.parent = parent;
            this.actual = actual;
            this.index = index;
            this.logger = logger;
        }
        
        @Override
        public Context currentContext() {
            return this.parent.currentContext();
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.CANCELLED) {
                return this.isCancelledByParent();
            }
            if (key == Scannable.Attr.PARENT) {
                return this.parent;
            }
            if (key == Scannable.Attr.ACTUAL) {
                return this.actual;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                final int expectedIndex = this.index;
                final SwitchMapMain<T, R> parent = this.parent;
                final long state = FluxSwitchMapNoPrefetch.setInnerSubscribed(parent, expectedIndex);
                if (state == FluxSwitchMapNoPrefetch.TERMINATED) {
                    s.cancel();
                    return;
                }
                final int actualIndex = FluxSwitchMapNoPrefetch.index(state);
                if (expectedIndex != actualIndex) {
                    s.cancel();
                    parent.subscribeInner(this.nextElement, this.nextInner, actualIndex);
                    return;
                }
                if (FluxSwitchMapNoPrefetch.hasRequest(state) > 0) {
                    final long requested = parent.requested;
                    s.request(this.requested = requested);
                }
            }
        }
        
        @Override
        public void onNext(final R t) {
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            final SwitchMapMain<T, R> parent = this.parent;
            final Subscription s = this.s;
            final int expectedIndex = this.index;
            long requested = this.requested;
            long state = FluxSwitchMapNoPrefetch.setWip(parent, expectedIndex);
            if (state == FluxSwitchMapNoPrefetch.TERMINATED) {
                Operators.onDiscard(t, this.actual.currentContext());
                return;
            }
            int actualIndex = FluxSwitchMapNoPrefetch.index(state);
            if (actualIndex != expectedIndex) {
                Operators.onDiscard(t, this.actual.currentContext());
                return;
            }
            this.actual.onNext(t);
            long produced = 0L;
            boolean isDemandFulfilled = false;
            int expectedHasRequest = FluxSwitchMapNoPrefetch.hasRequest(state);
            if (requested != Long.MAX_VALUE) {
                produced = this.produced + 1L;
                this.produced = produced;
                if (expectedHasRequest > 1) {
                    final long actualRequested = parent.requested;
                    final long toRequestInAddition = actualRequested - requested;
                    if (toRequestInAddition > 0L) {
                        requested = actualRequested;
                        this.requested = requested;
                        if (requested == Long.MAX_VALUE) {
                            produced = (this.produced = 0L);
                            s.request(Long.MAX_VALUE);
                        }
                        else {
                            s.request(toRequestInAddition);
                        }
                    }
                }
                isDemandFulfilled = (produced == requested);
                if (isDemandFulfilled) {
                    this.produced = 0L;
                    requested = SwitchMapMain.REQUESTED.addAndGet(parent, -produced);
                    this.requested = requested;
                    produced = 0L;
                    isDemandFulfilled = (requested == 0L);
                    if (!isDemandFulfilled) {
                        s.request(requested);
                    }
                }
            }
            while (true) {
                state = FluxSwitchMapNoPrefetch.unsetWip(parent, expectedIndex, isDemandFulfilled, expectedHasRequest);
                if (state == FluxSwitchMapNoPrefetch.TERMINATED) {
                    return;
                }
                actualIndex = FluxSwitchMapNoPrefetch.index(state);
                if (expectedIndex != actualIndex) {
                    if (produced > 0L) {
                        this.produced = 0L;
                        this.requested = 0L;
                        SwitchMapMain.REQUESTED.addAndGet(parent, -produced);
                    }
                    parent.subscribeInner(this.nextElement, this.nextInner, actualIndex);
                    return;
                }
                final int actualHasRequest = FluxSwitchMapNoPrefetch.hasRequest(state);
                if (!isDemandFulfilled || expectedHasRequest >= actualHasRequest) {
                    return;
                }
                expectedHasRequest = actualHasRequest;
                final long currentRequest = parent.requested;
                final long toRequestInAddition2 = currentRequest - requested;
                if (toRequestInAddition2 <= 0L) {
                    continue;
                }
                requested = currentRequest;
                this.requested = requested;
                isDemandFulfilled = false;
                s.request((requested == Long.MAX_VALUE) ? Long.MAX_VALUE : toRequestInAddition2);
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            this.done = true;
            final SwitchMapMain<T, R> parent = this.parent;
            if (!Exceptions.addThrowable(SwitchMapMain.THROWABLE, parent, t)) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            final long state = FluxSwitchMapNoPrefetch.setTerminated(parent);
            if (state == FluxSwitchMapNoPrefetch.TERMINATED) {
                return;
            }
            if (!FluxSwitchMapNoPrefetch.hasMainCompleted(state)) {
                parent.s.cancel();
            }
            this.actual.onError(Exceptions.terminate(SwitchMapMain.THROWABLE, parent));
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            final SwitchMapMain<T, R> parent = this.parent;
            final int expectedIndex = this.index;
            long state = FluxSwitchMapNoPrefetch.setWip(parent, expectedIndex);
            if (state == FluxSwitchMapNoPrefetch.TERMINATED) {
                return;
            }
            int actualIndex = FluxSwitchMapNoPrefetch.index(state);
            if (actualIndex != expectedIndex) {
                return;
            }
            final long produced = this.produced;
            if (produced > 0L) {
                this.produced = 0L;
                this.requested = 0L;
                SwitchMapMain.REQUESTED.addAndGet(parent, -produced);
            }
            if (FluxSwitchMapNoPrefetch.hasMainCompleted(state)) {
                this.actual.onComplete();
                return;
            }
            state = FluxSwitchMapNoPrefetch.setInnerCompleted(parent);
            if (state == FluxSwitchMapNoPrefetch.TERMINATED) {
                return;
            }
            actualIndex = FluxSwitchMapNoPrefetch.index(state);
            if (expectedIndex != actualIndex) {
                parent.subscribeInner(this.nextElement, this.nextInner, actualIndex);
            }
            else if (FluxSwitchMapNoPrefetch.hasMainCompleted(state)) {
                this.actual.onComplete();
            }
        }
        
        void request(final long n) {
            final long requested = this.requested;
            this.requested = Operators.addCap(requested, n);
            this.s.request(n);
        }
        
        boolean isCancelledByParent() {
            final long state = this.parent.state;
            return (this.index != FluxSwitchMapNoPrefetch.index(state) && !this.done) || (!this.parent.done && state == FluxSwitchMapNoPrefetch.TERMINATED);
        }
        
        void cancelFromParent() {
            this.s.cancel();
        }
        
        @Override
        public String toString() {
            return new StringJoiner(", ", SwitchMapInner.class.getSimpleName() + "[", "]").add("index=" + this.index).toString();
        }
    }
}

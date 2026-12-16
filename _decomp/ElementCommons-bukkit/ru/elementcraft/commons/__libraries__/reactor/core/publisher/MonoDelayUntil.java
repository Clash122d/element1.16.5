// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.CorePublisher;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

final class MonoDelayUntil<T> extends Mono<T> implements Scannable, OptimizableOperator<T, T>
{
    final Mono<T> source;
    Function<? super T, ? extends Publisher<?>>[] otherGenerators;
    @Nullable
    final OptimizableOperator<?, T> optimizableOperator;
    
    MonoDelayUntil(final Mono<T> monoSource, final Function<? super T, ? extends Publisher<?>> triggerGenerator) {
        this.source = Objects.requireNonNull(monoSource, "monoSource");
        this.otherGenerators = new Function[] { Objects.requireNonNull(triggerGenerator, "triggerGenerator") };
        this.optimizableOperator = ((this.source instanceof OptimizableOperator) ? ((OptimizableOperator)this.source) : null);
    }
    
    MonoDelayUntil(final Mono<T> monoSource, final Function<? super T, ? extends Publisher<?>>[] triggerGenerators) {
        this.source = Objects.requireNonNull(monoSource, "monoSource");
        this.otherGenerators = triggerGenerators;
        if (this.source instanceof OptimizableOperator) {
            final OptimizableOperator<?, T> optimSource = (OptimizableOperator)this.source;
            this.optimizableOperator = optimSource;
        }
        else {
            this.optimizableOperator = null;
        }
    }
    
    MonoDelayUntil<T> copyWithNewTriggerGenerator(final boolean delayError, final Function<? super T, ? extends Publisher<?>> triggerGenerator) {
        Objects.requireNonNull(triggerGenerator, "triggerGenerator");
        final Function<? super T, ? extends Publisher<?>>[] oldTriggers = this.otherGenerators;
        final Function<? super T, ? extends Publisher<?>>[] newTriggers = new Function[oldTriggers.length + 1];
        System.arraycopy(oldTriggers, 0, newTriggers, 0, oldTriggers.length);
        newTriggers[oldTriggers.length] = triggerGenerator;
        return new MonoDelayUntil<T>(this.source, newTriggers);
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        try {
            Operators.toFluxOrMono(this.source).subscribe(this.subscribeOrReturn(actual));
        }
        catch (final Throwable e) {
            Operators.error(actual, Operators.onOperatorError(e, actual.currentContext()));
        }
    }
    
    @Override
    public final CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) throws Throwable {
        final DelayUntilCoordinator<T> parent = new DelayUntilCoordinator<T>(actual, this.otherGenerators);
        actual.onSubscribe(parent);
        return parent;
    }
    
    @Override
    public final CorePublisher<? extends T> source() {
        return (CorePublisher<? extends T>)this.source;
    }
    
    @Override
    public final OptimizableOperator<?, ? extends T> nextOptimizableSource() {
        return (OptimizableOperator<?, ? extends T>)this.optimizableOperator;
    }
    
    @Override
    public Object scanUnsafe(final Attr key) {
        if (key == Attr.RUN_STYLE) {
            return Attr.RunStyle.SYNC;
        }
        if (key == InternalProducerAttr.INSTANCE) {
            return true;
        }
        return null;
    }
    
    static boolean isTerminated(final int state) {
        return state == Integer.MIN_VALUE;
    }
    
    static boolean hasValue(final int state) {
        return (state & 0x8) == 0x8;
    }
    
    static boolean hasInner(final int state) {
        return (state & 0x2) == 0x2;
    }
    
    static boolean hasRequest(final int state) {
        return (state & 0x4) == 0x4;
    }
    
    static boolean hasSubscription(final int state) {
        return (state & 0x1) == 0x1;
    }
    
    static final class DelayUntilCoordinator<T> implements InnerOperator<T, T>
    {
        final Function<? super T, ? extends Publisher<?>>[] otherGenerators;
        final CoreSubscriber<? super T> actual;
        int index;
        T value;
        boolean done;
        Subscription s;
        DelayUntilTrigger<?> triggerSubscriber;
        volatile Throwable error;
        static final AtomicReferenceFieldUpdater<DelayUntilCoordinator, Throwable> ERROR;
        volatile int state;
        static final AtomicIntegerFieldUpdater<DelayUntilCoordinator> STATE;
        static final int HAS_SUBSCRIPTION = 1;
        static final int HAS_INNER = 2;
        static final int HAS_REQUEST = 4;
        static final int HAS_VALUE = 8;
        static final int TERMINATED = Integer.MIN_VALUE;
        
        DelayUntilCoordinator(final CoreSubscriber<? super T> subscriber, final Function<? super T, ? extends Publisher<?>>[] otherGenerators) {
            this.actual = subscriber;
            this.otherGenerators = otherGenerators;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                final int previousState = this.markHasSubscription();
                if (MonoDelayUntil.isTerminated(previousState)) {
                    s.cancel();
                    return;
                }
                s.request(Long.MAX_VALUE);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                Operators.onDiscard(t, this.actual.currentContext());
                return;
            }
            this.value = t;
            this.subscribeNextTrigger();
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            this.done = true;
            if (this.value == null) {
                this.actual.onError(t);
                return;
            }
            if (!Exceptions.addThrowable(DelayUntilCoordinator.ERROR, this, t)) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            final int previousState = this.markTerminated();
            if (MonoDelayUntil.isTerminated(previousState)) {
                return;
            }
            if (MonoDelayUntil.hasInner(previousState)) {
                Operators.onDiscard(this.value, this.actual.currentContext());
                this.triggerSubscriber.cancel();
            }
            final Throwable e = Exceptions.terminate(DelayUntilCoordinator.ERROR, this);
            this.actual.onError(e);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            if (this.value == null) {
                this.done = true;
                this.actual.onComplete();
            }
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                final int previousState = this.markHasRequest();
                if (MonoDelayUntil.isTerminated(previousState)) {
                    return;
                }
                if (MonoDelayUntil.hasRequest(previousState)) {
                    return;
                }
                if (MonoDelayUntil.hasValue(previousState)) {
                    this.done = true;
                    final CoreSubscriber<? super T> actual = this.actual;
                    final T v = this.value;
                    actual.onNext(v);
                    actual.onComplete();
                }
            }
        }
        
        @Override
        public void cancel() {
            final int previousState = this.markTerminated();
            if (MonoDelayUntil.isTerminated(previousState)) {
                return;
            }
            final Throwable t = Exceptions.terminate(DelayUntilCoordinator.ERROR, this);
            if (t != null) {
                Operators.onErrorDropped(t, this.actual.currentContext());
            }
            if (MonoDelayUntil.hasSubscription(previousState)) {
                this.s.cancel();
            }
            if (MonoDelayUntil.hasInner(previousState)) {
                Operators.onDiscard(this.value, this.actual.currentContext());
                this.triggerSubscriber.cancel();
            }
        }
        
        void subscribeNextTrigger() {
            final Function<? super T, ? extends Publisher<?>> generator = this.otherGenerators[this.index];
            Publisher<?> p;
            try {
                p = (Publisher)generator.apply(this.value);
                Objects.requireNonNull(p, "mapper returned null value");
            }
            catch (final Throwable t) {
                this.onError(t);
                return;
            }
            DelayUntilTrigger triggerSubscriber = this.triggerSubscriber;
            if (triggerSubscriber == null) {
                triggerSubscriber = new DelayUntilTrigger(this);
                this.triggerSubscriber = triggerSubscriber;
            }
            p = Operators.toFluxOrMono(p);
            p.subscribe(triggerSubscriber);
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Attr key) {
            if (key == Attr.CANCELLED) {
                return MonoDelayUntil.isTerminated(this.state) && !this.done;
            }
            if (key == Attr.TERMINATED) {
                return MonoDelayUntil.isTerminated(this.state) && this.done;
            }
            if (key == Attr.PREFETCH) {
                return Integer.MAX_VALUE;
            }
            if (key == Attr.RUN_STYLE) {
                return Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public Stream<? extends Scannable> inners() {
            final DelayUntilTrigger<?> subscriber = this.triggerSubscriber;
            return (subscriber == null) ? Stream.empty() : Stream.of(subscriber);
        }
        
        int markHasSubscription() {
            while (true) {
                final int state = this.state;
                if (MonoDelayUntil.isTerminated(state)) {
                    return Integer.MIN_VALUE;
                }
                if (DelayUntilCoordinator.STATE.compareAndSet(this, state, state | 0x1)) {
                    return state;
                }
            }
        }
        
        int markHasRequest() {
            while (true) {
                final int state = this.state;
                if (MonoDelayUntil.isTerminated(state)) {
                    return Integer.MIN_VALUE;
                }
                if (MonoDelayUntil.hasRequest(state)) {
                    return state;
                }
                int nextState;
                if (MonoDelayUntil.hasValue(state)) {
                    nextState = Integer.MIN_VALUE;
                }
                else {
                    nextState = (state | 0x4);
                }
                if (DelayUntilCoordinator.STATE.compareAndSet(this, state, nextState)) {
                    return state;
                }
            }
        }
        
        int markTerminated() {
            while (true) {
                final int state = this.state;
                if (MonoDelayUntil.isTerminated(state)) {
                    return Integer.MIN_VALUE;
                }
                if (DelayUntilCoordinator.STATE.compareAndSet(this, state, Integer.MIN_VALUE)) {
                    return state;
                }
            }
        }
        
        void complete() {
            while (true) {
                final int s = this.state;
                if (MonoDelayUntil.isTerminated(s)) {
                    return;
                }
                if (MonoDelayUntil.hasRequest(s) && DelayUntilCoordinator.STATE.compareAndSet(this, s, Integer.MIN_VALUE)) {
                    final CoreSubscriber<? super T> actual = this.actual;
                    final T v = this.value;
                    actual.onNext(v);
                    actual.onComplete();
                    return;
                }
                if (DelayUntilCoordinator.STATE.compareAndSet(this, s, s | 0x8)) {
                    return;
                }
            }
        }
        
        static {
            ERROR = AtomicReferenceFieldUpdater.newUpdater(DelayUntilCoordinator.class, Throwable.class, "error");
            STATE = AtomicIntegerFieldUpdater.newUpdater(DelayUntilCoordinator.class, "state");
        }
    }
    
    static final class DelayUntilTrigger<T> implements InnerConsumer<T>
    {
        final DelayUntilCoordinator<?> parent;
        Subscription s;
        boolean done;
        Throwable error;
        
        DelayUntilTrigger(final DelayUntilCoordinator<?> parent) {
            this.parent = parent;
        }
        
        @Override
        public Context currentContext() {
            return this.parent.currentContext();
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Attr key) {
            if (key == Attr.CANCELLED) {
                return MonoDelayUntil.isTerminated(this.parent.state) && !this.done;
            }
            if (key == Attr.PARENT) {
                return this.s;
            }
            if (key == Attr.ACTUAL) {
                return this.parent;
            }
            if (key == Attr.ERROR) {
                return this.error;
            }
            if (key == Attr.PREFETCH) {
                return Integer.MAX_VALUE;
            }
            if (key == Attr.RUN_STYLE) {
                return Attr.RunStyle.SYNC;
            }
            return null;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                final int previousState = this.markInnerActive();
                if (MonoDelayUntil.isTerminated(previousState)) {
                    s.cancel();
                    final DelayUntilCoordinator<?> parent = this.parent;
                    Operators.onDiscard(parent.value, parent.currentContext());
                    return;
                }
                s.request(Long.MAX_VALUE);
            }
        }
        
        @Override
        public void onNext(final T t) {
            Operators.onDiscard(t, this.parent.currentContext());
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.parent.currentContext());
                return;
            }
            final DelayUntilCoordinator<?> parent = this.parent;
            this.done = true;
            parent.done = true;
            if (!Exceptions.addThrowable(DelayUntilCoordinator.ERROR, parent, t)) {
                Operators.onErrorDropped(t, parent.currentContext());
                return;
            }
            final int previousState = parent.markTerminated();
            if (MonoDelayUntil.isTerminated(previousState)) {
                return;
            }
            Operators.onDiscard(parent.value, parent.currentContext());
            parent.s.cancel();
            final Throwable e = Exceptions.terminate(DelayUntilCoordinator.ERROR, parent);
            parent.actual.onError(e);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            final DelayUntilCoordinator<?> parent = this.parent;
            final int nextIndex = parent.index + 1;
            if ((parent.index = nextIndex) == parent.otherGenerators.length) {
                parent.complete();
                return;
            }
            final int previousState = this.markInnerInactive();
            if (MonoDelayUntil.isTerminated(previousState)) {
                return;
            }
            this.done = false;
            this.s = null;
            parent.subscribeNextTrigger();
        }
        
        void cancel() {
            this.s.cancel();
        }
        
        int markInnerActive() {
            final DelayUntilCoordinator<?> parent = this.parent;
            while (true) {
                final int state = parent.state;
                if (MonoDelayUntil.isTerminated(state)) {
                    return Integer.MIN_VALUE;
                }
                if (MonoDelayUntil.hasInner(state)) {
                    return state;
                }
                if (DelayUntilCoordinator.STATE.compareAndSet(parent, state, state | 0x2)) {
                    return state;
                }
            }
        }
        
        int markInnerInactive() {
            final DelayUntilCoordinator<?> parent = this.parent;
            while (true) {
                final int state = parent.state;
                if (MonoDelayUntil.isTerminated(state)) {
                    return Integer.MIN_VALUE;
                }
                if (!MonoDelayUntil.hasInner(state)) {
                    return state;
                }
                if (DelayUntilCoordinator.STATE.compareAndSet(parent, state, state & 0xFFFFFFFD)) {
                    return state;
                }
            }
        }
    }
}

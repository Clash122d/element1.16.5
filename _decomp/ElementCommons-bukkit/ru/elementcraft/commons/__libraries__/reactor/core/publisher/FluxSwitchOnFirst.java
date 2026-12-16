// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.concurrent.CancellationException;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import java.util.function.BiFunction;

final class FluxSwitchOnFirst<T, R> extends InternalFluxOperator<T, R>
{
    final BiFunction<Signal<? extends T>, Flux<T>, Publisher<? extends R>> transformer;
    final boolean cancelSourceOnComplete;
    static final int HAS_FIRST_VALUE_RECEIVED_FLAG = 1;
    static final int HAS_INBOUND_SUBSCRIBED_ONCE_FLAG = 2;
    static final int HAS_INBOUND_SUBSCRIBER_SET_FLAG = 4;
    static final int HAS_INBOUND_REQUESTED_ONCE_FLAG = 8;
    static final int HAS_FIRST_VALUE_SENT_FLAG = 16;
    static final int HAS_INBOUND_CANCELLED_FLAG = 32;
    static final int HAS_INBOUND_CLOSED_PREMATURELY_FLAG = 64;
    static final int HAS_INBOUND_TERMINATED_FLAG = 128;
    static final int HAS_OUTBOUND_SUBSCRIBED_FLAG = 256;
    static final int HAS_OUTBOUND_CANCELLED_FLAG = 512;
    static final int HAS_OUTBOUND_TERMINATED_FLAG = 1024;
    
    FluxSwitchOnFirst(final Flux<? extends T> source, final BiFunction<Signal<? extends T>, Flux<T>, Publisher<? extends R>> transformer, final boolean cancelSourceOnComplete) {
        super(source);
        this.transformer = Objects.requireNonNull(transformer, "transformer");
        this.cancelSourceOnComplete = cancelSourceOnComplete;
    }
    
    @Override
    public int getPrefetch() {
        return 1;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super R> actual) {
        if (actual instanceof Fuseable.ConditionalSubscriber) {
            return new SwitchOnFirstConditionalMain<Object, Object>((Fuseable.ConditionalSubscriber)actual, (BiFunction<Signal<? extends T>, Flux<? super T>, Publisher<?>>)this.transformer, this.cancelSourceOnComplete, null);
        }
        return new SwitchOnFirstMain<Object, Object>(actual, (BiFunction<Signal<? extends T>, Flux<? super T>, Publisher<?>>)this.transformer, this.cancelSourceOnComplete);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static <T, R> long markFirstValueReceived(final AbstractSwitchOnFirstMain<T, R> instance) {
        while (true) {
            final int state = instance.state;
            if (hasInboundCancelled(state) || hasInboundClosedPrematurely(state)) {
                return state;
            }
            final int nextState = state | 0x1;
            if (AbstractSwitchOnFirstMain.STATE.compareAndSet(instance, state, nextState)) {
                if (instance.logger != null) {
                    instance.logger.log(instance.toString(), "mfvr", state, nextState);
                }
                return state;
            }
        }
    }
    
    static <T, R> long markInboundSubscribedOnce(final AbstractSwitchOnFirstMain<T, R> instance) {
        while (true) {
            final int state = instance.state;
            if (hasInboundSubscribedOnce(state)) {
                return state;
            }
            final int nextState = state | 0x2;
            if (AbstractSwitchOnFirstMain.STATE.compareAndSet(instance, state, nextState)) {
                if (instance.logger != null) {
                    instance.logger.log(instance.toString(), "miso", state, nextState);
                }
                return state;
            }
        }
    }
    
    static <T, R> long markInboundSubscriberSet(final AbstractSwitchOnFirstMain<T, R> instance) {
        while (true) {
            final int state = instance.state;
            if (hasInboundCancelled(state) || hasInboundClosedPrematurely(state)) {
                return state;
            }
            final int nextState = state | 0x4;
            if (AbstractSwitchOnFirstMain.STATE.compareAndSet(instance, state, nextState)) {
                if (instance.logger != null) {
                    instance.logger.log(instance.toString(), "miss", state, nextState);
                }
                return state;
            }
        }
    }
    
    static <T, R> long markInboundRequestedOnce(final AbstractSwitchOnFirstMain<T, R> instance) {
        while (true) {
            final int state = instance.state;
            if (hasInboundCancelled(state) || hasInboundClosedPrematurely(state)) {
                return state;
            }
            final int nextState = state | 0x8;
            if (AbstractSwitchOnFirstMain.STATE.compareAndSet(instance, state, nextState)) {
                if (instance.logger != null) {
                    instance.logger.log(instance.toString(), "miro", state, nextState);
                }
                return state;
            }
        }
    }
    
    static <T, R> long markFirstValueSent(final AbstractSwitchOnFirstMain<T, R> instance) {
        while (true) {
            final int state = instance.state;
            if (hasInboundCancelled(state) || hasInboundClosedPrematurely(state)) {
                return state;
            }
            final int nextState = state | 0x10;
            if (AbstractSwitchOnFirstMain.STATE.compareAndSet(instance, state, nextState)) {
                if (instance.logger != null) {
                    instance.logger.log(instance.toString(), "mfvs", state, nextState);
                }
                return state;
            }
        }
    }
    
    static <T, R> long markInboundTerminated(final AbstractSwitchOnFirstMain<T, R> instance) {
        while (true) {
            final int state = instance.state;
            if (hasInboundCancelled(state) || hasInboundClosedPrematurely(state)) {
                return state;
            }
            final int nextState = state | 0x80;
            if (AbstractSwitchOnFirstMain.STATE.compareAndSet(instance, state, nextState)) {
                if (instance.logger != null) {
                    instance.logger.log(instance.toString(), "mitd", state, nextState);
                }
                return state;
            }
        }
    }
    
    static <T, R> long markInboundCancelled(final AbstractSwitchOnFirstMain<T, R> instance) {
        while (true) {
            final int state = instance.state;
            if (hasInboundCancelled(state)) {
                return state;
            }
            final int nextState = state | 0x20;
            if (AbstractSwitchOnFirstMain.STATE.compareAndSet(instance, state, nextState)) {
                if (instance.logger != null) {
                    instance.logger.log(instance.toString(), "micd", state, nextState);
                }
                return state;
            }
        }
    }
    
    static <T, R> long markInboundClosedPrematurely(final AbstractSwitchOnFirstMain<T, R> instance) {
        while (true) {
            final int state = instance.state;
            if (hasInboundTerminated(state) || hasInboundCancelled(state)) {
                return state;
            }
            final int nextState = state | 0x40;
            if (AbstractSwitchOnFirstMain.STATE.compareAndSet(instance, state, nextState)) {
                if (instance.logger != null) {
                    instance.logger.log(instance.toString(), "micp", state, nextState);
                }
                return state;
            }
        }
    }
    
    static <T, R> long markInboundCancelledAndOutboundTerminated(final AbstractSwitchOnFirstMain<T, R> instance) {
        while (true) {
            final int state = instance.state;
            if (hasInboundCancelled(state) || hasOutboundCancelled(state)) {
                return state;
            }
            final int nextState = state | 0x20 | 0x400;
            if (AbstractSwitchOnFirstMain.STATE.compareAndSet(instance, state, nextState)) {
                if (instance.logger != null) {
                    instance.logger.log(instance.toString(), "icot", state, nextState);
                }
                return state;
            }
        }
    }
    
    static <T, R> long markOutboundSubscribed(final AbstractSwitchOnFirstMain<T, R> instance) {
        while (true) {
            final int state = instance.state;
            if (hasOutboundCancelled(state)) {
                return state;
            }
            final int nextState = state | 0x100;
            if (AbstractSwitchOnFirstMain.STATE.compareAndSet(instance, state, nextState)) {
                if (instance.logger != null) {
                    instance.logger.log(instance.toString(), "mosd", state, nextState);
                }
                return state;
            }
        }
    }
    
    static <T, R> long markOutboundTerminated(final AbstractSwitchOnFirstMain<T, R> instance) {
        while (true) {
            final int state = instance.state;
            if (hasOutboundCancelled(state) || hasOutboundTerminated(state)) {
                return state;
            }
            final int nextState = state | 0x400;
            if (AbstractSwitchOnFirstMain.STATE.compareAndSet(instance, state, nextState)) {
                if (instance.logger != null) {
                    instance.logger.log(instance.toString(), "motd", state, nextState);
                }
                return state;
            }
        }
    }
    
    static <T, R> long markOutboundCancelled(final AbstractSwitchOnFirstMain<T, R> instance) {
        while (true) {
            final int state = instance.state;
            if (hasOutboundTerminated(state) || hasOutboundCancelled(state)) {
                return state;
            }
            final int nextState = state | 0x200;
            if (AbstractSwitchOnFirstMain.STATE.compareAndSet(instance, state, nextState)) {
                if (instance.logger != null) {
                    instance.logger.log(instance.toString(), "mocd", state, nextState);
                }
                return state;
            }
        }
    }
    
    static boolean hasInboundCancelled(final long state) {
        return (state & 0x20L) == 0x20L;
    }
    
    static boolean hasInboundClosedPrematurely(final long state) {
        return (state & 0x40L) == 0x40L;
    }
    
    static boolean hasInboundTerminated(final long state) {
        return (state & 0x80L) == 0x80L;
    }
    
    static boolean hasFirstValueReceived(final long state) {
        return (state & 0x1L) == 0x1L;
    }
    
    static boolean hasFirstValueSent(final long state) {
        return (state & 0x10L) == 0x10L;
    }
    
    static boolean hasInboundSubscribedOnce(final long state) {
        return (state & 0x2L) == 0x2L;
    }
    
    static boolean hasInboundSubscriberSet(final long state) {
        return (state & 0x4L) == 0x4L;
    }
    
    static boolean hasInboundRequestedOnce(final long state) {
        return (state & 0x8L) == 0x8L;
    }
    
    static boolean hasOutboundSubscribed(final long state) {
        return (state & 0x100L) == 0x100L;
    }
    
    static boolean hasOutboundCancelled(final long state) {
        return (state & 0x200L) == 0x200L;
    }
    
    static boolean hasOutboundTerminated(final long state) {
        return (state & 0x400L) == 0x400L;
    }
    
    abstract static class AbstractSwitchOnFirstMain<T, R> extends Flux<T> implements InnerOperator<T, R>
    {
        @Nullable
        final StateLogger logger;
        final SwitchOnFirstControlSubscriber<? super R> outboundSubscriber;
        final BiFunction<Signal<? extends T>, Flux<T>, Publisher<? extends R>> transformer;
        Subscription s;
        boolean isInboundRequestedOnce;
        boolean isFirstOnNextReceivedOnce;
        T firstValue;
        Throwable throwable;
        boolean done;
        CoreSubscriber<? super T> inboundSubscriber;
        volatile int state;
        static final AtomicIntegerFieldUpdater<AbstractSwitchOnFirstMain> STATE;
        
        AbstractSwitchOnFirstMain(final CoreSubscriber<? super R> outboundSubscriber, final BiFunction<Signal<? extends T>, Flux<T>, Publisher<? extends R>> transformer, final boolean cancelSourceOnComplete, @Nullable final StateLogger logger) {
            this.outboundSubscriber = ((outboundSubscriber instanceof Fuseable.ConditionalSubscriber) ? new SwitchOnFirstConditionalControlSubscriber<Object>((AbstractSwitchOnFirstMain<?, Object>)this, (Fuseable.ConditionalSubscriber)outboundSubscriber, cancelSourceOnComplete) : new SwitchOnFirstControlSubscriber<Object>((AbstractSwitchOnFirstMain<?, Object>)this, (CoreSubscriber<? super Object>)outboundSubscriber, cancelSourceOnComplete));
            this.transformer = transformer;
            this.logger = logger;
        }
        
        @Nullable
        @Override
        public final Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.CANCELLED) {
                return FluxSwitchOnFirst.hasInboundCancelled(this.state) || FluxSwitchOnFirst.hasInboundClosedPrematurely(this.state);
            }
            if (key == Scannable.Attr.TERMINATED) {
                return FluxSwitchOnFirst.hasInboundTerminated(this.state) || FluxSwitchOnFirst.hasInboundClosedPrematurely(this.state);
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public final CoreSubscriber<? super R> actual() {
            return this.outboundSubscriber;
        }
        
        @Override
        public final void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                this.outboundSubscriber.sendSubscription();
                if (!FluxSwitchOnFirst.hasInboundCancelled(this.state)) {
                    s.request(1L);
                }
            }
        }
        
        @Override
        public final void onNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.currentContext());
                return;
            }
            if (this.isFirstOnNextReceivedOnce) {
                synchronized (this) {
                    this.inboundSubscriber.onNext(t);
                }
                return;
            }
            this.isFirstOnNextReceivedOnce = true;
            this.firstValue = t;
            long previousState = FluxSwitchOnFirst.markFirstValueReceived((AbstractSwitchOnFirstMain<Object, Object>)this);
            if (FluxSwitchOnFirst.hasInboundCancelled(previousState) || FluxSwitchOnFirst.hasInboundClosedPrematurely(previousState)) {
                this.firstValue = null;
                Operators.onDiscard(t, this.outboundSubscriber.currentContext());
                return;
            }
            final SwitchOnFirstControlSubscriber<? super R> o = this.outboundSubscriber;
            Publisher<? extends R> outboundPublisher;
            try {
                final Signal<T> signal = Signal.next(t, o.currentContext());
                outboundPublisher = Objects.requireNonNull(this.transformer.apply((Signal<? extends T>)signal, this), "The transformer returned a null value");
            }
            catch (final Throwable e) {
                this.done = true;
                previousState = FluxSwitchOnFirst.markInboundCancelledAndOutboundTerminated((AbstractSwitchOnFirstMain<Object, Object>)this);
                if (FluxSwitchOnFirst.hasInboundCancelled(previousState) || FluxSwitchOnFirst.hasOutboundCancelled(previousState)) {
                    Operators.onErrorDropped(e, o.currentContext());
                    return;
                }
                this.firstValue = null;
                Operators.onDiscard(t, o.currentContext());
                o.errorDirectly(Operators.onOperatorError(this.s, e, t, o.currentContext()));
                return;
            }
            outboundPublisher = Operators.toFluxOrMono(outboundPublisher);
            outboundPublisher.subscribe(o);
        }
        
        @Override
        public final void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.outboundSubscriber.currentContext());
                return;
            }
            this.done = true;
            this.throwable = t;
            final long previousState = FluxSwitchOnFirst.markInboundTerminated((AbstractSwitchOnFirstMain<Object, Object>)this);
            if (FluxSwitchOnFirst.hasInboundCancelled(previousState) || FluxSwitchOnFirst.hasInboundTerminated(previousState) || FluxSwitchOnFirst.hasInboundClosedPrematurely(previousState)) {
                Operators.onErrorDropped(t, this.outboundSubscriber.currentContext());
                return;
            }
            if (FluxSwitchOnFirst.hasFirstValueSent(previousState)) {
                synchronized (this) {
                    this.inboundSubscriber.onError(t);
                }
                return;
            }
            if (!FluxSwitchOnFirst.hasFirstValueReceived(previousState)) {
                final CoreSubscriber<? super R> o = this.outboundSubscriber;
                Publisher<? extends R> result;
                try {
                    final Signal<T> signal = Signal.error(t, o.currentContext());
                    result = Objects.requireNonNull(this.transformer.apply((Signal<? extends T>)signal, this), "The transformer returned a null value");
                }
                catch (final Throwable e) {
                    o.onError(Exceptions.addSuppressed(t, e));
                    return;
                }
                result = Operators.toFluxOrMono(result);
                result.subscribe(o);
            }
        }
        
        @Override
        public final void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            final long previousState = FluxSwitchOnFirst.markInboundTerminated((AbstractSwitchOnFirstMain<Object, Object>)this);
            if (FluxSwitchOnFirst.hasInboundCancelled(previousState) || FluxSwitchOnFirst.hasInboundTerminated(previousState) || FluxSwitchOnFirst.hasInboundClosedPrematurely(previousState)) {
                return;
            }
            if (FluxSwitchOnFirst.hasFirstValueSent(previousState)) {
                synchronized (this) {
                    this.inboundSubscriber.onComplete();
                }
                return;
            }
            if (!FluxSwitchOnFirst.hasFirstValueReceived(previousState)) {
                final CoreSubscriber<? super R> o = this.outboundSubscriber;
                Publisher<? extends R> result;
                try {
                    final Signal<T> signal = Signal.complete(o.currentContext());
                    result = Objects.requireNonNull(this.transformer.apply((Signal<? extends T>)signal, this), "The transformer returned a null value");
                }
                catch (final Throwable e) {
                    o.onError(e);
                    return;
                }
                result = Operators.toFluxOrMono(result);
                result.subscribe(o);
            }
        }
        
        @Override
        public final void cancel() {
            final long previousState = FluxSwitchOnFirst.markInboundCancelled((AbstractSwitchOnFirstMain<Object, Object>)this);
            if (FluxSwitchOnFirst.hasInboundCancelled(previousState) || FluxSwitchOnFirst.hasInboundTerminated(previousState) || FluxSwitchOnFirst.hasInboundClosedPrematurely(previousState)) {
                return;
            }
            this.s.cancel();
            if (FluxSwitchOnFirst.hasFirstValueReceived(previousState) && !FluxSwitchOnFirst.hasInboundRequestedOnce(previousState)) {
                final T f = this.firstValue;
                this.firstValue = null;
                Operators.onDiscard(f, this.currentContext());
            }
        }
        
        final void cancelAndError() {
            final long previousState = FluxSwitchOnFirst.markInboundClosedPrematurely((AbstractSwitchOnFirstMain<Object, Object>)this);
            if (FluxSwitchOnFirst.hasInboundCancelled(previousState) || FluxSwitchOnFirst.hasInboundTerminated(previousState)) {
                return;
            }
            this.s.cancel();
            if (FluxSwitchOnFirst.hasFirstValueReceived(previousState) && !FluxSwitchOnFirst.hasFirstValueSent(previousState)) {
                if (!FluxSwitchOnFirst.hasInboundRequestedOnce(previousState)) {
                    final T f = this.firstValue;
                    this.firstValue = null;
                    Operators.onDiscard(f, this.currentContext());
                    if (FluxSwitchOnFirst.hasInboundSubscriberSet(previousState)) {
                        this.inboundSubscriber.onError(new CancellationException("FluxSwitchOnFirst has already been cancelled"));
                    }
                }
                return;
            }
            if (FluxSwitchOnFirst.hasInboundSubscriberSet(previousState)) {
                synchronized (this) {
                    this.inboundSubscriber.onError(new CancellationException("FluxSwitchOnFirst has already been cancelled"));
                }
            }
        }
        
        @Override
        public final void request(long n) {
            if (Operators.validate(n)) {
                if (!this.isInboundRequestedOnce) {
                    this.isInboundRequestedOnce = true;
                    if (this.isFirstOnNextReceivedOnce) {
                        final long previousState = FluxSwitchOnFirst.markInboundRequestedOnce((AbstractSwitchOnFirstMain<Object, Object>)this);
                        if (FluxSwitchOnFirst.hasInboundCancelled(previousState) || FluxSwitchOnFirst.hasInboundClosedPrematurely(previousState)) {
                            return;
                        }
                        final T first = this.firstValue;
                        this.firstValue = null;
                        final boolean wasDelivered = this.sendFirst(first);
                        if (wasDelivered && n != Long.MAX_VALUE) {
                            if (--n > 0L) {
                                this.s.request(n);
                            }
                            return;
                        }
                    }
                }
                this.s.request(n);
            }
        }
        
        @Override
        public final void subscribe(final CoreSubscriber<? super T> inboundSubscriber) {
            long previousState = FluxSwitchOnFirst.markInboundSubscribedOnce((AbstractSwitchOnFirstMain<Object, Object>)this);
            if (FluxSwitchOnFirst.hasInboundSubscribedOnce(previousState)) {
                Operators.error(inboundSubscriber, new IllegalStateException("FluxSwitchOnFirst allows only one Subscriber"));
                return;
            }
            if (FluxSwitchOnFirst.hasInboundClosedPrematurely(previousState)) {
                Operators.error(inboundSubscriber, new CancellationException("FluxSwitchOnFirst has already been cancelled"));
                return;
            }
            if (!FluxSwitchOnFirst.hasFirstValueReceived(previousState)) {
                final Throwable t = this.throwable;
                if (t != null) {
                    Operators.error(inboundSubscriber, t);
                }
                else {
                    Operators.complete(inboundSubscriber);
                }
                return;
            }
            this.inboundSubscriber = this.convert(inboundSubscriber);
            inboundSubscriber.onSubscribe(this);
            previousState = FluxSwitchOnFirst.markInboundSubscriberSet((AbstractSwitchOnFirstMain<Object, Object>)this);
            if (FluxSwitchOnFirst.hasInboundClosedPrematurely(previousState) && (!FluxSwitchOnFirst.hasInboundRequestedOnce(previousState) || FluxSwitchOnFirst.hasFirstValueSent(previousState)) && !FluxSwitchOnFirst.hasInboundCancelled(previousState)) {
                inboundSubscriber.onError(new CancellationException("FluxSwitchOnFirst has already been cancelled"));
            }
        }
        
        abstract CoreSubscriber<? super T> convert(final CoreSubscriber<? super T> p0);
        
        final boolean sendFirst(final T firstValue) {
            final CoreSubscriber<? super T> a = this.inboundSubscriber;
            final boolean sent = this.tryDirectSend(a, firstValue);
            final long previousState = FluxSwitchOnFirst.markFirstValueSent((AbstractSwitchOnFirstMain<Object, Object>)this);
            if (FluxSwitchOnFirst.hasInboundCancelled(previousState)) {
                return sent;
            }
            if (FluxSwitchOnFirst.hasInboundClosedPrematurely(previousState)) {
                a.onError(new CancellationException("FluxSwitchOnFirst has already been cancelled"));
                return sent;
            }
            if (FluxSwitchOnFirst.hasInboundTerminated(previousState)) {
                final Throwable t = this.throwable;
                if (t != null) {
                    a.onError(t);
                }
                else {
                    a.onComplete();
                }
            }
            return sent;
        }
        
        abstract boolean tryDirectSend(final CoreSubscriber<? super T> p0, final T p1);
        
        static {
            STATE = AtomicIntegerFieldUpdater.newUpdater(AbstractSwitchOnFirstMain.class, "state");
        }
    }
    
    static final class SwitchOnFirstMain<T, R> extends AbstractSwitchOnFirstMain<T, R>
    {
        SwitchOnFirstMain(final CoreSubscriber<? super R> outer, final BiFunction<Signal<? extends T>, Flux<T>, Publisher<? extends R>> transformer, final boolean cancelSourceOnComplete) {
            super((CoreSubscriber<? super Object>)outer, (BiFunction<Signal<? extends T>, Flux<T>, Publisher<?>>)transformer, cancelSourceOnComplete, null);
        }
        
        SwitchOnFirstMain(final CoreSubscriber<? super R> outer, final BiFunction<Signal<? extends T>, Flux<T>, Publisher<? extends R>> transformer, final boolean cancelSourceOnComplete, @Nullable final StateLogger logger) {
            super((CoreSubscriber<? super Object>)outer, (BiFunction<Signal<? extends T>, Flux<T>, Publisher<?>>)transformer, cancelSourceOnComplete, logger);
        }
        
        @Override
        CoreSubscriber<? super T> convert(final CoreSubscriber<? super T> inboundSubscriber) {
            return inboundSubscriber;
        }
        
        @Override
        boolean tryDirectSend(final CoreSubscriber<? super T> actual, final T t) {
            actual.onNext(t);
            return true;
        }
    }
    
    static final class SwitchOnFirstConditionalMain<T, R> extends AbstractSwitchOnFirstMain<T, R> implements Fuseable.ConditionalSubscriber<T>
    {
        SwitchOnFirstConditionalMain(final Fuseable.ConditionalSubscriber<? super R> outer, final BiFunction<Signal<? extends T>, Flux<T>, Publisher<? extends R>> transformer, final boolean cancelSourceOnComplete) {
            super((CoreSubscriber<? super Object>)outer, (BiFunction<Signal<? extends T>, Flux<T>, Publisher<?>>)transformer, cancelSourceOnComplete, null);
        }
        
        SwitchOnFirstConditionalMain(final Fuseable.ConditionalSubscriber<? super R> outer, final BiFunction<Signal<? extends T>, Flux<T>, Publisher<? extends R>> transformer, final boolean cancelSourceOnComplete, @Nullable final StateLogger logger) {
            super((CoreSubscriber<? super Object>)outer, (BiFunction<Signal<? extends T>, Flux<T>, Publisher<?>>)transformer, cancelSourceOnComplete, logger);
        }
        
        @Override
        CoreSubscriber<? super T> convert(final CoreSubscriber<? super T> inboundSubscriber) {
            return Operators.toConditionalSubscriber((CoreSubscriber<? super Object>)inboundSubscriber);
        }
        
        @Override
        public boolean tryOnNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.currentContext());
                return false;
            }
            if (!this.isFirstOnNextReceivedOnce) {
                this.isFirstOnNextReceivedOnce = true;
                this.firstValue = t;
                long previousState = FluxSwitchOnFirst.markFirstValueReceived((AbstractSwitchOnFirstMain<Object, Object>)this);
                if (FluxSwitchOnFirst.hasInboundCancelled(previousState)) {
                    this.firstValue = null;
                    Operators.onDiscard(t, this.outboundSubscriber.currentContext());
                    return true;
                }
                final SwitchOnFirstControlSubscriber<? super R> o = this.outboundSubscriber;
                Publisher<? extends R> result;
                try {
                    final Signal<T> signal = Signal.next(t, o.currentContext());
                    result = Objects.requireNonNull(this.transformer.apply((Signal<? extends T>)signal, (Flux<T>)this), "The transformer returned a null value");
                }
                catch (final Throwable e) {
                    this.done = true;
                    previousState = FluxSwitchOnFirst.markInboundCancelledAndOutboundTerminated((AbstractSwitchOnFirstMain<Object, Object>)this);
                    if (FluxSwitchOnFirst.hasInboundCancelled(previousState) || FluxSwitchOnFirst.hasOutboundCancelled(previousState)) {
                        Operators.onErrorDropped(e, o.currentContext());
                        return true;
                    }
                    this.firstValue = null;
                    Operators.onDiscard(t, o.currentContext());
                    o.errorDirectly(Operators.onOperatorError(this.s, e, t, o.currentContext()));
                    return true;
                }
                result = Operators.toFluxOrMono(result);
                result.subscribe(o);
                return true;
            }
            else {
                synchronized (this) {
                    return ((Fuseable.ConditionalSubscriber)this.inboundSubscriber).tryOnNext(t);
                }
            }
        }
        
        @Override
        boolean tryDirectSend(final CoreSubscriber<? super T> actual, final T t) {
            return ((Fuseable.ConditionalSubscriber)actual).tryOnNext(t);
        }
    }
    
    static class SwitchOnFirstControlSubscriber<T> extends Operators.DeferredSubscription implements InnerOperator<T, T>, CoreSubscriber<T>
    {
        final AbstractSwitchOnFirstMain<?, T> parent;
        final CoreSubscriber<? super T> delegate;
        final boolean cancelSourceOnComplete;
        boolean done;
        
        SwitchOnFirstControlSubscriber(final AbstractSwitchOnFirstMain<?, T> parent, final CoreSubscriber<? super T> delegate, final boolean cancelSourceOnComplete) {
            this.parent = parent;
            this.delegate = delegate;
            this.cancelSourceOnComplete = cancelSourceOnComplete;
        }
        
        final void sendSubscription() {
            this.delegate.onSubscribe(this);
        }
        
        @Override
        public final void onSubscribe(final Subscription s) {
            if (this.set(s)) {
                final long previousState = FluxSwitchOnFirst.markOutboundSubscribed(this.parent);
                if (FluxSwitchOnFirst.hasOutboundCancelled(previousState)) {
                    s.cancel();
                }
            }
        }
        
        @Override
        public final CoreSubscriber<? super T> actual() {
            return this.delegate;
        }
        
        @Override
        public final void onNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.currentContext());
                return;
            }
            this.delegate.onNext(t);
        }
        
        @Override
        public final void onError(final Throwable throwable) {
            if (this.done) {
                Operators.onErrorDropped(throwable, this.currentContext());
                return;
            }
            this.done = true;
            final AbstractSwitchOnFirstMain<?, T> parent = this.parent;
            final long previousState = FluxSwitchOnFirst.markOutboundTerminated(parent);
            if (FluxSwitchOnFirst.hasOutboundCancelled(previousState) || FluxSwitchOnFirst.hasOutboundTerminated(previousState)) {
                Operators.onErrorDropped(throwable, this.delegate.currentContext());
                return;
            }
            if (!FluxSwitchOnFirst.hasInboundCancelled(previousState) && !FluxSwitchOnFirst.hasInboundTerminated(previousState)) {
                parent.cancelAndError();
            }
            this.delegate.onError(throwable);
        }
        
        final void errorDirectly(final Throwable t) {
            this.done = true;
            this.delegate.onError(t);
        }
        
        @Override
        public final void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            final AbstractSwitchOnFirstMain<?, T> parent = this.parent;
            final long previousState = FluxSwitchOnFirst.markOutboundTerminated(parent);
            if (this.cancelSourceOnComplete && !FluxSwitchOnFirst.hasInboundCancelled(previousState) && !FluxSwitchOnFirst.hasInboundTerminated(previousState)) {
                parent.cancelAndError();
            }
            this.delegate.onComplete();
        }
        
        @Override
        public final void cancel() {
            Operators.DeferredSubscription.REQUESTED.lazySet(this, -2L);
            final long previousState = FluxSwitchOnFirst.markOutboundCancelled(this.parent);
            if (FluxSwitchOnFirst.hasOutboundCancelled(previousState) || FluxSwitchOnFirst.hasOutboundTerminated(previousState)) {
                return;
            }
            final boolean shouldCancelInbound = !FluxSwitchOnFirst.hasInboundTerminated(previousState) && !FluxSwitchOnFirst.hasInboundCancelled(previousState);
            if (!FluxSwitchOnFirst.hasOutboundSubscribed(previousState)) {
                if (shouldCancelInbound) {
                    this.parent.cancel();
                }
                return;
            }
            this.s.cancel();
            if (shouldCancelInbound) {
                this.parent.cancelAndError();
            }
        }
        
        @Override
        public final Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.parent;
            }
            if (key == Scannable.Attr.ACTUAL) {
                return this.delegate;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return FluxSwitchOnFirst.hasOutboundCancelled(this.parent.state);
            }
            if (key == Scannable.Attr.TERMINATED) {
                return FluxSwitchOnFirst.hasOutboundTerminated(this.parent.state);
            }
            return super.scanUnsafe(key);
        }
    }
    
    static final class SwitchOnFirstConditionalControlSubscriber<T> extends SwitchOnFirstControlSubscriber<T> implements InnerOperator<T, T>, Fuseable.ConditionalSubscriber<T>
    {
        final Fuseable.ConditionalSubscriber<? super T> delegate;
        
        SwitchOnFirstConditionalControlSubscriber(final AbstractSwitchOnFirstMain<?, T> parent, final Fuseable.ConditionalSubscriber<? super T> delegate, final boolean cancelSourceOnComplete) {
            super(parent, delegate, cancelSourceOnComplete);
            this.delegate = delegate;
        }
        
        @Override
        public boolean tryOnNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.currentContext());
                return true;
            }
            return this.delegate.tryOnNext(t);
        }
    }
}

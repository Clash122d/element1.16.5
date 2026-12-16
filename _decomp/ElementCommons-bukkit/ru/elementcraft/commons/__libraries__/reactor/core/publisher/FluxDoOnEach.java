// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.context.ContextView;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.function.Consumer;

final class FluxDoOnEach<T> extends InternalFluxOperator<T, T>
{
    final Consumer<? super Signal<T>> onSignal;
    
    FluxDoOnEach(final Flux<? extends T> source, final Consumer<? super Signal<T>> onSignal) {
        super(source);
        this.onSignal = Objects.requireNonNull(onSignal, "onSignal");
    }
    
    static <T> DoOnEachSubscriber<T> createSubscriber(final CoreSubscriber<? super T> actual, final Consumer<? super Signal<T>> onSignal, final boolean fuseable, final boolean isMono) {
        if (fuseable) {
            if (actual instanceof Fuseable.ConditionalSubscriber) {
                return new DoOnEachFuseableConditionalSubscriber<T>((Fuseable.ConditionalSubscriber)actual, onSignal, isMono);
            }
            return new DoOnEachFuseableSubscriber<T>(actual, onSignal, isMono);
        }
        else {
            if (actual instanceof Fuseable.ConditionalSubscriber) {
                return new DoOnEachConditionalSubscriber<T>((Fuseable.ConditionalSubscriber)actual, onSignal, isMono);
            }
            return new DoOnEachSubscriber<T>(actual, onSignal, isMono);
        }
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        return createSubscriber((CoreSubscriber<? super Object>)actual, (Consumer<? super Signal<Object>>)this.onSignal, false, false);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static class DoOnEachSubscriber<T> implements InnerOperator<T, T>, Signal<T>
    {
        static final short STATE_FLUX_START = 0;
        static final short STATE_MONO_START = 1;
        static final short STATE_SKIP_HANDLER = 2;
        static final short STATE_DONE = 3;
        final CoreSubscriber<? super T> actual;
        final Context cachedContext;
        final Consumer<? super Signal<T>> onSignal;
        T t;
        Subscription s;
        @Nullable
        Fuseable.QueueSubscription<T> qs;
        short state;
        
        DoOnEachSubscriber(final CoreSubscriber<? super T> actual, final Consumer<? super Signal<T>> onSignal, final boolean monoFlavor) {
            this.actual = actual;
            this.cachedContext = actual.currentContext();
            this.onSignal = onSignal;
            this.state = (short)(monoFlavor ? 1 : 0);
        }
        
        @Override
        public void request(final long n) {
            this.s.request(n);
        }
        
        @Override
        public void cancel() {
            this.s.cancel();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                this.qs = Operators.as(s);
                this.actual.onSubscribe(this);
            }
        }
        
        @Override
        public Context currentContext() {
            return this.cachedContext;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.state == 3;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public void onNext(final T t) {
            if (this.state == 3) {
                Operators.onNextDropped(t, this.cachedContext);
                return;
            }
            try {
                this.t = t;
                this.onSignal.accept(this);
            }
            catch (final Throwable e) {
                this.onError(Operators.onOperatorError(this.s, e, t, this.cachedContext));
                return;
            }
            if (this.state == 1) {
                this.state = 2;
                try {
                    this.onSignal.accept((Object)Signal.complete(this.cachedContext));
                }
                catch (final Throwable e) {
                    this.state = 1;
                    this.onError(Operators.onOperatorError(this.s, e, this.cachedContext));
                    return;
                }
            }
            this.actual.onNext(t);
        }
        
        @Override
        public void onError(Throwable t) {
            if (this.state == 3) {
                Operators.onErrorDropped(t, this.cachedContext);
                return;
            }
            final boolean applyHandler = this.state < 2;
            this.state = 3;
            if (applyHandler) {
                try {
                    this.onSignal.accept((Object)Signal.error(t, this.cachedContext));
                }
                catch (final Throwable e) {
                    t = Operators.onOperatorError(null, e, t, this.cachedContext);
                }
            }
            try {
                this.actual.onError(t);
            }
            catch (final UnsupportedOperationException use) {
                if (!Exceptions.isErrorCallbackNotImplemented(use) && use.getCause() != t) {
                    throw use;
                }
            }
        }
        
        @Override
        public void onComplete() {
            if (this.state == 3) {
                return;
            }
            final short oldState = this.state;
            this.state = 3;
            if (oldState < 2) {
                try {
                    this.onSignal.accept((Object)Signal.complete(this.cachedContext));
                }
                catch (final Throwable e) {
                    this.state = oldState;
                    this.onError(Operators.onOperatorError(this.s, e, this.cachedContext));
                    return;
                }
            }
            this.actual.onComplete();
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Nullable
        @Override
        public Throwable getThrowable() {
            return null;
        }
        
        @Nullable
        @Override
        public Subscription getSubscription() {
            return null;
        }
        
        @Nullable
        @Override
        public T get() {
            return this.t;
        }
        
        @Override
        public ContextView getContextView() {
            return this.cachedContext;
        }
        
        @Override
        public SignalType getType() {
            return SignalType.ON_NEXT;
        }
        
        @Override
        public String toString() {
            return "doOnEach_onNext(" + this.t + ")";
        }
    }
    
    static class DoOnEachFuseableSubscriber<T> extends DoOnEachSubscriber<T> implements Fuseable, QueueSubscription<T>
    {
        int fusionMode;
        
        DoOnEachFuseableSubscriber(final CoreSubscriber<? super T> actual, final Consumer<? super Signal<T>> onSignal, final boolean isMono) {
            super(actual, onSignal, isMono);
        }
        
        @Override
        public void onNext(final T t) {
            if (this.fusionMode == 2) {
                this.actual.onNext(null);
                return;
            }
            super.onNext(t);
        }
        
        @Override
        public int requestFusion(final int mode) {
            final QueueSubscription<T> qs = this.qs;
            if (qs != null && (mode & 0x4) == 0x0) {
                final int m = qs.requestFusion(mode);
                if (m == 1 || m == 2) {
                    return this.fusionMode = m;
                }
            }
            return this.fusionMode = 0;
        }
        
        @Override
        public void clear() {
            this.qs.clear();
        }
        
        @Override
        public boolean isEmpty() {
            return this.qs == null || this.qs.isEmpty();
        }
        
        @Nullable
        @Override
        public T poll() {
            if (this.qs == null) {
                return null;
            }
            final T v = this.qs.poll();
            if (v == null && this.fusionMode == 1) {
                this.state = 3;
                try {
                    this.onSignal.accept(Signal.complete(this.cachedContext));
                    return v;
                }
                catch (final Throwable e) {
                    throw e;
                }
            }
            if (v != null) {
                this.t = v;
                this.onSignal.accept(this);
            }
            return v;
        }
        
        @Override
        public int size() {
            return (this.qs == null) ? 0 : this.qs.size();
        }
    }
    
    static final class DoOnEachConditionalSubscriber<T> extends DoOnEachSubscriber<T> implements Fuseable.ConditionalSubscriber<T>
    {
        DoOnEachConditionalSubscriber(final Fuseable.ConditionalSubscriber<? super T> actual, final Consumer<? super Signal<T>> onSignal, final boolean isMono) {
            super(actual, onSignal, isMono);
        }
        
        @Override
        public boolean tryOnNext(final T t) {
            final boolean result = ((Fuseable.ConditionalSubscriber)this.actual).tryOnNext(t);
            if (result) {
                this.t = t;
                this.onSignal.accept(this);
            }
            return result;
        }
    }
    
    static final class DoOnEachFuseableConditionalSubscriber<T> extends DoOnEachFuseableSubscriber<T> implements Fuseable.ConditionalSubscriber<T>
    {
        DoOnEachFuseableConditionalSubscriber(final Fuseable.ConditionalSubscriber<? super T> actual, final Consumer<? super Signal<T>> onSignal, final boolean isMono) {
            super(actual, onSignal, isMono);
        }
        
        @Override
        public boolean tryOnNext(final T t) {
            final boolean result = ((Fuseable.ConditionalSubscriber)this.actual).tryOnNext(t);
            if (result) {
                this.t = t;
                this.onSignal.accept(this);
            }
            return result;
        }
    }
}

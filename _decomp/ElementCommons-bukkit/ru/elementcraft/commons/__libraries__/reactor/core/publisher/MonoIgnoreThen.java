// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

final class MonoIgnoreThen<T> extends Mono<T> implements Scannable
{
    final Publisher<?>[] ignore;
    final Mono<T> last;
    
    MonoIgnoreThen(final Publisher<?>[] ignore, final Mono<T> last) {
        this.ignore = Objects.requireNonNull(ignore, "ignore");
        this.last = Objects.requireNonNull(last, "last");
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        final ThenIgnoreMain<T> manager = new ThenIgnoreMain<T>(actual, this.ignore, this.last);
        actual.onSubscribe(manager);
        manager.subscribeNext();
    }
    
     <U> MonoIgnoreThen<U> shift(final Mono<U> newLast) {
        Objects.requireNonNull(newLast, "newLast");
        final Publisher<?>[] a = this.ignore;
        final int n = a.length;
        final Publisher<?>[] b = new Publisher[n + 1];
        System.arraycopy(a, 0, b, 0, n);
        b[n] = this.last;
        return new MonoIgnoreThen<U>(b, newLast);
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
    
    static final class ThenIgnoreMain<T> implements InnerOperator<T, T>
    {
        final Publisher<?>[] ignoreMonos;
        final Mono<T> lastMono;
        final CoreSubscriber<? super T> actual;
        T value;
        int index;
        Subscription activeSubscription;
        boolean done;
        volatile int state;
        private static final AtomicIntegerFieldUpdater<ThenIgnoreMain> STATE;
        static final int HAS_REQUEST = 2;
        static final int HAS_SUBSCRIPTION = 4;
        static final int HAS_VALUE = 8;
        static final int HAS_COMPLETION = 16;
        static final int CANCELLED = 128;
        
        ThenIgnoreMain(final CoreSubscriber<? super T> subscriber, final Publisher<?>[] ignoreMonos, final Mono<T> lastMono) {
            this.actual = subscriber;
            this.ignoreMonos = ignoreMonos;
            this.lastMono = lastMono;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Attr key) {
            if (key == Attr.PARENT) {
                return this.activeSubscription;
            }
            if (key == Attr.CANCELLED) {
                return isCancelled(this.state);
            }
            if (key == Attr.RUN_STYLE) {
                return Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.activeSubscription, s)) {
                this.activeSubscription = s;
                final int previousState = this.markHasSubscription();
                if (isCancelled(previousState)) {
                    s.cancel();
                    return;
                }
                s.request(Long.MAX_VALUE);
            }
        }
        
        @Override
        public void cancel() {
            final int previousState = this.markCancelled();
            if (hasSubscription(previousState)) {
                this.activeSubscription.cancel();
            }
        }
        
        @Override
        public void request(final long n) {
            if (!Operators.validate(n)) {
                return;
            }
            while (true) {
                final int state = this.state;
                if (isCancelled(state)) {
                    return;
                }
                if (hasRequest(state)) {
                    return;
                }
                if (ThenIgnoreMain.STATE.compareAndSet(this, state, state | 0x2)) {
                    if (hasValue(state)) {
                        final CoreSubscriber<? super T> actual = this.actual;
                        final T v = this.value;
                        actual.onNext(v);
                        actual.onComplete();
                    }
                }
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                Operators.onDiscard(t, this.currentContext());
                return;
            }
            if (this.index != this.ignoreMonos.length) {
                Operators.onDiscard(t, this.currentContext());
                return;
            }
            this.done = true;
            this.complete(t);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            if (this.index == this.ignoreMonos.length) {
                this.done = true;
                this.actual.onComplete();
                return;
            }
            final int previousState = this.markUnsubscribed();
            if (isCancelled(previousState)) {
                return;
            }
            this.activeSubscription = null;
            ++this.index;
            this.subscribeNext();
        }
        
        void subscribeNext() {
            final Publisher<?>[] a = this.ignoreMonos;
            while (true) {
                final int i = this.index;
                if (i == a.length) {
                    final Mono<T> m = this.lastMono;
                    if (m instanceof Callable) {
                        if (isCancelled(this.state)) {
                            return;
                        }
                        T v;
                        try {
                            v = ((Callable)m).call();
                        }
                        catch (final Throwable ex) {
                            this.onError(Operators.onOperatorError(ex, this.currentContext()));
                            return;
                        }
                        if (v != null) {
                            this.onNext(v);
                        }
                        this.onComplete();
                    }
                    else {
                        Operators.toFluxOrMono(m).subscribe(this);
                    }
                    return;
                }
                Publisher<?> p = a[i];
                if (!(p instanceof Callable)) {
                    p = Operators.toFluxOrMono(p);
                    p.subscribe(this);
                    return;
                }
                if (isCancelled(this.state)) {
                    return;
                }
                try {
                    Operators.onDiscard(((Callable)p).call(), this.currentContext());
                }
                catch (final Throwable ex2) {
                    this.onError(Operators.onOperatorError(ex2, this.currentContext()));
                    return;
                }
                this.index = i + 1;
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.actual().currentContext());
                return;
            }
            this.done = true;
            this.actual.onError(t);
        }
        
        final void complete(final T value) {
            while (true) {
                final int s = this.state;
                if (isCancelled(s)) {
                    Operators.onDiscard(value, this.actual.currentContext());
                    return;
                }
                if (hasRequest(s) && ThenIgnoreMain.STATE.compareAndSet(this, s, s | 0x18)) {
                    final CoreSubscriber<? super T> actual = this.actual;
                    actual.onNext(value);
                    actual.onComplete();
                    return;
                }
                this.value = value;
                if (ThenIgnoreMain.STATE.compareAndSet(this, s, s | 0x18)) {
                    return;
                }
            }
        }
        
        final int markHasSubscription() {
            while (true) {
                final int state = this.state;
                if (state == 128) {
                    return state;
                }
                if ((state & 0x4) == 0x4) {
                    return state;
                }
                if (ThenIgnoreMain.STATE.compareAndSet(this, state, state | 0x4)) {
                    return state;
                }
            }
        }
        
        final int markUnsubscribed() {
            while (true) {
                final int state = this.state;
                if (isCancelled(state)) {
                    return state;
                }
                if (!hasSubscription(state)) {
                    return state;
                }
                if (ThenIgnoreMain.STATE.compareAndSet(this, state, state & 0xFFFFFFFB)) {
                    return state;
                }
            }
        }
        
        final int markCancelled() {
            while (true) {
                final int state = this.state;
                if (state == 128) {
                    return state;
                }
                if (ThenIgnoreMain.STATE.compareAndSet(this, state, 128)) {
                    return state;
                }
            }
        }
        
        static boolean isCancelled(final int s) {
            return s == 128;
        }
        
        static boolean hasSubscription(final int s) {
            return (s & 0x4) == 0x4;
        }
        
        static boolean hasRequest(final int s) {
            return (s & 0x2) == 0x2;
        }
        
        static boolean hasValue(final int s) {
            return (s & 0x8) == 0x8;
        }
        
        static {
            STATE = AtomicIntegerFieldUpdater.newUpdater(ThenIgnoreMain.class, "state");
        }
    }
}

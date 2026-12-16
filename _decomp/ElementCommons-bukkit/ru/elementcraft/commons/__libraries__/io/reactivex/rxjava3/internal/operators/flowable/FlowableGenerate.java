// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Emitter;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiFunction;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableGenerate<T, S> extends Flowable<T>
{
    final Supplier<S> stateSupplier;
    final BiFunction<S, Emitter<T>, S> generator;
    final Consumer<? super S> disposeState;
    
    public FlowableGenerate(final Supplier<S> stateSupplier, final BiFunction<S, Emitter<T>, S> generator, final Consumer<? super S> disposeState) {
        this.stateSupplier = stateSupplier;
        this.generator = generator;
        this.disposeState = disposeState;
    }
    
    public void subscribeActual(final Subscriber<? super T> s) {
        S state;
        try {
            state = this.stateSupplier.get();
        }
        catch (final Throwable e) {
            Exceptions.throwIfFatal(e);
            EmptySubscription.error(e, s);
            return;
        }
        s.onSubscribe(new GeneratorSubscription<Object, Object>(s, (BiFunction<?, ? super Emitter<?>, ?>)this.generator, this.disposeState, state));
    }
    
    static final class GeneratorSubscription<T, S> extends AtomicLong implements Emitter<T>, Subscription
    {
        private static final long serialVersionUID = 7565982551505011832L;
        final Subscriber<? super T> downstream;
        final BiFunction<S, ? super Emitter<T>, S> generator;
        final Consumer<? super S> disposeState;
        S state;
        volatile boolean cancelled;
        boolean terminate;
        boolean hasNext;
        
        GeneratorSubscription(final Subscriber<? super T> actual, final BiFunction<S, ? super Emitter<T>, S> generator, final Consumer<? super S> disposeState, final S initialState) {
            this.downstream = actual;
            this.generator = generator;
            this.disposeState = disposeState;
            this.state = initialState;
        }
        
        @Override
        public void request(long n) {
            if (!SubscriptionHelper.validate(n)) {
                return;
            }
            if (BackpressureHelper.add(this, n) != 0L) {
                return;
            }
            long e = 0L;
            S s = this.state;
            final BiFunction<S, ? super Emitter<T>, S> f = this.generator;
            while (true) {
                if (e != n) {
                    if (this.cancelled) {
                        this.state = null;
                        this.dispose(s);
                        return;
                    }
                    this.hasNext = false;
                    try {
                        s = f.apply(s, this);
                    }
                    catch (final Throwable ex) {
                        Exceptions.throwIfFatal(ex);
                        this.cancelled = true;
                        this.state = null;
                        this.onError(ex);
                        this.dispose(s);
                        return;
                    }
                    if (this.terminate) {
                        this.cancelled = true;
                        this.state = null;
                        this.dispose(s);
                        return;
                    }
                    ++e;
                }
                else {
                    n = this.get();
                    if (e != n) {
                        continue;
                    }
                    this.state = s;
                    n = this.addAndGet(-e);
                    if (n == 0L) {
                        return;
                    }
                    e = 0L;
                }
            }
        }
        
        private void dispose(final S s) {
            try {
                this.disposeState.accept(s);
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                RxJavaPlugins.onError(ex);
            }
        }
        
        @Override
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                if (BackpressureHelper.add(this, 1L) == 0L) {
                    final S s = this.state;
                    this.state = null;
                    this.dispose(s);
                }
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (!this.terminate) {
                if (this.hasNext) {
                    this.onError(new IllegalStateException("onNext already called in this generate turn"));
                }
                else if (t == null) {
                    this.onError(ExceptionHelper.createNullPointerException("onNext called with a null value."));
                }
                else {
                    this.hasNext = true;
                    this.downstream.onNext(t);
                }
            }
        }
        
        @Override
        public void onError(Throwable t) {
            if (this.terminate) {
                RxJavaPlugins.onError(t);
            }
            else {
                if (t == null) {
                    t = ExceptionHelper.createNullPointerException("onError called with a null Throwable.");
                }
                this.terminate = true;
                this.downstream.onError(t);
            }
        }
        
        @Override
        public void onComplete() {
            if (!this.terminate) {
                this.terminate = true;
                this.downstream.onComplete();
            }
        }
    }
}

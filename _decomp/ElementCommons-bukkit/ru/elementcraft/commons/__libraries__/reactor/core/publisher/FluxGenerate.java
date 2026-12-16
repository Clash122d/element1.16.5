// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.util.context.ContextView;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.BiFunction;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class FluxGenerate<T, S> extends Flux<T> implements Fuseable, SourceProducer<T>
{
    static final Callable EMPTY_CALLABLE;
    final Callable<S> stateSupplier;
    final BiFunction<S, SynchronousSink<T>, S> generator;
    final Consumer<? super S> stateConsumer;
    
    FluxGenerate(final Consumer<SynchronousSink<T>> generator) {
        this((Callable<Object>)FluxGenerate.EMPTY_CALLABLE, (state, sink) -> {
            generator.accept(sink);
            return null;
        });
    }
    
    FluxGenerate(final Callable<S> stateSupplier, final BiFunction<S, SynchronousSink<T>, S> generator) {
        this(stateSupplier, generator, s -> {});
    }
    
    FluxGenerate(final Callable<S> stateSupplier, final BiFunction<S, SynchronousSink<T>, S> generator, final Consumer<? super S> stateConsumer) {
        this.stateSupplier = Objects.requireNonNull(stateSupplier, "stateSupplier");
        this.generator = Objects.requireNonNull(generator, "generator");
        this.stateConsumer = Objects.requireNonNull(stateConsumer, "stateConsumer");
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        final CoreSubscriber<? super T> wrapped = Operators.restoreContextOnSubscriberIfAutoCPEnabled(this, (CoreSubscriber<? super Object>)actual);
        S state;
        try {
            state = this.stateSupplier.call();
        }
        catch (final Throwable e) {
            Operators.error(wrapped, Operators.onOperatorError(e, wrapped.currentContext()));
            return;
        }
        wrapped.onSubscribe(new GenerateSubscription<Object, Object>(wrapped, state, (BiFunction<?, SynchronousSink<?>, ?>)this.generator, this.stateConsumer));
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static {
        EMPTY_CALLABLE = (() -> null);
    }
    
    static final class GenerateSubscription<T, S> implements QueueSubscription<T>, InnerProducer<T>, SynchronousSink<T>
    {
        final CoreSubscriber<? super T> actual;
        final BiFunction<S, SynchronousSink<T>, S> generator;
        final Consumer<? super S> stateConsumer;
        volatile boolean cancelled;
        S state;
        boolean terminate;
        boolean hasValue;
        boolean outputFused;
        T generatedValue;
        Throwable generatedError;
        volatile long requested;
        static final AtomicLongFieldUpdater<GenerateSubscription> REQUESTED;
        
        GenerateSubscription(final CoreSubscriber<? super T> actual, final S state, final BiFunction<S, SynchronousSink<T>, S> generator, final Consumer<? super S> stateConsumer) {
            this.actual = actual;
            this.state = state;
            this.generator = generator;
            this.stateConsumer = stateConsumer;
        }
        
        @Deprecated
        @Override
        public Context currentContext() {
            return this.actual.currentContext();
        }
        
        @Override
        public ContextView contextView() {
            return this.actual.currentContext();
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.TERMINATED) {
                return this.terminate;
            }
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.requested;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.cancelled;
            }
            if (key == Scannable.Attr.ERROR) {
                return this.generatedError;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Override
        public void next(final T t) {
            if (this.terminate) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            if (this.hasValue) {
                this.error(new IllegalStateException("More than one call to onNext"));
                return;
            }
            if (t == null) {
                this.error(new NullPointerException("The generator produced a null value"));
                return;
            }
            this.hasValue = true;
            if (this.outputFused) {
                this.generatedValue = t;
            }
            else {
                this.actual.onNext(t);
            }
        }
        
        @Override
        public void error(final Throwable e) {
            if (this.terminate) {
                return;
            }
            this.terminate = true;
            if (this.outputFused) {
                this.generatedError = e;
            }
            else {
                this.actual.onError(e);
            }
        }
        
        @Override
        public void complete() {
            if (this.terminate) {
                return;
            }
            this.terminate = true;
            if (!this.outputFused) {
                this.actual.onComplete();
            }
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n) && Operators.addCap(GenerateSubscription.REQUESTED, this, n) == 0L) {
                if (n == Long.MAX_VALUE) {
                    this.fastPath();
                }
                else {
                    this.slowPath(n);
                }
            }
        }
        
        void fastPath() {
            S s = this.state;
            final BiFunction<S, SynchronousSink<T>, S> g = this.generator;
            while (!this.cancelled) {
                try {
                    s = g.apply(s, this);
                }
                catch (final Throwable e) {
                    this.cleanup(s);
                    this.actual.onError(Operators.onOperatorError(e, this.actual.currentContext()));
                    return;
                }
                if (this.terminate || this.cancelled) {
                    this.cleanup(s);
                    return;
                }
                if (!this.hasValue) {
                    this.cleanup(s);
                    this.actual.onError(new IllegalStateException("The generator didn't call any of the SynchronousSink method"));
                    return;
                }
                this.hasValue = false;
            }
            this.cleanup(s);
        }
        
        void slowPath(long n) {
            S s = this.state;
            long e = 0L;
            final BiFunction<S, SynchronousSink<T>, S> g = this.generator;
            while (true) {
                if (e != n) {
                    if (this.cancelled) {
                        this.cleanup(s);
                        return;
                    }
                    try {
                        s = g.apply(s, this);
                    }
                    catch (final Throwable ex) {
                        this.cleanup(s);
                        this.actual.onError(ex);
                        return;
                    }
                    if (this.terminate || this.cancelled) {
                        this.cleanup(s);
                        return;
                    }
                    if (!this.hasValue) {
                        this.cleanup(s);
                        this.actual.onError(new IllegalStateException("The generator didn't call any of the SynchronousSink method"));
                        return;
                    }
                    ++e;
                    this.hasValue = false;
                }
                else {
                    n = this.requested;
                    if (n != e) {
                        continue;
                    }
                    this.state = s;
                    n = GenerateSubscription.REQUESTED.addAndGet(this, -e);
                    e = 0L;
                    if (n == 0L) {
                        return;
                    }
                    continue;
                }
            }
        }
        
        @Override
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                if (GenerateSubscription.REQUESTED.getAndIncrement(this) == 0L) {
                    this.cleanup(this.state);
                }
            }
        }
        
        void cleanup(final S s) {
            try {
                this.state = null;
                this.stateConsumer.accept(s);
            }
            catch (final Throwable e) {
                Operators.onErrorDropped(e, this.actual.currentContext());
            }
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            if ((requestedMode & 0x1) != 0x0 && (requestedMode & 0x4) == 0x0) {
                this.outputFused = true;
                return 1;
            }
            return 0;
        }
        
        @Nullable
        @Override
        public T poll() {
            S s = this.state;
            if (this.terminate) {
                this.cleanup(s);
                final Throwable e = this.generatedError;
                if (e != null) {
                    this.generatedError = null;
                    throw Exceptions.propagate(e);
                }
                return null;
            }
            else {
                try {
                    s = this.generator.apply(s, this);
                }
                catch (final Throwable ex) {
                    this.cleanup(s);
                    throw ex;
                }
                if (this.hasValue) {
                    final T v = this.generatedValue;
                    this.generatedValue = null;
                    this.hasValue = false;
                    this.state = s;
                    return v;
                }
                this.cleanup(s);
                if (!this.terminate) {
                    throw new IllegalStateException("The generator didn't call any of the SynchronousSink method");
                }
                final Throwable e = this.generatedError;
                if (e != null) {
                    this.generatedError = null;
                    throw Exceptions.propagate(e);
                }
                return null;
            }
        }
        
        @Override
        public boolean isEmpty() {
            return this.terminate;
        }
        
        @Override
        public int size() {
            return this.isEmpty() ? 0 : -1;
        }
        
        @Override
        public void clear() {
            this.generatedError = null;
            this.generatedValue = null;
        }
        
        static {
            REQUESTED = AtomicLongFieldUpdater.newUpdater(GenerateSubscription.class, "requested");
        }
    }
}

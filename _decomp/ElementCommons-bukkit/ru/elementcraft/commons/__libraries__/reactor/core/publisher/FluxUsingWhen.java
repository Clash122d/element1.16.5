// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.Loggers;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.function.BiFunction;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;

final class FluxUsingWhen<T, S> extends Flux<T> implements SourceProducer<T>
{
    final Publisher<S> resourceSupplier;
    final Function<? super S, ? extends Publisher<? extends T>> resourceClosure;
    final Function<? super S, ? extends Publisher<?>> asyncComplete;
    final BiFunction<? super S, ? super Throwable, ? extends Publisher<?>> asyncError;
    @Nullable
    final Function<? super S, ? extends Publisher<?>> asyncCancel;
    
    FluxUsingWhen(final Publisher<S> resourceSupplier, final Function<? super S, ? extends Publisher<? extends T>> resourceClosure, final Function<? super S, ? extends Publisher<?>> asyncComplete, final BiFunction<? super S, ? super Throwable, ? extends Publisher<?>> asyncError, @Nullable final Function<? super S, ? extends Publisher<?>> asyncCancel) {
        this.resourceSupplier = Objects.requireNonNull(resourceSupplier, "resourceSupplier");
        this.resourceClosure = Objects.requireNonNull(resourceClosure, "resourceClosure");
        this.asyncComplete = Objects.requireNonNull(asyncComplete, "asyncComplete");
        this.asyncError = Objects.requireNonNull(asyncError, "asyncError");
        this.asyncCancel = asyncCancel;
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        if (this.resourceSupplier instanceof Callable) {
            try {
                final Callable<S> resourceCallable = (Callable)this.resourceSupplier;
                final S resource = resourceCallable.call();
                if (resource == null) {
                    Operators.complete(actual);
                }
                else {
                    Publisher<? extends T> p = (Publisher<? extends T>)deriveFluxFromResource(resource, (Function<? super S, ? extends Publisher<?>>)this.resourceClosure);
                    final UsingWhenSubscriber<? super T, S> subscriber = prepareSubscriberForResource(resource, (CoreSubscriber<? super Object>)actual, this.asyncComplete, this.asyncError, this.asyncCancel, null);
                    p = Operators.toFluxOrMono(p);
                    p.subscribe(subscriber);
                }
            }
            catch (final Throwable e) {
                Operators.error(actual, e);
            }
            return;
        }
        Operators.toFluxOrMono(this.resourceSupplier).subscribe((Subscriber<? super Object>)new ResourceSubscriber<Object, Object>(actual, (Function<? super Object, ? extends Publisher<?>>)this.resourceClosure, (Function<? super Object, ? extends Publisher<?>>)this.asyncComplete, (BiFunction<? super Object, ? super Throwable, ? extends Publisher<?>>)this.asyncError, (Function<? super Object, ? extends Publisher<?>>)this.asyncCancel, this.resourceSupplier instanceof Mono));
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    private static <RESOURCE, T> Publisher<? extends T> deriveFluxFromResource(final RESOURCE resource, final Function<? super RESOURCE, ? extends Publisher<? extends T>> resourceClosure) {
        Publisher<? extends T> p;
        try {
            p = Objects.requireNonNull((Publisher<? extends T>)resourceClosure.apply(resource), "The resourceClosure function returned a null value");
        }
        catch (final Throwable e) {
            p = (Publisher<? extends T>)Flux.error(e);
        }
        return p;
    }
    
    private static <RESOURCE, T> UsingWhenSubscriber<? super T, RESOURCE> prepareSubscriberForResource(final RESOURCE resource, final CoreSubscriber<? super T> actual, final Function<? super RESOURCE, ? extends Publisher<?>> asyncComplete, final BiFunction<? super RESOURCE, ? super Throwable, ? extends Publisher<?>> asyncError, @Nullable final Function<? super RESOURCE, ? extends Publisher<?>> asyncCancel, @Nullable final Operators.DeferredSubscription arbiter) {
        if (actual instanceof Fuseable.ConditionalSubscriber) {
            final Fuseable.ConditionalSubscriber<? super T> conditionalActual = (Fuseable.ConditionalSubscriber)actual;
            return new UsingWhenConditionalSubscriber<Object, RESOURCE>(conditionalActual, resource, asyncComplete, asyncError, asyncCancel, arbiter);
        }
        return new UsingWhenSubscriber<Object, RESOURCE>(actual, resource, asyncComplete, asyncError, asyncCancel, arbiter);
    }
    
    static class ResourceSubscriber<S, T> extends Operators.DeferredSubscription implements InnerConsumer<S>
    {
        final CoreSubscriber<? super T> actual;
        final Function<? super S, ? extends Publisher<? extends T>> resourceClosure;
        final Function<? super S, ? extends Publisher<?>> asyncComplete;
        final BiFunction<? super S, ? super Throwable, ? extends Publisher<?>> asyncError;
        @Nullable
        final Function<? super S, ? extends Publisher<?>> asyncCancel;
        final boolean isMonoSource;
        Subscription resourceSubscription;
        boolean resourceProvided;
        
        ResourceSubscriber(final CoreSubscriber<? super T> actual, final Function<? super S, ? extends Publisher<? extends T>> resourceClosure, final Function<? super S, ? extends Publisher<?>> asyncComplete, final BiFunction<? super S, ? super Throwable, ? extends Publisher<?>> asyncError, @Nullable final Function<? super S, ? extends Publisher<?>> asyncCancel, final boolean isMonoSource) {
            this.actual = Objects.requireNonNull(actual, "actual");
            this.resourceClosure = Objects.requireNonNull(resourceClosure, "resourceClosure");
            this.asyncComplete = Objects.requireNonNull(asyncComplete, "asyncComplete");
            this.asyncError = Objects.requireNonNull(asyncError, "asyncError");
            this.asyncCancel = asyncCancel;
            this.isMonoSource = isMonoSource;
        }
        
        @Override
        public void onNext(final S resource) {
            if (this.resourceProvided) {
                Operators.onNextDropped(resource, this.actual.currentContext());
                return;
            }
            this.resourceProvided = true;
            Publisher<? extends T> p = (Publisher<? extends T>)deriveFluxFromResource(resource, (Function<? super Object, ? extends Publisher<?>>)this.resourceClosure);
            p = Operators.toFluxOrMono(p);
            p.subscribe(prepareSubscriberForResource(resource, this.actual, this.asyncComplete, this.asyncError, this.asyncCancel, this));
            if (!this.isMonoSource) {
                this.resourceSubscription.cancel();
            }
        }
        
        @Override
        public Context currentContext() {
            return this.actual.currentContext();
        }
        
        @Override
        public void onError(final Throwable throwable) {
            if (this.resourceProvided) {
                Operators.onErrorDropped(throwable, this.actual.currentContext());
                return;
            }
            this.actual.onError(throwable);
        }
        
        @Override
        public void onComplete() {
            if (this.resourceProvided) {
                return;
            }
            this.actual.onComplete();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.resourceSubscription, s)) {
                this.resourceSubscription = s;
                this.actual.onSubscribe(this);
                s.request(Long.MAX_VALUE);
            }
        }
        
        @Override
        public void cancel() {
            if (!this.resourceProvided) {
                this.resourceSubscription.cancel();
            }
            super.cancel();
        }
        
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.resourceSubscription;
            }
            if (key == Scannable.Attr.ACTUAL) {
                return this.actual;
            }
            if (key == Scannable.Attr.PREFETCH) {
                return Integer.MAX_VALUE;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.resourceProvided;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
    }
    
    static class UsingWhenSubscriber<T, S> implements UsingWhenParent<T>
    {
        final CoreSubscriber<? super T> actual;
        final S resource;
        final Function<? super S, ? extends Publisher<?>> asyncComplete;
        final BiFunction<? super S, ? super Throwable, ? extends Publisher<?>> asyncError;
        @Nullable
        final Function<? super S, ? extends Publisher<?>> asyncCancel;
        @Nullable
        final Operators.DeferredSubscription arbiter;
        volatile int callbackApplied;
        static final AtomicIntegerFieldUpdater<UsingWhenSubscriber> CALLBACK_APPLIED;
        Throwable error;
        Subscription s;
        
        UsingWhenSubscriber(final CoreSubscriber<? super T> actual, final S resource, final Function<? super S, ? extends Publisher<?>> asyncComplete, final BiFunction<? super S, ? super Throwable, ? extends Publisher<?>> asyncError, @Nullable final Function<? super S, ? extends Publisher<?>> asyncCancel, @Nullable final Operators.DeferredSubscription arbiter) {
            this.actual = actual;
            this.resource = resource;
            this.asyncComplete = asyncComplete;
            this.asyncError = asyncError;
            this.asyncCancel = asyncCancel;
            this.arbiter = arbiter;
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.TERMINATED) {
                return this.error != null;
            }
            if (key == Scannable.Attr.ERROR) {
                return (this.error == Exceptions.TERMINATED) ? null : this.error;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.callbackApplied == 3;
            }
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public void request(final long l) {
            if (Operators.validate(l)) {
                this.s.request(l);
            }
        }
        
        @Override
        public void cancel() {
            if (UsingWhenSubscriber.CALLBACK_APPLIED.compareAndSet(this, 0, 3)) {
                this.s.cancel();
                try {
                    if (this.asyncCancel != null) {
                        Flux.from((Publisher<?>)this.asyncCancel.apply(this.resource)).subscribe(new CancelInner(this));
                    }
                    else {
                        Flux.from((Publisher<?>)this.asyncComplete.apply(this.resource)).subscribe(new CancelInner(this));
                    }
                }
                catch (final Throwable error) {
                    Loggers.getLogger(FluxUsingWhen.class).warn("Error generating async resource cleanup during onCancel", error);
                }
            }
        }
        
        @Override
        public void onNext(final T t) {
            this.actual.onNext(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            if (UsingWhenSubscriber.CALLBACK_APPLIED.compareAndSet(this, 0, 2)) {
                Publisher<?> p;
                try {
                    p = Objects.requireNonNull((Publisher<?>)this.asyncError.apply(this.resource, t), "The asyncError returned a null Publisher");
                }
                catch (final Throwable e) {
                    Throwable _e = Operators.onOperatorError(e, this.actual.currentContext());
                    _e = Exceptions.addSuppressed(_e, t);
                    this.actual.onError(_e);
                    return;
                }
                p = Operators.toFluxOrMono(p);
                p.subscribe(new RollbackInner(this, t));
            }
        }
        
        @Override
        public void onComplete() {
            if (UsingWhenSubscriber.CALLBACK_APPLIED.compareAndSet(this, 0, 1)) {
                Publisher<?> p;
                try {
                    p = Objects.requireNonNull((Publisher<?>)this.asyncComplete.apply(this.resource), "The asyncComplete returned a null Publisher");
                }
                catch (final Throwable e) {
                    final Throwable _e = Operators.onOperatorError(e, this.actual.currentContext());
                    this.deferredError(_e);
                    return;
                }
                p = Operators.toFluxOrMono(p);
                p.subscribe(new CommitInner(this));
            }
        }
        
        @Override
        public void deferredComplete() {
            this.error = Exceptions.TERMINATED;
            this.actual.onComplete();
        }
        
        @Override
        public void deferredError(final Throwable error) {
            this.error = error;
            this.actual.onError(error);
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                if (this.arbiter == null) {
                    this.actual.onSubscribe(this);
                }
                else {
                    this.arbiter.set(this);
                }
            }
        }
        
        static {
            CALLBACK_APPLIED = AtomicIntegerFieldUpdater.newUpdater(UsingWhenSubscriber.class, "callbackApplied");
        }
    }
    
    static final class UsingWhenConditionalSubscriber<T, S> extends UsingWhenSubscriber<T, S> implements Fuseable.ConditionalSubscriber<T>
    {
        final Fuseable.ConditionalSubscriber<? super T> actual;
        
        UsingWhenConditionalSubscriber(final Fuseable.ConditionalSubscriber<? super T> actual, final S resource, final Function<? super S, ? extends Publisher<?>> asyncComplete, final BiFunction<? super S, ? super Throwable, ? extends Publisher<?>> asyncError, @Nullable final Function<? super S, ? extends Publisher<?>> asyncCancel, @Nullable final Operators.DeferredSubscription arbiter) {
            super((CoreSubscriber<? super Object>)actual, resource, asyncComplete, asyncError, asyncCancel, arbiter);
            this.actual = actual;
        }
        
        @Override
        public boolean tryOnNext(final T t) {
            return this.actual.tryOnNext(t);
        }
    }
    
    static final class RollbackInner implements InnerConsumer<Object>
    {
        final UsingWhenParent parent;
        final Throwable rollbackCause;
        boolean done;
        
        RollbackInner(final UsingWhenParent ts, final Throwable rollbackCause) {
            this.parent = ts;
            this.rollbackCause = rollbackCause;
        }
        
        @Override
        public Context currentContext() {
            return this.parent.currentContext();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            Objects.requireNonNull(s, "Subscription cannot be null").request(Long.MAX_VALUE);
        }
        
        @Override
        public void onNext(final Object o) {
        }
        
        @Override
        public void onError(final Throwable e) {
            this.done = true;
            final RuntimeException rollbackError = new RuntimeException("Async resource cleanup failed after onError", e);
            this.parent.deferredError(Exceptions.addSuppressed(rollbackError, this.rollbackCause));
        }
        
        @Override
        public void onComplete() {
            this.done = true;
            this.parent.deferredError(this.rollbackCause);
        }
        
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.parent;
            }
            if (key == Scannable.Attr.ACTUAL) {
                return this.parent.actual();
            }
            if (key == Scannable.Attr.ERROR) {
                return this.rollbackCause;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
    }
    
    static final class CommitInner implements InnerConsumer<Object>
    {
        final UsingWhenParent parent;
        boolean done;
        
        CommitInner(final UsingWhenParent ts) {
            this.parent = ts;
        }
        
        @Override
        public Context currentContext() {
            return this.parent.currentContext();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            Objects.requireNonNull(s, "Subscription cannot be null").request(Long.MAX_VALUE);
        }
        
        @Override
        public void onNext(final Object o) {
        }
        
        @Override
        public void onError(final Throwable e) {
            this.done = true;
            final Throwable e_ = Operators.onOperatorError(e, this.parent.currentContext());
            final Throwable commitError = new RuntimeException("Async resource cleanup failed after onComplete", e_);
            this.parent.deferredError(commitError);
        }
        
        @Override
        public void onComplete() {
            this.done = true;
            this.parent.deferredComplete();
        }
        
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.parent;
            }
            if (key == Scannable.Attr.ACTUAL) {
                return this.parent.actual();
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
    }
    
    static final class CancelInner implements InnerConsumer<Object>
    {
        final UsingWhenParent parent;
        
        CancelInner(final UsingWhenParent ts) {
            this.parent = ts;
        }
        
        @Override
        public Context currentContext() {
            return this.parent.currentContext();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            Objects.requireNonNull(s, "Subscription cannot be null").request(Long.MAX_VALUE);
        }
        
        @Override
        public void onNext(final Object o) {
        }
        
        @Override
        public void onError(final Throwable e) {
            Loggers.getLogger(FluxUsingWhen.class).warn("Async resource cleanup failed after cancel", e);
        }
        
        @Override
        public void onComplete() {
        }
        
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.parent;
            }
            if (key == Scannable.Attr.ACTUAL) {
                return this.parent.actual();
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
    }
    
    private interface UsingWhenParent<T> extends InnerOperator<T, T>
    {
        void deferredComplete();
        
        void deferredError(final Throwable p0);
    }
}

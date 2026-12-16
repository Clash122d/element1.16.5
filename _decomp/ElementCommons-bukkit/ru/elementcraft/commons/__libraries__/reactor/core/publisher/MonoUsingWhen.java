// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.function.BiFunction;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;

final class MonoUsingWhen<T, S> extends Mono<T> implements SourceProducer<T>
{
    final Publisher<S> resourceSupplier;
    final Function<? super S, ? extends Mono<? extends T>> resourceClosure;
    final Function<? super S, ? extends Publisher<?>> asyncComplete;
    final BiFunction<? super S, ? super Throwable, ? extends Publisher<?>> asyncError;
    @Nullable
    final Function<? super S, ? extends Publisher<?>> asyncCancel;
    
    MonoUsingWhen(final Publisher<S> resourceSupplier, final Function<? super S, ? extends Mono<? extends T>> resourceClosure, final Function<? super S, ? extends Publisher<?>> asyncComplete, final BiFunction<? super S, ? super Throwable, ? extends Publisher<?>> asyncError, @Nullable final Function<? super S, ? extends Publisher<?>> asyncCancel) {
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
                    final Mono<? extends T> p = (Mono<? extends T>)deriveMonoFromResource(resource, (Function<? super S, ? extends Mono<?>>)this.resourceClosure);
                    final FluxUsingWhen.UsingWhenSubscriber<? super T, S> subscriber = prepareSubscriberForResource(resource, (CoreSubscriber<? super Object>)actual, this.asyncComplete, this.asyncError, this.asyncCancel, null);
                    Mono.fromDirect((Publisher<?>)p).subscribe((CoreSubscriber<? super Object>)subscriber);
                }
            }
            catch (final Throwable e) {
                Operators.error(actual, e);
            }
            return;
        }
        Operators.toFluxOrMono(this.resourceSupplier).subscribe((Subscriber<? super Object>)new ResourceSubscriber<Object, Object>(actual, (Function<? super Object, ? extends Mono<?>>)this.resourceClosure, (Function<? super Object, ? extends Publisher<?>>)this.asyncComplete, (BiFunction<? super Object, ? super Throwable, ? extends Publisher<?>>)this.asyncError, (Function<? super Object, ? extends Publisher<?>>)this.asyncCancel, this.resourceSupplier instanceof Mono));
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    private static <RESOURCE, T> Mono<? extends T> deriveMonoFromResource(final RESOURCE resource, final Function<? super RESOURCE, ? extends Mono<? extends T>> resourceClosure) {
        Mono<? extends T> p;
        try {
            p = Objects.requireNonNull((Mono<? extends T>)resourceClosure.apply(resource), "The resourceClosure function returned a null value");
        }
        catch (final Throwable e) {
            p = Mono.error(e);
        }
        return p;
    }
    
    private static <RESOURCE, T> MonoUsingWhenSubscriber<? super T, RESOURCE> prepareSubscriberForResource(final RESOURCE resource, final CoreSubscriber<? super T> actual, final Function<? super RESOURCE, ? extends Publisher<?>> asyncComplete, final BiFunction<? super RESOURCE, ? super Throwable, ? extends Publisher<?>> asyncError, @Nullable final Function<? super RESOURCE, ? extends Publisher<?>> asyncCancel, @Nullable final Operators.DeferredSubscription arbiter) {
        return new MonoUsingWhenSubscriber<Object, RESOURCE>(actual, resource, asyncComplete, asyncError, asyncCancel, arbiter);
    }
    
    static class ResourceSubscriber<S, T> extends Operators.DeferredSubscription implements InnerConsumer<S>
    {
        final CoreSubscriber<? super T> actual;
        final Function<? super S, ? extends Mono<? extends T>> resourceClosure;
        final Function<? super S, ? extends Publisher<?>> asyncComplete;
        final BiFunction<? super S, ? super Throwable, ? extends Publisher<?>> asyncError;
        @Nullable
        final Function<? super S, ? extends Publisher<?>> asyncCancel;
        final boolean isMonoSource;
        Subscription resourceSubscription;
        boolean resourceProvided;
        
        ResourceSubscriber(final CoreSubscriber<? super T> actual, final Function<? super S, ? extends Mono<? extends T>> resourceClosure, final Function<? super S, ? extends Publisher<?>> asyncComplete, final BiFunction<? super S, ? super Throwable, ? extends Publisher<?>> asyncError, @Nullable final Function<? super S, ? extends Publisher<?>> asyncCancel, final boolean isMonoSource) {
            this.actual = Objects.requireNonNull(actual, "actual");
            this.resourceClosure = Objects.requireNonNull(resourceClosure, "resourceClosure");
            this.asyncComplete = Objects.requireNonNull(asyncComplete, "asyncComplete");
            this.asyncError = Objects.requireNonNull(asyncError, "asyncError");
            this.asyncCancel = asyncCancel;
            this.isMonoSource = isMonoSource;
        }
        
        @Override
        public Context currentContext() {
            return this.actual.currentContext();
        }
        
        @Override
        public void onNext(final S resource) {
            if (this.resourceProvided) {
                Operators.onNextDropped(resource, this.actual.currentContext());
                return;
            }
            this.resourceProvided = true;
            final Mono<? extends T> p = (Mono<? extends T>)deriveMonoFromResource(resource, (Function<? super Object, ? extends Mono<?>>)this.resourceClosure);
            Mono.fromDirect((Publisher<?>)p).subscribe(prepareSubscriberForResource(resource, this.actual, this.asyncComplete, this.asyncError, this.asyncCancel, this));
            if (!this.isMonoSource) {
                this.resourceSubscription.cancel();
            }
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
    
    static class MonoUsingWhenSubscriber<T, S> extends FluxUsingWhen.UsingWhenSubscriber<T, S>
    {
        T value;
        
        MonoUsingWhenSubscriber(final CoreSubscriber<? super T> actual, final S resource, final Function<? super S, ? extends Publisher<?>> asyncComplete, final BiFunction<? super S, ? super Throwable, ? extends Publisher<?>> asyncError, @Nullable final Function<? super S, ? extends Publisher<?>> asyncCancel, @Nullable final Operators.DeferredSubscription arbiter) {
            super((CoreSubscriber<? super Object>)actual, resource, asyncComplete, asyncError, asyncCancel, arbiter);
        }
        
        @Override
        public void onNext(final T value) {
            this.value = value;
        }
        
        @Override
        public void deferredComplete() {
            this.error = Exceptions.TERMINATED;
            if (this.value != null) {
                this.actual.onNext(this.value);
            }
            this.actual.onComplete();
        }
        
        @Override
        public void deferredError(final Throwable error) {
            Operators.onDiscard(this.value, this.actual.currentContext());
            this.error = error;
            this.actual.onError(error);
        }
    }
}

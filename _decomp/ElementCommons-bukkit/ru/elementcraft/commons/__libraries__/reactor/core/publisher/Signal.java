// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.util.context.ContextView;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.function.Consumer;
import java.util.function.Supplier;

public interface Signal<T> extends Supplier<T>, Consumer<Subscriber<? super T>>
{
    default <T> Signal<T> complete() {
        return ImmutableSignal.onComplete();
    }
    
    default <T> Signal<T> complete(final Context context) {
        if (context.isEmpty()) {
            return ImmutableSignal.onComplete();
        }
        return new ImmutableSignal<T>(context, SignalType.ON_COMPLETE, null, null, null);
    }
    
    default <T> Signal<T> error(final Throwable e) {
        return error(e, Context.empty());
    }
    
    default <T> Signal<T> error(final Throwable e, final Context context) {
        return new ImmutableSignal<T>(context, SignalType.ON_ERROR, null, e, null);
    }
    
    default <T> Signal<T> next(final T t) {
        return next(t, Context.empty());
    }
    
    default <T> Signal<T> next(final T t, final Context context) {
        return new ImmutableSignal<T>(context, SignalType.ON_NEXT, t, null, null);
    }
    
    default <T> Signal<T> subscribe(final Subscription subscription) {
        return subscribe(subscription, Context.empty());
    }
    
    default <T> Signal<T> subscribe(final Subscription subscription, final Context context) {
        return new ImmutableSignal<T>(context, SignalType.ON_SUBSCRIBE, null, null, subscription);
    }
    
    default boolean isComplete(final Object o) {
        return o == ImmutableSignal.onComplete() || (o instanceof Signal && ((Signal)o).getType() == SignalType.ON_COMPLETE);
    }
    
    default boolean isError(final Object o) {
        return o instanceof Signal && ((Signal)o).getType() == SignalType.ON_ERROR;
    }
    
    @Nullable
    Throwable getThrowable();
    
    @Nullable
    Subscription getSubscription();
    
    @Nullable
    T get();
    
    default boolean hasValue() {
        return this.isOnNext() && this.get() != null;
    }
    
    default boolean hasError() {
        return this.isOnError() && this.getThrowable() != null;
    }
    
    SignalType getType();
    
    ContextView getContextView();
    
    default boolean isOnError() {
        return this.getType() == SignalType.ON_ERROR;
    }
    
    default boolean isOnComplete() {
        return this.getType() == SignalType.ON_COMPLETE;
    }
    
    default boolean isOnSubscribe() {
        return this.getType() == SignalType.ON_SUBSCRIBE;
    }
    
    default boolean isOnNext() {
        return this.getType() == SignalType.ON_NEXT;
    }
    
    default void accept(final Subscriber<? super T> observer) {
        if (this.isOnNext()) {
            observer.onNext(this.get());
        }
        else if (this.isOnComplete()) {
            observer.onComplete();
        }
        else if (this.isOnError()) {
            observer.onError(this.getThrowable());
        }
        else if (this.isOnSubscribe()) {
            observer.onSubscribe(this.getSubscription());
        }
    }
}

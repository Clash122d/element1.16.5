// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.panda_std.reactive;

import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.panda_std.Option;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.ArrayList;
import java.util.Collection;

public class Reference<V> implements Publisher<Reference<V>, V>
{
    protected final Collection<DetailedSubscriber<? super V>> subscribers;
    protected V value;
    
    public Reference(final V value) {
        this.subscribers = new ArrayList<DetailedSubscriber<? super V>>();
        this.set(value);
    }
    
    void set(final V newValue) {
        if (newValue == null) {
            throw new IllegalArgumentException("Reference does not support null values");
        }
        final V oldValue = this.value;
        this.notifySubscribers(oldValue, this.value = newValue);
    }
    
    protected void notifySubscribers(final V oldValue, final V newValue) {
        this.subscribers.forEach(subscriber -> subscriber.onComplete(oldValue, newValue));
    }
    
    @Override
    public Reference<V> subscribe(final Subscriber<? super V> subscriber) {
        return this.subscribeDetailed((oldValue, newValue) -> subscriber.onComplete(newValue), false);
    }
    
    public Reference<V> subscribe(final Subscriber<? super V> subscriber, final boolean immediately) {
        return this.subscribeDetailed((oldValue, newValue) -> subscriber.onComplete(newValue), immediately);
    }
    
    public Reference<V> subscribeDetailed(final DetailedSubscriber<? super V> subscriber) {
        return this.subscribeDetailed(subscriber, false);
    }
    
    public Reference<V> subscribeDetailed(final DetailedSubscriber<? super V> subscriber, final boolean immediately) {
        if (immediately) {
            subscriber.onComplete(this.get(), this.get());
        }
        this.subscribers.add(subscriber);
        return this;
    }
    
    public V get() {
        return this.value;
    }
    
    public <R> R map(final Function<V, R> function) {
        return function.apply(this.get());
    }
    
    public Reference<V> peek(final Consumer<V> consumer) {
        consumer.accept(this.get());
        return this;
    }
    
    public <R> Reference<R> computed(final Function<V, R> recalculateFunction) {
        final Reference<R> computed = new Reference<R>(recalculateFunction.apply(this.get()));
        this.subscribe(value -> computed.set(recalculateFunction.apply(value)));
        return computed;
    }
    
    public Option<V> toOption() {
        return Option.of(this.get());
    }
    
    public Class<V> getType() {
        return (Class<V>)this.value.getClass();
    }
    
    @NotNull
    public static <T> Reference<T> reference(final T value) {
        return new Reference<T>(value);
    }
    
    @NotNull
    public static <T> Reference<T> computed(final Dependencies dependencies, final Supplier<T> recalculateFunction) {
        return dependencies.computed(recalculateFunction);
    }
    
    public static class Dependencies
    {
        final List<Reference<?>> references;
        
        Dependencies(final List<Reference<?>> references) {
            this.references = references;
        }
        
        @NotNull
        public <T> Reference<T> computed(final Supplier<T> recalculateFunction) {
            final Reference<T> computed = Reference.reference(recalculateFunction.get());
            this.references.forEach(reference -> reference.subscribe(newValue -> computed.set(recalculateFunction.get())));
            return computed;
        }
        
        public static Dependencies dependencies(final List<Reference<?>> references) {
            return new Dependencies(references);
        }
        
        public static Dependencies dependencies(final Reference<?>... references) {
            return new Dependencies(Arrays.asList(references));
        }
    }
}

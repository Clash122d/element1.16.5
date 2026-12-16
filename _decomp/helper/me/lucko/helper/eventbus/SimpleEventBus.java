// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.eventbus;

import com.google.common.collect.SetMultimap;
import java.util.function.Predicate;
import com.google.common.base.Preconditions;
import java.util.Iterator;
import java.util.Map;
import com.google.common.collect.ImmutableMap;
import java.lang.reflect.Type;
import java.util.Objects;

public class SimpleEventBus<E> implements EventBus<E>
{
    private final Class<E> type;
    private final SubscriberRegistry<E> registry;
    
    public SimpleEventBus(final Class<E> type) {
        this.registry = new SubscriberRegistry<E>();
        this.type = Objects.requireNonNull(type, "type");
    }
    
    @Override
    public Class<E> eventType() {
        return this.type;
    }
    
    protected boolean eventCancelled(final E event) {
        return event instanceof Cancellable && ((Cancellable)event).cancelled();
    }
    
    protected Type eventGenericType(final E event) {
        return (event instanceof ReifiedEvent) ? ((ReifiedEvent)event).type().getType() : null;
    }
    
    protected boolean shouldPost(final E event, final EventSubscriber<?> subscriber) {
        return (subscriber.consumeCancelledEvents() || !this.eventCancelled(event)) && Objects.equals(this.eventGenericType(event), subscriber.genericType());
    }
    
    @Override
    public PostResult post(final E event) {
        ImmutableMap.Builder<EventSubscriber<?>, Throwable> exceptions = null;
        for (final EventSubscriber subscriber : this.registry.subscribers(event.getClass())) {
            if (!this.shouldPost(event, subscriber)) {
                continue;
            }
            try {
                subscriber.invoke(event);
            }
            catch (final Throwable e) {
                if (exceptions == null) {
                    exceptions = (ImmutableMap.Builder<EventSubscriber<?>, Throwable>)ImmutableMap.builder();
                }
                exceptions.put((Object)subscriber, (Object)e);
            }
        }
        if (exceptions == null) {
            return PostResult.success();
        }
        return PostResult.failure((Map<EventSubscriber<?>, Throwable>)exceptions.build());
    }
    
    @Override
    public <T extends E> void register(final Class<T> clazz, final EventSubscriber<? super T> subscriber) {
        Preconditions.checkArgument(this.type.isAssignableFrom(clazz), (Object)("clazz " + clazz + " cannot be casted to event type " + this.type));
        this.registry.register(clazz, subscriber);
    }
    
    @Override
    public void unregister(final EventSubscriber<?> subscriber) {
        this.registry.unregister(subscriber);
    }
    
    @Override
    public void unregister(final Predicate<EventSubscriber<?>> predicate) {
        this.registry.unregisterMatching(predicate);
    }
    
    @Override
    public void unregisterAll() {
        this.registry.unregisterAll();
    }
    
    @Override
    public <T extends E> boolean hasSubscribers(final Class<T> clazz) {
        Preconditions.checkArgument(this.type.isAssignableFrom(clazz), (Object)("clazz " + clazz + " cannot be casted to event type " + this.type));
        return !this.registry.subscribers(clazz).isEmpty();
    }
    
    @Override
    public SetMultimap<Class<?>, EventSubscriber<?>> subscribers() {
        return this.registry.subscribers();
    }
}

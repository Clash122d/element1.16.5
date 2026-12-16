// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.eventbus;

import com.google.common.collect.SetMultimap;
import java.util.function.Predicate;

public interface EventBus<E>
{
    Class<E> eventType();
    
    PostResult post(final E event);
    
     <T extends E> void register(final Class<T> clazz, final EventSubscriber<? super T> subscriber);
    
    void unregister(final EventSubscriber<?> subscriber);
    
    void unregister(final Predicate<EventSubscriber<?>> predicate);
    
    void unregisterAll();
    
     <T extends E> boolean hasSubscribers(final Class<T> clazz);
    
    SetMultimap<Class<?>, EventSubscriber<?>> subscribers();
}

// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.eventbus;

import me.lucko.helper.terminable.Terminable;

public final class Subscribers
{
    private Subscribers() {
    }
    
    public static <E, T extends E> Terminable register(final EventBus<E> bus, final Class<T> clazz, final EventSubscriber<? super T> subscriber) {
        bus.register(clazz, subscriber);
        return () -> bus.unregister(subscriber);
    }
}

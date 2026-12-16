// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.event.service.spi.EventListenerGroup;
import java.util.function.Consumer;

public interface EventEngineContributions
{
     <T> EventType<T> findEventType(final String p0);
    
     <T> EventType<T> contributeEventType(final String p0, final Class<T> p1);
    
     <T> EventType<T> contributeEventType(final String p0, final Class<T> p1, final T... p2);
    
     <T> void configureListeners(final EventType<T> p0, final Consumer<EventListenerGroup<T>> p1);
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.service.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventType;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;

public interface EventListenerRegistry extends Service
{
     <T> EventListenerGroup<T> getEventListenerGroup(final EventType<T> p0);
    
    void addDuplicationStrategy(final DuplicationStrategy p0);
    
     <T> void setListeners(final EventType<T> p0, final Class<? extends T>... p1);
    
     <T> void setListeners(final EventType<T> p0, final T... p1);
    
     <T> void appendListeners(final EventType<T> p0, final Class<? extends T>... p1);
    
     <T> void appendListeners(final EventType<T> p0, final T... p1);
    
     <T> void prependListeners(final EventType<T> p0, final Class<? extends T>... p1);
    
     <T> void prependListeners(final EventType<T> p0, final T... p1);
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;

@FunctionalInterface
public interface EntityCopyObserverFactory extends Service
{
    EntityCopyObserver createEntityCopyObserver();
}

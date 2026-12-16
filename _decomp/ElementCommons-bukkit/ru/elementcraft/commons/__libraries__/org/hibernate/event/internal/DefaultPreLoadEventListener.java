// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreLoadEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreLoadEventListener;

public class DefaultPreLoadEventListener implements PreLoadEventListener
{
    @Override
    public void onPreLoad(final PreLoadEvent event) {
        final EntityPersister persister = event.getPersister();
        event.getSession().getInterceptor().onLoad(event.getEntity(), event.getId(), event.getState(), persister.getPropertyNames(), persister.getPropertyTypes());
    }
}

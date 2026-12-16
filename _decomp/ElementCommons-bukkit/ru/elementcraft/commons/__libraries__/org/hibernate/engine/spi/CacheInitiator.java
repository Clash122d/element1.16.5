// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.internal.EnabledCaching;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.internal.DisabledCaching;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.internal.NoCachingRegionFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.RegionFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.SessionFactoryServiceInitiatorContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.CacheImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.SessionFactoryServiceInitiator;

public class CacheInitiator implements SessionFactoryServiceInitiator<CacheImplementor>
{
    public static final CacheInitiator INSTANCE;
    
    @Override
    public CacheImplementor initiateService(final SessionFactoryServiceInitiatorContext context) {
        final RegionFactory regionFactory = context.getServiceRegistry().getService(RegionFactory.class);
        return (regionFactory instanceof NoCachingRegionFactory) ? new DisabledCaching(context.getSessionFactory()) : new EnabledCaching(context.getSessionFactory());
    }
    
    @Override
    public Class<CacheImplementor> getServiceInitiated() {
        return CacheImplementor.class;
    }
    
    static {
        INSTANCE = new CacheInitiator();
    }
}

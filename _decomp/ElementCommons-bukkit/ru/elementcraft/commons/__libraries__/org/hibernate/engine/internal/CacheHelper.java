// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.SharedSessionContract;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.MutableCacheKeyBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.HibernateMonitoringEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionEventListenerManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.Region;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.CachedDomainDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;

public final class CacheHelper
{
    private CacheHelper() {
    }
    
    public static Object fromSharedCache(final SharedSessionContractImplementor session, final Object cacheKey, final EntityPersister persister, final CachedDomainDataAccess cacheAccess) {
        return fromSharedCache(session, cacheKey, persister, false, cacheAccess);
    }
    
    public static Object fromSharedCache(final SharedSessionContractImplementor session, final Object cacheKey, final EntityPersister persister, final boolean isNaturalKey, final CachedDomainDataAccess cacheAccess) {
        final SessionEventListenerManager eventListenerManager = session.getEventListenerManager();
        Object cachedValue = null;
        eventListenerManager.cacheGetStart();
        final EventManager eventManager = session.getEventManager();
        final HibernateMonitoringEvent cacheGetEvent = eventManager.beginCacheGetEvent();
        try {
            cachedValue = cacheAccess.get(session, cacheKey);
        }
        finally {
            eventManager.completeCacheGetEvent(cacheGetEvent, session, cacheAccess.getRegion(), persister, isNaturalKey, cachedValue != null);
            eventListenerManager.cacheGetEnd(cachedValue != null);
        }
        return cachedValue;
    }
    
    public static Object fromSharedCache(final SharedSessionContractImplementor session, final Object cacheKey, final CollectionPersister persister, final CachedDomainDataAccess cacheAccess) {
        final SessionEventListenerManager eventListenerManager = session.getEventListenerManager();
        Object cachedValue = null;
        eventListenerManager.cacheGetStart();
        final EventManager eventManager = session.getEventManager();
        final HibernateMonitoringEvent cacheGetEvent = eventManager.beginCacheGetEvent();
        try {
            cachedValue = cacheAccess.get(session, cacheKey);
        }
        finally {
            eventManager.completeCacheGetEvent(cacheGetEvent, session, cacheAccess.getRegion(), persister, cachedValue != null);
            eventListenerManager.cacheGetEnd(cachedValue != null);
        }
        return cachedValue;
    }
    
    public static void addBasicValueToCacheKey(final MutableCacheKeyBuilder cacheKey, final Object value, final JdbcMapping jdbcMapping, final SharedSessionContractImplementor session) {
        final BasicValueConverter converter = jdbcMapping.getValueConverter();
        JavaType javaType;
        Object convertedValue;
        if (converter == null) {
            javaType = jdbcMapping.getJavaTypeDescriptor();
            convertedValue = value;
        }
        else {
            javaType = converter.getRelationalJavaType();
            convertedValue = converter.toRelationalValue(value);
        }
        if (convertedValue == null) {
            cacheKey.addValue(null);
            cacheKey.addHashCode(0);
        }
        else {
            cacheKey.addValue(javaType.getMutabilityPlan().disassemble(convertedValue, session));
            cacheKey.addHashCode(javaType.extractHashCode(convertedValue));
        }
    }
}

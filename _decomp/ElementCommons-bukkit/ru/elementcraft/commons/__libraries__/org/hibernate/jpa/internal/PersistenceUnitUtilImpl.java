// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.Hibernate;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.LazyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.ManagedTypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.spi.LoadState;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal.util.PersistenceUtilHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.PersistenceUnitUtil;

public class PersistenceUnitUtilImpl implements PersistenceUnitUtil, Serializable
{
    private static final Logger log;
    private final SessionFactoryImplementor sessionFactory;
    private final transient PersistenceUtilHelper.MetadataCache cache;
    
    public PersistenceUnitUtilImpl(final SessionFactoryImplementor sessionFactory) {
        this.cache = new PersistenceUtilHelper.MetadataCache();
        this.sessionFactory = sessionFactory;
    }
    
    @Override
    public boolean isLoaded(final Object entity, final String attributeName) {
        PersistenceUnitUtilImpl.log.debug("PersistenceUnitUtil#isLoaded is not always accurate; consider using EntityManager#contains instead");
        switch (PersistenceUtilHelper.isLoadedWithoutReference(entity, attributeName, this.cache)) {
            case LOADED: {
                return true;
            }
            case NOT_LOADED: {
                return false;
            }
            default: {
                return PersistenceUtilHelper.isLoadedWithReference(entity, attributeName, this.cache) != LoadState.NOT_LOADED;
            }
        }
    }
    
    @Override
    public boolean isLoaded(final Object entity) {
        PersistenceUnitUtilImpl.log.debug("PersistenceUnitUtil#isLoaded is not always accurate; consider using EntityManager#contains instead");
        return PersistenceUtilHelper.getLoadState(entity) != LoadState.NOT_LOADED;
    }
    
    @Override
    public Object getIdentifier(final Object entity) {
        if (entity == null) {
            throw new IllegalArgumentException("Passed entity cannot be null");
        }
        final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(entity);
        if (lazyInitializer != null) {
            return lazyInitializer.getInternalIdentifier();
        }
        if (!ManagedTypeHelper.isManagedEntity(entity)) {
            PersistenceUnitUtilImpl.log.debug("ru.elementcraft.commons.__libraries__.jakarta.persistence.PersistenceUnitUtil.getIdentifier is only intended to work with enhanced entities (although Hibernate also adapts this support to its proxies); however the passed entity was not enhanced (nor a proxy).. may not be able to read identifier");
            return this.getIdentifierFromPersister(entity);
        }
        final EntityEntry entityEntry = ManagedTypeHelper.asManagedEntity(entity).$$_hibernate_getEntityEntry();
        if (entityEntry != null) {
            return entityEntry.getId();
        }
        PersistenceUnitUtilImpl.log.debug("ru.elementcraft.commons.__libraries__.jakarta.persistence.PersistenceUnitUtil.getIdentifier may not be able to read identifier of a detached entity");
        return this.getIdentifierFromPersister(entity);
    }
    
    private Object getIdentifierFromPersister(final Object entity) {
        final Class<?> entityClass = Hibernate.getClass(entity);
        EntityPersister persister;
        try {
            persister = this.sessionFactory.getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(entityClass);
            if (persister == null) {
                throw new IllegalArgumentException(entityClass.getName() + " is not an entity");
            }
        }
        catch (final MappingException ex) {
            throw new IllegalArgumentException(entityClass.getName() + " is not an entity", (Throwable)ex);
        }
        return persister.getIdentifier(entity, (SharedSessionContractImplementor)null);
    }
    
    static {
        log = Logger.getLogger(PersistenceUnitUtilImpl.class);
    }
}

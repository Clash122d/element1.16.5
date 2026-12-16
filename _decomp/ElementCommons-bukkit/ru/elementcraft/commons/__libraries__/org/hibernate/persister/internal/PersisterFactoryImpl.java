// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.CollectionDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.spi.PersisterCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.DeprecationLogger;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.NaturalIdDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.EntityDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.spi.PersisterClassResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryAwareService;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.spi.PersisterFactory;

public final class PersisterFactoryImpl implements PersisterFactory, ServiceRegistryAwareService
{
    public static final Class<?>[] ENTITY_PERSISTER_CONSTRUCTOR_ARGS;
    public static final Class<?>[] COLLECTION_PERSISTER_CONSTRUCTOR_ARGS;
    private PersisterClassResolver persisterClassResolver;
    @Deprecated(since = "6.0")
    private static final Class<?>[] LEGACY_ENTITY_PERSISTER_CONSTRUCTOR_ARGS;
    @Deprecated(since = "6.0")
    private static final Class<?>[] LEGACY_COLLECTION_PERSISTER_CONSTRUCTOR_ARGS;
    
    @Override
    public void injectServices(final ServiceRegistryImplementor serviceRegistry) {
        this.persisterClassResolver = serviceRegistry.getService(PersisterClassResolver.class);
    }
    
    @Override
    public EntityPersister createEntityPersister(final PersistentClass entityBinding, final EntityDataAccess entityCacheAccessStrategy, final NaturalIdDataAccess naturalIdCacheAccessStrategy, final RuntimeModelCreationContext creationContext) {
        Class<? extends EntityPersister> persisterClass = entityBinding.getEntityPersisterClass();
        if (persisterClass == null) {
            persisterClass = this.persisterClassResolver.getEntityPersisterClass(entityBinding);
        }
        return this.createEntityPersister(persisterClass, entityBinding, entityCacheAccessStrategy, naturalIdCacheAccessStrategy, creationContext);
    }
    
    private EntityPersister createEntityPersister(final Class<? extends EntityPersister> persisterClass, final PersistentClass entityBinding, final EntityDataAccess entityCacheAccessStrategy, final NaturalIdDataAccess naturalIdCacheAccessStrategy, final RuntimeModelCreationContext creationContext) {
        final Constructor<? extends EntityPersister> constructor = this.resolveEntityPersisterConstructor(persisterClass);
        try {
            return (EntityPersister)constructor.newInstance(entityBinding, entityCacheAccessStrategy, naturalIdCacheAccessStrategy, creationContext);
        }
        catch (final MappingException e) {
            throw e;
        }
        catch (final InvocationTargetException e2) {
            final Throwable target = e2.getTargetException();
            if (target instanceof HibernateException) {
                throw (HibernateException)target;
            }
            throw new MappingException("Could not instantiate persister " + persisterClass.getName(), target);
        }
        catch (final Exception e3) {
            throw new MappingException("Could not instantiate persister " + persisterClass.getName(), (Throwable)e3);
        }
    }
    
    private Constructor<? extends EntityPersister> resolveEntityPersisterConstructor(final Class<? extends EntityPersister> persisterClass) {
        try {
            return persisterClass.getConstructor(PersisterFactoryImpl.ENTITY_PERSISTER_CONSTRUCTOR_ARGS);
        }
        catch (final NoSuchMethodException noConstructorException) {
            try {
                final Constructor<? extends EntityPersister> constructor = persisterClass.getConstructor(PersisterFactoryImpl.LEGACY_ENTITY_PERSISTER_CONSTRUCTOR_ARGS);
                DeprecationLogger.DEPRECATION_LOGGER.debugf("EntityPersister implementation defined constructor using legacy signature using `%s`; use `%s` instead", PersisterCreationContext.class.getName(), RuntimeModelCreationContext.class.getName());
                return constructor;
            }
            catch (final NoSuchMethodException ex) {
                throw new MappingException("Could not find appropriate constructor for " + persisterClass.getName(), (Throwable)noConstructorException);
            }
        }
    }
    
    @Override
    public CollectionPersister createCollectionPersister(final Collection collectionBinding, final CollectionDataAccess cacheAccessStrategy, final RuntimeModelCreationContext creationContext) {
        Class<? extends CollectionPersister> persisterClass = collectionBinding.getCollectionPersisterClass();
        if (persisterClass == null) {
            persisterClass = this.persisterClassResolver.getCollectionPersisterClass(collectionBinding);
        }
        return this.createCollectionPersister(persisterClass, collectionBinding, cacheAccessStrategy, creationContext);
    }
    
    private CollectionPersister createCollectionPersister(final Class<? extends CollectionPersister> persisterClass, final Collection collectionBinding, final CollectionDataAccess cacheAccessStrategy, final PersisterCreationContext creationContext) {
        final Constructor<? extends CollectionPersister> constructor = this.resolveCollectionPersisterConstructor(persisterClass);
        try {
            return (CollectionPersister)constructor.newInstance(collectionBinding, cacheAccessStrategy, creationContext);
        }
        catch (final MappingException e) {
            throw e;
        }
        catch (final InvocationTargetException e2) {
            final Throwable target = e2.getTargetException();
            if (target instanceof HibernateException) {
                throw (HibernateException)target;
            }
            throw new MappingException(String.format("Could not instantiate collection persister implementor `%s` for collection-role `%s`", persisterClass.getName(), collectionBinding.getRole()), target);
        }
        catch (final Exception e3) {
            throw new MappingException("Could not instantiate collection persister " + persisterClass.getName(), (Throwable)e3);
        }
    }
    
    private Constructor<? extends CollectionPersister> resolveCollectionPersisterConstructor(final Class<? extends CollectionPersister> persisterClass) {
        try {
            return persisterClass.getConstructor(PersisterFactoryImpl.COLLECTION_PERSISTER_CONSTRUCTOR_ARGS);
        }
        catch (final NoSuchMethodException noConstructorException) {
            try {
                final Constructor<? extends CollectionPersister> constructor = persisterClass.getConstructor(PersisterFactoryImpl.LEGACY_COLLECTION_PERSISTER_CONSTRUCTOR_ARGS);
                DeprecationLogger.DEPRECATION_LOGGER.debugf("CollectionPersister implementation defined constructor using legacy signature using `%s`; use `%s` instead", PersisterCreationContext.class.getName(), RuntimeModelCreationContext.class.getName());
                return constructor;
            }
            catch (final NoSuchMethodException ex) {
                throw new MappingException("Could not find appropriate constructor for " + persisterClass.getName(), (Throwable)noConstructorException);
            }
        }
    }
    
    @Override
    public EntityPersister createEntityPersister(final PersistentClass entityBinding, final EntityDataAccess entityCacheAccessStrategy, final NaturalIdDataAccess naturalIdCacheAccessStrategy, final PersisterCreationContext creationContext) {
        DeprecationLogger.DEPRECATION_LOGGER.debugf("Encountered use of deprecated `PersisterFactory#createEntityPersister` form accepting `%s`; use form accepting `%s` instead", PersisterCreationContext.class.getName(), RuntimeModelCreationContext.class.getName());
        return this.createEntityPersister(entityBinding, entityCacheAccessStrategy, naturalIdCacheAccessStrategy, (RuntimeModelCreationContext)creationContext);
    }
    
    @Override
    public CollectionPersister createCollectionPersister(final Collection collectionBinding, final CollectionDataAccess cacheAccessStrategy, final PersisterCreationContext creationContext) throws HibernateException {
        DeprecationLogger.DEPRECATION_LOGGER.debugf("Encountered use of deprecated `PersisterFactory#createCollectionPersister` form accepting `%s`; use form accepting `%s` instead", PersisterCreationContext.class.getName(), RuntimeModelCreationContext.class.getName());
        return this.createCollectionPersister(collectionBinding, cacheAccessStrategy, (RuntimeModelCreationContext)creationContext);
    }
    
    static {
        ENTITY_PERSISTER_CONSTRUCTOR_ARGS = new Class[] { PersistentClass.class, EntityDataAccess.class, NaturalIdDataAccess.class, RuntimeModelCreationContext.class };
        COLLECTION_PERSISTER_CONSTRUCTOR_ARGS = new Class[] { Collection.class, CollectionDataAccess.class, RuntimeModelCreationContext.class };
        LEGACY_ENTITY_PERSISTER_CONSTRUCTOR_ARGS = new Class[] { PersistentClass.class, EntityDataAccess.class, NaturalIdDataAccess.class, PersisterCreationContext.class };
        LEGACY_COLLECTION_PERSISTER_CONSTRUCTOR_ARGS = new Class[] { Collection.class, CollectionDataAccess.class, PersisterCreationContext.class };
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.CollectionDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.NaturalIdDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.EntityDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;

public interface PersisterFactory extends Service
{
    default EntityPersister createEntityPersister(final PersistentClass entityBinding, final EntityDataAccess entityCacheAccessStrategy, final NaturalIdDataAccess naturalIdCacheAccessStrategy, final RuntimeModelCreationContext creationContext) {
        return this.createEntityPersister(entityBinding, entityCacheAccessStrategy, naturalIdCacheAccessStrategy, (PersisterCreationContext)creationContext);
    }
    
    default CollectionPersister createCollectionPersister(final Collection collectionBinding, final CollectionDataAccess cacheAccessStrategy, final RuntimeModelCreationContext creationContext) {
        return this.createCollectionPersister(collectionBinding, cacheAccessStrategy, (PersisterCreationContext)creationContext);
    }
    
    @Deprecated(since = "6.0")
    EntityPersister createEntityPersister(final PersistentClass p0, final EntityDataAccess p1, final NaturalIdDataAccess p2, final PersisterCreationContext p3) throws HibernateException;
    
    @Deprecated(since = "6.0")
    CollectionPersister createCollectionPersister(final Collection p0, final CollectionDataAccess p1, final PersisterCreationContext p2);
}

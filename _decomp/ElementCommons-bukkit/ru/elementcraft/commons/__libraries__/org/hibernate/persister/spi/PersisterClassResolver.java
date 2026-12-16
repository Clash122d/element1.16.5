// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;

public interface PersisterClassResolver extends Service
{
    Class<? extends EntityPersister> getEntityPersisterClass(final PersistentClass p0);
    
    Class<? extends CollectionPersister> getCollectionPersisterClass(final Collection p0);
}

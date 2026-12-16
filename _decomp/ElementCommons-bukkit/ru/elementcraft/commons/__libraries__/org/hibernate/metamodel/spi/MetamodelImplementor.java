// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi;

import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.EntityNameResolver;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.Metamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.MappingMetamodel;

@Deprecated(since = "6.0")
public interface MetamodelImplementor extends MappingMetamodel, Metamodel
{
    @Deprecated(since = "6.0")
    Collection<EntityNameResolver> getEntityNameResolvers();
    
    @Deprecated(since = "6.0")
    default EntityPersister entityPersister(final Class<?> entityClass) {
        return this.getEntityDescriptor(entityClass);
    }
    
    @Deprecated(since = "6.0")
    default EntityPersister entityPersister(final String entityName) {
        return this.getEntityDescriptor(entityName);
    }
    
    @Deprecated(since = "6.0")
    Map<String, EntityPersister> entityPersisters();
    
    @Deprecated(since = "6.0")
    default CollectionPersister collectionPersister(final String role) {
        return this.getCollectionDescriptor(role);
    }
    
    @Deprecated(since = "6.0")
    Map<String, CollectionPersister> collectionPersisters();
    
    @Deprecated(since = "6.0")
    Set<String> getCollectionRolesByEntityParticipant(final String p0);
    
    String[] getAllEntityNames();
    
    String[] getAllCollectionRoles();
    
    void close();
}

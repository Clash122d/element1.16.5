// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.MutableCacheKeyBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.NotFoundAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityValuedFetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;

public interface EntityCollectionPart extends CollectionPart, EntityValuedFetchable
{
    Cardinality getCardinality();
    
    NotFoundAction getNotFoundAction();
    
    EntityMappingType getAssociatedEntityMappingType();
    
    default String getFetchableName() {
        return this.getPartName();
    }
    
    default EntityMappingType getPartMappingType() {
        return this.getAssociatedEntityMappingType();
    }
    
    default EntityMappingType getEntityMappingType() {
        return this.getAssociatedEntityMappingType();
    }
    
    default JavaType<?> getJavaType() {
        return this.getAssociatedEntityMappingType().getJavaType();
    }
    
    default JavaType<?> getExpressibleJavaType() {
        return this.getJavaType();
    }
    
    default int getJdbcTypeCount() {
        return super.getJdbcTypeCount();
    }
    
    default void addToCacheKey(final MutableCacheKeyBuilder cacheKey, final Object value, final SharedSessionContractImplementor session) {
        super.addToCacheKey(cacheKey, value, session);
    }
    
    @Internal
    boolean finishInitialization(final CollectionPersister p0, final Collection p1, final String p2, final MappingModelCreationProcess p3);
    
    public enum Cardinality
    {
        ONE_TO_MANY, 
        MANY_TO_MANY;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.NaturalIdDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.NaturalIdMapping;

public abstract class AbstractNaturalIdMapping implements NaturalIdMapping
{
    private final EntityMappingType declaringType;
    private final boolean mutable;
    private final NaturalIdDataAccess cachesAccess;
    private final NavigableRole role;
    
    public AbstractNaturalIdMapping(final EntityMappingType declaringType, final boolean mutable) {
        this.declaringType = declaringType;
        this.mutable = mutable;
        this.cachesAccess = declaringType.getEntityPersister().getNaturalIdCacheAccessStrategy();
        this.role = declaringType.getNavigableRole().append("{natural-id}");
    }
    
    public EntityMappingType getDeclaringType() {
        return this.declaringType;
    }
    
    @Override
    public NavigableRole getNavigableRole() {
        return this.role;
    }
    
    @Override
    public boolean isMutable() {
        return this.mutable;
    }
    
    @Override
    public NaturalIdDataAccess getCacheAccess() {
        return this.cachesAccess;
    }
    
    @Override
    public EntityMappingType findContainingEntityMapping() {
        return this.declaringType;
    }
}

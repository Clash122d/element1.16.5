// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;

public class EntityDiscriminatorSqmPathSource<D> extends AbstractDiscriminatorSqmPathSource<D>
{
    private final EntityDomainType<?> entityDomainType;
    private final EntityMappingType entityMapping;
    
    public EntityDiscriminatorSqmPathSource(final DomainType<D> discriminatorValueType, final EntityDomainType<?> entityDomainType, final EntityMappingType entityMapping) {
        super(discriminatorValueType);
        this.entityDomainType = entityDomainType;
        this.entityMapping = entityMapping;
    }
    
    public EntityDomainType<?> getEntityDomainType() {
        return this.entityDomainType;
    }
    
    public EntityMappingType getEntityMapping() {
        return this.entityMapping;
    }
    
    @Override
    public SqmPath<D> createSqmPath(final SqmPath<?> lhs, final SqmPathSource<?> intermediatePathSource) {
        return new EntityDiscriminatorSqmPath<D>(PathHelper.append(lhs, this, intermediatePathSource), this.pathModel, lhs, this.entityDomainType, this.entityMapping, lhs.nodeBuilder());
    }
}

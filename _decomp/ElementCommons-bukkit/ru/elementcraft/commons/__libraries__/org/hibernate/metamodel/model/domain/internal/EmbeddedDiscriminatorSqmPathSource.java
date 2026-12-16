// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EmbeddableDomainType;

public class EmbeddedDiscriminatorSqmPathSource<D> extends AbstractDiscriminatorSqmPathSource<D>
{
    private final EmbeddableDomainType<?> embeddableDomainType;
    
    public EmbeddedDiscriminatorSqmPathSource(final DomainType<D> discriminatorType, final EmbeddableDomainType<?> embeddableDomainType) {
        super(discriminatorType);
        this.embeddableDomainType = embeddableDomainType;
    }
    
    @Override
    public SqmPath<D> createSqmPath(final SqmPath<?> lhs, final SqmPathSource<?> intermediatePathSource) {
        return new EmbeddedDiscriminatorSqmPath<D>(PathHelper.append(lhs, this, intermediatePathSource), this.pathModel, lhs, this.embeddableDomainType, lhs.nodeBuilder());
    }
}

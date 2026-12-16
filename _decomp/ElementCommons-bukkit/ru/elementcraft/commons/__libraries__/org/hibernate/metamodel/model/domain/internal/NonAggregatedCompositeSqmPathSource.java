// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.NonAggregatedCompositeSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;

public class NonAggregatedCompositeSqmPathSource<J> extends AbstractSqmPathSource<J> implements CompositeSqmPathSource<J>
{
    public NonAggregatedCompositeSqmPathSource(final String localName, final SqmPathSource<J> pathModel, final Bindable.BindableType bindableType, final ManagedDomainType<J> container) {
        super(localName, pathModel, container, bindableType);
    }
    
    @Override
    public ManagedDomainType<J> getSqmPathType() {
        return (ManagedDomainType)super.getSqmPathType();
    }
    
    @Override
    public SqmPathSource<?> findSubPathSource(final String name) {
        return (SqmPathSource)this.getSqmPathType().findAttribute(name);
    }
    
    @Override
    public SqmPath<J> createSqmPath(final SqmPath<?> lhs, final SqmPathSource<?> intermediatePathSource) {
        return new NonAggregatedCompositeSimplePath<J>(PathHelper.append(lhs, this, intermediatePathSource), this.pathModel, lhs, lhs.nodeBuilder());
    }
}

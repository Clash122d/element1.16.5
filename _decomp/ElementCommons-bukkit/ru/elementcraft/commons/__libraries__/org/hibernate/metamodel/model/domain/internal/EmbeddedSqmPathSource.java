// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmEmbeddedValuedSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmJoinable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EmbeddableDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;

public class EmbeddedSqmPathSource<J> extends AbstractSqmPathSource<J> implements CompositeSqmPathSource<J>
{
    private final boolean isGeneric;
    
    public EmbeddedSqmPathSource(final String localPathName, final SqmPathSource<J> pathModel, final EmbeddableDomainType<J> domainType, final Bindable.BindableType jpaBindableType, final boolean isGeneric) {
        super(localPathName, pathModel, domainType, jpaBindableType);
        this.isGeneric = isGeneric;
    }
    
    @Override
    public EmbeddableDomainType<J> getSqmPathType() {
        return (EmbeddableDomainType)super.getSqmPathType();
    }
    
    @Override
    public SqmPathSource<?> findSubPathSource(final String name) {
        final SqmPathSource<?> subPathSource = this.getSqmPathType().findSubPathSource(name);
        if (subPathSource != null) {
            return subPathSource;
        }
        return null;
    }
    
    @Override
    public boolean isGeneric() {
        return this.isGeneric;
    }
    
    @Override
    public SqmPath<J> createSqmPath(final SqmPath<?> lhs, final SqmPathSource<?> intermediatePathSource) {
        return new SqmEmbeddedValuedSimplePath<J>((this.pathModel instanceof SqmJoinable) ? ((SqmJoinable)this.pathModel).createNavigablePath(lhs, null) : PathHelper.append(lhs, this, intermediatePathSource), this.pathModel, lhs, lhs.nodeBuilder());
    }
}

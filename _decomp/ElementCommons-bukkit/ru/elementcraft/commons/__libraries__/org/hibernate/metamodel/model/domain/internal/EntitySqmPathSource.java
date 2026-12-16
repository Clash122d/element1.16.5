// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPluralPartJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmEntityValuedSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.spi.JpaMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmJoinable;

public class EntitySqmPathSource<J> extends AbstractSqmPathSource<J> implements SqmJoinable<Object, J>
{
    private final boolean isGeneric;
    
    public EntitySqmPathSource(final String localPathName, final SqmPathSource<J> pathModel, final EntityDomainType<J> domainType, final Bindable.BindableType jpaBindableType, final boolean isGeneric) {
        super(localPathName, pathModel, domainType, jpaBindableType);
        this.isGeneric = isGeneric;
    }
    
    @Override
    public EntityDomainType<J> getSqmPathType() {
        return (EntityDomainType)super.getSqmPathType();
    }
    
    @Override
    public SqmPathSource<?> findSubPathSource(final String name) {
        return this.getSqmPathType().findSubPathSource(name);
    }
    
    @Override
    public SqmPathSource<?> findSubPathSource(final String name, final JpaMetamodelImplementor metamodel) {
        return this.getSqmPathType().findSubPathSource(name, metamodel);
    }
    
    @Override
    public boolean isGeneric() {
        return this.isGeneric;
    }
    
    @Override
    public SqmPath<J> createSqmPath(final SqmPath<?> lhs, final SqmPathSource<?> intermediatePathSource) {
        return new SqmEntityValuedSimplePath<J>(PathHelper.append(lhs, this, intermediatePathSource), this.pathModel, lhs, lhs.nodeBuilder());
    }
    
    @Override
    public SqmPluralPartJoin<Object, J> createSqmJoin(final SqmFrom<?, Object> lhs, final SqmJoinType joinType, final String alias, final boolean fetched, final SqmCreationState creationState) {
        return new SqmPluralPartJoin<Object, J>(lhs, this.pathModel, alias, joinType, creationState.getCreationContext().getNodeBuilder());
    }
    
    @Override
    public String getName() {
        return this.getPathName();
    }
}

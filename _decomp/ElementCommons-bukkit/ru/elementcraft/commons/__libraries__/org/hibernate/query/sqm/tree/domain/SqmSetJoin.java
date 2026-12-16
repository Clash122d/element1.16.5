// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.SetJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.SetAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPluralJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.PluralAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Join;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Attribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaFetch;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaJoinedFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationProcessingState;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.JoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmAttributeJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.TreatableDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPredicate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PluralPersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.SetPersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSetJoin;
import java.util.Set;

public class SqmSetJoin<O, E> extends AbstractSqmPluralJoin<O, Set<E>, E> implements JpaSetJoin<O, E>
{
    public SqmSetJoin(final SqmFrom<?, O> lhs, final SetPersistentAttribute<O, E> pluralValuedNavigable, final String alias, final SqmJoinType sqmJoinType, final boolean fetched, final NodeBuilder nodeBuilder) {
        super(lhs, (PluralPersistentAttribute<O, Object, Object>)pluralValuedNavigable, alias, sqmJoinType, fetched, nodeBuilder);
    }
    
    protected SqmSetJoin(final SqmFrom<?, O> lhs, final NavigablePath navigablePath, final SetPersistentAttribute<O, E> pluralValuedNavigable, final String alias, final SqmJoinType joinType, final boolean fetched, final NodeBuilder nodeBuilder) {
        super(lhs, navigablePath, (PluralPersistentAttribute<O, Object, Object>)pluralValuedNavigable, alias, joinType, fetched, nodeBuilder);
    }
    
    @Override
    public SqmSetJoin<O, E> copy(final SqmCopyContext context) {
        final SqmSetJoin<O, E> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmFrom<?, O> lhsCopy = (SqmFrom<?, O>)this.getLhs().copy(context);
        final SqmSetJoin<O, E> path = context.registerCopy(this, new SqmSetJoin((SqmFrom<?, Object>)lhsCopy, this.getNavigablePathCopy(lhsCopy), this.getModel(), this.getExplicitAlias(), this.getSqmJoinType(), context.copyFetchedFlag() && this.isFetched(), this.nodeBuilder()));
        this.copyTo(path, context);
        return path;
    }
    
    @Override
    public SetPersistentAttribute<O, E> getModel() {
        return (SetPersistentAttribute)super.getNodeType();
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitSetJoin(this);
    }
    
    @Override
    public SetPersistentAttribute<O, E> getAttribute() {
        return this.getModel();
    }
    
    @Override
    public SqmSetJoin<O, E> on(final JpaExpression<Boolean> restriction) {
        return (SqmSetJoin)super.on(restriction);
    }
    
    @Override
    public SqmSetJoin<O, E> on(final Expression<Boolean> restriction) {
        return (SqmSetJoin)super.on(restriction);
    }
    
    @Override
    public SqmSetJoin<O, E> on(final JpaPredicate... restrictions) {
        return (SqmSetJoin)super.on(restrictions);
    }
    
    @Override
    public SqmSetJoin<O, E> on(final Predicate... restrictions) {
        return (SqmSetJoin)super.on(restrictions);
    }
    
    @Override
    public SqmCorrelatedSetJoin<O, E> createCorrelation() {
        return new SqmCorrelatedSetJoin<O, E>(this);
    }
    
    @Override
    public <S extends E> SqmTreatedSetJoin<O, E, S> treatAs(final Class<S> treatJavaType) {
        return this.treatAs(treatJavaType, null);
    }
    
    @Override
    public <S extends E> SqmTreatedSetJoin<O, E, S> treatAs(final EntityDomainType<S> treatTarget) {
        return this.treatAs(treatTarget, null);
    }
    
    @Override
    public <S extends E> SqmTreatedSetJoin<O, E, S> treatAs(final Class<S> treatJavaType, final String alias) {
        return this.treatAs(treatJavaType, alias, false);
    }
    
    @Override
    public <S extends E> SqmTreatedSetJoin<O, E, S> treatAs(final EntityDomainType<S> treatTarget, final String alias) {
        return this.treatAs(treatTarget, alias, false);
    }
    
    @Override
    public <S extends E> SqmTreatedSetJoin<O, E, S> treatAs(final Class<S> treatJavaType, final String alias, final boolean fetch) {
        final ManagedDomainType<S> treatTarget = this.nodeBuilder().getDomainModel().managedType(treatJavaType);
        final SqmTreatedSetJoin<O, E, S> treat = this.findTreat(treatTarget, alias);
        if (treat != null) {
            return treat;
        }
        if (treatTarget instanceof TreatableDomainType) {
            return this.addTreat(new SqmTreatedSetJoin<O, E, S>(this, (TreatableDomainType)treatTarget, alias, fetch));
        }
        throw new IllegalArgumentException("Not a treatable type: " + treatJavaType.getName());
    }
    
    @Override
    public <S extends E> SqmTreatedSetJoin<O, E, S> treatAs(final EntityDomainType<S> treatTarget, final String alias, final boolean fetch) {
        final SqmTreatedSetJoin<O, E, S> treat = this.findTreat(treatTarget, alias);
        if (treat == null) {
            return this.addTreat(new SqmTreatedSetJoin<O, E, S>(this, treatTarget, alias, fetch));
        }
        return treat;
    }
    
    @Override
    public <X, Y> SqmAttributeJoin<X, Y> fetch(final String attributeName) {
        return this.fetch(attributeName, JoinType.INNER);
    }
    
    @Override
    public SqmAttributeJoin<O, E> makeCopy(final SqmCreationProcessingState creationProcessingState) {
        return (SqmAttributeJoin<O, E>)new SqmSetJoin(creationProcessingState.getPathRegistry().findFromByPath(this.getLhs().getNavigablePath()), this.getModel(), this.getExplicitAlias(), this.getSqmJoinType(), this.isFetched(), this.nodeBuilder());
    }
}

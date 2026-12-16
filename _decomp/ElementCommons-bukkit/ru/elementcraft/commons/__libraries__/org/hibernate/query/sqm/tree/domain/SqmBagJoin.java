// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CollectionJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.CollectionAttribute;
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
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaJoinedFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmAttributeJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationProcessingState;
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
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.BagPersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCollectionJoin;
import java.util.Collection;

public class SqmBagJoin<O, E> extends AbstractSqmPluralJoin<O, Collection<E>, E> implements JpaCollectionJoin<O, E>
{
    public SqmBagJoin(final SqmFrom<?, O> lhs, final BagPersistentAttribute<O, E> attribute, final String alias, final SqmJoinType sqmJoinType, final boolean fetched, final NodeBuilder nodeBuilder) {
        super(lhs, (PluralPersistentAttribute<O, Object, Object>)attribute, alias, sqmJoinType, fetched, nodeBuilder);
    }
    
    protected SqmBagJoin(final SqmFrom<?, O> lhs, final NavigablePath navigablePath, final BagPersistentAttribute<O, E> attribute, final String alias, final SqmJoinType joinType, final boolean fetched, final NodeBuilder nodeBuilder) {
        super(lhs, navigablePath, (PluralPersistentAttribute<O, Object, Object>)attribute, alias, joinType, fetched, nodeBuilder);
    }
    
    @Override
    public SqmBagJoin<O, E> copy(final SqmCopyContext context) {
        final SqmBagJoin<O, E> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmFrom<?, O> lhsCopy = (SqmFrom<?, O>)this.getLhs().copy(context);
        final SqmBagJoin<O, E> path = context.registerCopy(this, new SqmBagJoin((SqmFrom<?, Object>)lhsCopy, this.getNavigablePathCopy(lhsCopy), this.getAttribute(), this.getExplicitAlias(), this.getSqmJoinType(), context.copyFetchedFlag() && this.isFetched(), this.nodeBuilder()));
        this.copyTo(path, context);
        return path;
    }
    
    @Override
    public BagPersistentAttribute<O, E> getModel() {
        return (BagPersistentAttribute)super.getModel();
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitBagJoin(this);
    }
    
    @Override
    public BagPersistentAttribute<O, E> getAttribute() {
        return this.getModel();
    }
    
    @Override
    public SqmBagJoin<O, E> on(final JpaExpression<Boolean> restriction) {
        return (SqmBagJoin)super.on(restriction);
    }
    
    @Override
    public SqmBagJoin<O, E> on(final Expression<Boolean> restriction) {
        return (SqmBagJoin)super.on(restriction);
    }
    
    @Override
    public SqmBagJoin<O, E> on(final JpaPredicate... restrictions) {
        return (SqmBagJoin)super.on(restrictions);
    }
    
    @Override
    public SqmBagJoin<O, E> on(final Predicate... restrictions) {
        return (SqmBagJoin)super.on(restrictions);
    }
    
    @Override
    public SqmCorrelatedBagJoin<O, E> createCorrelation() {
        return new SqmCorrelatedBagJoin<O, E>(this);
    }
    
    @Override
    public <S extends E> SqmTreatedBagJoin<O, E, S> treatAs(final Class<S> treatJavaType) {
        return this.treatAs(treatJavaType, null);
    }
    
    @Override
    public <S extends E> SqmTreatedBagJoin<O, E, S> treatAs(final EntityDomainType<S> treatTarget) {
        return this.treatAs(treatTarget, null);
    }
    
    @Override
    public <S extends E> SqmTreatedBagJoin<O, E, S> treatAs(final Class<S> treatJavaType, final String alias) {
        return this.treatAs(treatJavaType, alias, false);
    }
    
    @Override
    public <S extends E> SqmTreatedBagJoin<O, E, S> treatAs(final EntityDomainType<S> treatTarget, final String alias) {
        return this.treatAs(treatTarget, alias, false);
    }
    
    @Override
    public <S extends E> SqmTreatedBagJoin<O, E, S> treatAs(final Class<S> treatJavaType, final String alias, final boolean fetch) {
        final ManagedDomainType<S> treatTarget = this.nodeBuilder().getDomainModel().managedType(treatJavaType);
        final SqmTreatedBagJoin<O, E, S> treat = this.findTreat(treatTarget, alias);
        if (treat != null) {
            return treat;
        }
        if (treatTarget instanceof TreatableDomainType) {
            return this.addTreat(new SqmTreatedBagJoin<O, E, S>(this, (TreatableDomainType)treatTarget, alias, fetch));
        }
        throw new IllegalArgumentException("Not a treatable type: " + treatJavaType.getName());
    }
    
    @Override
    public <S extends E> SqmTreatedBagJoin<O, E, S> treatAs(final EntityDomainType<S> treatTarget, final String alias, final boolean fetch) {
        final SqmTreatedBagJoin<O, E, S> treat = this.findTreat(treatTarget, alias);
        if (treat == null) {
            return this.addTreat(new SqmTreatedBagJoin<O, E, S>(this, treatTarget, alias, fetch));
        }
        return treat;
    }
    
    @Override
    public SqmAttributeJoin<O, E> makeCopy(final SqmCreationProcessingState creationProcessingState) {
        return (SqmAttributeJoin<O, E>)new SqmBagJoin(creationProcessingState.getPathRegistry().findFromByPath(this.getLhs().getNavigablePath()), this.getAttribute(), this.getExplicitAlias(), this.getSqmJoinType(), this.isFetched(), this.nodeBuilder());
    }
}

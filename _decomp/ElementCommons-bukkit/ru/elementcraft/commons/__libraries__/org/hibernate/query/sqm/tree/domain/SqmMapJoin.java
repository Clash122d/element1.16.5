// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.MapJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.MapAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Path;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPluralJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmAttributeJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.PluralAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Join;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Attribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaJoinedFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.TreatableDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaExpression;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PluralPersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.MapPersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaMapJoin;
import java.util.Map;

public class SqmMapJoin<O, K, V> extends AbstractSqmPluralJoin<O, Map<K, V>, V> implements JpaMapJoin<O, K, V>
{
    public SqmMapJoin(final SqmFrom<?, O> lhs, final MapPersistentAttribute<O, K, V> pluralValuedNavigable, final String alias, final SqmJoinType sqmJoinType, final boolean fetched, final NodeBuilder nodeBuilder) {
        super(lhs, pluralValuedNavigable, alias, sqmJoinType, fetched, nodeBuilder);
    }
    
    protected SqmMapJoin(final SqmFrom<?, O> lhs, final NavigablePath navigablePath, final MapPersistentAttribute<O, K, V> pluralValuedNavigable, final String alias, final SqmJoinType joinType, final boolean fetched, final NodeBuilder nodeBuilder) {
        super(lhs, navigablePath, pluralValuedNavigable, alias, joinType, fetched, nodeBuilder);
    }
    
    @Override
    public SqmMapJoin<O, K, V> copy(final SqmCopyContext context) {
        final SqmMapJoin<O, K, V> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmFrom<?, O> lhsCopy = (SqmFrom<?, O>)this.getLhs().copy(context);
        final SqmMapJoin<O, K, V> path = context.registerCopy(this, new SqmMapJoin((SqmFrom<?, Object>)lhsCopy, this.getNavigablePathCopy(lhsCopy), this.getAttribute(), this.getExplicitAlias(), this.getSqmJoinType(), context.copyFetchedFlag() && this.isFetched(), this.nodeBuilder()));
        this.copyTo(path, context);
        return path;
    }
    
    @Override
    public MapPersistentAttribute<O, K, V> getModel() {
        return (MapPersistentAttribute)super.getModel();
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitMapJoin(this);
    }
    
    @Override
    public MapPersistentAttribute<O, K, V> getAttribute() {
        return this.getModel();
    }
    
    @Override
    public SqmPath<K> key() {
        final SqmPathSource<K> keyPathSource = this.getAttribute().getKeyPathSource();
        return this.resolvePath(keyPathSource.getPathName(), keyPathSource);
    }
    
    @Override
    public SqmPath<V> value() {
        final SqmPathSource<V> elementPathSource = this.getAttribute().getElementPathSource();
        return this.resolvePath(elementPathSource.getPathName(), elementPathSource);
    }
    
    @Override
    public Expression<Map.Entry<K, V>> entry() {
        return new SqmMapEntryReference<K, V>(this, this.nodeBuilder());
    }
    
    @Override
    public SqmMapJoin<O, K, V> on(final JpaExpression<Boolean> restriction) {
        return (SqmMapJoin)super.on(restriction);
    }
    
    @Override
    public SqmMapJoin<O, K, V> on(final Expression<Boolean> restriction) {
        return (SqmMapJoin)super.on(restriction);
    }
    
    @Override
    public SqmMapJoin<O, K, V> on(final JpaPredicate... restrictions) {
        return (SqmMapJoin)super.on(restrictions);
    }
    
    @Override
    public SqmMapJoin<O, K, V> on(final Predicate... restrictions) {
        return (SqmMapJoin)super.on(restrictions);
    }
    
    @Override
    public SqmCorrelatedMapJoin<O, K, V> createCorrelation() {
        return new SqmCorrelatedMapJoin<O, K, V>(this);
    }
    
    @Override
    public <S extends V> SqmTreatedMapJoin<O, K, V, S> treatAs(final Class<S> treatJavaType) {
        return this.treatAs(treatJavaType, null);
    }
    
    @Override
    public <S extends V> SqmTreatedMapJoin<O, K, V, S> treatAs(final EntityDomainType<S> treatTarget) {
        return this.treatAs(treatTarget, null);
    }
    
    @Override
    public <S extends V> SqmTreatedMapJoin<O, K, V, S> treatAs(final Class<S> treatJavaType, final String alias) {
        return this.treatAs(treatJavaType, alias, false);
    }
    
    @Override
    public <S extends V> SqmTreatedMapJoin<O, K, V, S> treatAs(final EntityDomainType<S> treatTarget, final String alias) {
        return this.treatAs(treatTarget, alias, false);
    }
    
    @Override
    public <S extends V> SqmTreatedMapJoin<O, K, V, S> treatAs(final Class<S> treatJavaType, final String alias, final boolean fetch) {
        final ManagedDomainType<S> treatTarget = this.nodeBuilder().getDomainModel().managedType(treatJavaType);
        final SqmTreatedMapJoin<O, K, V, S> treat = this.findTreat(treatTarget, alias);
        if (treat != null) {
            return treat;
        }
        if (treatTarget instanceof TreatableDomainType) {
            return this.addTreat(new SqmTreatedMapJoin<O, K, V, S>(this, (TreatableDomainType)treatTarget, alias, fetch));
        }
        throw new IllegalArgumentException("Not a treatable type: " + treatJavaType.getName());
    }
    
    @Override
    public <S extends V> SqmTreatedMapJoin<O, K, V, S> treatAs(final EntityDomainType<S> treatTarget, final String alias, final boolean fetch) {
        final SqmTreatedMapJoin<O, K, V, S> treat = this.findTreat(treatTarget, alias);
        if (treat == null) {
            return this.addTreat(new SqmTreatedMapJoin<O, K, V, S>(this, treatTarget, alias, fetch));
        }
        return treat;
    }
    
    @Override
    public SqmMapJoin<O, K, V> makeCopy(final SqmCreationProcessingState creationProcessingState) {
        return new SqmMapJoin<O, K, V>(creationProcessingState.getPathRegistry().findFromByPath(this.getLhs().getNavigablePath()), this.getAttribute(), this.getExplicitAlias(), this.getSqmJoinType(), this.isFetched(), this.nodeBuilder());
    }
}

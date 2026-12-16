// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmCorrelation;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaJoinedFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmPathRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmCorrelatedEntityJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.PathException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmTreatedEntityJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPredicate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.SqmCreationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaEntityJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.AbstractSqmQualifiedJoin;

public class SqmEntityJoin<T> extends AbstractSqmQualifiedJoin<T, T> implements JpaEntityJoin<T>
{
    private final SqmRoot<?> sqmRoot;
    
    public SqmEntityJoin(final EntityDomainType<T> joinedEntityDescriptor, final String alias, final SqmJoinType joinType, final SqmRoot<?> sqmRoot) {
        this(SqmCreationHelper.buildRootNavigablePath(joinedEntityDescriptor.getHibernateEntityName(), alias), joinedEntityDescriptor, alias, joinType, sqmRoot);
    }
    
    protected SqmEntityJoin(final NavigablePath navigablePath, final EntityDomainType<T> joinedEntityDescriptor, final String alias, final SqmJoinType joinType, final SqmRoot<?> sqmRoot) {
        super(navigablePath, joinedEntityDescriptor, sqmRoot, alias, joinType, sqmRoot.nodeBuilder());
        this.sqmRoot = sqmRoot;
    }
    
    @Override
    public boolean isImplicitlySelectable() {
        return true;
    }
    
    @Override
    public SqmEntityJoin<T> copy(final SqmCopyContext context) {
        final SqmEntityJoin<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmEntityJoin<T> path = context.registerCopy(this, new SqmEntityJoin(this.getNavigablePath(), this.getReferencedPathSource(), this.getExplicitAlias(), this.getSqmJoinType(), this.getRoot().copy(context)));
        this.copyTo(path, context);
        return path;
    }
    
    public SqmRoot<?> getRoot() {
        return this.sqmRoot;
    }
    
    @Override
    public SqmRoot<?> findRoot() {
        return this.getRoot();
    }
    
    @Override
    public SqmPath<?> resolveIndexedAccess(final SqmExpression<?> selector, final boolean isTerminal, final SqmCreationState creationState) {
        return null;
    }
    
    @Override
    public EntityDomainType<T> getModel() {
        return (EntityDomainType)super.getModel();
    }
    
    @Override
    public SqmPath<?> getLhs() {
        return null;
    }
    
    @Override
    public EntityDomainType<T> getReferencedPathSource() {
        return (EntityDomainType)super.getReferencedPathSource();
    }
    
    public String getEntityName() {
        return this.getReferencedPathSource().getHibernateEntityName();
    }
    
    @Override
    public SqmEntityJoin<T> on(final JpaExpression<Boolean> restriction) {
        return (SqmEntityJoin)super.on(restriction);
    }
    
    @Override
    public SqmEntityJoin<T> on(final Expression<Boolean> restriction) {
        return (SqmEntityJoin)super.on(restriction);
    }
    
    @Override
    public SqmEntityJoin<T> on(final JpaPredicate... restrictions) {
        return (SqmEntityJoin)super.on(restrictions);
    }
    
    @Override
    public SqmEntityJoin<T> on(final Predicate... restrictions) {
        return (SqmEntityJoin)super.on(restrictions);
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitQualifiedEntityJoin(this);
    }
    
    @Override
    public <S extends T> SqmTreatedEntityJoin<T, S> treatAs(final Class<S> treatJavaType) throws PathException {
        return this.treatAs((EntityDomainType<S>)this.nodeBuilder().getDomainModel().entity((Class<S>)treatJavaType));
    }
    
    @Override
    public <S extends T> SqmTreatedEntityJoin<T, S> treatAs(final EntityDomainType<S> treatTarget) throws PathException {
        final SqmTreatedEntityJoin<T, S> treat = this.findTreat(treatTarget, null);
        if (treat == null) {
            return this.addTreat(new SqmTreatedEntityJoin<T, S>(this, treatTarget, null));
        }
        return treat;
    }
    
    @Override
    public <S extends T> SqmFrom<?, S> treatAs(final Class<S> treatJavaType, final String alias) {
        throw new UnsupportedOperationException("Entity join treats can not be aliased");
    }
    
    @Override
    public <S extends T> SqmFrom<?, S> treatAs(final EntityDomainType<S> treatTarget, final String alias) {
        throw new UnsupportedOperationException("Entity join treats can not be aliased");
    }
    
    @Override
    public SqmCorrelatedEntityJoin<T> createCorrelation() {
        return new SqmCorrelatedEntityJoin<T>(this);
    }
    
    public SqmEntityJoin<T> makeCopy(final SqmCreationProcessingState creationProcessingState) {
        final SqmPathRegistry pathRegistry = creationProcessingState.getPathRegistry();
        return new SqmEntityJoin<T>(this.getReferencedPathSource(), this.getExplicitAlias(), this.getSqmJoinType(), pathRegistry.findFromByPath(this.getRoot().getNavigablePath()));
    }
}

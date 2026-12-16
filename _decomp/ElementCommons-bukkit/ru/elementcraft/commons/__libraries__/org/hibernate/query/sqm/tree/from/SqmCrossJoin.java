// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmCorrelation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmPathRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.PathException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmTreatedCrossJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmCorrelatedCrossJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.SqmCreationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCrossJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.AbstractSqmFrom;

public class SqmCrossJoin<T> extends AbstractSqmFrom<T, T> implements JpaCrossJoin<T>, SqmJoin<T, T>
{
    private final SqmRoot<?> sqmRoot;
    
    public SqmCrossJoin(final EntityDomainType<T> joinedEntityDescriptor, final String alias, final SqmRoot<?> sqmRoot) {
        this(SqmCreationHelper.buildRootNavigablePath(joinedEntityDescriptor.getHibernateEntityName(), alias), joinedEntityDescriptor, alias, sqmRoot);
    }
    
    protected SqmCrossJoin(final NavigablePath navigablePath, final EntityDomainType<T> joinedEntityDescriptor, final String alias, final SqmRoot<?> sqmRoot) {
        super(navigablePath, joinedEntityDescriptor, sqmRoot, alias, sqmRoot.nodeBuilder());
        this.sqmRoot = sqmRoot;
    }
    
    @Override
    public boolean isImplicitlySelectable() {
        return true;
    }
    
    @Override
    public SqmCrossJoin<T> copy(final SqmCopyContext context) {
        final SqmCrossJoin<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmCrossJoin<T> path = context.registerCopy(this, new SqmCrossJoin(this.getNavigablePath(), this.getReferencedPathSource(), this.getExplicitAlias(), this.getRoot().copy(context)));
        this.copyTo(path, context);
        return path;
    }
    
    public SqmRoot<?> getRoot() {
        return this.sqmRoot;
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
    public SqmJoinType getSqmJoinType() {
        return SqmJoinType.CROSS;
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitCrossJoin(this);
    }
    
    @Override
    public SqmRoot<?> findRoot() {
        return this.getRoot();
    }
    
    @Override
    public SqmCorrelatedCrossJoin<T> createCorrelation() {
        return new SqmCorrelatedCrossJoin<T>(this);
    }
    
    @Override
    public <S extends T> SqmTreatedCrossJoin<T, S> treatAs(final Class<S> treatJavaType) throws PathException {
        return this.treatAs((EntityDomainType<S>)this.nodeBuilder().getDomainModel().entity((Class<S>)treatJavaType));
    }
    
    @Override
    public <S extends T> SqmTreatedCrossJoin<T, S> treatAs(final EntityDomainType<S> treatTarget) throws PathException {
        final SqmTreatedCrossJoin<T, S> treat = this.findTreat(treatTarget, null);
        if (treat == null) {
            return this.addTreat(new SqmTreatedCrossJoin<T, S>(this, treatTarget, null));
        }
        return treat;
    }
    
    @Override
    public <S extends T> SqmFrom<?, S> treatAs(final Class<S> treatJavaType, final String alias) {
        throw new UnsupportedOperationException("Cross join treats can not be aliased");
    }
    
    @Override
    public <S extends T> SqmFrom<?, S> treatAs(final EntityDomainType<S> treatTarget, final String alias) {
        throw new UnsupportedOperationException("Cross join treats can not be aliased");
    }
    
    public SqmCrossJoin<T> makeCopy(final SqmCreationProcessingState creationProcessingState) {
        final SqmPathRegistry pathRegistry = creationProcessingState.getPathRegistry();
        return new SqmCrossJoin<T>(this.getReferencedPathSource(), this.getExplicitAlias(), pathRegistry.findFromByPath(this.getRoot().getNavigablePath()));
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Attribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmAttributeJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationProcessingState;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.TreatableDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmJoinable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.SingularPersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;

public class SqmSingularJoin<O, T> extends AbstractSqmAttributeJoin<O, T>
{
    public SqmSingularJoin(final SqmFrom<?, O> lhs, final SingularPersistentAttribute<O, T> joinedNavigable, final String alias, final SqmJoinType joinType, final boolean fetched, final NodeBuilder nodeBuilder) {
        super(lhs, joinedNavigable, alias, joinType, fetched, nodeBuilder);
    }
    
    public SqmSingularJoin(final SqmFrom<?, O> lhs, final SqmJoinable joinedNavigable, final String alias, final SqmJoinType joinType, final boolean fetched, final NodeBuilder nodeBuilder) {
        super(lhs, joinedNavigable, alias, joinType, fetched, nodeBuilder);
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitSingularJoin(this);
    }
    
    protected SqmSingularJoin(final SqmFrom<?, O> lhs, final NavigablePath navigablePath, final SingularPersistentAttribute<O, T> joinedNavigable, final String alias, final SqmJoinType joinType, final boolean fetched, final NodeBuilder nodeBuilder) {
        super(lhs, navigablePath, joinedNavigable, alias, joinType, fetched, nodeBuilder);
    }
    
    @Override
    public SqmSingularJoin<O, T> copy(final SqmCopyContext context) {
        final SqmSingularJoin<O, T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmFrom<?, O> lhsCopy = this.getLhs().copy(context);
        final SqmSingularJoin<O, T> path = context.registerCopy(this, new SqmSingularJoin((SqmFrom<?, Object>)lhsCopy, this.getNavigablePathCopy(lhsCopy), this.getAttribute(), this.getExplicitAlias(), this.getSqmJoinType(), context.copyFetchedFlag() && this.isFetched(), this.nodeBuilder()));
        this.copyTo(path, context);
        return path;
    }
    
    @Override
    public SqmPathSource<T> getNodeType() {
        return this.getReferencedPathSource();
    }
    
    @Override
    public SqmPathSource<T> getReferencedPathSource() {
        return this.getModel().getPathSource();
    }
    
    @Override
    public SingularPersistentAttribute<O, T> getModel() {
        return (SingularPersistentAttribute)super.getNodeType();
    }
    
    @Override
    public SingularPersistentAttribute<O, T> getAttribute() {
        return this.getModel();
    }
    
    @Override
    public <S extends T> SqmTreatedSingularJoin<O, T, S> treatAs(final Class<S> treatJavaType) {
        return this.treatAs(treatJavaType, null);
    }
    
    @Override
    public <S extends T> SqmTreatedSingularJoin<O, T, S> treatAs(final EntityDomainType<S> treatTarget) {
        return this.treatAs(treatTarget, null);
    }
    
    @Override
    public <S extends T> SqmTreatedSingularJoin<O, T, S> treatAs(final Class<S> treatJavaType, final String alias) {
        return this.treatAs(treatJavaType, alias, false);
    }
    
    @Override
    public <S extends T> SqmTreatedSingularJoin<O, T, S> treatAs(final EntityDomainType<S> treatTarget, final String alias) {
        return this.treatAs(treatTarget, alias, false);
    }
    
    @Override
    public <S extends T> SqmTreatedSingularJoin<O, T, S> treatAs(final Class<S> treatJavaType, final String alias, final boolean fetch) {
        final ManagedDomainType<S> treatTarget = this.nodeBuilder().getDomainModel().managedType(treatJavaType);
        final SqmTreatedSingularJoin<O, T, S> treat = this.findTreat(treatTarget, alias);
        if (treat != null) {
            return treat;
        }
        if (treatTarget instanceof TreatableDomainType) {
            return this.addTreat(new SqmTreatedSingularJoin<O, T, S>(this, (TreatableDomainType)treatTarget, alias, fetch));
        }
        throw new IllegalArgumentException("Not a treatable type: " + treatJavaType.getName());
    }
    
    @Override
    public <S extends T> SqmTreatedSingularJoin<O, T, S> treatAs(final EntityDomainType<S> treatTarget, final String alias, final boolean fetch) {
        final SqmTreatedSingularJoin<O, T, S> treat = this.findTreat(treatTarget, alias);
        if (treat == null) {
            return this.addTreat(new SqmTreatedSingularJoin<O, T, S>(this, treatTarget, alias, fetch));
        }
        return treat;
    }
    
    @Override
    public SqmCorrelatedSingularJoin<O, T> createCorrelation() {
        return new SqmCorrelatedSingularJoin<O, T>(this);
    }
    
    @Override
    public String toString() {
        return String.format(Locale.ROOT, "SqmSingularJoin(%s : %s)", this.getNavigablePath(), this.getReferencedPathSource().getPathName());
    }
    
    @Override
    public SqmAttributeJoin<O, T> makeCopy(final SqmCreationProcessingState creationProcessingState) {
        return new SqmSingularJoin(creationProcessingState.getPathRegistry().findFromByPath(this.getLhs().getNavigablePath()), this.getAttribute(), this.getExplicitAlias(), this.getSqmJoinType(), this.isFetched(), this.nodeBuilder());
    }
}

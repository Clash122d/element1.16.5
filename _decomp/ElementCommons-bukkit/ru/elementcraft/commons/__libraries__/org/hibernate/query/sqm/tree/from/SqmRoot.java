// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.EntityType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmCorrelation;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.PathException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmTreatedRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmCorrelatedRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import java.util.Iterator;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.AbstractSqmFrom;

public class SqmRoot<E> extends AbstractSqmFrom<E, E> implements JpaRoot<E>
{
    private final boolean allowJoins;
    private List<SqmJoin<?, ?>> orderedJoins;
    
    public SqmRoot(final EntityDomainType<E> entityType, final String alias, final boolean allowJoins, final NodeBuilder nodeBuilder) {
        super(entityType, alias, nodeBuilder);
        this.allowJoins = allowJoins;
    }
    
    protected SqmRoot(final NavigablePath navigablePath, final SqmPathSource<E> referencedNavigable, final NodeBuilder nodeBuilder) {
        super(navigablePath, referencedNavigable, nodeBuilder);
        this.allowJoins = true;
    }
    
    public SqmRoot(final NavigablePath navigablePath, final EntityDomainType<E> entityType, final String alias, final NodeBuilder nodeBuilder) {
        super(navigablePath, entityType, alias, nodeBuilder);
        this.allowJoins = true;
    }
    
    protected SqmRoot(final NavigablePath navigablePath, final SqmPathSource<E> referencedNavigable, final String alias, final boolean allowJoins, final NodeBuilder nodeBuilder) {
        super(navigablePath, referencedNavigable, alias, nodeBuilder);
        this.allowJoins = allowJoins;
    }
    
    @Override
    public SqmRoot<E> copy(final SqmCopyContext context) {
        final SqmRoot<E> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmRoot<E> path = context.registerCopy(this, new SqmRoot(this.getNavigablePath(), this.getReferencedPathSource(), this.getExplicitAlias(), this.allowJoins, this.nodeBuilder()));
        this.copyTo(path, context);
        return path;
    }
    
    @Internal
    public void copyTo(final SqmRoot<E> target, final SqmCopyContext context) {
        super.copyTo(target, context);
        if (this.orderedJoins != null) {
            target.orderedJoins = new ArrayList<SqmJoin<?, ?>>(this.orderedJoins.size());
            for (final SqmJoin<?, ?> orderedJoin : this.orderedJoins) {
                target.orderedJoins.add(orderedJoin.copy(context));
            }
        }
    }
    
    @Override
    public SqmPath<?> getLhs() {
        return null;
    }
    
    public boolean isAllowJoins() {
        return this.allowJoins;
    }
    
    public List<SqmJoin<?, ?>> getOrderedJoins() {
        return this.orderedJoins;
    }
    
    public void addOrderedJoin(final SqmJoin<?, ?> join) {
        if (this.orderedJoins == null) {
            if (!(join instanceof SqmAttributeJoin)) {
                this.orderedJoins = new ArrayList<SqmJoin<?, ?>>();
                this.visitSqmJoins(this::addOrderedJoinTransitive);
            }
        }
        else {
            this.orderedJoins.add(join);
        }
    }
    
    private void addOrderedJoinTransitive(final SqmJoin<?, ?> join) {
        this.orderedJoins.add(join);
        join.visitSqmJoins(this::addOrderedJoinTransitive);
    }
    
    @Override
    public void addSqmJoin(final SqmJoin<E, ?> join) {
        if (!this.allowJoins) {
            throw new IllegalArgumentException("The root node [" + this + "] does not allow join/fetch");
        }
        super.addSqmJoin(join);
    }
    
    @Override
    public SqmRoot<?> findRoot() {
        return this;
    }
    
    public String getEntityName() {
        return this.getModel().getHibernateEntityName();
    }
    
    @Override
    public String toString() {
        return (this.getExplicitAlias() == null) ? this.getEntityName() : (this.getEntityName() + " as " + this.getExplicitAlias());
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitRootPath(this);
    }
    
    @Override
    public EntityDomainType<E> getModel() {
        return (EntityDomainType)this.getReferencedPathSource();
    }
    
    @Override
    public EntityDomainType<E> getManagedType() {
        return this.getModel();
    }
    
    @Override
    public SqmCorrelatedRoot<E> createCorrelation() {
        return new SqmCorrelatedRoot<E>(this);
    }
    
    public boolean containsOnlyInnerJoins() {
        for (final SqmJoin<E, ?> sqmJoin : this.getSqmJoins()) {
            if (sqmJoin.getSqmJoinType() != SqmJoinType.INNER) {
                return false;
            }
        }
        return !this.hasTreats();
    }
    
    @Override
    public <S extends E> SqmTreatedRoot<E, S> treatAs(final Class<S> treatJavaType) throws PathException {
        return this.treatAs((EntityDomainType<S>)this.nodeBuilder().getDomainModel().entity((Class<S>)treatJavaType));
    }
    
    @Override
    public <S extends E> SqmTreatedRoot<E, S> treatAs(final EntityDomainType<S> treatTarget) throws PathException {
        final SqmTreatedRoot<E, S> treat = this.findTreat(treatTarget, null);
        if (treat == null) {
            return this.addTreat(new SqmTreatedRoot<E, S>(this, treatTarget));
        }
        return treat;
    }
    
    @Override
    public <S extends E> SqmFrom<?, S> treatAs(final Class<S> treatJavaType, final String alias) {
        throw new UnsupportedOperationException("Root treats can not be aliased");
    }
    
    @Override
    public <S extends E> SqmFrom<?, S> treatAs(final EntityDomainType<S> treatTarget, final String alias) {
        throw new UnsupportedOperationException("Root treats can not be aliased");
    }
}

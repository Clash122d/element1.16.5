// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Join;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.From;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Attribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPath;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Selection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaJoinedFrom;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.JoinType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPredicate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmJoinable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmAttributeJoin;

public abstract class AbstractSqmAttributeJoin<O, T> extends AbstractSqmQualifiedJoin<O, T> implements SqmAttributeJoin<O, T>
{
    private boolean fetched;
    
    public AbstractSqmAttributeJoin(final SqmFrom<?, O> lhs, final SqmJoinable joinedNavigable, final String alias, final SqmJoinType joinType, final boolean fetched, final NodeBuilder nodeBuilder) {
        this(lhs, joinedNavigable.createNavigablePath(lhs, alias), joinedNavigable, (alias == "{implicit}") ? null : alias, joinType, fetched, nodeBuilder);
    }
    
    protected AbstractSqmAttributeJoin(final SqmFrom<?, O> lhs, final NavigablePath navigablePath, final SqmJoinable joinedNavigable, final String alias, final SqmJoinType joinType, final boolean fetched, final NodeBuilder nodeBuilder) {
        super(navigablePath, (SqmPathSource)joinedNavigable, lhs, alias, joinType, nodeBuilder);
        this.fetched = fetched;
        this.validateFetchAlias(alias);
    }
    
    @Override
    public SqmFrom<?, O> getLhs() {
        return (SqmFrom)super.getLhs();
    }
    
    @Override
    public JavaType<T> getNodeJavaType() {
        return (JavaType<T>)this.getJavaTypeDescriptor();
    }
    
    @Override
    public boolean isFetched() {
        return this.fetched;
    }
    
    @Override
    public JpaSelection<T> alias(final String name) {
        this.validateFetchAlias(name);
        return super.alias(name);
    }
    
    @Override
    public void clearFetched() {
        this.fetched = false;
    }
    
    private void validateFetchAlias(final String alias) {
        if (this.fetched && alias != null && this.nodeBuilder().isJpaQueryComplianceEnabled()) {
            throw new IllegalStateException("The JPA specification does not permit specifying an alias for fetch joins.");
        }
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitQualifiedAttributeJoin(this);
    }
    
    @Override
    public PersistentAttribute<? super O, ?> getAttribute() {
        return (PersistentAttribute)this.getModel();
    }
    
    @Override
    public SqmAttributeJoin<O, T> on(final JpaExpression<Boolean> restriction) {
        super.on(restriction);
        return this;
    }
    
    @Override
    public SqmAttributeJoin<O, T> on(final Expression<Boolean> restriction) {
        super.on(restriction);
        return this;
    }
    
    @Override
    public SqmAttributeJoin<O, T> on(final JpaPredicate... restrictions) {
        super.on(restrictions);
        return this;
    }
    
    @Override
    public SqmAttributeJoin<O, T> on(final Predicate... restrictions) {
        super.on(restrictions);
        return this;
    }
    
    @Override
    public SqmFrom<?, O> getParent() {
        return this.getLhs();
    }
    
    @Override
    public JoinType getJoinType() {
        return this.getSqmJoinType().getCorrespondingJpaJoinType();
    }
}

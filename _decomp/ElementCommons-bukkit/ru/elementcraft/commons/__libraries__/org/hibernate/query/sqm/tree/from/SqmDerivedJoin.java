// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSubQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmCorrelation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaJoinedFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.PathException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmCorrelatedEntityJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPredicate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.derived.AnonymousTupleType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.SqmCreationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSubQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaDerivedJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.AbstractSqmQualifiedJoin;

@Incubating
public class SqmDerivedJoin<T> extends AbstractSqmQualifiedJoin<T, T> implements JpaDerivedJoin<T>
{
    private final SqmSubQuery<T> subQuery;
    private final boolean lateral;
    
    public SqmDerivedJoin(final SqmSubQuery<T> subQuery, final String alias, final SqmJoinType joinType, final boolean lateral, final SqmRoot<?> sqmRoot) {
        this(SqmCreationHelper.buildRootNavigablePath("<<derived>>", alias), subQuery, lateral, (SqmPathSource)new AnonymousTupleType(subQuery), alias, validateJoinType(joinType, lateral), sqmRoot);
    }
    
    protected SqmDerivedJoin(final NavigablePath navigablePath, final SqmSubQuery<T> subQuery, final boolean lateral, final SqmPathSource<T> pathSource, final String alias, final SqmJoinType joinType, final SqmRoot<?> sqmRoot) {
        super(navigablePath, pathSource, sqmRoot, alias, joinType, sqmRoot.nodeBuilder());
        this.subQuery = subQuery;
        this.lateral = lateral;
    }
    
    private static SqmJoinType validateJoinType(final SqmJoinType joinType, final boolean lateral) {
        if (lateral) {
            switch (joinType) {
                case LEFT:
                case INNER: {
                    break;
                }
                default: {
                    throw new IllegalArgumentException("Lateral joins can only be left or inner. Illegal join type: " + joinType);
                }
            }
        }
        return joinType;
    }
    
    @Override
    public boolean isImplicitlySelectable() {
        return false;
    }
    
    @Override
    public SqmDerivedJoin<T> copy(final SqmCopyContext context) {
        final SqmDerivedJoin<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmDerivedJoin<T> path = context.registerCopy(this, new SqmDerivedJoin(this.getNavigablePath(), (SqmSubQuery<Object>)this.subQuery, this.lateral, this.getReferencedPathSource(), this.getExplicitAlias(), this.getSqmJoinType(), this.findRoot().copy(context)));
        this.copyTo(path, context);
        return path;
    }
    
    public SqmRoot<?> getRoot() {
        return (SqmRoot)super.getLhs();
    }
    
    @Override
    public SqmRoot<?> findRoot() {
        return this.getRoot();
    }
    
    @Override
    public SqmSubQuery<T> getQueryPart() {
        return this.subQuery;
    }
    
    @Override
    public boolean isLateral() {
        return this.lateral;
    }
    
    @Override
    public SqmPath<?> getLhs() {
        return null;
    }
    
    @Override
    public SqmDerivedJoin<T> on(final JpaExpression<Boolean> restriction) {
        return (SqmDerivedJoin)super.on(restriction);
    }
    
    @Override
    public SqmDerivedJoin<T> on(final Expression<Boolean> restriction) {
        return (SqmDerivedJoin)super.on(restriction);
    }
    
    @Override
    public SqmDerivedJoin<T> on(final JpaPredicate... restrictions) {
        return (SqmDerivedJoin)super.on(restrictions);
    }
    
    @Override
    public SqmDerivedJoin<T> on(final Predicate... restrictions) {
        return (SqmDerivedJoin)super.on(restrictions);
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitQualifiedDerivedJoin(this);
    }
    
    @Override
    public SqmCorrelatedEntityJoin<T> createCorrelation() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public <S extends T> SqmFrom<?, S> treatAs(final Class<S> treatJavaType) throws PathException {
        throw new UnsupportedOperationException("Derived joins can not be treated");
    }
    
    @Override
    public <S extends T> SqmFrom<?, S> treatAs(final EntityDomainType<S> treatTarget) throws PathException {
        throw new UnsupportedOperationException("Derived joins can not be treated");
    }
    
    @Override
    public <S extends T> SqmFrom<?, S> treatAs(final Class<S> treatJavaType, final String alias) {
        throw new UnsupportedOperationException("Derived joins can not be treated");
    }
    
    @Override
    public <S extends T> SqmFrom<?, S> treatAs(final EntityDomainType<S> treatTarget, final String alias) {
        throw new UnsupportedOperationException("Derived joins can not be treated");
    }
}

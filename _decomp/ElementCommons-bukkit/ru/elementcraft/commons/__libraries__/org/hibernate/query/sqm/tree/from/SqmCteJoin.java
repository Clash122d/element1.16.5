// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmCorrelation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.PathException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmCorrelatedEntityJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.SqmCreationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte.SqmCteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaJoinedFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.AbstractSqmQualifiedJoin;

@Incubating
public class SqmCteJoin<T> extends AbstractSqmQualifiedJoin<T, T> implements JpaJoinedFrom<T, T>
{
    private final SqmCteStatement<T> cte;
    
    public SqmCteJoin(final SqmCteStatement<T> cte, final String alias, final SqmJoinType joinType, final SqmRoot<?> sqmRoot) {
        this(SqmCreationHelper.buildRootNavigablePath("<<cte>>", alias), cte, cte.getCteTable().getTupleType(), alias, joinType, sqmRoot);
    }
    
    protected SqmCteJoin(final NavigablePath navigablePath, final SqmCteStatement<T> cte, final SqmPathSource<T> pathSource, final String alias, final SqmJoinType joinType, final SqmRoot<?> sqmRoot) {
        super(navigablePath, pathSource, sqmRoot, alias, joinType, sqmRoot.nodeBuilder());
        this.cte = cte;
    }
    
    @Override
    public boolean isImplicitlySelectable() {
        return false;
    }
    
    @Override
    public SqmCteJoin<T> copy(final SqmCopyContext context) {
        final SqmCteJoin<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmCteJoin<T> path = context.registerCopy(this, new SqmCteJoin(this.getNavigablePath(), (SqmCteStatement<Object>)this.cte.copy(context), this.getReferencedPathSource(), this.getExplicitAlias(), this.getSqmJoinType(), this.findRoot().copy(context)));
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
    
    public SqmCteStatement<T> getCte() {
        return this.cte;
    }
    
    @Override
    public SqmPath<?> getLhs() {
        return null;
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitQualifiedCteJoin(this);
    }
    
    @Override
    public SqmCorrelatedEntityJoin<T> createCorrelation() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public <S extends T> SqmFrom<?, S> treatAs(final Class<S> treatJavaType) throws PathException {
        throw new UnsupportedOperationException("CTE joins can not be treated");
    }
    
    @Override
    public <S extends T> SqmFrom<?, S> treatAs(final EntityDomainType<S> treatTarget) throws PathException {
        throw new UnsupportedOperationException("CTE joins can not be treated");
    }
    
    @Override
    public <S extends T> SqmFrom<?, S> treatAs(final Class<S> treatJavaType, final String alias) {
        throw new UnsupportedOperationException("CTE joins can not be treated");
    }
    
    @Override
    public <S extends T> SqmFrom<?, S> treatAs(final EntityDomainType<S> treatTarget, final String alias) {
        throw new UnsupportedOperationException("CTE joins can not be treated");
    }
}

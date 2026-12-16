// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmJoin;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.SqmCreationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmQualifiedJoin;

public class SqmPluralPartJoin<O, T> extends AbstractSqmJoin<O, T> implements SqmQualifiedJoin<O, T>
{
    public SqmPluralPartJoin(final SqmFrom<?, O> lhs, final SqmPathSource<T> joinedNavigable, final String alias, final SqmJoinType joinType, final NodeBuilder nodeBuilder) {
        super(SqmCreationHelper.buildSubNavigablePath(lhs, joinedNavigable.getPathName(), alias), joinedNavigable, lhs, (alias == "{implicit}") ? null : alias, joinType, nodeBuilder);
    }
    
    protected SqmPluralPartJoin(final SqmFrom<?, O> lhs, final NavigablePath navigablePath, final SqmPathSource<T> joinedNavigable, final String alias, final SqmJoinType joinType, final NodeBuilder nodeBuilder) {
        super(navigablePath, joinedNavigable, lhs, (alias == "{implicit}") ? null : alias, joinType, nodeBuilder);
    }
    
    @Override
    public boolean isImplicitlySelectable() {
        return false;
    }
    
    @Override
    public SqmPluralPartJoin<O, T> copy(final SqmCopyContext context) {
        final SqmPluralPartJoin<O, T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmFrom<?, O> lhsCopy = (SqmFrom)this.getLhs().copy(context);
        final SqmPluralPartJoin<O, T> path = context.registerCopy(this, new SqmPluralPartJoin((SqmFrom<?, Object>)lhsCopy, this.getNavigablePathCopy(lhsCopy), this.getReferencedPathSource(), this.getExplicitAlias(), this.getSqmJoinType(), this.nodeBuilder()));
        this.copyTo(path, context);
        return path;
    }
    
    @Override
    public SqmPredicate getJoinPredicate() {
        return null;
    }
    
    @Override
    public void setJoinPredicate(final SqmPredicate predicate) {
        throw new UnsupportedOperationException("Setting a predicate for a plural part join is unsupported");
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitPluralPartJoin(this);
    }
    
    @Override
    public <S extends T> SqmTreatedPluralPartJoin<O, T, S> treatAs(final Class<S> treatJavaType) {
        return this.treatAs((EntityDomainType<S>)this.nodeBuilder().getDomainModel().entity((Class<S>)treatJavaType));
    }
    
    @Override
    public <S extends T> SqmTreatedPluralPartJoin<O, T, S> treatAs(final EntityDomainType<S> treatTarget) {
        return this.treatAs(treatTarget, null);
    }
    
    @Override
    public <S extends T> SqmTreatedPluralPartJoin<O, T, S> treatAs(final Class<S> treatJavaType, final String alias) {
        return this.treatAs((EntityDomainType<S>)this.nodeBuilder().getDomainModel().entity((Class<S>)treatJavaType), alias);
    }
    
    @Override
    public <S extends T> SqmTreatedPluralPartJoin<O, T, S> treatAs(final EntityDomainType<S> treatTarget, final String alias) {
        final SqmTreatedPluralPartJoin<O, T, S> treat = this.findTreat(treatTarget, alias);
        if (treat == null) {
            return this.addTreat(new SqmTreatedPluralPartJoin<O, T, S>(this, treatTarget, alias));
        }
        return treat;
    }
    
    @Override
    public SqmCorrelatedPluralPartJoin<O, T> createCorrelation() {
        return new SqmCorrelatedPluralPartJoin<O, T>(this);
    }
    
    @Override
    public String toString() {
        return String.format(Locale.ROOT, "SqmPluralPartJoin(%s : %s)", this.getNavigablePath(), this.getReferencedPathSource().getPathName());
    }
}

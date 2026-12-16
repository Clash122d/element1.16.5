// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSubQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.EntityType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.PathException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.derived.AnonymousTupleType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.SqmCreationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSubQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaDerivedRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;

@Incubating
public class SqmDerivedRoot<T> extends SqmRoot<T> implements JpaDerivedRoot<T>
{
    private final SqmSubQuery<T> subQuery;
    
    public SqmDerivedRoot(final SqmSubQuery<T> subQuery, final String alias) {
        this(SqmCreationHelper.buildRootNavigablePath("<<derived>>", alias), subQuery, (SqmPathSource)new AnonymousTupleType(subQuery), alias);
    }
    
    protected SqmDerivedRoot(final NavigablePath navigablePath, final SqmSubQuery<T> subQuery, final SqmPathSource<T> pathSource, final String alias) {
        super(navigablePath, pathSource, alias, true, subQuery.nodeBuilder());
        this.subQuery = subQuery;
    }
    
    @Override
    public SqmDerivedRoot<T> copy(final SqmCopyContext context) {
        final SqmDerivedRoot<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmDerivedRoot<T> path = context.registerCopy(this, new SqmDerivedRoot(this.getNavigablePath(), (SqmSubQuery<Object>)this.getQueryPart().copy(context), this.getReferencedPathSource(), this.getExplicitAlias()));
        this.copyTo(path, context);
        return path;
    }
    
    @Override
    public SqmSubQuery<T> getQueryPart() {
        return this.subQuery;
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitRootDerived(this);
    }
    
    @Override
    public EntityDomainType<T> getModel() {
        return null;
    }
    
    @Override
    public String getEntityName() {
        return null;
    }
    
    @Override
    public SqmPathSource<?> getResolvedModel() {
        return this.getReferencedPathSource();
    }
    
    @Override
    public SqmCorrelatedRoot<T> createCorrelation() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public <S extends T> SqmTreatedRoot<T, S> treatAs(final Class<S> treatJavaType) throws PathException {
        throw new UnsupportedOperationException("Derived roots can not be treated");
    }
    
    @Override
    public <S extends T> SqmTreatedRoot<T, S> treatAs(final EntityDomainType<S> treatTarget) throws PathException {
        throw new UnsupportedOperationException("Derived roots can not be treated");
    }
    
    @Override
    public <S extends T> SqmFrom<?, S> treatAs(final Class<S> treatJavaType, final String alias) {
        throw new UnsupportedOperationException("Derived roots can not be treated");
    }
    
    @Override
    public <S extends T> SqmFrom<?, S> treatAs(final EntityDomainType<S> treatTarget, final String alias) {
        throw new UnsupportedOperationException("Derived roots can not be treated");
    }
}

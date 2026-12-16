// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain;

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
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.SqmCreationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte.SqmCteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;

@Incubating
public class SqmCteRoot<T> extends SqmRoot<T> implements JpaRoot<T>
{
    private final SqmCteStatement<T> cte;
    
    public SqmCteRoot(final SqmCteStatement<T> cte, final String alias) {
        this(SqmCreationHelper.buildRootNavigablePath("<<cte>>", alias), cte, cte.getCteTable().getTupleType(), alias);
    }
    
    protected SqmCteRoot(final NavigablePath navigablePath, final SqmCteStatement<T> cte, final SqmPathSource<T> pathSource, final String alias) {
        super(navigablePath, pathSource, alias, true, cte.nodeBuilder());
        this.cte = cte;
    }
    
    @Override
    public SqmCteRoot<T> copy(final SqmCopyContext context) {
        final SqmCteRoot<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmCteRoot<T> path = context.registerCopy(this, new SqmCteRoot(this.getNavigablePath(), (SqmCteStatement<Object>)this.getCte().copy(context), this.getReferencedPathSource(), this.getExplicitAlias()));
        this.copyTo(path, context);
        return path;
    }
    
    public SqmCteStatement<T> getCte() {
        return this.cte;
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitRootCte(this);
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
        throw new UnsupportedOperationException("CTE roots can not be treated");
    }
    
    @Override
    public <S extends T> SqmTreatedRoot<T, S> treatAs(final EntityDomainType<S> treatTarget) throws PathException {
        throw new UnsupportedOperationException("CTE roots can not be treated");
    }
    
    @Override
    public <S extends T> SqmFrom<?, S> treatAs(final Class<S> treatJavaType, final String alias) {
        throw new UnsupportedOperationException("CTE roots can not be treated");
    }
    
    @Override
    public <S extends T> SqmFrom<?, S> treatAs(final EntityDomainType<S> treatTarget, final String alias) {
        throw new UnsupportedOperationException("CTE roots can not be treated");
    }
}

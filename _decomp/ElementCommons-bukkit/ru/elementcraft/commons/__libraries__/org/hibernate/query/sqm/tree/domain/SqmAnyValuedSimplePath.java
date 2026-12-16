// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SemanticPathPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.PathException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.AnyMappingDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;

public class SqmAnyValuedSimplePath<T> extends AbstractSqmSimplePath<T>
{
    public SqmAnyValuedSimplePath(final NavigablePath navigablePath, final SqmPathSource<T> referencedPathSource, final SqmPath<?> lhs, final NodeBuilder nodeBuilder) {
        super(navigablePath, referencedPathSource, lhs, nodeBuilder);
        assert referencedPathSource.getSqmPathType() instanceof AnyMappingDomainType;
    }
    
    public SqmAnyValuedSimplePath(final NavigablePath navigablePath, final SqmPathSource<T> referencedPathSource, final SqmPath<?> lhs, final String explicitAlias, final NodeBuilder nodeBuilder) {
        super(navigablePath, referencedPathSource, lhs, explicitAlias, nodeBuilder);
        assert referencedPathSource.getSqmPathType() instanceof AnyMappingDomainType;
    }
    
    @Override
    public SqmAnyValuedSimplePath<T> copy(final SqmCopyContext context) {
        final SqmAnyValuedSimplePath<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmPath<?> lhsCopy = this.getLhs().copy(context);
        final SqmAnyValuedSimplePath<T> path = context.registerCopy(this, new SqmAnyValuedSimplePath(this.getNavigablePathCopy(lhsCopy), this.getModel(), lhsCopy, this.getExplicitAlias(), this.nodeBuilder()));
        this.copyTo(path, context);
        return path;
    }
    
    @Override
    public <S extends T> SqmTreatedPath<T, S> treatAs(final Class<S> treatJavaType) throws PathException {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public <S extends T> SqmTreatedPath<T, S> treatAs(final EntityDomainType<S> treatTarget) throws PathException {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public SqmPath<?> resolvePathPart(final String name, final boolean isTerminal, final SqmCreationState creationState) {
        final SqmPath<?> sqmPath = this.get(name);
        creationState.getProcessingStateStack().getCurrent().getPathRegistry().register(sqmPath);
        return sqmPath;
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitAnyValuedValuedPath(this);
    }
}

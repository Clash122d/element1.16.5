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
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionArgumentException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.PathException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EmbeddableDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;

public class SqmEmbeddedValuedSimplePath<T> extends AbstractSqmSimplePath<T> implements SqmExpressible<T>
{
    public SqmEmbeddedValuedSimplePath(final NavigablePath navigablePath, final SqmPathSource<T> referencedPathSource, final SqmPath<?> lhs, final NodeBuilder nodeBuilder) {
        super(navigablePath, referencedPathSource, lhs, nodeBuilder);
        assert referencedPathSource.getSqmPathType() instanceof EmbeddableDomainType;
    }
    
    public SqmEmbeddedValuedSimplePath(final NavigablePath navigablePath, final SqmPathSource<T> referencedPathSource, final SqmPath<?> lhs, final String explicitAlias, final NodeBuilder nodeBuilder) {
        super(navigablePath, referencedPathSource, lhs, explicitAlias, nodeBuilder);
        assert referencedPathSource.getSqmPathType() instanceof EmbeddableDomainType;
    }
    
    @Override
    public SqmEmbeddedValuedSimplePath<T> copy(final SqmCopyContext context) {
        final SqmEmbeddedValuedSimplePath<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmPath<?> lhsCopy = this.getLhs().copy(context);
        final SqmEmbeddedValuedSimplePath<T> path = context.registerCopy(this, new SqmEmbeddedValuedSimplePath(this.getNavigablePathCopy(lhsCopy), this.getModel(), lhsCopy, this.getExplicitAlias(), this.nodeBuilder()));
        this.copyTo(path, context);
        return path;
    }
    
    @Override
    public SqmExpressible<T> getExpressible() {
        return this;
    }
    
    @Override
    public DomainType<T> getSqmType() {
        return (DomainType<T>)this.getResolvedModel().getSqmType();
    }
    
    @Override
    public SqmPath<?> resolvePathPart(final String name, final boolean isTerminal, final SqmCreationState creationState) {
        final SqmPath<?> sqmPath = this.get(name);
        creationState.getProcessingStateStack().getCurrent().getPathRegistry().register(sqmPath);
        return sqmPath;
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitEmbeddableValuedPath(this);
    }
    
    @Override
    public <S extends T> SqmTreatedPath<T, S> treatAs(final Class<S> treatJavaType) throws PathException {
        return this.getTreatedPath(this.nodeBuilder().getDomainModel().embeddable(treatJavaType));
    }
    
    @Override
    public <S extends T> SqmTreatedPath<T, S> treatAs(final EntityDomainType<S> treatTarget) throws PathException {
        throw new FunctionArgumentException("Embeddable paths cannot be TREAT-ed to an entity type");
    }
    
    @Override
    public JavaType<T> getExpressibleJavaType() {
        return super.getExpressible().getExpressibleJavaType();
    }
    
    @Override
    public Class<T> getJavaType() {
        return this.getJavaTypeDescriptor().getJavaTypeClass();
    }
    
    @Override
    public Class<T> getBindableJavaType() {
        return this.getJavaType();
    }
    
    @Override
    public JavaType<?> getRelationalJavaType() {
        return super.getExpressible().getRelationalJavaType();
    }
}

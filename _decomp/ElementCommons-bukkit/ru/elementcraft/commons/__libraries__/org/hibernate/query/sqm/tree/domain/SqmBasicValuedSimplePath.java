// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SemanticPathPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.PathException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.BasicJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SelfRenderingSqmFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngine;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmPathRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicPluralType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.UnknownPathException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;

public class SqmBasicValuedSimplePath<T> extends AbstractSqmSimplePath<T> implements SqmExpressible<T>
{
    public SqmBasicValuedSimplePath(final NavigablePath navigablePath, final SqmPathSource<T> referencedPathSource, final SqmPath<?> lhs, final NodeBuilder nodeBuilder) {
        this(navigablePath, referencedPathSource, lhs, null, nodeBuilder);
    }
    
    public SqmBasicValuedSimplePath(final NavigablePath navigablePath, final SqmPathSource<T> referencedPathSource, final SqmPath<?> lhs, final String explicitAlias, final NodeBuilder nodeBuilder) {
        super(navigablePath, referencedPathSource, lhs, explicitAlias, nodeBuilder);
    }
    
    @Override
    public SqmBasicValuedSimplePath<T> copy(final SqmCopyContext context) {
        final SqmBasicValuedSimplePath<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmPath<?> lhsCopy = this.getLhs().copy(context);
        final SqmBasicValuedSimplePath<T> path = context.registerCopy(this, new SqmBasicValuedSimplePath(this.getNavigablePathCopy(lhsCopy), this.getModel(), lhsCopy, this.getExplicitAlias(), this.nodeBuilder()));
        this.copyTo(path, context);
        return path;
    }
    
    @Override
    public SqmExpressible<T> getExpressible() {
        return this;
    }
    
    @Override
    public SqmPath<?> resolvePathPart(final String name, final boolean isTerminal, final SqmCreationState creationState) {
        throw new UnknownPathException(String.format("Could not interpret attribute '%s' of basic-valued path '%s'", name, this.getNavigablePath()));
    }
    
    @Override
    public SqmPath<?> resolveIndexedAccess(final SqmExpression<?> selector, final boolean isTerminal, final SqmCreationState creationState) {
        final SqmPathRegistry pathRegistry = creationState.getCurrentProcessingState().getPathRegistry();
        final String alias = selector.toHqlString();
        final NavigablePath navigablePath = this.getNavigablePath().getParent().append(CollectionPart.Nature.ELEMENT.getName(), alias);
        final SqmFrom<?, ?> indexedPath = pathRegistry.findFromByPath(navigablePath);
        if (indexedPath != null) {
            return indexedPath;
        }
        final DomainType<T> sqmPathType = this.getNodeType().getSqmPathType();
        final QueryEngine queryEngine = creationState.getCreationContext().getQueryEngine();
        SelfRenderingSqmFunction<?> result;
        if (sqmPathType instanceof BasicPluralType) {
            result = queryEngine.getSqmFunctionRegistry().findFunctionDescriptor("array_get").generateSqmExpression(Arrays.asList(this, selector), (ReturnableType<?>)null, queryEngine);
        }
        else {
            if (sqmPathType.getRelationalJavaType().getJavaTypeClass() != String.class) {
                throw new UnsupportedOperationException("Index access is only supported for basic plural and string types, but got: " + sqmPathType);
            }
            result = queryEngine.getSqmFunctionRegistry().findFunctionDescriptor("substring").generateSqmExpression(Arrays.asList(this, selector, this.nodeBuilder().literal(Integer.valueOf(1))), (ReturnableType<?>)this.nodeBuilder().getCharacterType(), queryEngine);
        }
        final SqmFunctionPath<Object> path = new SqmFunctionPath<Object>(result);
        pathRegistry.register(path);
        return path;
    }
    
    @Override
    public SqmPathSource<T> getReferencedPathSource() {
        return super.getReferencedPathSource();
    }
    
    @Override
    public SqmPathSource<T> getNodeType() {
        return this.getReferencedPathSource();
    }
    
    @Override
    public BasicJavaType<T> getJavaTypeDescriptor() {
        return (BasicJavaType)super.getJavaTypeDescriptor();
    }
    
    @Override
    public <S extends T> SqmTreatedPath<T, S> treatAs(final Class<S> treatJavaType) throws PathException {
        throw new UnsupportedOperationException("Basic-value cannot be treated (downcast)");
    }
    
    @Override
    public <S extends T> SqmTreatedPath<T, S> treatAs(final EntityDomainType<S> treatTarget) throws PathException {
        throw new UnsupportedOperationException("Basic-value cannot be treated (downcast)");
    }
    
    @Override
    public Class<T> getJavaType() {
        return this.getJavaTypeDescriptor().getJavaTypeClass();
    }
    
    @Override
    public JavaType<T> getExpressibleJavaType() {
        return super.getExpressible().getExpressibleJavaType();
    }
    
    @Override
    public Class<T> getBindableJavaType() {
        return this.getJavaType();
    }
    
    @Override
    public DomainType<T> getSqmType() {
        return (DomainType<T>)this.getResolvedModel().getSqmType();
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitBasicValuedPath(this);
    }
    
    @Override
    public JavaType<?> getRelationalJavaType() {
        return super.getExpressible().getRelationalJavaType();
    }
}

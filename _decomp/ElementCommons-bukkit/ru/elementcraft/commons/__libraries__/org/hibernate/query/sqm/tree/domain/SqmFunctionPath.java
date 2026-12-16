// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SemanticPathPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionArgumentException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SelfRenderingSqmFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngine;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmPathRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicPluralType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.ManagedType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.EmbeddedSqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EmbeddableDomainType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.BasicDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.BasicSqmPathSource;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmFunction;

public class SqmFunctionPath<T> extends AbstractSqmPath<T>
{
    private final SqmFunction<?> function;
    
    public SqmFunctionPath(final SqmFunction<?> function) {
        this(new NavigablePath(function.toHqlString()), function);
    }
    
    public SqmFunctionPath(final NavigablePath navigablePath, final SqmFunction<?> function) {
        super(navigablePath, determinePathSource(navigablePath, function), null, function.nodeBuilder());
        this.function = function;
    }
    
    private static <X> SqmPathSource<X> determinePathSource(final NavigablePath navigablePath, final SqmFunction<?> function) {
        final SqmExpressible<X> nodeType = (SqmExpressible<X>)function.getNodeType();
        final Class<X> bindableJavaType = nodeType.getBindableJavaType();
        final ManagedType<X> managedType = function.nodeBuilder().getJpaMetamodel().findManagedType(bindableJavaType);
        if (managedType == null) {
            final BasicType<X> basicType = function.nodeBuilder().getTypeConfiguration().getBasicTypeForJavaType(bindableJavaType);
            return new BasicSqmPathSource<X>(navigablePath.getFullPath(), null, basicType, basicType.getRelationalJavaType(), Bindable.BindableType.SINGULAR_ATTRIBUTE, false);
        }
        if (managedType.getPersistenceType() == Type.PersistenceType.EMBEDDABLE) {
            return new EmbeddedSqmPathSource<X>(navigablePath.getFullPath(), null, (EmbeddableDomainType)managedType, Bindable.BindableType.SINGULAR_ATTRIBUTE, false);
        }
        throw new IllegalArgumentException("Unsupported return type for function: " + bindableJavaType.getName());
    }
    
    public SqmFunction<?> getFunction() {
        return this.function;
    }
    
    @Override
    public SqmFunctionPath<T> copy(final SqmCopyContext context) {
        final SqmFunctionPath<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmFunctionPath<T> path = context.registerCopy(this, new SqmFunctionPath(this.getNavigablePath(), (SqmFunction)this.function.copy(context)));
        this.copyTo(path, context);
        return path;
    }
    
    @Override
    public SqmPath<?> resolvePathPart(final String name, final boolean isTerminal, final SqmCreationState creationState) {
        final SqmPath<?> sqmPath = this.get(name);
        creationState.getProcessingStateStack().getCurrent().getPathRegistry().register(sqmPath);
        return sqmPath;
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
        if (!(this.getNodeType().getSqmPathType() instanceof BasicPluralType)) {
            throw new UnsupportedOperationException("Index access is only supported for basic plural types.");
        }
        final QueryEngine queryEngine = creationState.getCreationContext().getQueryEngine();
        final SelfRenderingSqmFunction<?> result = queryEngine.getSqmFunctionRegistry().findFunctionDescriptor("array_get").generateSqmExpression(Arrays.asList(this.function, selector), (ReturnableType<?>)null, queryEngine);
        final SqmFunctionPath<Object> path = new SqmFunctionPath<Object>(result);
        pathRegistry.register(path);
        return path;
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitFunctionPath(this);
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        this.function.appendHqlString(sb);
    }
    
    @Override
    public <S extends T> SqmPath<S> treatAs(final Class<S> treatJavaType) {
        throw new FunctionArgumentException("Embeddable paths cannot be TREAT-ed");
    }
    
    @Override
    public <S extends T> SqmPath<S> treatAs(final EntityDomainType<S> treatTarget) {
        throw new FunctionArgumentException("Embeddable paths cannot be TREAT-ed");
    }
}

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
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionArgumentException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.IdentifiableDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;

public class SqmFkExpression<T> extends AbstractSqmPath<T>
{
    @Deprecated(forRemoval = true)
    public SqmFkExpression(final SqmEntityValuedSimplePath<?> toOnePath, final NodeBuilder criteriaBuilder) {
        this(toOnePath);
    }
    
    public SqmFkExpression(final SqmEntityValuedSimplePath<?> toOnePath) {
        this(toOnePath.getNavigablePath().append("{fk}"), toOnePath);
    }
    
    private SqmFkExpression(final NavigablePath navigablePath, final SqmEntityValuedSimplePath<?> toOnePath) {
        super(navigablePath, pathDomainType(toOnePath).getIdentifierDescriptor(), toOnePath, toOnePath.nodeBuilder());
    }
    
    private static IdentifiableDomainType<?> pathDomainType(final SqmEntityValuedSimplePath<?> toOnePath) {
        return (IdentifiableDomainType)toOnePath.getNodeType();
    }
    
    public SqmEntityValuedSimplePath<?> getToOnePath() {
        return (SqmEntityValuedSimplePath)this.getLhs();
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitFkExpression(this);
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        sb.append("fk(");
        this.getLhs().appendHqlString(sb);
        sb.append(')');
    }
    
    @Override
    public SqmFkExpression<T> copy(final SqmCopyContext context) {
        final SqmFkExpression<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmEntityValuedSimplePath<?> lhsCopy = (SqmEntityValuedSimplePath)this.getLhs().copy(context);
        return context.registerCopy(this, new SqmFkExpression(this.getNavigablePathCopy(lhsCopy), lhsCopy));
    }
    
    @Override
    public <S extends T> SqmPath<S> treatAs(final Class<S> treatJavaType) {
        throw new FunctionArgumentException("Fk paths cannot be TREAT-ed");
    }
    
    @Override
    public <S extends T> SqmPath<S> treatAs(final EntityDomainType<S> treatTarget) {
        throw new FunctionArgumentException("Fk paths cannot be TREAT-ed");
    }
    
    @Override
    public SqmPath<?> resolvePathPart(final String name, final boolean isTerminal, final SqmCreationState creationState) {
        final SqmPath<?> sqmPath = this.get(name);
        creationState.getProcessingStateStack().getCurrent().getPathRegistry().register(sqmPath);
        return sqmPath;
    }
}

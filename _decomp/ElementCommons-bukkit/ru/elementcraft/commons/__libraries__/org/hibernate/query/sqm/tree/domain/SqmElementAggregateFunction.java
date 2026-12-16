// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SemanticPathPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PluralPersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;

public class SqmElementAggregateFunction<T> extends AbstractSqmSpecificPluralPartPath<T>
{
    private final String functionName;
    private final ReturnableType<T> returnableType;
    
    public SqmElementAggregateFunction(final SqmPath<?> pluralDomainPath, final String functionName) {
        super(pluralDomainPath.getNavigablePath().getParent().append(pluralDomainPath.getNavigablePath().getLocalName(), "{" + functionName + "-element}"), pluralDomainPath, (PluralPersistentAttribute)pluralDomainPath.getReferencedPathSource(), ((PluralPersistentAttribute)pluralDomainPath.getReferencedPathSource()).getElementPathSource());
        this.functionName = functionName;
        switch (functionName) {
            case "sum": {
                this.returnableType = (ReturnableType<T>)this.nodeBuilder().getSumReturnTypeResolver().resolveFunctionReturnType(null, (SqmToSqlAstConverter)null, List.of(pluralDomainPath), this.nodeBuilder().getTypeConfiguration());
                break;
            }
            case "avg": {
                this.returnableType = (ReturnableType<T>)this.nodeBuilder().getAvgReturnTypeResolver().resolveFunctionReturnType(null, (SqmToSqlAstConverter)null, List.of(pluralDomainPath), this.nodeBuilder().getTypeConfiguration());
                break;
            }
            default: {
                this.returnableType = null;
                break;
            }
        }
    }
    
    @Override
    public SqmExpressible<T> getExpressible() {
        return (this.returnableType == null) ? super.getExpressible() : this.returnableType;
    }
    
    @Override
    public JavaType<T> getJavaTypeDescriptor() {
        return (this.returnableType == null) ? super.getJavaTypeDescriptor() : this.returnableType.getExpressibleJavaType();
    }
    
    @Override
    public JavaType<T> getNodeJavaType() {
        return (this.returnableType == null) ? super.getNodeJavaType() : this.returnableType.getExpressibleJavaType();
    }
    
    @Override
    public SqmElementAggregateFunction<T> copy(final SqmCopyContext context) {
        final SqmElementAggregateFunction<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmElementAggregateFunction<T> path = context.registerCopy(this, new SqmElementAggregateFunction(this.getLhs().copy(context), this.functionName));
        this.copyTo(path, context);
        return path;
    }
    
    public String getFunctionName() {
        return this.functionName;
    }
    
    @Override
    public SqmPath<?> resolvePathPart(final String name, final boolean isTerminal, final SqmCreationState creationState) {
        final SqmPath<?> sqmPath = this.get(name);
        creationState.getProcessingStateStack().getCurrent().getPathRegistry().register(sqmPath);
        return sqmPath;
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitElementAggregateFunction(this);
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        sb.append(this.functionName).append("(");
        this.getLhs().appendHqlString(sb);
        sb.append(')');
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmFunctionPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SemanticPathPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaFunction;

public abstract class SqmFunction<T> extends AbstractSqmExpression<T> implements JpaFunction<T>, SemanticPathPart
{
    private final String functionName;
    private final SqmFunctionDescriptor functionDescriptor;
    private final List<? extends SqmTypedNode<?>> arguments;
    private SqmFunctionPath<T> functionPath;
    
    public SqmFunction(final String functionName, final SqmFunctionDescriptor functionDescriptor, final SqmExpressible<T> type, final List<? extends SqmTypedNode<?>> arguments, final NodeBuilder criteriaBuilder) {
        super(type, criteriaBuilder);
        this.functionName = functionName;
        this.functionDescriptor = functionDescriptor;
        this.arguments = arguments;
    }
    
    public SqmFunctionDescriptor getFunctionDescriptor() {
        return this.functionDescriptor;
    }
    
    @Override
    public String getFunctionName() {
        return this.functionName;
    }
    
    public List<? extends SqmTypedNode<?>> getArguments() {
        return this.arguments;
    }
    
    public abstract ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression convertToSqlAst(final SqmToSqlAstConverter p0);
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitFunction(this);
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        final String functionName = this.functionName;
        switch (functionName) {
            case "cast": {
                sb.append("cast(");
                ((SqmTypedNode)this.arguments.get(0)).appendHqlString(sb);
                sb.append(" as ");
                ((SqmTypedNode)this.arguments.get(1)).appendHqlString(sb);
                sb.append(')');
                break;
            }
            case "extract": {
                sb.append("extract(");
                ((SqmTypedNode)this.arguments.get(0)).appendHqlString(sb);
                sb.append(" from ");
                ((SqmTypedNode)this.arguments.get(1)).appendHqlString(sb);
                sb.append(')');
                break;
            }
            case "format": {
                sb.append("format(");
                ((SqmTypedNode)this.arguments.get(0)).appendHqlString(sb);
                sb.append(" as ");
                ((SqmTypedNode)this.arguments.get(1)).appendHqlString(sb);
                sb.append(')');
                break;
            }
            case "overlay": {
                sb.append("overlay(");
                ((SqmTypedNode)this.arguments.get(0)).appendHqlString(sb);
                sb.append(" placing ");
                ((SqmTypedNode)this.arguments.get(1)).appendHqlString(sb);
                sb.append(" from ");
                ((SqmTypedNode)this.arguments.get(2)).appendHqlString(sb);
                if (this.arguments.size() == 4) {
                    sb.append(" for ");
                    ((SqmTypedNode)this.arguments.get(3)).appendHqlString(sb);
                }
                sb.append(')');
                break;
            }
            case "trim": {
                sb.append("trim(");
                switch (this.arguments.size()) {
                    case 1: {
                        ((SqmTypedNode)this.arguments.get(0)).appendHqlString(sb);
                        break;
                    }
                    case 2: {
                        ((SqmTypedNode)this.arguments.get(0)).appendHqlString(sb);
                        sb.append(" from ");
                        ((SqmTypedNode)this.arguments.get(1)).appendHqlString(sb);
                        break;
                    }
                    case 3: {
                        ((SqmTypedNode)this.arguments.get(0)).appendHqlString(sb);
                        sb.append(' ');
                        ((SqmTypedNode)this.arguments.get(1)).appendHqlString(sb);
                        sb.append(" from ");
                        ((SqmTypedNode)this.arguments.get(3)).appendHqlString(sb);
                        break;
                    }
                }
                sb.append(')');
                break;
            }
            case "pad": {
                sb.append("pad(");
                ((SqmTypedNode)this.arguments.get(0)).appendHqlString(sb);
                sb.append(" with");
                for (int i = 1; i < this.arguments.size(); ++i) {
                    sb.append(' ');
                    ((SqmTypedNode)this.arguments.get(i)).appendHqlString(sb);
                }
                sb.append(')');
                break;
            }
            case "position": {
                sb.append("position(");
                ((SqmTypedNode)this.arguments.get(0)).appendHqlString(sb);
                sb.append(" in ");
                ((SqmTypedNode)this.arguments.get(1)).appendHqlString(sb);
                sb.append(')');
                break;
            }
            default: {
                sb.append(this.functionName);
                if (this.arguments.isEmpty()) {
                    if (this.functionDescriptor.alwaysIncludesParentheses()) {
                        sb.append("()");
                    }
                    return;
                }
                sb.append('(');
                ((SqmTypedNode)this.arguments.get(0)).appendHqlString(sb);
                for (int i = 1; i < this.arguments.size(); ++i) {
                    sb.append(", ");
                    ((SqmTypedNode)this.arguments.get(i)).appendHqlString(sb);
                }
                sb.append(')');
                break;
            }
        }
    }
    
    private SqmFunctionPath<T> getFunctionPath() {
        SqmFunctionPath<T> path = this.functionPath;
        if (path == null) {
            final SqmFunctionPath<T> functionPath = new SqmFunctionPath<T>(this);
            this.functionPath = functionPath;
            path = functionPath;
        }
        return path;
    }
    
    @Override
    public SemanticPathPart resolvePathPart(final String name, final boolean isTerminal, final SqmCreationState creationState) {
        return this.getFunctionPath().resolvePathPart(name, isTerminal, creationState);
    }
    
    @Override
    public SqmPath<?> resolveIndexedAccess(final SqmExpression<?> selector, final boolean isTerminal, final SqmCreationState creationState) {
        return this.getFunctionPath().resolveIndexedAccess(selector, isTerminal, creationState);
    }
}

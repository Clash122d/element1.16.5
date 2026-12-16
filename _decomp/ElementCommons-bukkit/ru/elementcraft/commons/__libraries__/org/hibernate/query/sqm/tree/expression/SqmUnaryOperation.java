// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.jpa.AbstractJpaTupleElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.UnaryArithmeticOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;

public class SqmUnaryOperation<T> extends AbstractSqmExpression<T> implements SqmSelectableNode<T>
{
    private final UnaryArithmeticOperator operation;
    private final SqmExpression<T> operand;
    
    public SqmUnaryOperation(final UnaryArithmeticOperator operation, final SqmExpression<T> operand) {
        this(operation, (SqmExpression<Object>)operand, operand.nodeBuilder().getTypeConfiguration().getBasicTypeForJavaType(operand.getExpressible().getRelationalJavaType().getJavaType()));
    }
    
    public SqmUnaryOperation(final UnaryArithmeticOperator operation, final SqmExpression<T> operand, final SqmExpressible<T> inherentType) {
        super(inherentType, operand.nodeBuilder());
        this.operation = operation;
        this.operand = operand;
    }
    
    @Override
    public SqmUnaryOperation<T> copy(final SqmCopyContext context) {
        final SqmUnaryOperation<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmUnaryOperation<T> expression = context.registerCopy(this, new SqmUnaryOperation(this.operation, (SqmExpression<Object>)this.operand.copy(context), this.getNodeType()));
        this.copyTo(expression, context);
        return expression;
    }
    
    public SqmExpression getOperand() {
        return this.operand;
    }
    
    public UnaryArithmeticOperator getOperation() {
        return this.operation;
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitUnaryOperationExpression(this);
    }
    
    @Override
    public String asLoggableText() {
        return ((this.operation == UnaryArithmeticOperator.UNARY_MINUS) ? 45 : 43) + this.operand.asLoggableText();
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        sb.append((this.operation == UnaryArithmeticOperator.UNARY_MINUS) ? '-' : '+');
        this.operand.appendHqlString(sb);
    }
}

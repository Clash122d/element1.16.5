// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.jpa.AbstractJpaTupleElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.JpaMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.BinaryArithmeticOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;

public class SqmBinaryArithmetic<T> extends AbstractSqmExpression<T> implements SqmSelectableNode<T>
{
    private final SqmExpression<?> lhsOperand;
    private final BinaryArithmeticOperator operator;
    private final SqmExpression<?> rhsOperand;
    
    public SqmBinaryArithmetic(final BinaryArithmeticOperator operator, final SqmExpression<?> lhsOperand, final SqmExpression<?> rhsOperand, final JpaMetamodel domainModel, final NodeBuilder nodeBuilder) {
        super(domainModel.getTypeConfiguration().resolveArithmeticType(lhsOperand.getExpressible(), rhsOperand.getExpressible(), operator), nodeBuilder);
        this.lhsOperand = lhsOperand;
        this.operator = operator;
        this.rhsOperand = rhsOperand;
        if (lhsOperand.getExpressible() == null && TypeConfiguration.isDuration(rhsOperand.getExpressible()) && (operator == BinaryArithmeticOperator.ADD || operator == BinaryArithmeticOperator.SUBTRACT)) {
            return;
        }
        this.lhsOperand.applyInferableType(rhsOperand.getExpressible());
        this.rhsOperand.applyInferableType(lhsOperand.getExpressible());
    }
    
    public SqmBinaryArithmetic(final BinaryArithmeticOperator operator, final SqmExpression<?> lhsOperand, final SqmExpression<?> rhsOperand, final SqmExpressible<T> expressibleType, final NodeBuilder nodeBuilder) {
        super(expressibleType, nodeBuilder);
        this.operator = operator;
        this.lhsOperand = lhsOperand;
        this.rhsOperand = rhsOperand;
        this.applyInferableType(expressibleType);
    }
    
    @Override
    public SqmBinaryArithmetic<T> copy(final SqmCopyContext context) {
        final SqmBinaryArithmetic<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmBinaryArithmetic<T> expression = context.registerCopy(this, new SqmBinaryArithmetic(this.operator, this.lhsOperand.copy(context), this.rhsOperand.copy(context), this.getNodeType(), this.nodeBuilder()));
        this.copyTo(expression, context);
        return expression;
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitBinaryArithmeticExpression(this);
    }
    
    public SqmExpression<?> getLeftHandOperand() {
        return this.lhsOperand;
    }
    
    public BinaryArithmeticOperator getOperator() {
        return this.operator;
    }
    
    public SqmExpression<?> getRightHandOperand() {
        return this.rhsOperand;
    }
    
    @Override
    protected void internalApplyInferableType(final SqmExpressible<?> type) {
        this.rhsOperand.applyInferableType(type);
        this.lhsOperand.applyInferableType(type);
        super.internalApplyInferableType(type);
    }
    
    @Override
    public String asLoggableText() {
        return this.getOperator().toLoggableText(this.lhsOperand.asLoggableText(), this.rhsOperand.asLoggableText());
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        this.lhsOperand.appendHqlString(sb);
        sb.append(' ');
        sb.append(this.operator.getOperatorSqlText());
        sb.append(' ');
        this.rhsOperand.appendHqlString(sb);
    }
}

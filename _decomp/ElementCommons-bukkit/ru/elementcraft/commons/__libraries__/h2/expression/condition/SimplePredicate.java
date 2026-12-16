// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.condition;

import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.expression.ValueExpression;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public abstract class SimplePredicate extends Condition
{
    Expression left;
    final boolean not;
    final boolean whenOperand;
    
    SimplePredicate(final Expression left, final boolean not, final boolean whenOperand) {
        this.left = left;
        this.not = not;
        this.whenOperand = whenOperand;
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.left = this.left.optimize(sessionLocal);
        if (!this.whenOperand && this.left.isConstant()) {
            return ValueExpression.getBoolean(this.getValue(sessionLocal));
        }
        return this;
    }
    
    @Override
    public void setEvaluatable(final TableFilter tableFilter, final boolean b) {
        this.left.setEvaluatable(tableFilter, b);
    }
    
    @Override
    public final boolean needParentheses() {
        return true;
    }
    
    @Override
    public void updateAggregate(final SessionLocal sessionLocal, final int n) {
        this.left.updateAggregate(sessionLocal, n);
    }
    
    @Override
    public void mapColumns(final ColumnResolver columnResolver, final int n, final int n2) {
        this.left.mapColumns(columnResolver, n, n2);
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        return this.left.isEverything(expressionVisitor);
    }
    
    @Override
    public int getCost() {
        return this.left.getCost() + 1;
    }
    
    @Override
    public int getSubexpressionCount() {
        return 1;
    }
    
    @Override
    public Expression getSubexpression(final int n) {
        if (n == 0) {
            return this.left;
        }
        throw new IndexOutOfBoundsException();
    }
    
    @Override
    public final boolean isWhenConditionOperand() {
        return this.whenOperand;
    }
}

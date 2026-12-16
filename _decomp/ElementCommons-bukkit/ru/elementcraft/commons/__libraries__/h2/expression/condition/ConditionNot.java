// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.condition;

import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.expression.ValueExpression;
import ru.elementcraft.commons.__libraries__.h2.expression.TypedValueExpression;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public class ConditionNot extends Condition
{
    private Expression condition;
    
    public ConditionNot(final Expression condition) {
        this.condition = condition;
    }
    
    @Override
    public Expression getNotIfPossible(final SessionLocal sessionLocal) {
        return Condition.castToBoolean(sessionLocal, this.condition.optimize(sessionLocal));
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        final Value value = this.condition.getValue(sessionLocal);
        if (value == ValueNull.INSTANCE) {
            return value;
        }
        return value.convertToBoolean().negate();
    }
    
    @Override
    public void mapColumns(final ColumnResolver columnResolver, final int n, final int n2) {
        this.condition.mapColumns(columnResolver, n, n2);
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        final Expression notIfPossible = this.condition.getNotIfPossible(sessionLocal);
        if (notIfPossible != null) {
            return notIfPossible.optimize(sessionLocal);
        }
        final Expression optimize = this.condition.optimize(sessionLocal);
        if (!optimize.isConstant()) {
            this.condition = optimize;
            return this;
        }
        final Value value = optimize.getValue(sessionLocal);
        if (value == ValueNull.INSTANCE) {
            return TypedValueExpression.UNKNOWN;
        }
        return ValueExpression.getBoolean(!value.getBoolean());
    }
    
    @Override
    public void setEvaluatable(final TableFilter tableFilter, final boolean b) {
        this.condition.setEvaluatable(tableFilter, b);
    }
    
    @Override
    public boolean needParentheses() {
        return true;
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        return this.condition.getSQL(sb.append("NOT "), n, 0);
    }
    
    @Override
    public void updateAggregate(final SessionLocal sessionLocal, final int n) {
        this.condition.updateAggregate(sessionLocal, n);
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        return this.condition.isEverything(expressionVisitor);
    }
    
    @Override
    public int getCost() {
        return this.condition.getCost();
    }
    
    @Override
    public int getSubexpressionCount() {
        return 1;
    }
    
    @Override
    public Expression getSubexpression(final int n) {
        if (n == 0) {
            return this.condition;
        }
        throw new IndexOutOfBoundsException();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.condition;

import ru.elementcraft.commons.__libraries__.h2.expression.TypedValueExpression;
import java.util.List;
import ru.elementcraft.commons.__libraries__.h2.index.IndexCondition;
import ru.elementcraft.commons.__libraries__.h2.expression.ValueExpression;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionColumn;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBoolean;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public final class BooleanTest extends SimplePredicate
{
    private final Boolean right;
    
    public BooleanTest(final Expression expression, final boolean b, final boolean b2, final Boolean right) {
        super(expression, b, b2);
        this.right = right;
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        return this.getWhenSQL(this.left.getSQL(sb, n, 0), n);
    }
    
    @Override
    public StringBuilder getWhenSQL(final StringBuilder sb, final int n) {
        return sb.append(this.not ? " IS NOT " : " IS ").append((this.right == null) ? "UNKNOWN" : (this.right ? "TRUE" : "FALSE"));
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        return ValueBoolean.get(this.getValue(this.left.getValue(sessionLocal)));
    }
    
    @Override
    public boolean getWhenValue(final SessionLocal sessionLocal, final Value value) {
        if (!this.whenOperand) {
            return super.getWhenValue(sessionLocal, value);
        }
        return this.getValue(value);
    }
    
    private boolean getValue(final Value value) {
        return ((value == ValueNull.INSTANCE) ? (this.right == null) : (this.right != null && this.right == value.getBoolean())) ^ this.not;
    }
    
    @Override
    public Expression getNotIfPossible(final SessionLocal sessionLocal) {
        if (this.whenOperand) {
            return null;
        }
        return new BooleanTest(this.left, !this.not, false, this.right);
    }
    
    @Override
    public void createIndexConditions(final SessionLocal sessionLocal, final TableFilter tableFilter) {
        if (this.whenOperand || !tableFilter.getTable().isQueryComparable()) {
            return;
        }
        if (this.left instanceof ExpressionColumn) {
            final ExpressionColumn expressionColumn = (ExpressionColumn)this.left;
            if (expressionColumn.getType().getValueType() == 8 && tableFilter == expressionColumn.getTableFilter()) {
                if (this.not) {
                    if (this.right == null && expressionColumn.getColumn().isNullable()) {
                        final ArrayList list = new ArrayList(2);
                        list.add(ValueExpression.FALSE);
                        list.add(ValueExpression.TRUE);
                        tableFilter.addIndexCondition(IndexCondition.getInList(expressionColumn, list));
                    }
                }
                else {
                    tableFilter.addIndexCondition(IndexCondition.get(6, expressionColumn, (this.right == null) ? TypedValueExpression.UNKNOWN : ValueExpression.getBoolean(this.right)));
                }
            }
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.condition;

import ru.elementcraft.commons.__libraries__.h2.index.IndexCondition;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionColumn;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.ValueRow;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBoolean;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.expression.ValueExpression;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionList;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public final class NullPredicate extends SimplePredicate
{
    private boolean optimized;
    
    public NullPredicate(final Expression expression, final boolean b, final boolean b2) {
        super(expression, b, b2);
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        return this.getWhenSQL(this.left.getSQL(sb, n, 0), n);
    }
    
    @Override
    public StringBuilder getWhenSQL(final StringBuilder sb, final int n) {
        return sb.append(this.not ? " IS NOT NULL" : " IS NULL");
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        if (this.optimized) {
            return this;
        }
        final Expression optimize = super.optimize(sessionLocal);
        if (optimize != this) {
            return optimize;
        }
        this.optimized = true;
        if (!this.whenOperand && this.left instanceof ExpressionList) {
            final ExpressionList list = (ExpressionList)this.left;
            if (!list.isArray()) {
                int i = 0;
                final int subexpressionCount = list.getSubexpressionCount();
                while (i < subexpressionCount) {
                    if (list.getSubexpression(i).isNullConstant()) {
                        if (this.not) {
                            return ValueExpression.FALSE;
                        }
                        final ArrayList list2 = new ArrayList<Expression>(subexpressionCount - 1);
                        for (int j = 0; j < i; ++j) {
                            list2.add(list.getSubexpression(j));
                        }
                        for (int k = i + 1; k < subexpressionCount; ++k) {
                            final Expression subexpression = list.getSubexpression(k);
                            if (!subexpression.isNullConstant()) {
                                list2.add(subexpression);
                            }
                        }
                        this.left = ((list2.size() == 1) ? list2.get(0) : new ExpressionList(list2.toArray(new Expression[0]), false));
                        break;
                    }
                    else {
                        ++i;
                    }
                }
            }
        }
        return this;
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
        if (value.getType().getValueType() == 41) {
            final Value[] list = ((ValueRow)value).getList();
            for (int length = list.length, i = 0; i < length; ++i) {
                if (list[i] != ValueNull.INSTANCE ^ this.not) {
                    return false;
                }
            }
            return true;
        }
        return value == ValueNull.INSTANCE ^ this.not;
    }
    
    @Override
    public Expression getNotIfPossible(final SessionLocal sessionLocal) {
        if (this.whenOperand) {
            return null;
        }
        final Expression optimize = this.optimize(sessionLocal);
        if (optimize != this) {
            return optimize.getNotIfPossible(sessionLocal);
        }
        switch (this.left.getType().getValueType()) {
            case -1:
            case 41: {
                return null;
            }
            default: {
                return new NullPredicate(this.left, !this.not, false);
            }
        }
    }
    
    @Override
    public void createIndexConditions(final SessionLocal sessionLocal, final TableFilter tableFilter) {
        if (this.not || this.whenOperand || !tableFilter.getTable().isQueryComparable()) {
            return;
        }
        if (this.left instanceof ExpressionColumn) {
            createNullIndexCondition(tableFilter, (ExpressionColumn)this.left);
        }
        else if (this.left instanceof ExpressionList) {
            final ExpressionList list = (ExpressionList)this.left;
            if (!list.isArray()) {
                for (int i = 0; i < list.getSubexpressionCount(); ++i) {
                    final Expression subexpression = list.getSubexpression(i);
                    if (subexpression instanceof ExpressionColumn) {
                        createNullIndexCondition(tableFilter, (ExpressionColumn)subexpression);
                    }
                }
            }
        }
    }
    
    private static void createNullIndexCondition(final TableFilter tableFilter, final ExpressionColumn expressionColumn) {
        if (tableFilter == expressionColumn.getTableFilter() && expressionColumn.getType().getValueType() != 41) {
            tableFilter.addIndexCondition(IndexCondition.get(6, expressionColumn, ValueExpression.NULL));
        }
    }
}

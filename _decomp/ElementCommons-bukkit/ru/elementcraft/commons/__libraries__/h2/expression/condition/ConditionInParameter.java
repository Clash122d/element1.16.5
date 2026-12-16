// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.condition;

import ru.elementcraft.commons.__libraries__.h2.expression.ValueExpression;
import ru.elementcraft.commons.__libraries__.h2.value.ValueArray;
import java.util.AbstractList;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import java.util.List;
import ru.elementcraft.commons.__libraries__.h2.index.IndexCondition;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionColumn;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.expression.TypedValueExpression;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBoolean;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Parameter;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public final class ConditionInParameter extends Condition
{
    private Expression left;
    private boolean not;
    private boolean whenOperand;
    private final Parameter parameter;
    
    static Value getValue(final SessionLocal sessionLocal, final Value value, final boolean b, final Value value2) {
        boolean b2 = false;
        if (value2.containsNull()) {
            b2 = true;
        }
        else {
            final Value[] list = value2.convertToAnyArray(sessionLocal).getList();
            for (int length = list.length, i = 0; i < length; ++i) {
                final Value compare = Comparison.compare(sessionLocal, value, list[i], 0);
                if (compare == ValueNull.INSTANCE) {
                    b2 = true;
                }
                else if (compare == ValueBoolean.TRUE) {
                    return ValueBoolean.get(!b);
                }
            }
        }
        if (b2) {
            return ValueNull.INSTANCE;
        }
        return ValueBoolean.get(b);
    }
    
    public ConditionInParameter(final Expression left, final boolean not, final boolean whenOperand, final Parameter parameter) {
        this.left = left;
        this.not = not;
        this.whenOperand = whenOperand;
        this.parameter = parameter;
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        final Value value = this.left.getValue(sessionLocal);
        if (value == ValueNull.INSTANCE) {
            return ValueNull.INSTANCE;
        }
        return getValue(sessionLocal, value, this.not, this.parameter.getValue(sessionLocal));
    }
    
    @Override
    public boolean getWhenValue(final SessionLocal sessionLocal, final Value value) {
        if (!this.whenOperand) {
            return super.getWhenValue(sessionLocal, value);
        }
        return value != ValueNull.INSTANCE && getValue(sessionLocal, value, this.not, this.parameter.getValue(sessionLocal)).isTrue();
    }
    
    @Override
    public boolean isWhenConditionOperand() {
        return this.whenOperand;
    }
    
    @Override
    public void mapColumns(final ColumnResolver columnResolver, final int n, final int n2) {
        this.left.mapColumns(columnResolver, n, n2);
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.left = this.left.optimize(sessionLocal);
        if (!this.whenOperand && this.left.isNullConstant()) {
            return TypedValueExpression.UNKNOWN;
        }
        return this;
    }
    
    @Override
    public Expression getNotIfPossible(final SessionLocal sessionLocal) {
        if (this.whenOperand) {
            return null;
        }
        return new ConditionInParameter(this.left, !this.not, false, this.parameter);
    }
    
    @Override
    public void createIndexConditions(final SessionLocal sessionLocal, final TableFilter tableFilter) {
        if (this.not || this.whenOperand || !(this.left instanceof ExpressionColumn)) {
            return;
        }
        final ExpressionColumn expressionColumn = (ExpressionColumn)this.left;
        if (tableFilter != expressionColumn.getTableFilter()) {
            return;
        }
        tableFilter.addIndexCondition(IndexCondition.getInList(expressionColumn, new ParameterList(this.parameter)));
    }
    
    @Override
    public void setEvaluatable(final TableFilter tableFilter, final boolean b) {
        this.left.setEvaluatable(tableFilter, b);
    }
    
    @Override
    public boolean needParentheses() {
        return true;
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        if (this.not) {
            sb.append("NOT (");
        }
        this.left.getSQL(sb, n, 0);
        this.parameter.getSQL(sb.append(" = ANY("), n, 0).append(')');
        if (this.not) {
            sb.append(')');
        }
        return sb;
    }
    
    @Override
    public StringBuilder getWhenSQL(final StringBuilder sb, final int n) {
        if (this.not) {
            sb.append(" NOT IN(UNNEST(");
            this.parameter.getSQL(sb, n, 0).append("))");
        }
        else {
            sb.append(" = ANY(");
            this.parameter.getSQL(sb, n, 0).append(')');
        }
        return sb;
    }
    
    @Override
    public void updateAggregate(final SessionLocal sessionLocal, final int n) {
        this.left.updateAggregate(sessionLocal, n);
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        return this.left.isEverything(expressionVisitor) && this.parameter.isEverything(expressionVisitor);
    }
    
    @Override
    public int getCost() {
        return this.left.getCost();
    }
    
    private static final class ParameterList extends AbstractList<Expression>
    {
        private final Parameter parameter;
        
        ParameterList(final Parameter parameter) {
            this.parameter = parameter;
        }
        
        @Override
        public Expression get(final int n) {
            final Value paramValue = this.parameter.getParamValue();
            if (paramValue instanceof ValueArray) {
                return ValueExpression.get(((ValueArray)paramValue).getList()[n]);
            }
            if (n != 0) {
                throw new IndexOutOfBoundsException();
            }
            return ValueExpression.get(paramValue);
        }
        
        @Override
        public int size() {
            if (!this.parameter.isValueSet()) {
                return 0;
            }
            final Value paramValue = this.parameter.getParamValue();
            if (paramValue instanceof ValueArray) {
                return ((ValueArray)paramValue).getList().length;
            }
            return 1;
        }
    }
}

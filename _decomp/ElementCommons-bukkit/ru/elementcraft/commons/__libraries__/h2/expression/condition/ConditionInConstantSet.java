// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.condition;

import java.util.Collection;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import java.util.List;
import ru.elementcraft.commons.__libraries__.h2.index.IndexCondition;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionColumn;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBoolean;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import java.util.Iterator;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import java.util.TreeSet;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public final class ConditionInConstantSet extends Condition
{
    private Expression left;
    private final boolean not;
    private final boolean whenOperand;
    private final ArrayList<Expression> valueList;
    private final TreeSet<Value> valueSet;
    private boolean hasNull;
    private final TypeInfo type;
    
    ConditionInConstantSet(final SessionLocal sessionLocal, final Expression left, final boolean not, final boolean whenOperand, final ArrayList<Expression> valueList) {
        this.left = left;
        this.not = not;
        this.whenOperand = whenOperand;
        this.valueList = valueList;
        this.valueSet = new TreeSet<Value>(sessionLocal.getDatabase().getCompareMode());
        TypeInfo type = left.getType();
        final Iterator<Expression> iterator = valueList.iterator();
        while (iterator.hasNext()) {
            type = TypeInfo.getHigherType(type, iterator.next().getType());
        }
        this.type = type;
        final Iterator<Expression> iterator2 = valueList.iterator();
        while (iterator2.hasNext()) {
            this.add(iterator2.next().getValue(sessionLocal), sessionLocal);
        }
    }
    
    private void add(Value convertTo, final SessionLocal sessionLocal) {
        if ((convertTo = convertTo.convertTo(this.type, sessionLocal)).containsNull()) {
            this.hasNull = true;
        }
        else {
            this.valueSet.add(convertTo);
        }
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        return this.getValue(this.left.getValue(sessionLocal), sessionLocal);
    }
    
    @Override
    public boolean getWhenValue(final SessionLocal sessionLocal, final Value value) {
        if (!this.whenOperand) {
            return super.getWhenValue(sessionLocal, value);
        }
        return this.getValue(value, sessionLocal).isTrue();
    }
    
    private Value getValue(Value convertTo, final SessionLocal sessionLocal) {
        if ((convertTo = convertTo.convertTo(this.type, sessionLocal)).containsNull()) {
            return ValueNull.INSTANCE;
        }
        final boolean contains = this.valueSet.contains(convertTo);
        if (!contains && this.hasNull) {
            return ValueNull.INSTANCE;
        }
        return ValueBoolean.get(this.not ^ contains);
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
        return this;
    }
    
    @Override
    public Expression getNotIfPossible(final SessionLocal sessionLocal) {
        if (this.whenOperand) {
            return null;
        }
        return new ConditionInConstantSet(sessionLocal, this.left, !this.not, false, this.valueList);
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
        if (sessionLocal.getDatabase().getSettings().optimizeInList) {
            final TypeInfo type = expressionColumn.getType();
            if (TypeInfo.haveSameOrdering(type, TypeInfo.getHigherType(type, this.type))) {
                tableFilter.addIndexCondition(IndexCondition.getInList(expressionColumn, this.valueList));
            }
        }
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
        return this.getWhenSQL(this.left.getSQL(sb, n, 0), n);
    }
    
    @Override
    public StringBuilder getWhenSQL(final StringBuilder sb, final int n) {
        if (this.not) {
            sb.append(" NOT");
        }
        return Expression.writeExpressions(sb.append(" IN("), this.valueList, n).append(')');
    }
    
    @Override
    public void updateAggregate(final SessionLocal sessionLocal, final int n) {
        this.left.updateAggregate(sessionLocal, n);
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        return this.left.isEverything(expressionVisitor);
    }
    
    @Override
    public int getCost() {
        return this.left.getCost();
    }
    
    Expression getAdditional(final SessionLocal sessionLocal, final Comparison comparison) {
        if (!this.not && !this.whenOperand && this.left.isEverything(ExpressionVisitor.DETERMINISTIC_VISITOR)) {
            final Expression ifEquals = comparison.getIfEquals(this.left);
            if (ifEquals != null && ifEquals.isConstant()) {
                final ArrayList list = new ArrayList(this.valueList.size() + 1);
                list.addAll(this.valueList);
                list.add(ifEquals);
                return new ConditionInConstantSet(sessionLocal, this.left, false, false, list);
            }
        }
        return null;
    }
    
    @Override
    public int getSubexpressionCount() {
        return 1 + this.valueList.size();
    }
    
    @Override
    public Expression getSubexpression(final int n) {
        if (n == 0) {
            return this.left;
        }
        if (n > 0 && n <= this.valueList.size()) {
            return this.valueList.get(n - 1);
        }
        throw new IndexOutOfBoundsException();
    }
}

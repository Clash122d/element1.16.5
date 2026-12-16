// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.condition;

import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.h2.index.IndexCondition;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.expression.ValueExpression;
import ru.elementcraft.commons.__libraries__.h2.expression.Parameter;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionColumn;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.expression.TypedValueExpression;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBoolean;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public final class ConditionIn extends Condition
{
    private Expression left;
    private final boolean not;
    private final boolean whenOperand;
    private final ArrayList<Expression> valueList;
    
    public ConditionIn(final Expression left, final boolean not, final boolean whenOperand, final ArrayList<Expression> valueList) {
        this.left = left;
        this.not = not;
        this.whenOperand = whenOperand;
        this.valueList = valueList;
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        return this.getValue(sessionLocal, this.left.getValue(sessionLocal));
    }
    
    @Override
    public boolean getWhenValue(final SessionLocal sessionLocal, final Value value) {
        if (!this.whenOperand) {
            return super.getWhenValue(sessionLocal, value);
        }
        return this.getValue(sessionLocal, value).isTrue();
    }
    
    private Value getValue(final SessionLocal sessionLocal, final Value value) {
        if (value.containsNull()) {
            return ValueNull.INSTANCE;
        }
        boolean b = false;
        final Iterator<Expression> iterator = this.valueList.iterator();
        while (iterator.hasNext()) {
            final Value compare = Comparison.compare(sessionLocal, value, iterator.next().getValue(sessionLocal), 0);
            if (compare == ValueNull.INSTANCE) {
                b = true;
            }
            else {
                if (compare == ValueBoolean.TRUE) {
                    return ValueBoolean.get(!this.not);
                }
                continue;
            }
        }
        if (b) {
            return ValueNull.INSTANCE;
        }
        return ValueBoolean.get(this.not);
    }
    
    @Override
    public boolean isWhenConditionOperand() {
        return this.whenOperand;
    }
    
    @Override
    public void mapColumns(final ColumnResolver columnResolver, final int n, final int n2) {
        this.left.mapColumns(columnResolver, n, n2);
        final Iterator<Expression> iterator = this.valueList.iterator();
        while (iterator.hasNext()) {
            iterator.next().mapColumns(columnResolver, n, n2);
        }
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.left = this.left.optimize(sessionLocal);
        final boolean b = !this.whenOperand && this.left.isConstant();
        if (b && this.left.isNullConstant()) {
            return TypedValueExpression.UNKNOWN;
        }
        boolean b2 = true;
        boolean b3 = true;
        final TypeInfo type = this.left.getType();
        for (int i = 0; i < this.valueList.size(); ++i) {
            final Expression optimize = this.valueList.get(i).optimize(sessionLocal);
            TypeInfo.checkComparable(type, optimize.getType());
            if (optimize.isConstant() && !optimize.getValue(sessionLocal).containsNull()) {
                b3 = false;
            }
            if (b2 && !optimize.isConstant()) {
                b2 = false;
            }
            if (this.left instanceof ExpressionColumn && optimize instanceof Parameter) {
                ((Parameter)optimize).setColumn(((ExpressionColumn)this.left).getColumn());
            }
            this.valueList.set(i, optimize);
        }
        return this.optimize2(sessionLocal, b, b2, b3, this.valueList);
    }
    
    private Expression optimize2(final SessionLocal sessionLocal, final boolean b, final boolean b2, final boolean b3, final ArrayList<Expression> list) {
        if (b && b2) {
            return ValueExpression.getBoolean(this.getValue(sessionLocal));
        }
        if (list.size() == 1) {
            return new Comparison(this.not ? 1 : 0, this.left, list.get(0), this.whenOperand).optimize(sessionLocal);
        }
        if (!b2 || b3) {
            return this;
        }
        final int valueType = this.left.getType().getValueType();
        if (valueType == -1) {
            return this;
        }
        if (valueType == 36 && !(this.left instanceof ExpressionColumn)) {
            return this;
        }
        return new ConditionInConstantSet(sessionLocal, this.left, this.not, this.whenOperand, list).optimize(sessionLocal);
    }
    
    @Override
    public Expression getNotIfPossible(final SessionLocal sessionLocal) {
        if (this.whenOperand) {
            return null;
        }
        return new ConditionIn(this.left, !this.not, false, this.valueList);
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
            final ExpressionVisitor notFromResolverVisitor = ExpressionVisitor.getNotFromResolverVisitor(tableFilter);
            final TypeInfo type = expressionColumn.getType();
            for (final Expression expression : this.valueList) {
                if (!expression.isEverything(notFromResolverVisitor) || !TypeInfo.haveSameOrdering(type, TypeInfo.getHigherType(type, expression.getType()))) {
                    return;
                }
            }
            tableFilter.addIndexCondition(IndexCondition.getInList(expressionColumn, this.valueList));
        }
    }
    
    @Override
    public void setEvaluatable(final TableFilter tableFilter, final boolean b) {
        this.left.setEvaluatable(tableFilter, b);
        final Iterator<Expression> iterator = this.valueList.iterator();
        while (iterator.hasNext()) {
            iterator.next().setEvaluatable(tableFilter, b);
        }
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
        final Iterator<Expression> iterator = this.valueList.iterator();
        while (iterator.hasNext()) {
            iterator.next().updateAggregate(sessionLocal, n);
        }
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        return this.left.isEverything(expressionVisitor) && this.areAllValues(expressionVisitor);
    }
    
    private boolean areAllValues(final ExpressionVisitor expressionVisitor) {
        final Iterator<Expression> iterator = this.valueList.iterator();
        while (iterator.hasNext()) {
            if (!iterator.next().isEverything(expressionVisitor)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public int getCost() {
        int cost = this.left.getCost();
        final Iterator<Expression> iterator = this.valueList.iterator();
        while (iterator.hasNext()) {
            cost += iterator.next().getCost();
        }
        return cost;
    }
    
    Expression getAdditional(final Comparison comparison) {
        if (!this.not && !this.whenOperand && this.left.isEverything(ExpressionVisitor.DETERMINISTIC_VISITOR)) {
            final Expression ifEquals = comparison.getIfEquals(this.left);
            if (ifEquals != null) {
                final ArrayList list = new ArrayList(this.valueList.size() + 1);
                list.addAll(this.valueList);
                list.add(ifEquals);
                return new ConditionIn(this.left, false, false, list);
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

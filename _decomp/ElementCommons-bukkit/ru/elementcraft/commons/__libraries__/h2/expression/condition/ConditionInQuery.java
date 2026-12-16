// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.condition;

import ru.elementcraft.commons.__libraries__.h2.index.IndexCondition;
import ru.elementcraft.commons.__libraries__.h2.value.DataType;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionColumn;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import ru.elementcraft.commons.__libraries__.h2.value.ValueRow;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBoolean;
import ru.elementcraft.commons.__libraries__.h2.result.LocalResult;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.command.query.Query;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public final class ConditionInQuery extends PredicateWithSubquery
{
    private Expression left;
    private final boolean not;
    private final boolean whenOperand;
    private final boolean all;
    private final int compareType;
    
    public ConditionInQuery(final Expression left, final boolean not, final boolean whenOperand, final Query query, final boolean all, final int compareType) {
        super(query);
        this.left = left;
        this.not = not;
        this.whenOperand = whenOperand;
        query.setRandomAccessResult(true);
        query.setNeverLazy(true);
        query.setDistinctIfPossible();
        this.all = all;
        this.compareType = compareType;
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
    
    private Value getValue(final SessionLocal session, Value value) {
        this.query.setSession(session);
        final LocalResult localResult = (LocalResult)this.query.query(0L);
        if (!localResult.hasNext()) {
            return ValueBoolean.get(this.not ^ this.all);
        }
        if ((this.compareType & 0xFFFFFFFE) == 0x6) {
            return this.getNullSafeValueSlow(session, localResult, value);
        }
        if (value.containsNull()) {
            return ValueNull.INSTANCE;
        }
        if (this.all || this.compareType != 0 || !session.getDatabase().getSettings().optimizeInSelect) {
            return this.getValueSlow(session, localResult, value);
        }
        final int columnCount = this.query.getColumnCount();
        if (columnCount != 1) {
            final Value[] list = value.convertToAnyRow().getList();
            if (columnCount == list.length && localResult.containsDistinct(list)) {
                return ValueBoolean.get(!this.not);
            }
        }
        else {
            if (localResult.getColumnType(0).getValueType() == 0) {
                return ValueNull.INSTANCE;
            }
            if (value.getValueType() == 41) {
                value = ((ValueRow)value).getList()[0];
            }
            if (localResult.containsDistinct(new Value[] { value })) {
                return ValueBoolean.get(!this.not);
            }
        }
        if (localResult.containsNull()) {
            return ValueNull.INSTANCE;
        }
        return ValueBoolean.get(this.not);
    }
    
    private Value getValueSlow(final SessionLocal sessionLocal, final ResultInterface resultInterface, final Value value) {
        final boolean b = value.getValueType() != 41 && this.query.getColumnCount() == 1;
        boolean b2 = false;
        final ValueBoolean value2 = ValueBoolean.get(!this.all);
        while (resultInterface.next()) {
            final Value[] currentRow = resultInterface.currentRow();
            final Value compare = Comparison.compare(sessionLocal, value, b ? currentRow[0] : ValueRow.get(currentRow), this.compareType);
            if (compare == ValueNull.INSTANCE) {
                b2 = true;
            }
            else {
                if (compare == value2) {
                    return ValueBoolean.get(this.not == this.all);
                }
                continue;
            }
        }
        if (b2) {
            return ValueNull.INSTANCE;
        }
        return ValueBoolean.get(this.not ^ this.all);
    }
    
    private Value getNullSafeValueSlow(final SessionLocal sessionLocal, final ResultInterface resultInterface, final Value value) {
        final boolean b = value.getValueType() != 41 && this.query.getColumnCount() == 1;
        final boolean b2 = this.all == (this.compareType == 7);
        while (resultInterface.next()) {
            final Value[] currentRow = resultInterface.currentRow();
            if (sessionLocal.areEqual(value, b ? currentRow[0] : ValueRow.get(currentRow)) == b2) {
                return ValueBoolean.get(this.not == this.all);
            }
        }
        return ValueBoolean.get(this.not ^ this.all);
    }
    
    @Override
    public boolean isWhenConditionOperand() {
        return this.whenOperand;
    }
    
    @Override
    public Expression getNotIfPossible(final SessionLocal sessionLocal) {
        if (this.whenOperand) {
            return null;
        }
        return new ConditionInQuery(this.left, !this.not, false, this.query, this.all, this.compareType);
    }
    
    @Override
    public void mapColumns(final ColumnResolver columnResolver, final int n, final int n2) {
        this.left.mapColumns(columnResolver, n, n2);
        super.mapColumns(columnResolver, n, n2);
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        super.optimize(sessionLocal);
        this.left = this.left.optimize(sessionLocal);
        TypeInfo.checkComparable(this.left.getType(), this.query.getRowDataType());
        return this;
    }
    
    @Override
    public void setEvaluatable(final TableFilter tableFilter, final boolean b) {
        this.left.setEvaluatable(tableFilter, b);
        super.setEvaluatable(tableFilter, b);
    }
    
    @Override
    public boolean needParentheses() {
        return true;
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        final boolean b = this.not && (this.all || this.compareType != 0);
        if (b) {
            sb.append("NOT (");
        }
        this.left.getSQL(sb, n, 0);
        this.getWhenSQL(sb, n);
        if (b) {
            sb.append(')');
        }
        return sb;
    }
    
    @Override
    public StringBuilder getWhenSQL(final StringBuilder sb, final int n) {
        if (this.all) {
            sb.append(Comparison.COMPARE_TYPES[this.compareType]).append(" ALL");
        }
        else if (this.compareType == 0) {
            if (this.not) {
                sb.append(" NOT");
            }
            sb.append(" IN");
        }
        else {
            sb.append(' ').append(Comparison.COMPARE_TYPES[this.compareType]).append(" ANY");
        }
        return super.getUnenclosedSQL(sb, n);
    }
    
    @Override
    public void updateAggregate(final SessionLocal sessionLocal, final int n) {
        this.left.updateAggregate(sessionLocal, n);
        super.updateAggregate(sessionLocal, n);
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        return this.left.isEverything(expressionVisitor) && super.isEverything(expressionVisitor);
    }
    
    @Override
    public int getCost() {
        return this.left.getCost() + super.getCost();
    }
    
    @Override
    public void createIndexConditions(final SessionLocal sessionLocal, final TableFilter tableFilter) {
        if (!sessionLocal.getDatabase().getSettings().optimizeInList) {
            return;
        }
        if (this.not || this.compareType != 0) {
            return;
        }
        if (this.query.getColumnCount() != 1) {
            return;
        }
        if (!(this.left instanceof ExpressionColumn)) {
            return;
        }
        final TypeInfo type = this.left.getType();
        final TypeInfo type2 = this.query.getExpressions().get(0).getType();
        if (!TypeInfo.haveSameOrdering(type, TypeInfo.getHigherType(type, type2))) {
            return;
        }
        final int valueType = type.getValueType();
        if (!DataType.hasTotalOrdering(valueType) && valueType != type2.getValueType()) {
            return;
        }
        final ExpressionColumn expressionColumn = (ExpressionColumn)this.left;
        if (tableFilter != expressionColumn.getTableFilter()) {
            return;
        }
        if (!this.query.isEverything(ExpressionVisitor.getNotFromResolverVisitor(tableFilter))) {
            return;
        }
        tableFilter.addIndexCondition(IndexCondition.getInQuery(expressionColumn, this.query));
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.condition;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.index.IndexCondition;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfoGeometry;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBoolean;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.expression.ValueExpression;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.expression.TypedValueExpression;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.expression.Parameter;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionColumn;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.DataType;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.aggregate.AggregateType;
import ru.elementcraft.commons.__libraries__.h2.expression.aggregate.Aggregate;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public final class Comparison extends Condition
{
    public static final int EQUAL = 0;
    public static final int NOT_EQUAL = 1;
    public static final int SMALLER = 2;
    public static final int BIGGER = 3;
    public static final int SMALLER_EQUAL = 4;
    public static final int BIGGER_EQUAL = 5;
    public static final int EQUAL_NULL_SAFE = 6;
    public static final int NOT_EQUAL_NULL_SAFE = 7;
    public static final int SPATIAL_INTERSECTS = 8;
    static final String[] COMPARE_TYPES;
    public static final int FALSE = 9;
    public static final int IN_LIST = 10;
    public static final int IN_QUERY = 11;
    private int compareType;
    private Expression left;
    private Expression right;
    private final boolean whenOperand;
    
    public Comparison(final int compareType, final Expression left, final Expression right, final boolean whenOperand) {
        this.left = left;
        this.right = right;
        this.compareType = compareType;
        this.whenOperand = whenOperand;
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
        sb.append(' ').append(Comparison.COMPARE_TYPES[this.compareType]).append(' ');
        return this.right.getSQL(sb, n, (this.right instanceof Aggregate && ((Aggregate)this.right).getAggregateType() == AggregateType.ANY) ? 1 : 0);
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.left = this.left.optimize(sessionLocal);
        this.right = this.right.optimize(sessionLocal);
        final TypeInfo type = this.left.getType();
        final TypeInfo type2 = this.right.getType();
        Label_0151: {
            if (sessionLocal.getMode().numericWithBooleanComparison) {
                switch (this.compareType) {
                    case 0:
                    case 1:
                    case 6:
                    case 7: {
                        final int valueType = type.getValueType();
                        if (valueType == 8) {
                            if (DataType.isNumericType(type2.getValueType())) {
                                break Label_0151;
                            }
                            break;
                        }
                        else {
                            if (DataType.isNumericType(valueType) && type2.getValueType() == 8) {
                                break Label_0151;
                            }
                            break;
                        }
                        break;
                    }
                }
            }
            TypeInfo.checkComparable(type, type2);
        }
        if (this.whenOperand) {
            return this;
        }
        if (this.right instanceof ExpressionColumn && (this.left.isConstant() || this.left instanceof Parameter)) {
            final Expression left = this.left;
            this.left = this.right;
            this.right = left;
            this.compareType = getReversedCompareType(this.compareType);
        }
        if (this.left instanceof ExpressionColumn) {
            if (this.right.isConstant()) {
                final Value value = this.right.getValue(sessionLocal);
                if (value == ValueNull.INSTANCE && (this.compareType & 0xFFFFFFFE) != 0x6) {
                    return TypedValueExpression.UNKNOWN;
                }
                final TypeInfo type3 = this.left.getType();
                final TypeInfo type4 = value.getType();
                final int valueType2 = type4.getValueType();
                if (valueType2 != type3.getValueType() || valueType2 >= 40) {
                    final TypeInfo higherType = TypeInfo.getHigherType(type3, type4);
                    if (valueType2 != higherType.getValueType() || valueType2 >= 40) {
                        this.right = ValueExpression.get(value.convertTo(higherType, sessionLocal, ((ExpressionColumn)this.left).getColumn()));
                    }
                }
            }
            else if (this.right instanceof Parameter) {
                ((Parameter)this.right).setColumn(((ExpressionColumn)this.left).getColumn());
            }
        }
        if (this.left.isConstant() && this.right.isConstant()) {
            return ValueExpression.getBoolean(this.getValue(sessionLocal));
        }
        if (this.left.isNullConstant() || this.right.isNullConstant()) {
            if ((this.compareType & 0xFFFFFFFE) != 0x6) {
                return TypedValueExpression.UNKNOWN;
            }
            final Expression expression = this.left.isNullConstant() ? this.right : this.left;
            final int valueType3 = expression.getType().getValueType();
            if (valueType3 != -1 && valueType3 != 41) {
                return new NullPredicate(expression, this.compareType == 7, false);
            }
        }
        return this;
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        final Value value = this.left.getValue(sessionLocal);
        if (value == ValueNull.INSTANCE && (this.compareType & 0xFFFFFFFE) != 0x6) {
            return ValueNull.INSTANCE;
        }
        return compare(sessionLocal, value, this.right.getValue(sessionLocal), this.compareType);
    }
    
    @Override
    public boolean getWhenValue(final SessionLocal sessionLocal, final Value value) {
        if (!this.whenOperand) {
            return super.getWhenValue(sessionLocal, value);
        }
        return (value != ValueNull.INSTANCE || (this.compareType & 0xFFFFFFFE) == 0x6) && compare(sessionLocal, value, this.right.getValue(sessionLocal), this.compareType).isTrue();
    }
    
    static Value compare(final SessionLocal sessionLocal, final Value value, final Value value2, final int i) {
        Value value3 = null;
        switch (i) {
            case 0: {
                final int compareWithNull = sessionLocal.compareWithNull(value, value2, true);
                if (compareWithNull == 0) {
                    value3 = ValueBoolean.TRUE;
                    break;
                }
                if (compareWithNull == Integer.MIN_VALUE) {
                    value3 = ValueNull.INSTANCE;
                    break;
                }
                value3 = ValueBoolean.FALSE;
                break;
            }
            case 6: {
                value3 = ValueBoolean.get(sessionLocal.areEqual(value, value2));
                break;
            }
            case 1: {
                final int compareWithNull2 = sessionLocal.compareWithNull(value, value2, true);
                if (compareWithNull2 == 0) {
                    value3 = ValueBoolean.FALSE;
                    break;
                }
                if (compareWithNull2 == Integer.MIN_VALUE) {
                    value3 = ValueNull.INSTANCE;
                    break;
                }
                value3 = ValueBoolean.TRUE;
                break;
            }
            case 7: {
                value3 = ValueBoolean.get(!sessionLocal.areEqual(value, value2));
                break;
            }
            case 5: {
                final int compareWithNull3 = sessionLocal.compareWithNull(value, value2, false);
                if (compareWithNull3 >= 0) {
                    value3 = ValueBoolean.TRUE;
                    break;
                }
                if (compareWithNull3 == Integer.MIN_VALUE) {
                    value3 = ValueNull.INSTANCE;
                    break;
                }
                value3 = ValueBoolean.FALSE;
                break;
            }
            case 3: {
                final int compareWithNull4 = sessionLocal.compareWithNull(value, value2, false);
                if (compareWithNull4 > 0) {
                    value3 = ValueBoolean.TRUE;
                    break;
                }
                if (compareWithNull4 == Integer.MIN_VALUE) {
                    value3 = ValueNull.INSTANCE;
                    break;
                }
                value3 = ValueBoolean.FALSE;
                break;
            }
            case 4: {
                final int compareWithNull5 = sessionLocal.compareWithNull(value, value2, false);
                if (compareWithNull5 == Integer.MIN_VALUE) {
                    value3 = ValueNull.INSTANCE;
                    break;
                }
                value3 = ValueBoolean.get(compareWithNull5 <= 0);
                break;
            }
            case 2: {
                final int compareWithNull6 = sessionLocal.compareWithNull(value, value2, false);
                if (compareWithNull6 == Integer.MIN_VALUE) {
                    value3 = ValueNull.INSTANCE;
                    break;
                }
                value3 = ValueBoolean.get(compareWithNull6 < 0);
                break;
            }
            case 8: {
                if (value == ValueNull.INSTANCE || value2 == ValueNull.INSTANCE) {
                    value3 = ValueNull.INSTANCE;
                    break;
                }
                value3 = ValueBoolean.get(value.convertToGeometry(null).intersectsBoundingBox(value2.convertToGeometry(null)));
                break;
            }
            default: {
                throw DbException.getInternalError("type=" + i);
            }
        }
        return value3;
    }
    
    @Override
    public boolean isWhenConditionOperand() {
        return this.whenOperand;
    }
    
    private static int getReversedCompareType(final int i) {
        switch (i) {
            case 0:
            case 1:
            case 6:
            case 7:
            case 8: {
                return i;
            }
            case 5: {
                return 4;
            }
            case 3: {
                return 2;
            }
            case 4: {
                return 5;
            }
            case 2: {
                return 3;
            }
            default: {
                throw DbException.getInternalError("type=" + i);
            }
        }
    }
    
    @Override
    public Expression getNotIfPossible(final SessionLocal sessionLocal) {
        if (this.compareType == 8 || this.whenOperand) {
            return null;
        }
        return new Comparison(this.getNotCompareType(), this.left, this.right, false);
    }
    
    private int getNotCompareType() {
        switch (this.compareType) {
            case 0: {
                return 1;
            }
            case 6: {
                return 7;
            }
            case 1: {
                return 0;
            }
            case 7: {
                return 6;
            }
            case 5: {
                return 2;
            }
            case 3: {
                return 4;
            }
            case 4: {
                return 3;
            }
            case 2: {
                return 5;
            }
            default: {
                throw DbException.getInternalError("type=" + this.compareType);
            }
        }
    }
    
    @Override
    public void createIndexConditions(final SessionLocal sessionLocal, final TableFilter tableFilter) {
        if (!this.whenOperand) {
            createIndexConditions(tableFilter, this.left, this.right, this.compareType);
        }
    }
    
    static void createIndexConditions(final TableFilter tableFilter, final Expression expression, final Expression expression2, final int i) {
        if (!tableFilter.getTable().isQueryComparable()) {
            return;
        }
        ExpressionColumn expressionColumn = null;
        if (expression instanceof ExpressionColumn) {
            expressionColumn = (ExpressionColumn)expression;
            if (tableFilter != expressionColumn.getTableFilter()) {
                expressionColumn = null;
            }
        }
        ExpressionColumn expressionColumn2 = null;
        if (expression2 instanceof ExpressionColumn) {
            expressionColumn2 = (ExpressionColumn)expression2;
            if (tableFilter != expressionColumn2.getTableFilter()) {
                expressionColumn2 = null;
            }
        }
        if (expressionColumn == null == (expressionColumn2 == null)) {
            return;
        }
        if (expressionColumn == null) {
            if (!expression.isEverything(ExpressionVisitor.getNotFromResolverVisitor(tableFilter))) {
                return;
            }
        }
        else if (!expression2.isEverything(ExpressionVisitor.getNotFromResolverVisitor(tableFilter))) {
            return;
        }
        switch (i) {
            case 1:
            case 7: {
                break;
            }
            case 0:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 8: {
                if (expressionColumn != null) {
                    final TypeInfo type = expressionColumn.getType();
                    if (TypeInfo.haveSameOrdering(type, TypeInfo.getHigherType(type, expression2.getType()))) {
                        tableFilter.addIndexCondition(IndexCondition.get(i, expressionColumn, expression2));
                    }
                    break;
                }
                final TypeInfo type2 = expressionColumn2.getType();
                if (TypeInfo.haveSameOrdering(type2, TypeInfo.getHigherType(type2, expression.getType()))) {
                    tableFilter.addIndexCondition(IndexCondition.get(getReversedCompareType(i), expressionColumn2, expression));
                }
                break;
            }
            default: {
                throw DbException.getInternalError("type=" + i);
            }
        }
    }
    
    @Override
    public void setEvaluatable(final TableFilter tableFilter, final boolean b) {
        this.left.setEvaluatable(tableFilter, b);
        if (this.right != null) {
            this.right.setEvaluatable(tableFilter, b);
        }
    }
    
    @Override
    public void updateAggregate(final SessionLocal sessionLocal, final int n) {
        this.left.updateAggregate(sessionLocal, n);
        if (this.right != null) {
            this.right.updateAggregate(sessionLocal, n);
        }
    }
    
    @Override
    public void mapColumns(final ColumnResolver columnResolver, final int n, final int n2) {
        this.left.mapColumns(columnResolver, n, n2);
        this.right.mapColumns(columnResolver, n, n2);
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        return this.left.isEverything(expressionVisitor) && this.right.isEverything(expressionVisitor);
    }
    
    @Override
    public int getCost() {
        return this.left.getCost() + this.right.getCost() + 1;
    }
    
    Expression getIfEquals(final Expression expression) {
        if (this.compareType == 0) {
            final String sql = expression.getSQL(0);
            if (this.left.getSQL(0).equals(sql)) {
                return this.right;
            }
            if (this.right.getSQL(0).equals(sql)) {
                return this.left;
            }
        }
        return null;
    }
    
    Expression getAdditionalAnd(final SessionLocal sessionLocal, final Comparison comparison) {
        if (this.compareType == 0 && comparison.compareType == 0 && !this.whenOperand) {
            final boolean constant = this.left.isConstant();
            final boolean constant2 = this.right.isConstant();
            final boolean constant3 = comparison.left.isConstant();
            final boolean constant4 = comparison.right.isConstant();
            final String sql = this.left.getSQL(0);
            final String sql2 = comparison.left.getSQL(0);
            final String sql3 = this.right.getSQL(0);
            final String sql4 = comparison.right.getSQL(0);
            if ((!constant2 || !constant4) && sql.equals(sql2)) {
                return new Comparison(0, this.right, comparison.right, false);
            }
            if ((!constant2 || !constant3) && sql.equals(sql4)) {
                return new Comparison(0, this.right, comparison.left, false);
            }
            if ((!constant || !constant4) && sql3.equals(sql2)) {
                return new Comparison(0, this.left, comparison.right, false);
            }
            if ((!constant || !constant3) && sql3.equals(sql4)) {
                return new Comparison(0, this.left, comparison.left, false);
            }
        }
        return null;
    }
    
    Expression optimizeOr(final SessionLocal sessionLocal, final Comparison comparison) {
        if (this.compareType == 0 && comparison.compareType == 0) {
            final Expression left = comparison.left;
            final Expression right = comparison.right;
            final String sql = left.getSQL(0);
            final String sql2 = right.getSQL(0);
            if (this.left.isEverything(ExpressionVisitor.DETERMINISTIC_VISITOR)) {
                final String sql3 = this.left.getSQL(0);
                if (sql3.equals(sql)) {
                    return getConditionIn(this.left, this.right, right);
                }
                if (sql3.equals(sql2)) {
                    return getConditionIn(this.left, this.right, left);
                }
            }
            if (this.right.isEverything(ExpressionVisitor.DETERMINISTIC_VISITOR)) {
                final String sql4 = this.right.getSQL(0);
                if (sql4.equals(sql)) {
                    return getConditionIn(this.right, this.left, right);
                }
                if (sql4.equals(sql2)) {
                    return getConditionIn(this.right, this.left, left);
                }
            }
        }
        return null;
    }
    
    private static ConditionIn getConditionIn(final Expression expression, final Expression e, final Expression e2) {
        final ArrayList list = new ArrayList(2);
        list.add(e);
        list.add(e2);
        return new ConditionIn(expression, false, false, list);
    }
    
    @Override
    public int getSubexpressionCount() {
        return 2;
    }
    
    @Override
    public Expression getSubexpression(final int n) {
        switch (n) {
            case 0: {
                return this.left;
            }
            case 1: {
                return this.right;
            }
            default: {
                throw new IndexOutOfBoundsException();
            }
        }
    }
    
    static {
        COMPARE_TYPES = new String[] { "=", "<>", "<", ">", "<=", ">=", "IS NOT DISTINCT FROM", "IS DISTINCT FROM", "&&" };
    }
}

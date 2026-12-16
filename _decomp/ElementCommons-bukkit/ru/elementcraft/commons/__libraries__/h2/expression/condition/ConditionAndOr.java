// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.condition;

import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import ru.elementcraft.commons.__libraries__.h2.expression.TypedValueExpression;
import ru.elementcraft.commons.__libraries__.h2.expression.ValueExpression;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBoolean;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public class ConditionAndOr extends Condition
{
    public static final int AND = 0;
    public static final int OR = 1;
    private final int andOrType;
    private Expression left;
    private Expression right;
    private Expression added;
    
    public ConditionAndOr(final int andOrType, final Expression expression, final Expression expression2) {
        if (expression == null || expression2 == null) {
            throw DbException.getInternalError(expression + " " + expression2);
        }
        this.andOrType = andOrType;
        this.left = expression;
        this.right = expression2;
    }
    
    int getAndOrType() {
        return this.andOrType;
    }
    
    @Override
    public boolean needParentheses() {
        return true;
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        this.left.getSQL(sb, n, 0);
        switch (this.andOrType) {
            case 0: {
                sb.append("\n    AND ");
                break;
            }
            case 1: {
                sb.append("\n    OR ");
                break;
            }
            default: {
                throw DbException.getInternalError("andOrType=" + this.andOrType);
            }
        }
        return this.right.getSQL(sb, n, 0);
    }
    
    @Override
    public void createIndexConditions(final SessionLocal sessionLocal, final TableFilter tableFilter) {
        if (this.andOrType == 0) {
            this.left.createIndexConditions(sessionLocal, tableFilter);
            this.right.createIndexConditions(sessionLocal, tableFilter);
            if (this.added != null) {
                this.added.createIndexConditions(sessionLocal, tableFilter);
            }
        }
    }
    
    @Override
    public Expression getNotIfPossible(final SessionLocal sessionLocal) {
        Expression notIfPossible = this.left.getNotIfPossible(sessionLocal);
        if (notIfPossible == null) {
            notIfPossible = new ConditionNot(this.left);
        }
        Expression notIfPossible2 = this.right.getNotIfPossible(sessionLocal);
        if (notIfPossible2 == null) {
            notIfPossible2 = new ConditionNot(this.right);
        }
        return new ConditionAndOr((this.andOrType == 0) ? 1 : 0, notIfPossible, notIfPossible2);
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        final Value value = this.left.getValue(sessionLocal);
        switch (this.andOrType) {
            case 0: {
                final ValueNull value2;
                if (value.isFalse() || (value2 = (ValueNull)this.right.getValue(sessionLocal)).isFalse()) {
                    return ValueBoolean.FALSE;
                }
                if (value == ValueNull.INSTANCE || value2 == ValueNull.INSTANCE) {
                    return ValueNull.INSTANCE;
                }
                return ValueBoolean.TRUE;
            }
            case 1: {
                final ValueNull value3;
                if (value.isTrue() || (value3 = (ValueNull)this.right.getValue(sessionLocal)).isTrue()) {
                    return ValueBoolean.TRUE;
                }
                if (value == ValueNull.INSTANCE || value3 == ValueNull.INSTANCE) {
                    return ValueNull.INSTANCE;
                }
                return ValueBoolean.FALSE;
            }
            default: {
                throw DbException.getInternalError("type=" + this.andOrType);
            }
        }
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.left = this.left.optimize(sessionLocal);
        this.right = this.right.optimize(sessionLocal);
        if (this.right.getCost() < this.left.getCost()) {
            final Expression left = this.left;
            this.left = this.right;
            this.right = left;
        }
        switch (this.andOrType) {
            case 0: {
                if (!sessionLocal.getDatabase().getSettings().optimizeTwoEquals) {
                    break;
                }
                if (this.left instanceof Comparison && this.right instanceof Comparison) {
                    final Expression additionalAnd = ((Comparison)this.left).getAdditionalAnd(sessionLocal, (Comparison)this.right);
                    if (additionalAnd != null) {
                        this.added = additionalAnd.optimize(sessionLocal);
                    }
                    break;
                }
                break;
            }
            case 1: {
                if (!sessionLocal.getDatabase().getSettings().optimizeOr) {
                    break;
                }
                Expression expression;
                if (this.left instanceof Comparison && this.right instanceof Comparison) {
                    expression = ((Comparison)this.left).optimizeOr(sessionLocal, (Comparison)this.right);
                }
                else if (this.left instanceof ConditionIn && this.right instanceof Comparison) {
                    expression = ((ConditionIn)this.left).getAdditional((Comparison)this.right);
                }
                else if (this.right instanceof ConditionIn && this.left instanceof Comparison) {
                    expression = ((ConditionIn)this.right).getAdditional((Comparison)this.left);
                }
                else if (this.left instanceof ConditionInConstantSet && this.right instanceof Comparison) {
                    expression = ((ConditionInConstantSet)this.left).getAdditional(sessionLocal, (Comparison)this.right);
                }
                else if (this.right instanceof ConditionInConstantSet && this.left instanceof Comparison) {
                    expression = ((ConditionInConstantSet)this.right).getAdditional(sessionLocal, (Comparison)this.left);
                }
                else {
                    if (!(this.left instanceof ConditionAndOr) || !(this.right instanceof ConditionAndOr)) {
                        break;
                    }
                    expression = optimizeConditionAndOr((ConditionAndOr)this.left, (ConditionAndOr)this.right);
                }
                if (expression != null) {
                    return expression.optimize(sessionLocal);
                }
                break;
            }
        }
        final Expression optimizeIfConstant = optimizeIfConstant(sessionLocal, this.andOrType, this.left, this.right);
        if (optimizeIfConstant == null) {
            return optimizeN(this);
        }
        if (optimizeIfConstant instanceof ConditionAndOr) {
            return optimizeN((ConditionAndOr)optimizeIfConstant);
        }
        return optimizeIfConstant;
    }
    
    private static Expression optimizeN(final ConditionAndOr conditionAndOr) {
        if (conditionAndOr.right instanceof ConditionAndOr) {
            final ConditionAndOr conditionAndOr2 = (ConditionAndOr)conditionAndOr.right;
            if (conditionAndOr2.andOrType == conditionAndOr.andOrType) {
                return new ConditionAndOrN(conditionAndOr.andOrType, conditionAndOr.left, conditionAndOr2.left, conditionAndOr2.right);
            }
        }
        if (conditionAndOr.right instanceof ConditionAndOrN) {
            final ConditionAndOrN conditionAndOrN = (ConditionAndOrN)conditionAndOr.right;
            if (conditionAndOrN.getAndOrType() == conditionAndOr.andOrType) {
                conditionAndOrN.addFirst(conditionAndOr.left);
                return conditionAndOrN;
            }
        }
        return conditionAndOr;
    }
    
    static Expression optimizeIfConstant(final SessionLocal sessionLocal, final int i, final Expression expression, final Expression expression2) {
        if (!expression.isConstant()) {
            if (!expression2.isConstant()) {
                return null;
            }
            return optimizeConstant(sessionLocal, i, expression2.getValue(sessionLocal), expression);
        }
        else {
            final Value value = expression.getValue(sessionLocal);
            if (!expression2.isConstant()) {
                return optimizeConstant(sessionLocal, i, value, expression2);
            }
            final Value value2 = expression2.getValue(sessionLocal);
            switch (i) {
                case 0: {
                    if (value.isFalse() || value2.isFalse()) {
                        return ValueExpression.FALSE;
                    }
                    if (value == ValueNull.INSTANCE || value2 == ValueNull.INSTANCE) {
                        return TypedValueExpression.UNKNOWN;
                    }
                    return ValueExpression.TRUE;
                }
                case 1: {
                    if (value.isTrue() || value2.isTrue()) {
                        return ValueExpression.TRUE;
                    }
                    if (value == ValueNull.INSTANCE || value2 == ValueNull.INSTANCE) {
                        return TypedValueExpression.UNKNOWN;
                    }
                    return ValueExpression.FALSE;
                }
                default: {
                    throw DbException.getInternalError("type=" + i);
                }
            }
        }
    }
    
    private static Expression optimizeConstant(final SessionLocal sessionLocal, final int i, final Value value, final Expression expression) {
        if (value == ValueNull.INSTANCE) {
            return null;
        }
        switch (i) {
            case 0: {
                return value.getBoolean() ? Condition.castToBoolean(sessionLocal, expression) : ValueExpression.FALSE;
            }
            case 1: {
                return value.getBoolean() ? ValueExpression.TRUE : Condition.castToBoolean(sessionLocal, expression);
            }
            default: {
                throw DbException.getInternalError("type=" + i);
            }
        }
    }
    
    @Override
    public void addFilterConditions(final TableFilter tableFilter) {
        if (this.andOrType == 0) {
            this.left.addFilterConditions(tableFilter);
            this.right.addFilterConditions(tableFilter);
        }
        else {
            super.addFilterConditions(tableFilter);
        }
    }
    
    @Override
    public void mapColumns(final ColumnResolver columnResolver, final int n, final int n2) {
        this.left.mapColumns(columnResolver, n, n2);
        this.right.mapColumns(columnResolver, n, n2);
    }
    
    @Override
    public void setEvaluatable(final TableFilter tableFilter, final boolean b) {
        this.left.setEvaluatable(tableFilter, b);
        this.right.setEvaluatable(tableFilter, b);
    }
    
    @Override
    public void updateAggregate(final SessionLocal sessionLocal, final int n) {
        this.left.updateAggregate(sessionLocal, n);
        this.right.updateAggregate(sessionLocal, n);
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        return this.left.isEverything(expressionVisitor) && this.right.isEverything(expressionVisitor);
    }
    
    @Override
    public int getCost() {
        return this.left.getCost() + this.right.getCost();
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
    
    static Expression optimizeConditionAndOr(final ConditionAndOr conditionAndOr, final ConditionAndOr conditionAndOr2) {
        if (conditionAndOr.andOrType != 0 || conditionAndOr2.andOrType != 0) {
            return null;
        }
        final Expression subexpression = conditionAndOr.getSubexpression(0);
        final Expression subexpression2 = conditionAndOr.getSubexpression(1);
        final Expression subexpression3 = conditionAndOr2.getSubexpression(0);
        final Expression subexpression4 = conditionAndOr2.getSubexpression(1);
        final String sql = subexpression3.getSQL(0);
        final String sql2 = subexpression4.getSQL(0);
        if (subexpression.isEverything(ExpressionVisitor.DETERMINISTIC_VISITOR)) {
            final String sql3 = subexpression.getSQL(0);
            if (sql3.equals(sql)) {
                return new ConditionAndOr(0, subexpression, new ConditionAndOr(1, subexpression2, subexpression4));
            }
            if (sql3.equals(sql2)) {
                return new ConditionAndOr(0, subexpression, new ConditionAndOr(1, subexpression2, subexpression3));
            }
        }
        if (subexpression2.isEverything(ExpressionVisitor.DETERMINISTIC_VISITOR)) {
            final String sql4 = subexpression2.getSQL(0);
            if (sql4.equals(sql)) {
                return new ConditionAndOr(0, subexpression2, new ConditionAndOr(1, subexpression, subexpression4));
            }
            if (sql4.equals(sql2)) {
                return new ConditionAndOr(0, subexpression2, new ConditionAndOr(1, subexpression, subexpression3));
            }
        }
        return null;
    }
}

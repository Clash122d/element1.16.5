// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.condition;

import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBoolean;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.expression.ValueExpression;
import ru.elementcraft.commons.__libraries__.h2.expression.TypedValueExpression;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public final class BetweenPredicate extends Condition
{
    private Expression left;
    private final boolean not;
    private final boolean whenOperand;
    private boolean symmetric;
    private Expression a;
    private Expression b;
    
    public BetweenPredicate(final Expression left, final boolean not, final boolean whenOperand, final boolean symmetric, final Expression a, final Expression b) {
        this.left = left;
        this.not = not;
        this.whenOperand = whenOperand;
        this.symmetric = symmetric;
        this.a = a;
        this.b = b;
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
        sb.append(" BETWEEN ");
        if (this.symmetric) {
            sb.append("SYMMETRIC ");
        }
        this.a.getSQL(sb, n, 0).append(" AND ");
        return this.b.getSQL(sb, n, 0);
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.left = this.left.optimize(sessionLocal);
        this.a = this.a.optimize(sessionLocal);
        this.b = this.b.optimize(sessionLocal);
        final TypeInfo type = this.left.getType();
        TypeInfo.checkComparable(type, this.a.getType());
        TypeInfo.checkComparable(type, this.b.getType());
        if (this.whenOperand) {
            return this;
        }
        final Value value = this.left.isConstant() ? this.left.getValue(sessionLocal) : null;
        final Value value2 = this.a.isConstant() ? this.a.getValue(sessionLocal) : null;
        final Value value3 = this.b.isConstant() ? this.b.getValue(sessionLocal) : null;
        if (value != null) {
            if (value == ValueNull.INSTANCE) {
                return TypedValueExpression.UNKNOWN;
            }
            if (value2 != null && value3 != null) {
                return ValueExpression.getBoolean(this.getValue(sessionLocal, value, value2, value3));
            }
        }
        if (this.symmetric) {
            if (value2 == ValueNull.INSTANCE || value3 == ValueNull.INSTANCE) {
                return TypedValueExpression.UNKNOWN;
            }
        }
        else if (value2 == ValueNull.INSTANCE && value3 == ValueNull.INSTANCE) {
            return TypedValueExpression.UNKNOWN;
        }
        if (value2 != null && value3 != null && sessionLocal.compareWithNull(value2, value3, false) == 0) {
            return new Comparison(this.not ? 1 : 0, this.left, this.a, false).optimize(sessionLocal);
        }
        return this;
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        final Value value = this.left.getValue(sessionLocal);
        if (value == ValueNull.INSTANCE) {
            return ValueNull.INSTANCE;
        }
        return this.getValue(sessionLocal, value, this.a.getValue(sessionLocal), this.b.getValue(sessionLocal));
    }
    
    @Override
    public boolean getWhenValue(final SessionLocal sessionLocal, final Value value) {
        if (!this.whenOperand) {
            return super.getWhenValue(sessionLocal, value);
        }
        return value != ValueNull.INSTANCE && this.getValue(sessionLocal, value, this.a.getValue(sessionLocal), this.b.getValue(sessionLocal)).isTrue();
    }
    
    private Value getValue(final SessionLocal sessionLocal, final Value value, final Value value2, final Value value3) {
        final int compareWithNull = sessionLocal.compareWithNull(value2, value, false);
        final int compareWithNull2 = sessionLocal.compareWithNull(value, value3, false);
        if (compareWithNull == Integer.MIN_VALUE) {
            return (this.symmetric || compareWithNull2 <= 0) ? ValueNull.INSTANCE : ValueBoolean.get(this.not);
        }
        if (compareWithNull2 == Integer.MIN_VALUE) {
            return (this.symmetric || compareWithNull <= 0) ? ValueNull.INSTANCE : ValueBoolean.get(this.not);
        }
        return ValueBoolean.get(this.not ^ (this.symmetric ? ((compareWithNull <= 0 && compareWithNull2 <= 0) || (compareWithNull >= 0 && compareWithNull2 >= 0)) : (compareWithNull <= 0 && compareWithNull2 <= 0)));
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
        return new BetweenPredicate(this.left, !this.not, false, this.symmetric, this.a, this.b);
    }
    
    @Override
    public void createIndexConditions(final SessionLocal sessionLocal, final TableFilter tableFilter) {
        if (!this.not && !this.whenOperand && !this.symmetric) {
            Comparison.createIndexConditions(tableFilter, this.a, this.left, 4);
            Comparison.createIndexConditions(tableFilter, this.left, this.b, 4);
        }
    }
    
    @Override
    public void setEvaluatable(final TableFilter tableFilter, final boolean b) {
        this.left.setEvaluatable(tableFilter, b);
        this.a.setEvaluatable(tableFilter, b);
        this.b.setEvaluatable(tableFilter, b);
    }
    
    @Override
    public void updateAggregate(final SessionLocal sessionLocal, final int n) {
        this.left.updateAggregate(sessionLocal, n);
        this.a.updateAggregate(sessionLocal, n);
        this.b.updateAggregate(sessionLocal, n);
    }
    
    @Override
    public void mapColumns(final ColumnResolver columnResolver, final int n, final int n2) {
        this.left.mapColumns(columnResolver, n, n2);
        this.a.mapColumns(columnResolver, n, n2);
        this.b.mapColumns(columnResolver, n, n2);
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        return this.left.isEverything(expressionVisitor) && this.a.isEverything(expressionVisitor) && this.b.isEverything(expressionVisitor);
    }
    
    @Override
    public int getCost() {
        return this.left.getCost() + this.a.getCost() + this.b.getCost() + 1;
    }
    
    @Override
    public int getSubexpressionCount() {
        return 3;
    }
    
    @Override
    public Expression getSubexpression(final int n) {
        switch (n) {
            case 0: {
                return this.left;
            }
            case 1: {
                return this.a;
            }
            case 2: {
                return this.b;
            }
            default: {
                throw new IndexOutOfBoundsException();
            }
        }
    }
}

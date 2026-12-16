// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.condition;

import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBoolean;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public class ConditionLocalAndGlobal extends Condition
{
    private Expression local;
    private Expression global;
    
    public ConditionLocalAndGlobal(final Expression local, final Expression global) {
        if (global == null) {
            throw DbException.getInternalError();
        }
        this.local = local;
        this.global = global;
    }
    
    @Override
    public boolean needParentheses() {
        return this.local != null || this.global.needParentheses();
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        if (this.local == null) {
            return this.global.getUnenclosedSQL(sb, n);
        }
        this.local.getSQL(sb, n, 0);
        sb.append("\n    _LOCAL_AND_GLOBAL_ ");
        return this.global.getSQL(sb, n, 0);
    }
    
    @Override
    public void createIndexConditions(final SessionLocal sessionLocal, final TableFilter tableFilter) {
        if (this.local != null) {
            this.local.createIndexConditions(sessionLocal, tableFilter);
        }
        this.global.createIndexConditions(sessionLocal, tableFilter);
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        if (this.local == null) {
            return this.global.getValue(sessionLocal);
        }
        final Value value = this.local.getValue(sessionLocal);
        final ValueNull value2;
        if (value.isFalse() || (value2 = (ValueNull)this.global.getValue(sessionLocal)).isFalse()) {
            return ValueBoolean.FALSE;
        }
        if (value == ValueNull.INSTANCE || value2 == ValueNull.INSTANCE) {
            return ValueNull.INSTANCE;
        }
        return ValueBoolean.TRUE;
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.global = this.global.optimize(sessionLocal);
        if (this.local != null) {
            this.local = this.local.optimize(sessionLocal);
            final Expression optimizeIfConstant = ConditionAndOr.optimizeIfConstant(sessionLocal, 0, this.local, this.global);
            if (optimizeIfConstant != null) {
                return optimizeIfConstant;
            }
        }
        return this;
    }
    
    @Override
    public void addFilterConditions(final TableFilter tableFilter) {
        if (this.local != null) {
            this.local.addFilterConditions(tableFilter);
        }
        this.global.addFilterConditions(tableFilter);
    }
    
    @Override
    public void mapColumns(final ColumnResolver columnResolver, final int n, final int n2) {
        if (this.local != null) {
            this.local.mapColumns(columnResolver, n, n2);
        }
        this.global.mapColumns(columnResolver, n, n2);
    }
    
    @Override
    public void setEvaluatable(final TableFilter tableFilter, final boolean b) {
        if (this.local != null) {
            this.local.setEvaluatable(tableFilter, b);
        }
        this.global.setEvaluatable(tableFilter, b);
    }
    
    @Override
    public void updateAggregate(final SessionLocal sessionLocal, final int n) {
        if (this.local != null) {
            this.local.updateAggregate(sessionLocal, n);
        }
        this.global.updateAggregate(sessionLocal, n);
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        return (this.local == null || this.local.isEverything(expressionVisitor)) && this.global.isEverything(expressionVisitor);
    }
    
    @Override
    public int getCost() {
        int cost = this.global.getCost();
        if (this.local != null) {
            cost += this.local.getCost();
        }
        return cost;
    }
    
    @Override
    public int getSubexpressionCount() {
        return (this.local == null) ? 1 : 2;
    }
    
    @Override
    public Expression getSubexpression(final int n) {
        switch (n) {
            case 0: {
                return (this.local != null) ? this.local : this.global;
            }
            case 1: {
                if (this.local != null) {
                    return this.global;
                }
                break;
            }
        }
        throw new IndexOutOfBoundsException();
    }
}

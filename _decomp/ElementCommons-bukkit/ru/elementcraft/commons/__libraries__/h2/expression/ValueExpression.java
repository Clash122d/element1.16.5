// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression;

import ru.elementcraft.commons.__libraries__.h2.value.ValueBoolean;
import ru.elementcraft.commons.__libraries__.h2.index.IndexCondition;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.Value;

public class ValueExpression extends Operation0
{
    public static final ValueExpression NULL;
    public static final ValueExpression DEFAULT;
    public static final ValueExpression TRUE;
    public static final ValueExpression FALSE;
    final Value value;
    
    ValueExpression(final Value value) {
        this.value = value;
    }
    
    public static ValueExpression get(final Value value) {
        if (value == ValueNull.INSTANCE) {
            return ValueExpression.NULL;
        }
        if (value.getValueType() == 8) {
            return getBoolean(value.getBoolean());
        }
        return new ValueExpression(value);
    }
    
    public static ValueExpression getBoolean(final Value value) {
        if (value == ValueNull.INSTANCE) {
            return TypedValueExpression.UNKNOWN;
        }
        return getBoolean(value.getBoolean());
    }
    
    public static ValueExpression getBoolean(final boolean b) {
        return b ? ValueExpression.TRUE : ValueExpression.FALSE;
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        return this.value;
    }
    
    @Override
    public TypeInfo getType() {
        return this.value.getType();
    }
    
    @Override
    public void createIndexConditions(final SessionLocal sessionLocal, final TableFilter tableFilter) {
        if (this.value.getValueType() == 8 && !this.value.getBoolean()) {
            tableFilter.addIndexCondition(IndexCondition.get(9, null, this));
        }
    }
    
    @Override
    public Expression getNotIfPossible(final SessionLocal sessionLocal) {
        if (this.value == ValueNull.INSTANCE) {
            return TypedValueExpression.UNKNOWN;
        }
        return getBoolean(!this.value.getBoolean());
    }
    
    @Override
    public boolean isConstant() {
        return true;
    }
    
    @Override
    public boolean isNullConstant() {
        return this == ValueExpression.NULL;
    }
    
    @Override
    public boolean isValueSet() {
        return true;
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        if (this == ValueExpression.DEFAULT) {
            sb.append("DEFAULT");
        }
        else {
            this.value.getSQL(sb, n);
        }
        return sb;
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        return true;
    }
    
    @Override
    public int getCost() {
        return 0;
    }
    
    static {
        NULL = new ValueExpression(ValueNull.INSTANCE);
        DEFAULT = new ValueExpression(ValueNull.INSTANCE);
        TRUE = new ValueExpression(ValueBoolean.TRUE);
        FALSE = new ValueExpression(ValueBoolean.FALSE);
    }
}

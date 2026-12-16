// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression;

import ru.elementcraft.commons.__libraries__.h2.expression.condition.Comparison;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarchar;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.value.Value;

public final class Parameter extends Operation0 implements ParameterInterface
{
    private Value value;
    private Column column;
    private final int index;
    
    public Parameter(final int index) {
        this.index = index;
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        return sb.append('?').append(this.index + 1);
    }
    
    @Override
    public void setValue(final Value value, final boolean b) {
        this.value = value;
    }
    
    public void setValue(final Value value) {
        this.value = value;
    }
    
    @Override
    public Value getParamValue() {
        if (this.value == null) {
            return ValueNull.INSTANCE;
        }
        return this.value;
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        return this.getParamValue();
    }
    
    @Override
    public TypeInfo getType() {
        if (this.value != null) {
            return this.value.getType();
        }
        if (this.column != null) {
            return this.column.getType();
        }
        return TypeInfo.TYPE_UNKNOWN;
    }
    
    @Override
    public void checkSet() {
        if (this.value == null) {
            throw DbException.get(90012, "#" + (this.index + 1));
        }
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        if (sessionLocal.getDatabase().getMode().treatEmptyStringsAsNull && this.value instanceof ValueVarchar && this.value.getString().isEmpty()) {
            this.value = ValueNull.INSTANCE;
        }
        return this;
    }
    
    @Override
    public boolean isValueSet() {
        return this.value != null;
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        switch (expressionVisitor.getType()) {
            case 0: {
                return this.value != null;
            }
            default: {
                return true;
            }
        }
    }
    
    @Override
    public int getCost() {
        return 0;
    }
    
    @Override
    public Expression getNotIfPossible(final SessionLocal sessionLocal) {
        return new Comparison(0, this, ValueExpression.FALSE, false);
    }
    
    public void setColumn(final Column column) {
        this.column = column;
    }
    
    public int getIndex() {
        return this.index;
    }
}

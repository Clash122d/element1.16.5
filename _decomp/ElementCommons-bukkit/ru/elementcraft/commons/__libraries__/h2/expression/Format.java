// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression;

import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.ValueJson;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public final class Format extends Operation1
{
    private final FormatEnum format;
    
    public Format(final Expression expression, final FormatEnum format) {
        super(expression);
        this.format = format;
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        return this.getValue(this.arg.getValue(sessionLocal));
    }
    
    public Value getValue(final Value value) {
        switch (value.getValueType()) {
            case 0: {
                return ValueJson.NULL;
            }
            case 1:
            case 2:
            case 3:
            case 4: {
                return ValueJson.fromJson(value.getString());
            }
            default: {
                return value.convertTo(TypeInfo.TYPE_JSON);
            }
        }
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.arg = this.arg.optimize(sessionLocal);
        if (this.arg.isConstant()) {
            return ValueExpression.get(this.getValue(sessionLocal));
        }
        if (this.arg instanceof Format && this.format == ((Format)this.arg).format) {
            return this.arg;
        }
        this.type = TypeInfo.TYPE_JSON;
        return this;
    }
    
    @Override
    public boolean isIdentity() {
        return this.arg.isIdentity();
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        return this.arg.getSQL(sb, n, 0).append(" FORMAT ").append(this.format.name());
    }
    
    @Override
    public int getNullable() {
        return this.arg.getNullable();
    }
    
    @Override
    public String getTableName() {
        return this.arg.getTableName();
    }
    
    @Override
    public String getColumnName(final SessionLocal sessionLocal, final int n) {
        return this.arg.getColumnName(sessionLocal, n);
    }
    
    public enum FormatEnum
    {
        JSON;
    }
}

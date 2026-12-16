// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.expression.TypedValueExpression;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.ValueInteger;
import ru.elementcraft.commons.__libraries__.h2.value.ValueArray;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.util.MathUtils;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public final class CardinalityExpression extends Function1
{
    private final boolean max;
    
    public CardinalityExpression(final Expression expression, final boolean max) {
        super(expression);
        this.max = max;
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        int n;
        if (this.max) {
            final TypeInfo type = this.arg.getType();
            if (type.getValueType() != 40) {
                throw DbException.getInvalidValueException("array", this.arg.getValue(sessionLocal).getTraceSQL());
            }
            n = MathUtils.convertLongToInt(type.getPrecision());
        }
        else {
            final Value value = this.arg.getValue(sessionLocal);
            if (value == ValueNull.INSTANCE) {
                return ValueNull.INSTANCE;
            }
            if (value.getValueType() != 40) {
                throw DbException.getInvalidValueException("array", value.getTraceSQL());
            }
            n = ((ValueArray)value).getList().length;
        }
        return ValueInteger.get(n);
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.arg = this.arg.optimize(sessionLocal);
        this.type = TypeInfo.TYPE_INTEGER;
        if (this.arg.isConstant()) {
            return TypedValueExpression.getTypedIfNull(this.getValue(sessionLocal), this.type);
        }
        return this;
    }
    
    @Override
    public String getName() {
        return this.max ? "ARRAY_MAX_CARDINALITY" : "CARDINALITY";
    }
}

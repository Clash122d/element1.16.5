// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.expression.TypedValueExpression;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBigint;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public final class LengthFunction extends Function1
{
    public static final int CHAR_LENGTH = 0;
    public static final int OCTET_LENGTH = 1;
    public static final int BIT_LENGTH = 2;
    private static final String[] NAMES;
    private final int function;
    
    public LengthFunction(final Expression expression, final int function) {
        super(expression);
        this.function = function;
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        final Value value = this.arg.getValue(sessionLocal);
        if (value == ValueNull.INSTANCE) {
            return ValueNull.INSTANCE;
        }
        long n = 0L;
        switch (this.function) {
            case 0: {
                n = value.charLength();
                break;
            }
            case 1: {
                n = value.octetLength();
                break;
            }
            case 2: {
                n = value.octetLength() * 8L;
                break;
            }
            default: {
                throw DbException.getInternalError("function=" + this.function);
            }
        }
        return ValueBigint.get(n);
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.arg = this.arg.optimize(sessionLocal);
        this.type = TypeInfo.TYPE_BIGINT;
        if (this.arg.isConstant()) {
            return TypedValueExpression.getTypedIfNull(this.getValue(sessionLocal), this.type);
        }
        return this;
    }
    
    @Override
    public String getName() {
        return LengthFunction.NAMES[this.function];
    }
    
    static {
        NAMES = new String[] { "CHAR_LENGTH", "OCTET_LENGTH", "BIT_LENGTH" };
    }
}

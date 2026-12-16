// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.expression.TypedValueExpression;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarchar;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public final class StringFunction2 extends Function2
{
    public static final int LEFT = 0;
    public static final int RIGHT = 1;
    public static final int REPEAT = 2;
    private static final String[] NAMES;
    private final int function;
    
    public StringFunction2(final Expression expression, final Expression expression2, final int function) {
        super(expression, expression2);
        this.function = function;
    }
    
    public Value getValue(final SessionLocal sessionLocal, final Value value, final Value value2) {
        final String string = value.getString();
        int int1 = value2.getInt();
        if (int1 <= 0) {
            return ValueVarchar.get("", sessionLocal);
        }
        final int length = string.length();
        String s = null;
        switch (this.function) {
            case 0: {
                if (int1 > length) {
                    int1 = length;
                }
                s = string.substring(0, int1);
                break;
            }
            case 1: {
                if (int1 > length) {
                    int1 = length;
                }
                s = string.substring(length - int1);
                break;
            }
            case 2: {
                final StringBuilder sb = new StringBuilder(length * int1);
                while (int1-- > 0) {
                    sb.append(string);
                }
                s = sb.toString();
                break;
            }
            default: {
                throw DbException.getInternalError("function=" + this.function);
            }
        }
        return ValueVarchar.get(s, sessionLocal);
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.left = this.left.optimize(sessionLocal);
        this.right = this.right.optimize(sessionLocal);
        switch (this.function) {
            case 0:
            case 1: {
                this.type = TypeInfo.getTypeInfo(2, this.left.getType().getPrecision(), 0, null);
                break;
            }
            case 2: {
                this.type = TypeInfo.TYPE_VARCHAR;
                break;
            }
            default: {
                throw DbException.getInternalError("function=" + this.function);
            }
        }
        if (this.left.isConstant() && this.right.isConstant()) {
            return TypedValueExpression.getTypedIfNull(this.getValue(sessionLocal), this.type);
        }
        return this;
    }
    
    @Override
    public String getName() {
        return StringFunction2.NAMES[this.function];
    }
    
    static {
        NAMES = new String[] { "LEFT", "RIGHT", "REPEAT" };
    }
}

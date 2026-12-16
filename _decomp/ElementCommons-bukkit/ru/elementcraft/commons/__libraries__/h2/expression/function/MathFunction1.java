// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.expression.TypedValueExpression;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.ValueDouble;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public final class MathFunction1 extends Function1
{
    public static final int SIN = 0;
    public static final int COS = 1;
    public static final int TAN = 2;
    public static final int COT = 3;
    public static final int SINH = 4;
    public static final int COSH = 5;
    public static final int TANH = 6;
    public static final int ASIN = 7;
    public static final int ACOS = 8;
    public static final int ATAN = 9;
    public static final int LOG10 = 10;
    public static final int LN = 11;
    public static final int EXP = 12;
    public static final int SQRT = 13;
    public static final int DEGREES = 14;
    public static final int RADIANS = 15;
    private static final String[] NAMES;
    private final int function;
    
    public MathFunction1(final Expression expression, final int function) {
        super(expression);
        this.function = function;
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        final Value value = this.arg.getValue(sessionLocal);
        if (value == ValueNull.INSTANCE) {
            return ValueNull.INSTANCE;
        }
        final double double1 = value.getDouble();
        double n = 0.0;
        switch (this.function) {
            case 0: {
                n = Math.sin(double1);
                break;
            }
            case 1: {
                n = Math.cos(double1);
                break;
            }
            case 2: {
                n = Math.tan(double1);
                break;
            }
            case 3: {
                final double tan = Math.tan(double1);
                if (tan == 0.0) {
                    throw DbException.get(22012, this.getTraceSQL());
                }
                n = 1.0 / tan;
                break;
            }
            case 4: {
                n = Math.sinh(double1);
                break;
            }
            case 5: {
                n = Math.cosh(double1);
                break;
            }
            case 6: {
                n = Math.tanh(double1);
                break;
            }
            case 7: {
                n = Math.asin(double1);
                break;
            }
            case 8: {
                n = Math.acos(double1);
                break;
            }
            case 9: {
                n = Math.atan(double1);
                break;
            }
            case 10: {
                if (double1 <= 0.0) {
                    throw DbException.getInvalidValueException("LOG10() argument", double1);
                }
                n = Math.log10(double1);
                break;
            }
            case 11: {
                if (double1 <= 0.0) {
                    throw DbException.getInvalidValueException("LN() argument", double1);
                }
                n = Math.log(double1);
                break;
            }
            case 12: {
                n = Math.exp(double1);
                break;
            }
            case 13: {
                n = Math.sqrt(double1);
                break;
            }
            case 14: {
                n = Math.toDegrees(double1);
                break;
            }
            case 15: {
                n = Math.toRadians(double1);
                break;
            }
            default: {
                throw DbException.getInternalError("function=" + this.function);
            }
        }
        return ValueDouble.get(n);
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.arg = this.arg.optimize(sessionLocal);
        this.type = TypeInfo.TYPE_DOUBLE;
        if (this.arg.isConstant()) {
            return TypedValueExpression.getTypedIfNull(this.getValue(sessionLocal), this.type);
        }
        return this;
    }
    
    @Override
    public String getName() {
        return MathFunction1.NAMES[this.function];
    }
    
    static {
        NAMES = new String[] { "SIN", "COS", "TAN", "COT", "SINH", "COSH", "TANH", "ASIN", "ACOS", "ATAN", "LOG10", "LN", "EXP", "SQRT", "DEGREES", "RADIANS" };
    }
}

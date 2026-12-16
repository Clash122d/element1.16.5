// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.expression.TypedValueExpression;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.ValueDouble;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public final class MathFunction2 extends Function2
{
    public static final int ATAN2 = 0;
    public static final int LOG = 1;
    public static final int POWER = 2;
    private static final String[] NAMES;
    private final int function;
    
    public MathFunction2(final Expression expression, final Expression expression2, final int function) {
        super(expression, expression2);
        this.function = function;
    }
    
    public Value getValue(final SessionLocal sessionLocal, final Value value, final Value value2) {
        double double1 = value.getDouble();
        double double2 = value2.getDouble();
        double n = 0.0;
        switch (this.function) {
            case 0: {
                n = Math.atan2(double1, double2);
                break;
            }
            case 1: {
                if (sessionLocal.getMode().swapLogFunctionParameters) {
                    final double n2 = double2;
                    double2 = double1;
                    double1 = n2;
                }
                if (double2 <= 0.0) {
                    throw DbException.getInvalidValueException("LOG() argument", double2);
                }
                if (double1 <= 0.0 || double1 == 1.0) {
                    throw DbException.getInvalidValueException("LOG() base", double1);
                }
                if (double1 == 2.718281828459045) {
                    n = Math.log(double2);
                    break;
                }
                if (double1 == 10.0) {
                    n = Math.log10(double2);
                    break;
                }
                n = Math.log(double2) / Math.log(double1);
                break;
            }
            case 2: {
                n = Math.pow(double1, double2);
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
        this.left = this.left.optimize(sessionLocal);
        this.right = this.right.optimize(sessionLocal);
        this.type = TypeInfo.TYPE_DOUBLE;
        if (this.left.isConstant() && this.right.isConstant()) {
            return TypedValueExpression.getTypedIfNull(this.getValue(sessionLocal), this.type);
        }
        return this;
    }
    
    @Override
    public String getName() {
        return MathFunction2.NAMES[this.function];
    }
    
    static {
        NAMES = new String[] { "ATAN2", "LOG", "POWER" };
    }
}

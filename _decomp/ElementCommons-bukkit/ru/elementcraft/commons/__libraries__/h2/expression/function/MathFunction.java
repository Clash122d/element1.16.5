// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.expression.TypedValueExpression;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.Typed;
import ru.elementcraft.commons.__libraries__.h2.mvstore.db.Store;
import ru.elementcraft.commons.__libraries__.h2.value.DataType;
import ru.elementcraft.commons.__libraries__.h2.value.ValueDecfloat;
import ru.elementcraft.commons.__libraries__.h2.value.ValueReal;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNumeric;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBigint;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.ValueInteger;
import ru.elementcraft.commons.__libraries__.h2.value.ValueDouble;
import java.math.RoundingMode;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;

public final class MathFunction extends Function1_2
{
    public static final int ABS = 0;
    public static final int MOD = 1;
    public static final int FLOOR = 2;
    public static final int CEIL = 3;
    public static final int ROUND = 4;
    public static final int ROUNDMAGIC = 5;
    public static final int SIGN = 6;
    public static final int TRUNC = 7;
    private static final String[] NAMES;
    private final int function;
    private TypeInfo commonType;
    
    public MathFunction(final Expression expression, final Expression expression2, final int function) {
        super(expression, expression2);
        this.function = function;
    }
    
    public Value getValue(final SessionLocal sessionLocal, Value value, final Value value2) {
        switch (this.function) {
            case 0: {
                if (value.getSignum() < 0) {
                    value = value.negate();
                    break;
                }
                break;
            }
            case 1: {
                value = value.convertTo(this.commonType, sessionLocal).modulus(value2.convertTo(this.commonType, sessionLocal)).convertTo(this.type, sessionLocal);
                break;
            }
            case 2: {
                value = this.round(value, value2, RoundingMode.FLOOR);
                break;
            }
            case 3: {
                value = this.round(value, value2, RoundingMode.CEILING);
                break;
            }
            case 4: {
                value = this.round(value, value2, RoundingMode.HALF_UP);
                break;
            }
            case 5: {
                value = ValueDouble.get(roundMagic(value.getDouble()));
                break;
            }
            case 6: {
                value = ValueInteger.get(value.getSignum());
                break;
            }
            case 7: {
                value = this.round(value, value2, RoundingMode.DOWN);
                break;
            }
            default: {
                throw DbException.getInternalError("function=" + this.function);
            }
        }
        return value;
    }
    
    private Value round(Value value, final Value value2, final RoundingMode roundingMode) {
        final int n = (value2 != null) ? value2.getInt() : 0;
        final int valueType = this.type.getValueType();
        switch (valueType) {
            case 9:
            case 10:
            case 11:
            case 12: {
                if (n < 0) {
                    final long long1 = value.getLong();
                    final long longValue = BigDecimal.valueOf(long1).setScale(n, roundingMode).longValue();
                    if (long1 != longValue) {
                        value = ValueBigint.get(longValue).convertTo(this.type);
                    }
                    break;
                }
                break;
            }
            case 13: {
                final int scale = this.type.getScale();
                BigDecimal bigDecimal = value.getBigDecimal();
                if (n < scale) {
                    bigDecimal = bigDecimal.setScale(n, roundingMode);
                }
                value = ValueNumeric.get(bigDecimal.setScale(scale, roundingMode));
                break;
            }
            case 14:
            case 15: {
                Label_0291: {
                    if (n == 0) {
                        double n2 = 0.0;
                        switch (roundingMode) {
                            case DOWN: {
                                final double double1 = value.getDouble();
                                n2 = ((double1 < 0.0) ? Math.ceil(double1) : Math.floor(double1));
                                break;
                            }
                            case CEILING: {
                                n2 = Math.ceil(value.getDouble());
                                break;
                            }
                            case FLOOR: {
                                n2 = Math.floor(value.getDouble());
                                break;
                            }
                            default: {
                                break Label_0291;
                            }
                        }
                        value = ((valueType == 14) ? ValueReal.get((float)n2) : ValueDouble.get(n2));
                        break;
                    }
                }
                final BigDecimal setScale = value.getBigDecimal().setScale(n, roundingMode);
                value = ((valueType == 14) ? ValueReal.get(setScale.floatValue()) : ValueDouble.get(setScale.doubleValue()));
                break;
            }
            case 16: {
                value = ValueDecfloat.get(value.getBigDecimal().setScale(n, roundingMode));
                break;
            }
        }
        return value;
    }
    
    private static double roundMagic(final double d) {
        if (d < 1.0E-13 && d > -1.0E-13) {
            return 0.0;
        }
        if (d > 1.0E12 || d < -1.0E12) {
            return d;
        }
        final StringBuilder sb = new StringBuilder();
        sb.append(d);
        if (sb.toString().indexOf(69) >= 0) {
            return d;
        }
        int length = sb.length();
        if (length < 16) {
            return d;
        }
        if (sb.toString().indexOf(46) > length - 3) {
            return d;
        }
        sb.delete(length - 2, length);
        length -= 2;
        final char char1 = sb.charAt();
        final char char2 = sb.charAt();
        final char char3 = sb.charAt();
        if (char1 == '0' && char2 == '0' && char3 == '0') {
            sb.setCharAt();
        }
        else if (char1 == '9' && char2 == '9' && char3 == '9') {
            sb.setCharAt();
            sb.append('9');
            sb.append('9');
            sb.append('9');
        }
        return Double.parseDouble(sb.toString());
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.left = this.left.optimize(sessionLocal);
        if (this.right != null) {
            this.right = this.right.optimize(sessionLocal);
        }
        Label_0503: {
            switch (this.function) {
                case 0: {
                    this.type = this.left.getType();
                    if (this.type.getValueType() == 0) {
                        this.type = TypeInfo.TYPE_NUMERIC_FLOATING_POINT;
                        break;
                    }
                    break;
                }
                case 2:
                case 3: {
                    final Expression optimizeRound = this.optimizeRound(0, true, false, true);
                    if (optimizeRound != null) {
                        return optimizeRound;
                    }
                    break;
                }
                case 1: {
                    final TypeInfo type = this.right.getType();
                    this.commonType = TypeInfo.getHigherType(this.left.getType(), type);
                    final int valueType = this.commonType.getValueType();
                    if (valueType == 0) {
                        this.commonType = TypeInfo.TYPE_BIGINT;
                    }
                    else if (!DataType.isNumericType(valueType)) {
                        throw Store.getInvalidExpressionTypeException("MOD argument", DataType.isNumericType(this.left.getType().getValueType()) ? this.right : this.left);
                    }
                    this.type = (DataType.isNumericType(type.getValueType()) ? type : this.commonType);
                    break;
                }
                case 4: {
                    final Expression optimizeRoundWithScale = this.optimizeRoundWithScale(sessionLocal, true);
                    if (optimizeRoundWithScale != null) {
                        return optimizeRoundWithScale;
                    }
                    break;
                }
                case 5: {
                    this.type = TypeInfo.TYPE_DOUBLE;
                    break;
                }
                case 6: {
                    this.type = TypeInfo.TYPE_INTEGER;
                    break;
                }
                case 7: {
                    switch (this.left.getType().getValueType()) {
                        case 2: {
                            this.left = new CastSpecification(this.left, TypeInfo.getTypeInfo(20, -1L, 0, null)).optimize(sessionLocal);
                        }
                        case 20:
                        case 21: {
                            if (this.right != null) {
                                throw DbException.get(7001, "TRUNC", "1");
                            }
                            return new DateTimeFunction(1, 2, this.left, null).optimize(sessionLocal);
                        }
                        case 17: {
                            if (this.right != null) {
                                throw DbException.get(7001, "TRUNC", "1");
                            }
                            return new CastSpecification(this.left, TypeInfo.getTypeInfo(20, -1L, 0, null)).optimize(sessionLocal);
                        }
                        default: {
                            final Expression optimizeRoundWithScale2 = this.optimizeRoundWithScale(sessionLocal, false);
                            if (optimizeRoundWithScale2 != null) {
                                return optimizeRoundWithScale2;
                            }
                            break Label_0503;
                        }
                    }
                    break;
                }
                default: {
                    throw DbException.getInternalError("function=" + this.function);
                }
            }
        }
        if (this.left.isConstant() && (this.right == null || this.right.isConstant())) {
            return TypedValueExpression.getTypedIfNull(this.getValue(sessionLocal), this.type);
        }
        return this;
    }
    
    private Expression optimizeRoundWithScale(final SessionLocal sessionLocal, final boolean b) {
        boolean b2 = false;
        boolean b3 = false;
        int int1;
        if (this.right != null) {
            if (this.right.isConstant()) {
                final Value value = this.right.getValue(sessionLocal);
                b2 = true;
                if (value != ValueNull.INSTANCE) {
                    int1 = value.getInt();
                }
                else {
                    int1 = -1;
                    b3 = true;
                }
            }
            else {
                int1 = -1;
            }
        }
        else {
            int1 = 0;
            b2 = true;
        }
        return this.optimizeRound(int1, b2, b3, b);
    }
    
    private Expression optimizeRound(int n, final boolean b, final boolean b2, final boolean b3) {
        final TypeInfo type = this.left.getType();
        switch (type.getValueType()) {
            case 0: {
                this.type = TypeInfo.TYPE_NUMERIC_SCALE_0;
                break;
            }
            case 9:
            case 10:
            case 11:
            case 12: {
                if (b && n >= 0) {
                    return this.left;
                }
                this.type = type;
                break;
            }
            case 14:
            case 15:
            case 16: {
                this.type = type;
                break;
            }
            case 13: {
                final int scale = type.getScale();
                long precision;
                if (b) {
                    if (scale <= n) {
                        return this.left;
                    }
                    if (n < 0) {
                        n = 0;
                    }
                    else if (n > 100000) {
                        n = 100000;
                    }
                    precision = type.getPrecision() - scale + n;
                    if (b3) {
                        ++precision;
                    }
                }
                else {
                    precision = type.getPrecision();
                    if (b3) {
                        ++precision;
                    }
                    n = scale;
                }
                this.type = TypeInfo.getTypeInfo(13, precision, n, null);
                break;
            }
            default: {
                throw Store.getInvalidExpressionTypeException(this.getName() + " argument", this.left);
            }
        }
        if (b2) {
            return TypedValueExpression.get(ValueNull.INSTANCE, this.type);
        }
        return null;
    }
    
    @Override
    public String getName() {
        return MathFunction.NAMES[this.function];
    }
    
    static {
        NAMES = new String[] { "ABS", "MOD", "FLOOR", "CEIL", "ROUND", "ROUNDMAGIC", "SIGN", "TRUNC" };
    }
}

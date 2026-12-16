// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.expression.TypedValueExpression;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.ValueDecfloat;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNumeric;
import java.math.MathContext;
import ru.elementcraft.commons.__libraries__.h2.util.MathUtils;
import ru.elementcraft.commons.__libraries__.h2.value.DataType;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public final class TruncateValueFunction extends FunctionN
{
    public TruncateValueFunction(final Expression expression, final Expression expression2, final Expression expression3) {
        super(new Expression[] { expression, expression2, expression3 });
    }
    
    public Value getValue(final SessionLocal sessionLocal, final Value value, final Value value2, final Value value3) {
        final long long1 = value2.getLong();
        final boolean boolean1 = value3.getBoolean();
        if (long1 <= 0L) {
            throw DbException.get(90150, Long.toString(long1), "1", "2147483647");
        }
        final TypeInfo type = value.getType();
        final int valueType = type.getValueType();
        if (DataType.getDataType(valueType).supportsPrecision) {
            if (long1 < type.getPrecision()) {
                switch (valueType) {
                    case 13: {
                        BigDecimal bigDecimal = value.getBigDecimal().round(new MathContext(MathUtils.convertLongToInt(long1)));
                        if (bigDecimal.scale() < 0) {
                            bigDecimal = bigDecimal.setScale(0);
                        }
                        return ValueNumeric.get(bigDecimal);
                    }
                    case 16: {
                        return ValueDecfloat.get(value.getBigDecimal().round(new MathContext(MathUtils.convertLongToInt(long1))));
                    }
                    default: {
                        return value.castTo(TypeInfo.getTypeInfo(valueType, long1, type.getScale(), type.getExtTypeInfo()), sessionLocal);
                    }
                }
            }
        }
        else if (boolean1) {
            BigDecimal bigDecimal2 = null;
            switch (valueType) {
                case 9:
                case 10:
                case 11: {
                    bigDecimal2 = BigDecimal.valueOf(value.getInt());
                    break;
                }
                case 12: {
                    bigDecimal2 = BigDecimal.valueOf(value.getLong());
                    break;
                }
                case 14:
                case 15: {
                    bigDecimal2 = value.getBigDecimal();
                    break;
                }
                default: {
                    return value;
                }
            }
            BigDecimal bigDecimal3 = bigDecimal2.round(new MathContext(MathUtils.convertLongToInt(long1)));
            if (valueType == 16) {
                return ValueDecfloat.get(bigDecimal3);
            }
            if (bigDecimal3.scale() < 0) {
                bigDecimal3 = bigDecimal3.setScale(0);
            }
            return ValueNumeric.get(bigDecimal3).convertTo(valueType);
        }
        return value;
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        final boolean optimizeArguments = this.optimizeArguments(sessionLocal, true);
        this.type = this.args[0].getType();
        if (optimizeArguments) {
            return TypedValueExpression.getTypedIfNull(this.getValue(sessionLocal), this.type);
        }
        return this;
    }
    
    @Override
    public String getName() {
        return "TRUNCATE_VALUE";
    }
}

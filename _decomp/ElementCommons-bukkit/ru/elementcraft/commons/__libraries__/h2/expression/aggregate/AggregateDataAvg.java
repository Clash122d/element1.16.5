// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.aggregate;

import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.api.IntervalQualifier;
import ru.elementcraft.commons.__libraries__.h2.value.ValueDecfloat;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNumeric;
import java.math.RoundingMode;
import ru.elementcraft.commons.__libraries__.h2.value.ValueDouble;
import ru.elementcraft.commons.__libraries__.h2.util.IntervalUtils;
import ru.elementcraft.commons.__libraries__.h2.value.ValueInterval;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import java.math.BigInteger;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;

final class AggregateDataAvg extends AggregateData
{
    private final TypeInfo dataType;
    private long count;
    private double doubleValue;
    private BigDecimal decimalValue;
    private BigInteger integerValue;
    
    AggregateDataAvg(final TypeInfo dataType) {
        this.dataType = dataType;
    }
    
    @Override
    void add(final SessionLocal sessionLocal, final Value value) {
        if (value == ValueNull.INSTANCE) {
            return;
        }
        ++this.count;
        switch (this.dataType.getValueType()) {
            case 15: {
                this.doubleValue += value.getDouble();
                break;
            }
            case 13:
            case 16: {
                final BigDecimal bigDecimal = value.getBigDecimal();
                this.decimalValue = ((this.decimalValue == null) ? bigDecimal : this.decimalValue.add(bigDecimal));
                break;
            }
            default: {
                final BigInteger intervalToAbsolute = IntervalUtils.intervalToAbsolute((ValueInterval)value);
                this.integerValue = ((this.integerValue == null) ? intervalToAbsolute : this.integerValue.add(intervalToAbsolute));
                break;
            }
        }
    }
    
    @Override
    Value getValue(final SessionLocal sessionLocal) {
        if (this.count == 0L) {
            return ValueNull.INSTANCE;
        }
        final int valueType = this.dataType.getValueType();
        Value value = null;
        switch (valueType) {
            case 15: {
                value = ValueDouble.get(this.doubleValue / this.count);
                break;
            }
            case 13: {
                value = ValueNumeric.get(this.decimalValue.divide(BigDecimal.valueOf(this.count), this.dataType.getScale(), RoundingMode.HALF_DOWN));
                break;
            }
            case 16: {
                value = ValueDecfloat.divide(this.decimalValue, BigDecimal.valueOf(this.count), this.dataType);
                break;
            }
            default: {
                value = IntervalUtils.intervalFromAbsolute(IntervalQualifier.valueOf(valueType - 22), this.integerValue.divide(BigInteger.valueOf(this.count)));
                break;
            }
        }
        return value.castTo(this.dataType, sessionLocal);
    }
}

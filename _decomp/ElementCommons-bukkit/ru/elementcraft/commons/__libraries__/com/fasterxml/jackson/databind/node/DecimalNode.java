// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.node;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.SerializerProvider;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonGenerator;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonParser;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonToken;
import java.math.BigDecimal;

public class DecimalNode extends NumericNode
{
    public static final DecimalNode ZERO;
    private static final BigDecimal MIN_INTEGER;
    private static final BigDecimal MAX_INTEGER;
    private static final BigDecimal MIN_LONG;
    private static final BigDecimal MAX_LONG;
    protected final BigDecimal _value;
    
    public DecimalNode(final BigDecimal v) {
        this._value = v;
    }
    
    public static DecimalNode valueOf(final BigDecimal d) {
        return new DecimalNode(d);
    }
    
    @Override
    public JsonToken asToken() {
        return JsonToken.VALUE_NUMBER_FLOAT;
    }
    
    @Override
    public JsonParser.NumberType numberType() {
        return JsonParser.NumberType.BIG_DECIMAL;
    }
    
    @Override
    public boolean isFloatingPointNumber() {
        return true;
    }
    
    @Override
    public boolean isBigDecimal() {
        return true;
    }
    
    @Override
    public boolean canConvertToInt() {
        return this._value.compareTo(DecimalNode.MIN_INTEGER) >= 0 && this._value.compareTo(DecimalNode.MAX_INTEGER) <= 0;
    }
    
    @Override
    public boolean canConvertToLong() {
        return this._value.compareTo(DecimalNode.MIN_LONG) >= 0 && this._value.compareTo(DecimalNode.MAX_LONG) <= 0;
    }
    
    @Override
    public boolean canConvertToExactIntegral() {
        return this._value.signum() == 0 || this._value.scale() <= 0 || this._value.stripTrailingZeros().scale() <= 0;
    }
    
    @Override
    public Number numberValue() {
        return this._value;
    }
    
    @Override
    public short shortValue() {
        return this._value.shortValue();
    }
    
    @Override
    public int intValue() {
        return this._value.intValue();
    }
    
    @Override
    public long longValue() {
        return this._value.longValue();
    }
    
    @Override
    public BigInteger bigIntegerValue() {
        return this._bigIntFromBigDec(this._value);
    }
    
    @Override
    public float floatValue() {
        return this._value.floatValue();
    }
    
    @Override
    public double doubleValue() {
        return this._value.doubleValue();
    }
    
    @Override
    public BigDecimal decimalValue() {
        return this._value;
    }
    
    @Override
    public String asText() {
        return this._value.toString();
    }
    
    @Override
    public final void serialize(final JsonGenerator g, final SerializerProvider provider) throws IOException {
        g.writeNumber(this._value);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o == null) {
            return false;
        }
        if (!(o instanceof DecimalNode)) {
            return false;
        }
        final DecimalNode otherNode = (DecimalNode)o;
        if (otherNode._value == null) {
            return this._value == null;
        }
        return this._value != null && otherNode._value.compareTo(this._value) == 0;
    }
    
    @Override
    public int hashCode() {
        if (this._value == null) {
            return 0;
        }
        return Double.hashCode(this.doubleValue());
    }
    
    static {
        ZERO = new DecimalNode(BigDecimal.ZERO);
        MIN_INTEGER = BigDecimal.valueOf(-2147483648L);
        MAX_INTEGER = BigDecimal.valueOf(2147483647L);
        MIN_LONG = BigDecimal.valueOf(Long.MIN_VALUE);
        MAX_LONG = BigDecimal.valueOf(Long.MAX_VALUE);
    }
}

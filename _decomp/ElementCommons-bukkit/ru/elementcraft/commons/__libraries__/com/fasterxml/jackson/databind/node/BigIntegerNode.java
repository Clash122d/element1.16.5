// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.node;

import java.util.Objects;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.SerializerProvider;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonGenerator;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonParser;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonToken;
import java.math.BigInteger;

public class BigIntegerNode extends NumericNode
{
    private static final BigInteger MIN_INTEGER;
    private static final BigInteger MAX_INTEGER;
    private static final BigInteger MIN_LONG;
    private static final BigInteger MAX_LONG;
    protected final BigInteger _value;
    
    public BigIntegerNode(final BigInteger v) {
        this._value = v;
    }
    
    public static BigIntegerNode valueOf(final BigInteger v) {
        return new BigIntegerNode(v);
    }
    
    @Override
    public JsonToken asToken() {
        return JsonToken.VALUE_NUMBER_INT;
    }
    
    @Override
    public JsonParser.NumberType numberType() {
        return JsonParser.NumberType.BIG_INTEGER;
    }
    
    @Override
    public boolean isIntegralNumber() {
        return true;
    }
    
    @Override
    public boolean isBigInteger() {
        return true;
    }
    
    @Override
    public boolean canConvertToInt() {
        return this._value.compareTo(BigIntegerNode.MIN_INTEGER) >= 0 && this._value.compareTo(BigIntegerNode.MAX_INTEGER) <= 0;
    }
    
    @Override
    public boolean canConvertToLong() {
        return this._value.compareTo(BigIntegerNode.MIN_LONG) >= 0 && this._value.compareTo(BigIntegerNode.MAX_LONG) <= 0;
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
        return this._value;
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
        return new BigDecimal(this._value);
    }
    
    @Override
    public String asText() {
        return this._value.toString();
    }
    
    @Override
    public boolean asBoolean(final boolean defaultValue) {
        return !BigInteger.ZERO.equals(this._value);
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
        if (o instanceof BigIntegerNode) {
            final BigIntegerNode otherNode = (BigIntegerNode)o;
            return Objects.equals(otherNode._value, this._value);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this._value);
    }
    
    static {
        MIN_INTEGER = BigInteger.valueOf(-2147483648L);
        MAX_INTEGER = BigInteger.valueOf(2147483647L);
        MIN_LONG = BigInteger.valueOf(Long.MIN_VALUE);
        MAX_LONG = BigInteger.valueOf(Long.MAX_VALUE);
    }
}

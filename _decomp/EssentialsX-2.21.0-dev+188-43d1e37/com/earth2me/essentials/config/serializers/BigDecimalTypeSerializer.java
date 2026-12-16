// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.config.serializers;

import java.util.function.Predicate;
import com.earth2me.essentials.libs.configurate.serialize.SerializationException;
import java.math.MathContext;
import java.math.BigInteger;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import com.earth2me.essentials.libs.configurate.serialize.ScalarSerializer;

public class BigDecimalTypeSerializer extends ScalarSerializer<BigDecimal>
{
    public BigDecimalTypeSerializer() {
        super(BigDecimal.class);
    }
    
    @Override
    public BigDecimal deserialize(final Type type, final Object obj) throws SerializationException {
        if (obj instanceof Double) {
            return BigDecimal.valueOf((double)obj);
        }
        if (obj instanceof Integer) {
            return BigDecimal.valueOf((int)obj);
        }
        if (obj instanceof Long) {
            return BigDecimal.valueOf((long)obj);
        }
        if (obj instanceof BigInteger) {
            return new BigDecimal((BigInteger)obj);
        }
        if (obj instanceof String) {
            try {
                return new BigDecimal((String)obj, MathContext.DECIMAL128);
            }
            catch (final NumberFormatException | ArithmeticException e) {
                throw new SerializationException(type, "Failed to coerce input value of type " + obj.getClass() + " to BigDecimal", e);
            }
        }
        throw new SerializationException(type, "Failed to coerce input value of type " + obj.getClass() + " to BigDecimal");
    }
    
    @Override
    protected Object serialize(final BigDecimal item, final Predicate<Class<?>> typeSupported) {
        return item.toString();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import java.math.BigDecimal;
import java.util.Objects;
import java.math.BigInteger;
import java.util.Locale;

public class CoercionHelper
{
    private CoercionHelper() {
    }
    
    public static Byte toByte(final Short value) {
        if (value > 127) {
            throw new CoercionException(String.format(Locale.ROOT, "Cannot coerce Short value `%s` to Byte : overflow", value));
        }
        if (value < -128) {
            throw new CoercionException(String.format(Locale.ROOT, "Cannot coerce Short value `%s` to Byte : underflow", value));
        }
        return value.byteValue();
    }
    
    public static Byte toByte(final Integer value) {
        if (value > 127) {
            throw new CoercionException(String.format(Locale.ROOT, "Cannot coerce Integer value `%s` to Byte : overflow", value));
        }
        if (value < -128) {
            throw new CoercionException(String.format(Locale.ROOT, "Cannot coerce Integer value `%s` to Byte : underflow", value));
        }
        return value.byteValue();
    }
    
    public static Byte toByte(final Long value) {
        if (value > 127L) {
            throw new CoercionException(String.format(Locale.ROOT, "Cannot coerce Long value `%s` to Byte : overflow", value));
        }
        if (value < -128L) {
            throw new CoercionException(String.format(Locale.ROOT, "Cannot coerce Long value `%s` to Byte : underflow", value));
        }
        return value.byteValue();
    }
    
    public static Byte toByte(final Double value) {
        if (!isWholeNumber(value)) {
            throw new CoercionException(String.format(Locale.ROOT, "Cannot coerce Double value `%s` to Byte : not a whole number", value));
        }
        if (value > 127.0) {
            throw new CoercionException(String.format(Locale.ROOT, "Cannot coerce Double value `%s` to Byte : overflow", value));
        }
        if (value < -128.0) {
            throw new CoercionException(String.format(Locale.ROOT, "Cannot coerce Double value `%s` to Byte : underflow", value));
        }
        return value.byteValue();
    }
    
    public static Byte toByte(final Float value) {
        if (!isWholeNumber(value)) {
            throw new CoercionException(String.format(Locale.ROOT, "Cannot coerce Float value `%s` to Byte : not a whole number", value));
        }
        if (value > 127.0f) {
            throw new CoercionException(String.format(Locale.ROOT, "Cannot coerce Float value `%s` to Byte : overflow", value));
        }
        if (value < -128.0f) {
            throw new CoercionException(String.format(Locale.ROOT, "Cannot coerce Float value `%s` to Byte : underflow", value));
        }
        return value.byteValue();
    }
    
    public static Byte toByte(final BigInteger value) {
        Objects.requireNonNull(value);
        return coerceWrappingError(value::byteValueExact);
    }
    
    public static Byte toByte(final BigDecimal value) {
        Objects.requireNonNull(value);
        return coerceWrappingError(value::byteValueExact);
    }
    
    public static Short toShort(final Byte value) {
        return (short)value;
    }
    
    public static Short toShort(final Integer value) {
        if (value > 32767) {
            throw new CoercionException("Cannot coerce Integer value `" + value + "` as Short : overflow");
        }
        if (value < -32768) {
            throw new CoercionException("Cannot coerce Integer value `" + value + "` as Short : underflow");
        }
        return value.shortValue();
    }
    
    public static Short toShort(final Long value) {
        if (value > 32767L) {
            throw new CoercionException("Cannot coerce Long value `" + value + "` as Short : overflow");
        }
        if (value < -32768L) {
            throw new CoercionException("Cannot coerce Long value `" + value + "` as Short : underflow");
        }
        return value.shortValue();
    }
    
    public static Short toShort(final Double doubleValue) {
        if (!isWholeNumber(doubleValue)) {
            throw new CoercionException("Cannot coerce Double value `" + doubleValue + "` as Short : not a whole number");
        }
        return toShort(doubleValue.longValue());
    }
    
    public static Short toShort(final Float floatValue) {
        if (!isWholeNumber(floatValue)) {
            throw new CoercionException("Cannot coerce Float value `" + floatValue + "` as Short : not a whole number");
        }
        return toShort(floatValue.longValue());
    }
    
    public static Short toShort(final BigInteger value) {
        Objects.requireNonNull(value);
        return coerceWrappingError(value::shortValueExact);
    }
    
    public static Short toShort(final BigDecimal value) {
        Objects.requireNonNull(value);
        return coerceWrappingError(value::shortValueExact);
    }
    
    public static Integer toInteger(final Byte value) {
        return (int)value;
    }
    
    public static Integer toInteger(final Short value) {
        return (int)value;
    }
    
    public static Integer toInteger(final Long value) {
        return coerceWrappingError(() -> Math.toIntExact(value));
    }
    
    public static Integer toInteger(final Double doubleValue) {
        if (!isWholeNumber(doubleValue)) {
            throw new CoercionException(String.format(Locale.ROOT, "Unable to coerce Double value `%s` to Integer: not a whole number", doubleValue));
        }
        return toInteger(doubleValue.longValue());
    }
    
    public static Integer toInteger(final Float floatValue) {
        if (!isWholeNumber(floatValue)) {
            throw new CoercionException(String.format(Locale.ROOT, "Unable to coerce Float value `%s` to Integer: not a whole number", floatValue));
        }
        return toInteger(floatValue.longValue());
    }
    
    public static Integer toInteger(final BigInteger value) {
        Objects.requireNonNull(value);
        return coerceWrappingError(value::intValueExact);
    }
    
    public static Integer toInteger(final BigDecimal value) {
        Objects.requireNonNull(value);
        return coerceWrappingError(value::intValueExact);
    }
    
    public static Long toLong(final Byte value) {
        return (long)value;
    }
    
    public static Long toLong(final Short value) {
        return (long)value;
    }
    
    public static Long toLong(final Integer value) {
        return (long)value;
    }
    
    public static Long toLong(final Double doubleValue) {
        if (!isWholeNumber(doubleValue)) {
            throw new CoercionException(String.format(Locale.ROOT, "Unable to coerce Double value `%s` as Integer: not a whole number", doubleValue));
        }
        return doubleValue.longValue();
    }
    
    public static Long toLong(final Float floatValue) {
        if (!isWholeNumber(floatValue)) {
            throw new CoercionException(String.format(Locale.ROOT, "Unable to coerce Float value `%s` as Integer: not a whole number", floatValue));
        }
        return floatValue.longValue();
    }
    
    public static Long toLong(final BigInteger value) {
        Objects.requireNonNull(value);
        return coerceWrappingError(value::longValueExact);
    }
    
    public static Long toLong(final BigDecimal value) {
        Objects.requireNonNull(value);
        return coerceWrappingError(value::longValueExact);
    }
    
    public static BigInteger toBigInteger(final Double doubleValue) {
        if (!isWholeNumber(doubleValue)) {
            throw new CoercionException(String.format(Locale.ROOT, "Unable to coerce Double value `%s` as BigInteger: not a whole number", doubleValue));
        }
        return BigInteger.valueOf(doubleValue.longValue());
    }
    
    public static BigInteger toBigInteger(final Float floatValue) {
        if (!isWholeNumber(floatValue)) {
            throw new CoercionException(String.format(Locale.ROOT, "Unable to coerce Double Float `%s` as BigInteger: not a whole number", floatValue));
        }
        return BigInteger.valueOf(floatValue.longValue());
    }
    
    public static BigInteger toBigInteger(final BigDecimal value) {
        Objects.requireNonNull(value);
        return coerceWrappingError(value::toBigIntegerExact);
    }
    
    public static Double toDouble(final Float floatValue) {
        if (floatValue > Float.POSITIVE_INFINITY) {
            throw new CoercionException(String.format(Locale.ROOT, "Cannot coerce Float value `%s` to Double : overflow", floatValue));
        }
        if (floatValue < 0.0f) {
            throw new CoercionException(String.format(Locale.ROOT, "Cannot coerce Float value `%s` to Double : underflow", floatValue));
        }
        return (double)floatValue;
    }
    
    public static Double toDouble(final BigInteger value) {
        Objects.requireNonNull(value);
        return coerceWrappingError(value::doubleValue);
    }
    
    public static Double toDouble(final BigDecimal value) {
        Objects.requireNonNull(value);
        return coerceWrappingError(value::doubleValue);
    }
    
    public static boolean isWholeNumber(final double doubleValue) {
        return doubleValue % 1.0 == 0.0;
    }
    
    public static boolean isWholeNumber(final float floatValue) {
        return floatValue == (long)floatValue;
    }
    
    public static <T> T coerceWrappingError(final Coercer<T> coercer) {
        try {
            return coercer.doCoercion();
        }
        catch (final ArithmeticException | NumberFormatException e) {
            throw new CoercionException("Error coercing value", e);
        }
    }
    
    @FunctionalInterface
    public interface Coercer<T>
    {
        T doCoercion();
    }
}

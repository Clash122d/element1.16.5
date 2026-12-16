// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.typeconverter;

import java.math.BigDecimal;
import java.math.BigInteger;

public class Converter
{
    private static final Converter CONVERTER;
    
    public static Converter get() {
        return Converter.CONVERTER;
    }
    
    public Boolean toBoolean(final Object value) {
        final TypeConverter<Boolean> tc = TypeConverterManager.get().lookup(Boolean.class);
        return tc.convert(value);
    }
    
    public Boolean toBoolean(final Object value, final Boolean defaultValue) {
        final Boolean result = this.toBoolean(value);
        if (result == null) {
            return defaultValue;
        }
        return result;
    }
    
    public boolean toBooleanValue(final Object value, final boolean defaultValue) {
        final Boolean result = this.toBoolean(value);
        if (result == null) {
            return defaultValue;
        }
        return result;
    }
    
    public boolean toBooleanValue(final Object value) {
        return this.toBooleanValue(value, false);
    }
    
    public Integer toInteger(final Object value) {
        final TypeConverter<Integer> tc = TypeConverterManager.get().lookup(Integer.class);
        return tc.convert(value);
    }
    
    public Integer toInteger(final Object value, final Integer defaultValue) {
        final Integer result = this.toInteger(value);
        if (result == null) {
            return defaultValue;
        }
        return result;
    }
    
    public int toIntValue(final Object value, final int defaultValue) {
        final Integer result = this.toInteger(value);
        if (result == null) {
            return defaultValue;
        }
        return result;
    }
    
    public int toIntValue(final Object value) {
        return this.toIntValue(value, 0);
    }
    
    public Long toLong(final Object value) {
        final TypeConverter<Long> tc = TypeConverterManager.get().lookup(Long.class);
        return tc.convert(value);
    }
    
    public Long toLong(final Object value, final Long defaultValue) {
        final Long result = this.toLong(value);
        if (result == null) {
            return defaultValue;
        }
        return result;
    }
    
    public long toLongValue(final Object value, final long defaultValue) {
        final Long result = this.toLong(value);
        if (result == null) {
            return defaultValue;
        }
        return result;
    }
    
    public long toLongValue(final Object value) {
        return this.toLongValue(value, 0L);
    }
    
    public Float toFloat(final Object value) {
        final TypeConverter<Float> tc = TypeConverterManager.get().lookup(Float.class);
        return tc.convert(value);
    }
    
    public Float toFloat(final Object value, final Float defaultValue) {
        final Float result = this.toFloat(value);
        if (result == null) {
            return defaultValue;
        }
        return result;
    }
    
    public float toFloatValue(final Object value, final float defaultValue) {
        final Float result = this.toFloat(value);
        if (result == null) {
            return defaultValue;
        }
        return result;
    }
    
    public float toFloatValue(final Object value) {
        return this.toFloatValue(value, 0.0f);
    }
    
    public Double toDouble(final Object value) {
        final TypeConverter<Double> tc = TypeConverterManager.get().lookup(Double.class);
        return tc.convert(value);
    }
    
    public Double toDouble(final Object value, final Double defaultValue) {
        final Double result = this.toDouble(value);
        if (result == null) {
            return defaultValue;
        }
        return result;
    }
    
    public double toDoubleValue(final Object value, final double defaultValue) {
        final Double result = this.toDouble(value);
        if (result == null) {
            return defaultValue;
        }
        return result;
    }
    
    public double toDoubleValue(final Object value) {
        return this.toDoubleValue(value, 0.0);
    }
    
    public Short toShort(final Object value) {
        final TypeConverter<Short> tc = TypeConverterManager.get().lookup(Short.class);
        return tc.convert(value);
    }
    
    public Short toShort(final Object value, final Short defaultValue) {
        final Short result = this.toShort(value);
        if (result == null) {
            return defaultValue;
        }
        return result;
    }
    
    public short toShortValue(final Object value, final short defaultValue) {
        final Short result = this.toShort(value);
        if (result == null) {
            return defaultValue;
        }
        return result;
    }
    
    public short toShortValue(final Object value) {
        return this.toShortValue(value, (short)0);
    }
    
    public Character toCharacter(final Object value) {
        final TypeConverter<Character> tc = TypeConverterManager.get().lookup(Character.class);
        return tc.convert(value);
    }
    
    public Character toCharacter(final Object value, final Character defaultValue) {
        final Character result = this.toCharacter(value);
        if (result == null) {
            return defaultValue;
        }
        return result;
    }
    
    public char toCharValue(final Object value, final char defaultValue) {
        final Character result = this.toCharacter(value);
        if (result == null) {
            return defaultValue;
        }
        return result;
    }
    
    public char toCharValue(final Object value) {
        return this.toCharValue(value, '\0');
    }
    
    public Byte toByte(final Object value) {
        final TypeConverter<Byte> tc = TypeConverterManager.get().lookup(Byte.class);
        return tc.convert(value);
    }
    
    public Byte toByte(final Object value, final Byte defaultValue) {
        final Byte result = this.toByte(value);
        if (result == null) {
            return defaultValue;
        }
        return result;
    }
    
    public byte toByteValue(final Object value, final byte defaultValue) {
        final Byte result = this.toByte(value);
        if (result == null) {
            return defaultValue;
        }
        return result;
    }
    
    public byte toByteValue(final Object value) {
        return this.toByteValue(value, (byte)0);
    }
    
    public boolean[] toBooleanArray(final Object value) {
        final TypeConverter<boolean[]> tc = TypeConverterManager.get().lookup(boolean[].class);
        return tc.convert(value);
    }
    
    public int[] toIntegerArray(final Object value) {
        final TypeConverter<int[]> tc = TypeConverterManager.get().lookup(int[].class);
        return tc.convert(value);
    }
    
    public long[] toLongArray(final Object value) {
        final TypeConverter<long[]> tc = TypeConverterManager.get().lookup(long[].class);
        return tc.convert(value);
    }
    
    public float[] toFloatArray(final Object value) {
        final TypeConverter<float[]> tc = TypeConverterManager.get().lookup(float[].class);
        return tc.convert(value);
    }
    
    public double[] toDoubleArray(final Object value) {
        final TypeConverter<double[]> tc = TypeConverterManager.get().lookup(double[].class);
        return tc.convert(value);
    }
    
    public short[] toShortArray(final Object value) {
        final TypeConverter<short[]> tc = TypeConverterManager.get().lookup(short[].class);
        return tc.convert(value);
    }
    
    public char[] toCharacterArray(final Object value) {
        final TypeConverter<char[]> tc = TypeConverterManager.get().lookup(char[].class);
        return tc.convert(value);
    }
    
    public String toString(final Object value) {
        final TypeConverter<String> tc = TypeConverterManager.get().lookup(String.class);
        return tc.convert(value);
    }
    
    public String toString(final Object value, final String defaultValue) {
        final String result = this.toString(value);
        if (result == null) {
            return defaultValue;
        }
        return result;
    }
    
    public String[] toStringArray(final Object value) {
        final TypeConverter<String[]> tc = TypeConverterManager.get().lookup(String[].class);
        return tc.convert(value);
    }
    
    public Class toClass(final Object value) {
        final TypeConverter<Class> tc = (TypeConverter<Class>)TypeConverterManager.get().lookup(Class.class);
        return tc.convert(value);
    }
    
    public Class[] toClassArray(final Object value) {
        final TypeConverter<Class[]> tc = (TypeConverter<Class[]>)TypeConverterManager.get().lookup((Class<Class[]>)Class[].class);
        return tc.convert(value);
    }
    
    public BigInteger toBigInteger(final Object value) {
        final TypeConverter<BigInteger> tc = TypeConverterManager.get().lookup(BigInteger.class);
        return tc.convert(value);
    }
    
    public BigInteger toBigInteger(final Object value, final BigInteger defaultValue) {
        final BigInteger result = this.toBigInteger(value);
        if (result == null) {
            return defaultValue;
        }
        return result;
    }
    
    public BigDecimal toBigDecimal(final Object value) {
        final TypeConverter<BigDecimal> tc = TypeConverterManager.get().lookup(BigDecimal.class);
        return tc.convert(value);
    }
    
    public BigDecimal toBigDecimal(final Object value, final BigDecimal defaultValue) {
        final BigDecimal result = this.toBigDecimal(value);
        if (result == null) {
            return defaultValue;
        }
        return result;
    }
    
    static {
        CONVERTER = new Converter();
    }
}

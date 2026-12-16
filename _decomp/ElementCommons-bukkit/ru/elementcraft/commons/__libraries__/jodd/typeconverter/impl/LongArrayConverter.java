// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.jodd.util.StringUtil;
import java.util.ArrayList;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConverterManager;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConverter;

public class LongArrayConverter implements TypeConverter<long[]>
{
    protected final TypeConverterManager typeConverterManager;
    
    public LongArrayConverter(final TypeConverterManager typeConverterManager) {
        this.typeConverterManager = typeConverterManager;
    }
    
    @Override
    public long[] convert(final Object value) {
        if (value == null) {
            return null;
        }
        final Class valueClass = value.getClass();
        if (!valueClass.isArray()) {
            return this.convertValueToArray(value);
        }
        return this.convertArrayToArray(value);
    }
    
    protected long convertType(final Object value) {
        return this.typeConverterManager.convertType(value, Long.TYPE);
    }
    
    protected long[] convertToSingleElementArray(final Object value) {
        return new long[] { this.convertType(value) };
    }
    
    protected long[] convertValueToArray(final Object value) {
        if (value instanceof Collection) {
            final Collection collection = (Collection)value;
            final long[] target = new long[collection.size()];
            int i = 0;
            for (final Object element : collection) {
                target[i] = this.convertType(element);
                ++i;
            }
            return target;
        }
        if (value instanceof Iterable) {
            final Iterable iterable = (Iterable)value;
            final ArrayList<Long> longArrayList = new ArrayList<Long>();
            for (final Object element2 : iterable) {
                final long convertedValue = this.convertType(element2);
                longArrayList.add(convertedValue);
            }
            final long[] array = new long[longArrayList.size()];
            for (int j = 0; j < longArrayList.size(); ++j) {
                final Long l = longArrayList.get(j);
                array[j] = l;
            }
            return array;
        }
        if (value instanceof CharSequence) {
            final String[] strings = StringUtil.splitc(value.toString(), ArrayConverter.NUMBER_DELIMITERS);
            return this.convertArrayToArray(strings);
        }
        return this.convertToSingleElementArray(value);
    }
    
    protected long[] convertArrayToArray(final Object value) {
        final Class valueComponentType = value.getClass().getComponentType();
        long[] result;
        if (valueComponentType.isPrimitive()) {
            result = this.convertPrimitiveArrayToArray(value, valueComponentType);
        }
        else {
            final Object[] array = (Object[])value;
            result = new long[array.length];
            for (int i = 0; i < array.length; ++i) {
                result[i] = this.convertType(array[i]);
            }
        }
        return result;
    }
    
    protected long[] convertPrimitiveArrayToArray(final Object value, final Class primitiveComponentType) {
        long[] result = null;
        if (primitiveComponentType == Long.TYPE) {
            return (long[])value;
        }
        if (primitiveComponentType == Integer.TYPE) {
            final int[] array = (int[])value;
            result = new long[array.length];
            for (int i = 0; i < array.length; ++i) {
                result[i] = array[i];
            }
        }
        else if (primitiveComponentType == Float.TYPE) {
            final float[] array2 = (float[])value;
            result = new long[array2.length];
            for (int i = 0; i < array2.length; ++i) {
                result[i] = (long)array2[i];
            }
        }
        else if (primitiveComponentType == Double.TYPE) {
            final double[] array3 = (double[])value;
            result = new long[array3.length];
            for (int i = 0; i < array3.length; ++i) {
                result[i] = (long)array3[i];
            }
        }
        else if (primitiveComponentType == Short.TYPE) {
            final short[] array4 = (short[])value;
            result = new long[array4.length];
            for (int i = 0; i < array4.length; ++i) {
                result[i] = array4[i];
            }
        }
        else if (primitiveComponentType == Byte.TYPE) {
            final byte[] array5 = (byte[])value;
            result = new long[array5.length];
            for (int i = 0; i < array5.length; ++i) {
                result[i] = array5[i];
            }
        }
        else if (primitiveComponentType == Character.TYPE) {
            final char[] array6 = (char[])value;
            result = new long[array6.length];
            for (int i = 0; i < array6.length; ++i) {
                result[i] = array6[i];
            }
        }
        else if (primitiveComponentType == Boolean.TYPE) {
            final boolean[] array7 = (boolean[])value;
            result = new long[array7.length];
            for (int i = 0; i < array7.length; ++i) {
                result[i] = (array7[i] ? 1 : 0);
            }
        }
        return result;
    }
}

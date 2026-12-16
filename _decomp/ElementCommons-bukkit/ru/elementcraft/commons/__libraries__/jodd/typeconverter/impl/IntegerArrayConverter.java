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

public class IntegerArrayConverter implements TypeConverter<int[]>
{
    protected final TypeConverterManager typeConverterManager;
    
    public IntegerArrayConverter(final TypeConverterManager typeConverterManager) {
        this.typeConverterManager = typeConverterManager;
    }
    
    @Override
    public int[] convert(final Object value) {
        if (value == null) {
            return null;
        }
        final Class valueClass = value.getClass();
        if (!valueClass.isArray()) {
            return this.convertValueToArray(value);
        }
        return this.convertArrayToArray(value);
    }
    
    protected int convertType(final Object value) {
        return this.typeConverterManager.convertType(value, Integer.TYPE);
    }
    
    protected int[] convertToSingleElementArray(final Object value) {
        return new int[] { this.convertType(value) };
    }
    
    protected int[] convertValueToArray(final Object value) {
        if (value instanceof Collection) {
            final Collection collection = (Collection)value;
            final int[] target = new int[collection.size()];
            int i = 0;
            for (final Object element : collection) {
                target[i] = this.convertType(element);
                ++i;
            }
            return target;
        }
        if (value instanceof Iterable) {
            final Iterable iterable = (Iterable)value;
            final ArrayList<Integer> intArrayList = new ArrayList<Integer>();
            for (final Object element2 : iterable) {
                final int convertedValue = this.convertType(element2);
                intArrayList.add(convertedValue);
            }
            return intArrayList.stream().mapToInt(integer -> integer).toArray();
        }
        if (value instanceof CharSequence) {
            final String[] strings = StringUtil.splitc(value.toString(), ArrayConverter.NUMBER_DELIMITERS);
            return this.convertArrayToArray(strings);
        }
        return this.convertToSingleElementArray(value);
    }
    
    protected int[] convertArrayToArray(final Object value) {
        final Class valueComponentType = value.getClass().getComponentType();
        int[] result;
        if (valueComponentType.isPrimitive()) {
            result = this.convertPrimitiveArrayToArray(value, valueComponentType);
        }
        else {
            final Object[] array = (Object[])value;
            result = new int[array.length];
            for (int i = 0; i < array.length; ++i) {
                result[i] = this.convertType(array[i]);
            }
        }
        return result;
    }
    
    protected int[] convertPrimitiveArrayToArray(final Object value, final Class primitiveComponentType) {
        int[] result = null;
        if (primitiveComponentType == Integer.TYPE) {
            return (int[])value;
        }
        if (primitiveComponentType == Long.TYPE) {
            final long[] array = (long[])value;
            result = new int[array.length];
            for (int i = 0; i < array.length; ++i) {
                result[i] = (int)array[i];
            }
        }
        else if (primitiveComponentType == Float.TYPE) {
            final float[] array2 = (float[])value;
            result = new int[array2.length];
            for (int i = 0; i < array2.length; ++i) {
                result[i] = (int)array2[i];
            }
        }
        else if (primitiveComponentType == Double.TYPE) {
            final double[] array3 = (double[])value;
            result = new int[array3.length];
            for (int i = 0; i < array3.length; ++i) {
                result[i] = (int)array3[i];
            }
        }
        else if (primitiveComponentType == Short.TYPE) {
            final short[] array4 = (short[])value;
            result = new int[array4.length];
            for (int i = 0; i < array4.length; ++i) {
                result[i] = array4[i];
            }
        }
        else if (primitiveComponentType == Byte.TYPE) {
            final byte[] array5 = (byte[])value;
            result = new int[array5.length];
            for (int i = 0; i < array5.length; ++i) {
                result[i] = array5[i];
            }
        }
        else if (primitiveComponentType == Character.TYPE) {
            final char[] array6 = (char[])value;
            result = new int[array6.length];
            for (int i = 0; i < array6.length; ++i) {
                result[i] = array6[i];
            }
        }
        else if (primitiveComponentType == Boolean.TYPE) {
            final boolean[] array7 = (boolean[])value;
            result = new int[array7.length];
            for (int i = 0; i < array7.length; ++i) {
                result[i] = (array7[i] ? 1 : 0);
            }
        }
        return result;
    }
}

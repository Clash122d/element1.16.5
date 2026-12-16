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

public class ShortArrayConverter implements TypeConverter<short[]>
{
    protected final TypeConverterManager typeConverterManager;
    
    public ShortArrayConverter(final TypeConverterManager typeConverterManager) {
        this.typeConverterManager = typeConverterManager;
    }
    
    @Override
    public short[] convert(final Object value) {
        if (value == null) {
            return null;
        }
        final Class valueClass = value.getClass();
        if (!valueClass.isArray()) {
            return this.convertValueToArray(value);
        }
        return this.convertArrayToArray(value);
    }
    
    protected short convertType(final Object value) {
        return this.typeConverterManager.convertType(value, Short.TYPE);
    }
    
    protected short[] convertToSingleElementArray(final Object value) {
        return new short[] { this.convertType(value) };
    }
    
    protected short[] convertValueToArray(final Object value) {
        if (value instanceof Collection) {
            final Collection collection = (Collection)value;
            final short[] target = new short[collection.size()];
            int i = 0;
            for (final Object element : collection) {
                target[i] = this.convertType(element);
                ++i;
            }
            return target;
        }
        if (value instanceof Iterable) {
            final Iterable iterable = (Iterable)value;
            final ArrayList<Short> shortArrayList = new ArrayList<Short>();
            for (final Object element2 : iterable) {
                final short convertedValue = this.convertType(element2);
                shortArrayList.add(convertedValue);
            }
            final short[] array = new short[shortArrayList.size()];
            for (int j = 0; j < shortArrayList.size(); ++j) {
                final Short s = shortArrayList.get(j);
                array[j] = s;
            }
            return array;
        }
        if (value instanceof CharSequence) {
            final String[] strings = StringUtil.splitc(value.toString(), ArrayConverter.NUMBER_DELIMITERS);
            return this.convertArrayToArray(strings);
        }
        return this.convertToSingleElementArray(value);
    }
    
    protected short[] convertArrayToArray(final Object value) {
        final Class valueComponentType = value.getClass().getComponentType();
        short[] result;
        if (valueComponentType.isPrimitive()) {
            result = this.convertPrimitiveArrayToArray(value, valueComponentType);
        }
        else {
            final Object[] array = (Object[])value;
            result = new short[array.length];
            for (int i = 0; i < array.length; ++i) {
                result[i] = this.convertType(array[i]);
            }
        }
        return result;
    }
    
    protected short[] convertPrimitiveArrayToArray(final Object value, final Class primitiveComponentType) {
        short[] result = null;
        if (primitiveComponentType == Short.TYPE) {
            return (short[])value;
        }
        if (primitiveComponentType == Integer.TYPE) {
            final int[] array = (int[])value;
            result = new short[array.length];
            for (int i = 0; i < array.length; ++i) {
                result[i] = (short)array[i];
            }
        }
        else if (primitiveComponentType == Long.TYPE) {
            final long[] array2 = (long[])value;
            result = new short[array2.length];
            for (int i = 0; i < array2.length; ++i) {
                result[i] = (short)array2[i];
            }
        }
        else if (primitiveComponentType == Float.TYPE) {
            final float[] array3 = (float[])value;
            result = new short[array3.length];
            for (int i = 0; i < array3.length; ++i) {
                result[i] = (short)array3[i];
            }
        }
        else if (primitiveComponentType == Double.TYPE) {
            final double[] array4 = (double[])value;
            result = new short[array4.length];
            for (int i = 0; i < array4.length; ++i) {
                result[i] = (short)array4[i];
            }
        }
        else if (primitiveComponentType == Byte.TYPE) {
            final byte[] array5 = (byte[])value;
            result = new short[array5.length];
            for (int i = 0; i < array5.length; ++i) {
                result[i] = array5[i];
            }
        }
        else if (primitiveComponentType == Character.TYPE) {
            final char[] array6 = (char[])value;
            result = new short[array6.length];
            for (int i = 0; i < array6.length; ++i) {
                result[i] = (short)array6[i];
            }
        }
        else if (primitiveComponentType == Boolean.TYPE) {
            final boolean[] array7 = (boolean[])value;
            result = new short[array7.length];
            for (int i = 0; i < array7.length; ++i) {
                result[i] = (short)(array7[i] ? 1 : 0);
            }
        }
        return result;
    }
}

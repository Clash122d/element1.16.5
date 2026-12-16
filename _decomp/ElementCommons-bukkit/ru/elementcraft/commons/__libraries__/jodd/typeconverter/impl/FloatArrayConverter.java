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

public class FloatArrayConverter implements TypeConverter<float[]>
{
    protected final TypeConverterManager typeConverterManager;
    
    public FloatArrayConverter(final TypeConverterManager typeConverterManager) {
        this.typeConverterManager = typeConverterManager;
    }
    
    @Override
    public float[] convert(final Object value) {
        if (value == null) {
            return null;
        }
        final Class valueClass = value.getClass();
        if (!valueClass.isArray()) {
            return this.convertValueToArray(value);
        }
        return this.convertArrayToArray(value);
    }
    
    protected float convertType(final Object value) {
        return this.typeConverterManager.convertType(value, Float.TYPE);
    }
    
    protected float[] convertToSingleElementArray(final Object value) {
        return new float[] { this.convertType(value) };
    }
    
    protected float[] convertValueToArray(final Object value) {
        if (value instanceof Collection) {
            final Collection collection = (Collection)value;
            final float[] target = new float[collection.size()];
            int i = 0;
            for (final Object element : collection) {
                target[i] = this.convertType(element);
                ++i;
            }
            return target;
        }
        if (value instanceof Iterable) {
            final Iterable iterable = (Iterable)value;
            final ArrayList<Float> floatArrayList = new ArrayList<Float>();
            for (final Object element2 : iterable) {
                final float convertedValue = this.convertType(element2);
                floatArrayList.add(convertedValue);
            }
            final float[] array = new float[floatArrayList.size()];
            for (int j = 0; j < floatArrayList.size(); ++j) {
                final Float f = floatArrayList.get(j);
                array[j] = f;
            }
            return array;
        }
        if (value instanceof CharSequence) {
            final String[] strings = StringUtil.splitc(value.toString(), ArrayConverter.NUMBER_DELIMITERS);
            return this.convertArrayToArray(strings);
        }
        return this.convertToSingleElementArray(value);
    }
    
    protected float[] convertArrayToArray(final Object value) {
        final Class valueComponentType = value.getClass().getComponentType();
        float[] result;
        if (valueComponentType.isPrimitive()) {
            result = this.convertPrimitiveArrayToArray(value, valueComponentType);
        }
        else {
            final Object[] array = (Object[])value;
            result = new float[array.length];
            for (int i = 0; i < array.length; ++i) {
                result[i] = this.convertType(array[i]);
            }
        }
        return result;
    }
    
    protected float[] convertPrimitiveArrayToArray(final Object value, final Class primitiveComponentType) {
        float[] result = null;
        if (primitiveComponentType == Float.TYPE) {
            return (float[])value;
        }
        if (primitiveComponentType == Integer.TYPE) {
            final int[] array = (int[])value;
            result = new float[array.length];
            for (int i = 0; i < array.length; ++i) {
                result[i] = (float)array[i];
            }
        }
        else if (primitiveComponentType == Long.TYPE) {
            final long[] array2 = (long[])value;
            result = new float[array2.length];
            for (int i = 0; i < array2.length; ++i) {
                result[i] = (float)array2[i];
            }
        }
        else if (primitiveComponentType == Double.TYPE) {
            final double[] array3 = (double[])value;
            result = new float[array3.length];
            for (int i = 0; i < array3.length; ++i) {
                result[i] = (float)array3[i];
            }
        }
        else if (primitiveComponentType == Short.TYPE) {
            final short[] array4 = (short[])value;
            result = new float[array4.length];
            for (int i = 0; i < array4.length; ++i) {
                result[i] = array4[i];
            }
        }
        else if (primitiveComponentType == Byte.TYPE) {
            final byte[] array5 = (byte[])value;
            result = new float[array5.length];
            for (int i = 0; i < array5.length; ++i) {
                result[i] = array5[i];
            }
        }
        else if (primitiveComponentType == Character.TYPE) {
            final char[] array6 = (char[])value;
            result = new float[array6.length];
            for (int i = 0; i < array6.length; ++i) {
                result[i] = array6[i];
            }
        }
        else if (primitiveComponentType == Boolean.TYPE) {
            final boolean[] array7 = (boolean[])value;
            result = new float[array7.length];
            for (int i = 0; i < array7.length; ++i) {
                result[i] = (array7[i] ? 1.0f : 0.0f);
            }
        }
        return result;
    }
}

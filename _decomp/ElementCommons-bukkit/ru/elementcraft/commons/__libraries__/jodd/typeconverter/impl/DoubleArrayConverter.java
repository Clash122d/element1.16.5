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

public class DoubleArrayConverter implements TypeConverter<double[]>
{
    protected final TypeConverterManager typeConverterManager;
    
    public DoubleArrayConverter(final TypeConverterManager typeConverterManager) {
        this.typeConverterManager = typeConverterManager;
    }
    
    @Override
    public double[] convert(final Object value) {
        if (value == null) {
            return null;
        }
        final Class valueClass = value.getClass();
        if (!valueClass.isArray()) {
            return this.convertValueToArray(value);
        }
        return this.convertArrayToArray(value);
    }
    
    protected double convertType(final Object value) {
        return this.typeConverterManager.convertType(value, Double.TYPE);
    }
    
    protected double[] convertToSingleElementArray(final Object value) {
        return new double[] { this.convertType(value) };
    }
    
    protected double[] convertValueToArray(final Object value) {
        if (value instanceof Collection) {
            final Collection collection = (Collection)value;
            final double[] target = new double[collection.size()];
            int i = 0;
            for (final Object element : collection) {
                target[i] = this.convertType(element);
                ++i;
            }
            return target;
        }
        if (value instanceof Iterable) {
            final Iterable iterable = (Iterable)value;
            final ArrayList<Double> doubleArrayList = new ArrayList<Double>();
            for (final Object element2 : iterable) {
                final double convertedValue = this.convertType(element2);
                doubleArrayList.add(convertedValue);
            }
            return doubleArrayList.stream().mapToDouble(d -> d).toArray();
        }
        if (value instanceof CharSequence) {
            final String[] strings = StringUtil.splitc(value.toString(), ArrayConverter.NUMBER_DELIMITERS);
            return this.convertArrayToArray(strings);
        }
        return this.convertToSingleElementArray(value);
    }
    
    protected double[] convertArrayToArray(final Object value) {
        final Class valueComponentType = value.getClass().getComponentType();
        double[] result;
        if (valueComponentType.isPrimitive()) {
            result = this.convertPrimitiveArrayToArray(value, valueComponentType);
        }
        else {
            final Object[] array = (Object[])value;
            result = new double[array.length];
            for (int i = 0; i < array.length; ++i) {
                result[i] = this.convertType(array[i]);
            }
        }
        return result;
    }
    
    protected double[] convertPrimitiveArrayToArray(final Object value, final Class primitiveComponentType) {
        double[] result = null;
        if (primitiveComponentType == Double.TYPE) {
            return (double[])value;
        }
        if (primitiveComponentType == Integer.TYPE) {
            final int[] array = (int[])value;
            result = new double[array.length];
            for (int i = 0; i < array.length; ++i) {
                result[i] = array[i];
            }
        }
        else if (primitiveComponentType == Long.TYPE) {
            final long[] array2 = (long[])value;
            result = new double[array2.length];
            for (int i = 0; i < array2.length; ++i) {
                result[i] = (double)array2[i];
            }
        }
        else if (primitiveComponentType == Float.TYPE) {
            final float[] array3 = (float[])value;
            result = new double[array3.length];
            for (int i = 0; i < array3.length; ++i) {
                result[i] = array3[i];
            }
        }
        else if (primitiveComponentType == Short.TYPE) {
            final short[] array4 = (short[])value;
            result = new double[array4.length];
            for (int i = 0; i < array4.length; ++i) {
                result[i] = array4[i];
            }
        }
        else if (primitiveComponentType == Byte.TYPE) {
            final byte[] array5 = (byte[])value;
            result = new double[array5.length];
            for (int i = 0; i < array5.length; ++i) {
                result[i] = array5[i];
            }
        }
        else if (primitiveComponentType == Character.TYPE) {
            final char[] array6 = (char[])value;
            result = new double[array6.length];
            for (int i = 0; i < array6.length; ++i) {
                result[i] = array6[i];
            }
        }
        else if (primitiveComponentType == Boolean.TYPE) {
            final boolean[] array7 = (boolean[])value;
            result = new double[array7.length];
            for (int i = 0; i < array7.length; ++i) {
                result[i] = (array7[i] ? 1.0 : 0.0);
            }
        }
        return result;
    }
}

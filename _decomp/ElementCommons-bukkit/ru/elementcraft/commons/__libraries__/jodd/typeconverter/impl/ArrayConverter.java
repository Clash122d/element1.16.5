// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl;

import ru.elementcraft.commons.__libraries__.jodd.util.CsvUtil;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.Collection;
import java.lang.reflect.Array;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConverterManager;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConverter;

public class ArrayConverter<T> implements TypeConverter<T[]>
{
    public static final char[] NUMBER_DELIMITERS;
    protected final TypeConverterManager typeConverterManager;
    protected final Class<T> targetComponentType;
    
    public ArrayConverter(final TypeConverterManager typeConverterManager, final Class<T> targetComponentType) {
        this.typeConverterManager = typeConverterManager;
        this.targetComponentType = targetComponentType;
    }
    
    @Override
    public T[] convert(final Object value) {
        if (value == null) {
            return null;
        }
        final Class valueClass = value.getClass();
        if (!valueClass.isArray()) {
            return this.convertValueToArray(value);
        }
        return this.convertArrayToArray(value);
    }
    
    protected T convertType(final Object value) {
        return this.typeConverterManager.convertType(value, this.targetComponentType);
    }
    
    protected T[] createArray(final int length) {
        return (T[])Array.newInstance(this.targetComponentType, length);
    }
    
    protected T[] convertToSingleElementArray(final Object value) {
        final T[] singleElementArray = this.createArray(1);
        singleElementArray[0] = this.convertType(value);
        return singleElementArray;
    }
    
    protected T[] convertValueToArray(final Object value) {
        if (value instanceof Collection) {
            final Collection collection = (Collection)value;
            final T[] target = this.createArray(collection.size());
            int i = 0;
            for (final Object element : collection) {
                target[i] = this.convertType(element);
                ++i;
            }
            return target;
        }
        if (value instanceof Iterable) {
            final Iterable iterable = (Iterable)value;
            final List<T> list = new ArrayList<T>();
            for (final Object element2 : iterable) {
                list.add(this.convertType(element2));
            }
            final T[] target2 = this.createArray(list.size());
            return list.toArray(target2);
        }
        if (value instanceof CharSequence) {
            final String[] strings = this.convertStringToArray(value.toString());
            return this.convertArrayToArray(strings);
        }
        return this.convertToSingleElementArray(value);
    }
    
    protected String[] convertStringToArray(final String value) {
        return CsvUtil.toStringArray(value);
    }
    
    protected T[] convertArrayToArray(final Object value) {
        final Class valueComponentType = value.getClass().getComponentType();
        if (valueComponentType == this.targetComponentType) {
            return (T[])value;
        }
        T[] result;
        if (valueComponentType.isPrimitive()) {
            result = this.convertPrimitiveArrayToArray(value, valueComponentType);
        }
        else {
            final Object[] array = (Object[])value;
            result = this.createArray(array.length);
            for (int i = 0; i < array.length; ++i) {
                result[i] = this.convertType(array[i]);
            }
        }
        return result;
    }
    
    protected T[] convertPrimitiveArrayToArray(final Object value, final Class primitiveComponentType) {
        T[] result = null;
        if (primitiveComponentType == Integer.TYPE) {
            final int[] array = (int[])value;
            result = this.createArray(array.length);
            for (int i = 0; i < array.length; ++i) {
                result[i] = this.convertType(array[i]);
            }
        }
        else if (primitiveComponentType == Long.TYPE) {
            final long[] array2 = (long[])value;
            result = this.createArray(array2.length);
            for (int i = 0; i < array2.length; ++i) {
                result[i] = this.convertType(array2[i]);
            }
        }
        else if (primitiveComponentType == Float.TYPE) {
            final float[] array3 = (float[])value;
            result = this.createArray(array3.length);
            for (int i = 0; i < array3.length; ++i) {
                result[i] = this.convertType(array3[i]);
            }
        }
        else if (primitiveComponentType == Double.TYPE) {
            final double[] array4 = (double[])value;
            result = this.createArray(array4.length);
            for (int i = 0; i < array4.length; ++i) {
                result[i] = this.convertType(array4[i]);
            }
        }
        else if (primitiveComponentType == Short.TYPE) {
            final short[] array5 = (short[])value;
            result = this.createArray(array5.length);
            for (int i = 0; i < array5.length; ++i) {
                result[i] = this.convertType(array5[i]);
            }
        }
        else if (primitiveComponentType == Byte.TYPE) {
            final byte[] array6 = (byte[])value;
            result = this.createArray(array6.length);
            for (int i = 0; i < array6.length; ++i) {
                result[i] = this.convertType(array6[i]);
            }
        }
        else if (primitiveComponentType == Character.TYPE) {
            final char[] array7 = (char[])value;
            result = this.createArray(array7.length);
            for (int i = 0; i < array7.length; ++i) {
                result[i] = this.convertType(array7[i]);
            }
        }
        else if (primitiveComponentType == Boolean.TYPE) {
            final boolean[] array8 = (boolean[])value;
            result = this.createArray(array8.length);
            for (int i = 0; i < array8.length; ++i) {
                result[i] = this.convertType(array8[i]);
            }
        }
        return result;
    }
    
    static {
        NUMBER_DELIMITERS = new char[] { ',', ';', '\n' };
    }
}

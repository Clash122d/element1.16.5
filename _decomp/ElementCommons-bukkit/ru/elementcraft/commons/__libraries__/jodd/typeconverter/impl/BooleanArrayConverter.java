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

public class BooleanArrayConverter implements TypeConverter<boolean[]>
{
    protected final TypeConverterManager typeConverterManager;
    
    public BooleanArrayConverter(final TypeConverterManager typeConverterManager) {
        this.typeConverterManager = typeConverterManager;
    }
    
    @Override
    public boolean[] convert(final Object value) {
        if (value == null) {
            return null;
        }
        final Class valueClass = value.getClass();
        if (!valueClass.isArray()) {
            return this.convertValueToArray(value);
        }
        return this.convertArrayToArray(value);
    }
    
    protected boolean convertType(final Object value) {
        return this.typeConverterManager.convertType(value, Boolean.TYPE);
    }
    
    protected boolean[] convertToSingleElementArray(final Object value) {
        return new boolean[] { this.convertType(value) };
    }
    
    protected boolean[] convertValueToArray(final Object value) {
        if (value instanceof Collection) {
            final Collection collection = (Collection)value;
            final boolean[] target = new boolean[collection.size()];
            int i = 0;
            for (final Object element : collection) {
                target[i] = this.convertType(element);
                ++i;
            }
            return target;
        }
        if (value instanceof Iterable) {
            final Iterable iterable = (Iterable)value;
            final ArrayList<Boolean> booleanArrayList = new ArrayList<Boolean>();
            for (final Object element2 : iterable) {
                final boolean convertedValue = this.convertType(element2);
                booleanArrayList.add(convertedValue);
            }
            final boolean[] array = new boolean[booleanArrayList.size()];
            for (int j = 0; j < booleanArrayList.size(); ++j) {
                final Boolean b = booleanArrayList.get(j);
                array[j] = b;
            }
            return array;
        }
        if (value instanceof CharSequence) {
            final String[] strings = StringUtil.splitc(value.toString(), ArrayConverter.NUMBER_DELIMITERS);
            return this.convertArrayToArray(strings);
        }
        return this.convertToSingleElementArray(value);
    }
    
    protected boolean[] convertArrayToArray(final Object value) {
        final Class valueComponentType = value.getClass().getComponentType();
        boolean[] result;
        if (valueComponentType.isPrimitive()) {
            result = this.convertPrimitiveArrayToArray(value, valueComponentType);
        }
        else {
            final Object[] array = (Object[])value;
            result = new boolean[array.length];
            for (int i = 0; i < array.length; ++i) {
                result[i] = this.convertType(array[i]);
            }
        }
        return result;
    }
    
    protected boolean[] convertPrimitiveArrayToArray(final Object value, final Class primitiveComponentType) {
        boolean[] result = null;
        if (primitiveComponentType == Boolean.TYPE) {
            return (boolean[])value;
        }
        if (primitiveComponentType == Integer.TYPE) {
            final int[] array = (int[])value;
            result = new boolean[array.length];
            for (int i = 0; i < array.length; ++i) {
                result[i] = (array[i] != 0);
            }
        }
        else if (primitiveComponentType == Long.TYPE) {
            final long[] array2 = (long[])value;
            result = new boolean[array2.length];
            for (int i = 0; i < array2.length; ++i) {
                result[i] = (array2[i] != 0L);
            }
        }
        else if (primitiveComponentType == Float.TYPE) {
            final float[] array3 = (float[])value;
            result = new boolean[array3.length];
            for (int i = 0; i < array3.length; ++i) {
                result[i] = (array3[i] != 0.0f);
            }
        }
        else if (primitiveComponentType == Double.TYPE) {
            final double[] array4 = (double[])value;
            result = new boolean[array4.length];
            for (int i = 0; i < array4.length; ++i) {
                result[i] = (array4[i] != 0.0);
            }
        }
        else if (primitiveComponentType == Short.TYPE) {
            final short[] array5 = (short[])value;
            result = new boolean[array5.length];
            for (int i = 0; i < array5.length; ++i) {
                result[i] = (array5[i] != 0);
            }
        }
        else if (primitiveComponentType == Byte.TYPE) {
            final byte[] array6 = (byte[])value;
            result = new boolean[array6.length];
            for (int i = 0; i < array6.length; ++i) {
                result[i] = (array6[i] != 0);
            }
        }
        else if (primitiveComponentType == Character.TYPE) {
            final char[] array7 = (char[])value;
            result = new boolean[array7.length];
            for (int i = 0; i < array7.length; ++i) {
                result[i] = (array7[i] != '\0');
            }
        }
        return result;
    }
}

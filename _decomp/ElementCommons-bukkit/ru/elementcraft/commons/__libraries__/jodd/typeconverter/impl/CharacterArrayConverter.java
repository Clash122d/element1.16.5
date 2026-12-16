// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl;

import java.util.Iterator;
import java.util.ArrayList;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConverterManager;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConverter;

public class CharacterArrayConverter implements TypeConverter<char[]>
{
    protected final TypeConverterManager typeConverterManager;
    
    public CharacterArrayConverter(final TypeConverterManager typeConverterManager) {
        this.typeConverterManager = typeConverterManager;
    }
    
    @Override
    public char[] convert(final Object value) {
        if (value == null) {
            return null;
        }
        final Class valueClass = value.getClass();
        if (!valueClass.isArray()) {
            return this.convertValueToArray(value);
        }
        return this.convertArrayToArray(value);
    }
    
    protected char convertType(final Object value) {
        return this.typeConverterManager.convertType(value, Character.TYPE);
    }
    
    protected char[] convertToSingleElementArray(final Object value) {
        return new char[] { this.convertType(value) };
    }
    
    protected char[] convertValueToArray(final Object value) {
        if (value instanceof Collection) {
            final Collection collection = (Collection)value;
            final char[] target = new char[collection.size()];
            int i = 0;
            for (final Object element : collection) {
                target[i] = this.convertType(element);
                ++i;
            }
            return target;
        }
        if (value instanceof Iterable) {
            final Iterable iterable = (Iterable)value;
            final ArrayList<Character> charArrayList = new ArrayList<Character>();
            for (final Object element2 : iterable) {
                final char convertedValue = this.convertType(element2);
                charArrayList.add(convertedValue);
            }
            final char[] array = new char[charArrayList.size()];
            for (int j = 0; j < charArrayList.size(); ++j) {
                final Character c = charArrayList.get(j);
                array[j] = c;
            }
            return array;
        }
        if (value instanceof CharSequence) {
            final CharSequence charSequence = (CharSequence)value;
            final char[] result = new char[charSequence.length()];
            for (int i = 0; i < result.length; ++i) {
                result[i] = charSequence.charAt(i);
            }
            return result;
        }
        return this.convertToSingleElementArray(value);
    }
    
    protected char[] convertArrayToArray(final Object value) {
        final Class valueComponentType = value.getClass().getComponentType();
        char[] result;
        if (valueComponentType.isPrimitive()) {
            result = this.convertPrimitiveArrayToArray(value, valueComponentType);
        }
        else {
            final Object[] array = (Object[])value;
            result = new char[array.length];
            for (int i = 0; i < array.length; ++i) {
                result[i] = this.convertType(array[i]);
            }
        }
        return result;
    }
    
    protected char[] convertPrimitiveArrayToArray(final Object value, final Class primitiveComponentType) {
        char[] result = null;
        if (primitiveComponentType == Character.TYPE) {
            return (char[])value;
        }
        if (primitiveComponentType == Integer.TYPE) {
            final int[] array = (int[])value;
            result = new char[array.length];
            for (int i = 0; i < array.length; ++i) {
                result[i] = (char)array[i];
            }
        }
        else if (primitiveComponentType == Long.TYPE) {
            final long[] array2 = (long[])value;
            result = new char[array2.length];
            for (int i = 0; i < array2.length; ++i) {
                result[i] = (char)array2[i];
            }
        }
        else if (primitiveComponentType == Float.TYPE) {
            final float[] array3 = (float[])value;
            result = new char[array3.length];
            for (int i = 0; i < array3.length; ++i) {
                result[i] = (char)array3[i];
            }
        }
        else if (primitiveComponentType == Double.TYPE) {
            final double[] array4 = (double[])value;
            result = new char[array4.length];
            for (int i = 0; i < array4.length; ++i) {
                result[i] = (char)array4[i];
            }
        }
        else if (primitiveComponentType == Short.TYPE) {
            final short[] array5 = (short[])value;
            result = new char[array5.length];
            for (int i = 0; i < array5.length; ++i) {
                result[i] = (char)array5[i];
            }
        }
        else if (primitiveComponentType == Byte.TYPE) {
            final byte[] array6 = (byte[])value;
            result = new char[array6.length];
            for (int i = 0; i < array6.length; ++i) {
                result[i] = (char)array6[i];
            }
        }
        else if (primitiveComponentType == Boolean.TYPE) {
            final boolean[] array7 = (boolean[])value;
            result = new char[array7.length];
            for (int i = 0; i < array7.length; ++i) {
                result[i] = (char)(array7[i] ? 1 : 0);
            }
        }
        return result;
    }
}

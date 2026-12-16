// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl;

import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConverterManager;

public class StringArrayConverter extends ArrayConverter<String>
{
    public StringArrayConverter(final TypeConverterManager typeConverterManager) {
        super(typeConverterManager, String.class);
    }
    
    @Override
    protected String[] createArray(final int length) {
        return new String[length];
    }
    
    @Override
    protected String[] convertPrimitiveArrayToArray(final Object value, final Class primitiveComponentType) {
        String[] result = null;
        if (primitiveComponentType == Integer.TYPE) {
            final int[] array = (int[])value;
            result = this.createArray(array.length);
            for (int i = 0; i < array.length; ++i) {
                result[i] = String.valueOf(array[i]);
            }
        }
        else if (primitiveComponentType == Long.TYPE) {
            final long[] array2 = (long[])value;
            result = this.createArray(array2.length);
            for (int i = 0; i < array2.length; ++i) {
                result[i] = String.valueOf(array2[i]);
            }
        }
        else if (primitiveComponentType == Float.TYPE) {
            final float[] array3 = (float[])value;
            result = this.createArray(array3.length);
            for (int i = 0; i < array3.length; ++i) {
                result[i] = String.valueOf(array3[i]);
            }
        }
        else if (primitiveComponentType == Double.TYPE) {
            final double[] array4 = (double[])value;
            result = this.createArray(array4.length);
            for (int i = 0; i < array4.length; ++i) {
                result[i] = String.valueOf(array4[i]);
            }
        }
        else if (primitiveComponentType == Short.TYPE) {
            final short[] array5 = (short[])value;
            result = this.createArray(array5.length);
            for (int i = 0; i < array5.length; ++i) {
                result[i] = String.valueOf(array5[i]);
            }
        }
        else if (primitiveComponentType == Byte.TYPE) {
            final byte[] array6 = (byte[])value;
            result = this.createArray(array6.length);
            for (int i = 0; i < array6.length; ++i) {
                result[i] = String.valueOf(array6[i]);
            }
        }
        else if (primitiveComponentType == Character.TYPE) {
            final char[] array7 = (char[])value;
            result = this.createArray(array7.length);
            for (int i = 0; i < array7.length; ++i) {
                result[i] = String.valueOf(array7[i]);
            }
        }
        else if (primitiveComponentType == Boolean.TYPE) {
            final boolean[] array8 = (boolean[])value;
            result = this.createArray(array8.length);
            for (int i = 0; i < array8.length; ++i) {
                result[i] = String.valueOf(array8[i]);
            }
        }
        return result;
    }
}

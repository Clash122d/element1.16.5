// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.jodd.util.StringUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.jodd.io.FileUtil;
import java.io.File;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConversionException;
import java.sql.Blob;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConverterManager;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConverter;

public class ByteArrayConverter implements TypeConverter<byte[]>
{
    protected final TypeConverterManager typeConverterManager;
    
    public ByteArrayConverter(final TypeConverterManager typeConverterManager) {
        this.typeConverterManager = typeConverterManager;
    }
    
    @Override
    public byte[] convert(final Object value) {
        if (value == null) {
            return null;
        }
        final Class valueClass = value.getClass();
        if (!valueClass.isArray()) {
            return this.convertValueToArray(value);
        }
        return this.convertArrayToArray(value);
    }
    
    protected byte convertType(final Object value) {
        return this.typeConverterManager.convertType(value, Byte.TYPE);
    }
    
    protected byte[] convertToSingleElementArray(final Object value) {
        return new byte[] { this.convertType(value) };
    }
    
    protected byte[] convertValueToArray(final Object value) {
        if (value instanceof Blob) {
            final Blob blob = (Blob)value;
            try {
                final long length = blob.length();
                if (length > 2147483647L) {
                    throw new TypeConversionException("Blob is too big.");
                }
                return blob.getBytes(1L, (int)length);
            }
            catch (final SQLException sex) {
                throw new TypeConversionException(value, sex);
            }
        }
        if (value instanceof File) {
            try {
                return FileUtil.readBytes((File)value);
            }
            catch (final IOException ioex) {
                throw new TypeConversionException(value, ioex);
            }
        }
        if (value instanceof Collection) {
            final Collection collection = (Collection)value;
            final byte[] target = new byte[collection.size()];
            int i = 0;
            for (final Object element : collection) {
                target[i] = this.convertType(element);
                ++i;
            }
            return target;
        }
        if (value instanceof Iterable) {
            final Iterable iterable = (Iterable)value;
            final ArrayList<Byte> byteArrayList = new ArrayList<Byte>();
            for (final Object element2 : iterable) {
                final byte convertedValue = this.convertType(element2);
                byteArrayList.add(convertedValue);
            }
            final byte[] array = new byte[byteArrayList.size()];
            for (int j = 0; j < byteArrayList.size(); ++j) {
                final Byte b = byteArrayList.get(j);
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
    
    protected byte[] convertArrayToArray(final Object value) {
        final Class valueComponentType = value.getClass().getComponentType();
        byte[] result;
        if (valueComponentType.isPrimitive()) {
            result = this.convertPrimitiveArrayToArray(value, valueComponentType);
        }
        else {
            final Object[] array = (Object[])value;
            result = new byte[array.length];
            for (int i = 0; i < array.length; ++i) {
                result[i] = this.convertType(array[i]);
            }
        }
        return result;
    }
    
    protected byte[] convertPrimitiveArrayToArray(final Object value, final Class primitiveComponentType) {
        byte[] result = null;
        if (primitiveComponentType == Byte.TYPE) {
            return (byte[])value;
        }
        if (primitiveComponentType == Integer.TYPE) {
            final int[] array = (int[])value;
            result = new byte[array.length];
            for (int i = 0; i < array.length; ++i) {
                result[i] = (byte)array[i];
            }
        }
        else if (primitiveComponentType == Long.TYPE) {
            final long[] array2 = (long[])value;
            result = new byte[array2.length];
            for (int i = 0; i < array2.length; ++i) {
                result[i] = (byte)array2[i];
            }
        }
        else if (primitiveComponentType == Float.TYPE) {
            final float[] array3 = (float[])value;
            result = new byte[array3.length];
            for (int i = 0; i < array3.length; ++i) {
                result[i] = (byte)array3[i];
            }
        }
        else if (primitiveComponentType == Double.TYPE) {
            final double[] array4 = (double[])value;
            result = new byte[array4.length];
            for (int i = 0; i < array4.length; ++i) {
                result[i] = (byte)array4[i];
            }
        }
        else if (primitiveComponentType == Short.TYPE) {
            final short[] array5 = (short[])value;
            result = new byte[array5.length];
            for (int i = 0; i < array5.length; ++i) {
                result[i] = (byte)array5[i];
            }
        }
        else if (primitiveComponentType == Character.TYPE) {
            final char[] array6 = (char[])value;
            result = new byte[array6.length];
            for (int i = 0; i < array6.length; ++i) {
                result[i] = (byte)array6[i];
            }
        }
        else if (primitiveComponentType == Boolean.TYPE) {
            final boolean[] array7 = (boolean[])value;
            result = new byte[array7.length];
            for (int i = 0; i < array7.length; ++i) {
                result[i] = (byte)(array7[i] ? 1 : 0);
            }
        }
        return result;
    }
}

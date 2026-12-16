// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.jodd.util.CsvUtil;
import java.lang.reflect.Constructor;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConversionException;
import java.util.Set;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConverterManager;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConverter;

public class CollectionConverter<T> implements TypeConverter<Collection<T>>
{
    protected final TypeConverterManager typeConverterManager;
    protected final Class<? extends Collection> collectionType;
    protected final Class<T> targetComponentType;
    
    public CollectionConverter(final Class<? extends Collection> collectionType, final Class<T> targetComponentType) {
        this(TypeConverterManager.get(), collectionType, targetComponentType);
    }
    
    public CollectionConverter(final TypeConverterManager typeConverterManager, final Class<? extends Collection> collectionType, final Class<T> targetComponentType) {
        this.typeConverterManager = typeConverterManager;
        this.collectionType = collectionType;
        this.targetComponentType = targetComponentType;
    }
    
    @Override
    public Collection<T> convert(final Object value) {
        if (value == null) {
            return null;
        }
        if (!(value instanceof Collection)) {
            return this.convertValueToCollection(value);
        }
        return this.convertCollectionToCollection((Collection)value);
    }
    
    protected T convertType(final Object value) {
        return this.typeConverterManager.convertType(value, this.targetComponentType);
    }
    
    protected Collection<T> createCollection(final int length) {
        if (this.collectionType.isInterface()) {
            if (this.collectionType == List.class) {
                if (length > 0) {
                    return new ArrayList<T>(length);
                }
                return new ArrayList<T>();
            }
            else {
                if (this.collectionType != Set.class) {
                    throw new TypeConversionException("Unknown collection: " + this.collectionType.getName());
                }
                if (length > 0) {
                    return new HashSet<T>(length);
                }
                return new HashSet<T>();
            }
        }
        else {
            if (length > 0) {
                try {
                    final Constructor<Collection<T>> ctor = (Constructor<Collection<T>>)this.collectionType.getConstructor(Integer.TYPE);
                    return ctor.newInstance(length);
                }
                catch (final Exception ex2) {}
            }
            try {
                return (Collection)this.collectionType.getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
            }
            catch (final Exception ex) {
                throw new TypeConversionException(ex);
            }
        }
    }
    
    protected Collection<T> convertToSingleElementCollection(final Object value) {
        final Collection<T> collection = this.createCollection(0);
        collection.add((T)value);
        return collection;
    }
    
    protected Collection<T> convertValueToCollection(Object value) {
        if (value instanceof Iterable) {
            final Iterable iterable = (Iterable)value;
            final Collection<T> collection = this.createCollection(0);
            for (final Object element : iterable) {
                collection.add(this.convertType(element));
            }
            return collection;
        }
        if (value instanceof CharSequence) {
            value = CsvUtil.toStringArray(value.toString());
        }
        final Class type = value.getClass();
        if (!type.isArray()) {
            return this.convertToSingleElementCollection(value);
        }
        final Class componentType = type.getComponentType();
        if (componentType.isPrimitive()) {
            return this.convertPrimitiveArrayToCollection(value, componentType);
        }
        final Object[] array = (Object[])value;
        final Collection<T> result = this.createCollection(array.length);
        for (final Object a : array) {
            result.add(this.convertType(a));
        }
        return result;
    }
    
    protected Collection<T> convertCollectionToCollection(final Collection value) {
        final Collection<T> collection = this.createCollection(value.size());
        for (final Object v : value) {
            collection.add(this.convertType(v));
        }
        return collection;
    }
    
    protected Collection<T> convertPrimitiveArrayToCollection(final Object value, final Class primitiveComponentType) {
        Collection<T> result = null;
        if (primitiveComponentType == Integer.TYPE) {
            final int[] array = (int[])value;
            result = this.createCollection(array.length);
            for (final int a : array) {
                result.add(this.convertType(a));
            }
        }
        else if (primitiveComponentType == Long.TYPE) {
            final long[] array2 = (long[])value;
            result = this.createCollection(array2.length);
            for (final long a2 : array2) {
                result.add(this.convertType(a2));
            }
        }
        else if (primitiveComponentType == Float.TYPE) {
            final float[] array3 = (float[])value;
            result = this.createCollection(array3.length);
            for (final float a3 : array3) {
                result.add(this.convertType(a3));
            }
        }
        else if (primitiveComponentType == Double.TYPE) {
            final double[] array4 = (double[])value;
            result = this.createCollection(array4.length);
            for (final double a4 : array4) {
                result.add(this.convertType(a4));
            }
        }
        else if (primitiveComponentType == Short.TYPE) {
            final short[] array5 = (short[])value;
            result = this.createCollection(array5.length);
            for (final short a5 : array5) {
                result.add(this.convertType(a5));
            }
        }
        else if (primitiveComponentType == Byte.TYPE) {
            final byte[] array6 = (byte[])value;
            result = this.createCollection(array6.length);
            for (final byte a6 : array6) {
                result.add(this.convertType(a6));
            }
        }
        else if (primitiveComponentType == Character.TYPE) {
            final char[] array7 = (char[])value;
            result = this.createCollection(array7.length);
            for (final char a7 : array7) {
                result.add(this.convertType(a7));
            }
        }
        else if (primitiveComponentType == Boolean.TYPE) {
            final boolean[] array8 = (boolean[])value;
            result = this.createCollection(array8.length);
            for (final boolean a8 : array8) {
                result.add(this.convertType(a8));
            }
        }
        return result;
    }
}

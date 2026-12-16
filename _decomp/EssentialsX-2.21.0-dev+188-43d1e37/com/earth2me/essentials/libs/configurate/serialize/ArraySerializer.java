// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.configurate.serialize;

import com.earth2me.essentials.libs.configurate.util.CheckedConsumer;
import java.lang.reflect.Array;
import com.earth2me.essentials.libs.configurate.util.Types;
import java.lang.reflect.Type;
import com.earth2me.essentials.libs.geantyref.GenericTypeReflector;
import java.lang.reflect.AnnotatedType;

abstract class ArraySerializer<T> extends AbstractListChildSerializer<T>
{
    @Override
    protected AnnotatedType elementType(final AnnotatedType containerType) throws SerializationException {
        final AnnotatedType componentType = GenericTypeReflector.getArrayComponentType(containerType);
        if (componentType == null) {
            throw new SerializationException(containerType, "Must be array type");
        }
        return componentType;
    }
    
    static final class Objects extends ArraySerializer<Object[]>
    {
        public static boolean accepts(final Type token) {
            if (!Types.isArray(token)) {
                return false;
            }
            final Type componentType = GenericTypeReflector.getArrayComponentType(token);
            return componentType.equals(GenericTypeReflector.box(componentType));
        }
        
        @Override
        protected Object[] createNew(final int length, final AnnotatedType elementType) {
            return (Object[])Array.newInstance(GenericTypeReflector.erase(elementType.getType()), length);
        }
        
        @Override
        protected void forEachElement(final Object[] collection, final CheckedConsumer<Object, SerializationException> action) throws SerializationException {
            for (final Object o : collection) {
                action.accept(o);
            }
        }
        
        @Override
        protected void deserializeSingle(final int index, final Object[] collection, final Object deserialized) {
            collection[index] = deserialized;
        }
    }
    
    static final class Booleans extends ArraySerializer<boolean[]>
    {
        static final Class<boolean[]> TYPE;
        
        @Override
        protected boolean[] createNew(final int length, final AnnotatedType elementType) {
            return new boolean[length];
        }
        
        @Override
        protected void forEachElement(final boolean[] collection, final CheckedConsumer<Object, SerializationException> action) throws SerializationException {
            for (final boolean b : collection) {
                action.accept(b);
            }
        }
        
        @Override
        protected void deserializeSingle(final int index, final boolean[] collection, final Object deserialized) throws SerializationException {
            collection[index] = (deserialized != null && Scalars.BOOLEAN.deserialize(deserialized));
        }
        
        static {
            TYPE = boolean[].class;
        }
    }
    
    static final class Bytes extends ArraySerializer<byte[]>
    {
        static final Class<byte[]> TYPE;
        
        @Override
        protected byte[] createNew(final int length, final AnnotatedType elementType) {
            return new byte[length];
        }
        
        @Override
        protected void forEachElement(final byte[] collection, final CheckedConsumer<Object, SerializationException> action) throws SerializationException {
            for (final byte b : collection) {
                action.accept(b);
            }
        }
        
        @Override
        protected void deserializeSingle(final int index, final byte[] collection, final Object deserialized) throws SerializationException {
            collection[index] = (byte)((deserialized == null) ? 0 : Scalars.INTEGER.deserialize(deserialized).byteValue());
        }
        
        static {
            TYPE = byte[].class;
        }
    }
    
    static final class Chars extends ArraySerializer<char[]>
    {
        static final Class<char[]> TYPE;
        
        @Override
        protected char[] createNew(final int length, final AnnotatedType elementType) {
            return new char[length];
        }
        
        @Override
        protected void forEachElement(final char[] collection, final CheckedConsumer<Object, SerializationException> action) throws SerializationException {
            for (final char b : collection) {
                action.accept(b);
            }
        }
        
        @Override
        protected void deserializeSingle(final int index, final char[] collection, final Object deserialized) throws SerializationException {
            collection[index] = ((deserialized == null) ? '\0' : Scalars.CHAR.deserialize(deserialized));
        }
        
        static {
            TYPE = char[].class;
        }
    }
    
    static final class Shorts extends ArraySerializer<short[]>
    {
        static final Class<short[]> TYPE;
        
        @Override
        protected short[] createNew(final int length, final AnnotatedType elementType) {
            return new short[length];
        }
        
        @Override
        protected void forEachElement(final short[] collection, final CheckedConsumer<Object, SerializationException> action) throws SerializationException {
            for (final short b : collection) {
                action.accept(b);
            }
        }
        
        @Override
        protected void deserializeSingle(final int index, final short[] collection, final Object deserialized) throws SerializationException {
            collection[index] = (short)((deserialized == null) ? 0 : Scalars.INTEGER.deserialize(deserialized).shortValue());
        }
        
        static {
            TYPE = short[].class;
        }
    }
    
    static final class Ints extends ArraySerializer<int[]>
    {
        static final Class<int[]> TYPE;
        
        @Override
        protected int[] createNew(final int length, final AnnotatedType elementType) {
            return new int[length];
        }
        
        @Override
        protected void forEachElement(final int[] collection, final CheckedConsumer<Object, SerializationException> action) throws SerializationException {
            for (final int b : collection) {
                action.accept(b);
            }
        }
        
        @Override
        protected void deserializeSingle(final int index, final int[] collection, final Object deserialized) throws SerializationException {
            collection[index] = ((deserialized == null) ? 0 : Scalars.INTEGER.deserialize(deserialized));
        }
        
        static {
            TYPE = int[].class;
        }
    }
    
    static final class Longs extends ArraySerializer<long[]>
    {
        static final Class<long[]> TYPE;
        
        @Override
        protected long[] createNew(final int length, final AnnotatedType elementType) {
            return new long[length];
        }
        
        @Override
        protected void forEachElement(final long[] collection, final CheckedConsumer<Object, SerializationException> action) throws SerializationException {
            for (final long b : collection) {
                action.accept(b);
            }
        }
        
        @Override
        protected void deserializeSingle(final int index, final long[] collection, final Object deserialized) throws SerializationException {
            collection[index] = ((deserialized == null) ? 0L : Scalars.LONG.deserialize(deserialized));
        }
        
        static {
            TYPE = long[].class;
        }
    }
    
    static final class Floats extends ArraySerializer<float[]>
    {
        static final Class<float[]> TYPE;
        
        @Override
        protected float[] createNew(final int length, final AnnotatedType elementType) {
            return new float[length];
        }
        
        @Override
        protected void forEachElement(final float[] collection, final CheckedConsumer<Object, SerializationException> action) throws SerializationException {
            for (final float b : collection) {
                action.accept(b);
            }
        }
        
        @Override
        protected void deserializeSingle(final int index, final float[] collection, final Object deserialized) throws SerializationException {
            collection[index] = ((deserialized == null) ? 0.0f : Scalars.FLOAT.deserialize(deserialized));
        }
        
        static {
            TYPE = float[].class;
        }
    }
    
    static final class Doubles extends ArraySerializer<double[]>
    {
        static final Class<double[]> TYPE;
        
        @Override
        protected double[] createNew(final int length, final AnnotatedType elementType) {
            return new double[length];
        }
        
        @Override
        protected void forEachElement(final double[] collection, final CheckedConsumer<Object, SerializationException> action) throws SerializationException {
            for (final double b : collection) {
                action.accept(b);
            }
        }
        
        @Override
        protected void deserializeSingle(final int index, final double[] collection, final Object deserialized) throws SerializationException {
            collection[index] = ((deserialized == null) ? 0.0 : Scalars.DOUBLE.deserialize(deserialized));
        }
        
        static {
            TYPE = double[].class;
        }
    }
}

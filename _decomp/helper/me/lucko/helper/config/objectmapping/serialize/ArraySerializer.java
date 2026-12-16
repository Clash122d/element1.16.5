// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.objectmapping.serialize;

import me.lucko.helper.config.Types;
import me.lucko.helper.config.util.CheckedConsumer;
import java.lang.reflect.Array;
import java.util.function.Predicate;
import me.lucko.helper.config.objectmapping.ObjectMappingException;
import com.google.common.reflect.TypeToken;

abstract class ArraySerializer<T> extends AbstractListChildSerializer<T>
{
    @Override
    TypeToken<?> getElementType(final TypeToken<?> containerType) throws ObjectMappingException {
        return (TypeToken<?>)containerType.getComponentType();
    }
    
    static class Objects extends ArraySerializer<Object[]>
    {
        public static Predicate<TypeToken<Object[]>> predicate() {
            return token -> {
                final TypeToken componentType = token.getComponentType();
                return componentType != null && !componentType.isPrimitive();
            };
        }
        
        @Override
        Object[] createNew(final int length, final TypeToken<?> elementType) throws ObjectMappingException {
            return (Object[])Array.newInstance(elementType.getRawType(), length);
        }
        
        @Override
        void forEachElement(final Object[] collection, final CheckedConsumer<Object, ObjectMappingException> action) throws ObjectMappingException {
            for (final Object o : collection) {
                action.accept(o);
            }
        }
        
        @Override
        void deserializeSingle(final int index, final Object[] collection, final Object deserialized) throws ObjectMappingException {
            collection[index] = deserialized;
        }
    }
    
    static class Booleans extends ArraySerializer<boolean[]>
    {
        @Override
        boolean[] createNew(final int length, final TypeToken<?> elementType) throws ObjectMappingException {
            return new boolean[length];
        }
        
        @Override
        void forEachElement(final boolean[] collection, final CheckedConsumer<Object, ObjectMappingException> action) throws ObjectMappingException {
            for (final boolean b : collection) {
                action.accept(b);
            }
        }
        
        @Override
        void deserializeSingle(final int index, final boolean[] collection, final Object deserialized) throws ObjectMappingException {
            final Boolean ret = Types.asBoolean(deserialized);
            collection[index] = (ret != null && ret);
        }
    }
    
    static class Bytes extends ArraySerializer<byte[]>
    {
        @Override
        byte[] createNew(final int length, final TypeToken<?> elementType) throws ObjectMappingException {
            return new byte[length];
        }
        
        @Override
        void forEachElement(final byte[] collection, final CheckedConsumer<Object, ObjectMappingException> action) throws ObjectMappingException {
            for (final byte b : collection) {
                action.accept(b);
            }
        }
        
        @Override
        void deserializeSingle(final int index, final byte[] collection, final Object deserialized) throws ObjectMappingException {
            final Integer ret = Types.asInt(deserialized);
            collection[index] = (byte)((ret == null) ? 0 : ret.byteValue());
        }
    }
    
    static class Chars extends ArraySerializer<char[]>
    {
        @Override
        char[] createNew(final int length, final TypeToken<?> elementType) throws ObjectMappingException {
            return new char[length];
        }
        
        @Override
        void forEachElement(final char[] collection, final CheckedConsumer<Object, ObjectMappingException> action) throws ObjectMappingException {
            for (final char b : collection) {
                action.accept(b);
            }
        }
        
        @Override
        void deserializeSingle(final int index, final char[] collection, final Object deserialized) throws ObjectMappingException {
            if (deserialized instanceof Character) {
                collection[index] = (char)deserialized;
                return;
            }
            throw new ObjectMappingException("Deserialized value must be a Character at index " + index);
        }
    }
    
    static class Shorts extends ArraySerializer<short[]>
    {
        @Override
        TypeToken<?> getElementType(final TypeToken<?> containerType) throws ObjectMappingException {
            return (TypeToken<?>)containerType.getComponentType();
        }
        
        @Override
        short[] createNew(final int length, final TypeToken<?> elementType) throws ObjectMappingException {
            return new short[length];
        }
        
        @Override
        void forEachElement(final short[] collection, final CheckedConsumer<Object, ObjectMappingException> action) throws ObjectMappingException {
            for (final short b : collection) {
                action.accept(b);
            }
        }
        
        @Override
        void deserializeSingle(final int index, final short[] collection, final Object deserialized) throws ObjectMappingException {
            final Integer ret = Types.asInt(deserialized);
            collection[index] = (short)((ret == null) ? 0 : ret.shortValue());
        }
    }
    
    static class Ints extends ArraySerializer<int[]>
    {
        @Override
        int[] createNew(final int length, final TypeToken<?> elementType) throws ObjectMappingException {
            return new int[length];
        }
        
        @Override
        void forEachElement(final int[] collection, final CheckedConsumer<Object, ObjectMappingException> action) throws ObjectMappingException {
            for (final int b : collection) {
                action.accept(b);
            }
        }
        
        @Override
        void deserializeSingle(final int index, final int[] collection, final Object deserialized) throws ObjectMappingException {
            final Integer ret = Types.asInt(deserialized);
            collection[index] = ((ret == null) ? 0 : ret);
        }
    }
    
    static class Longs extends ArraySerializer<long[]>
    {
        @Override
        long[] createNew(final int length, final TypeToken<?> elementType) throws ObjectMappingException {
            return new long[length];
        }
        
        @Override
        void forEachElement(final long[] collection, final CheckedConsumer<Object, ObjectMappingException> action) throws ObjectMappingException {
            for (final long b : collection) {
                action.accept(b);
            }
        }
        
        @Override
        void deserializeSingle(final int index, final long[] collection, final Object deserialized) throws ObjectMappingException {
            final Long ret = Types.asLong(deserialized);
            collection[index] = ((ret == null) ? 0L : ret);
        }
    }
    
    static class Floats extends ArraySerializer<float[]>
    {
        @Override
        float[] createNew(final int length, final TypeToken<?> elementType) throws ObjectMappingException {
            return new float[length];
        }
        
        @Override
        void forEachElement(final float[] collection, final CheckedConsumer<Object, ObjectMappingException> action) throws ObjectMappingException {
            for (final float b : collection) {
                action.accept(b);
            }
        }
        
        @Override
        void deserializeSingle(final int index, final float[] collection, final Object deserialized) throws ObjectMappingException {
            final Float ret = Types.asFloat(deserialized);
            collection[index] = ((ret == null) ? 0.0f : ret);
        }
    }
    
    static class Doubles extends ArraySerializer<double[]>
    {
        @Override
        double[] createNew(final int length, final TypeToken<?> elementType) throws ObjectMappingException {
            return new double[length];
        }
        
        @Override
        void forEachElement(final double[] collection, final CheckedConsumer<Object, ObjectMappingException> action) throws ObjectMappingException {
            for (final double b : collection) {
                action.accept(b);
            }
        }
        
        @Override
        void deserializeSingle(final int index, final double[] collection, final Object deserialized) throws ObjectMappingException {
            final Double ret = Types.asDouble(deserialized);
            collection[index] = ((ret == null) ? 0.0 : ret);
        }
    }
}

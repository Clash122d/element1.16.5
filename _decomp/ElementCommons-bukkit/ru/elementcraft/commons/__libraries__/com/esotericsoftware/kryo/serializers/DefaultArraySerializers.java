// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.serializers;

import java.lang.reflect.Array;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Input;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Output;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Kryo;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Serializer;

public class DefaultArraySerializers
{
    public static class ByteArraySerializer extends Serializer<byte[]>
    {
        public ByteArraySerializer() {
            this.setAcceptsNull(true);
        }
        
        @Override
        public void write(final Kryo kryo, final Output output, final byte[] object) {
            if (object == null) {
                output.writeByte((byte)0);
                return;
            }
            output.writeVarInt(object.length + 1, true);
            output.writeBytes(object);
        }
        
        @Override
        public byte[] read(final Kryo kryo, final Input input, final Class type) {
            final int length = input.readVarInt(true);
            if (length == 0) {
                return null;
            }
            return input.readBytes(length - 1);
        }
        
        @Override
        public byte[] copy(final Kryo kryo, final byte[] original) {
            final byte[] copy = new byte[original.length];
            System.arraycopy(original, 0, copy, 0, copy.length);
            return copy;
        }
    }
    
    public static class IntArraySerializer extends Serializer<int[]>
    {
        public IntArraySerializer() {
            this.setAcceptsNull(true);
        }
        
        @Override
        public void write(final Kryo kryo, final Output output, final int[] object) {
            if (object == null) {
                output.writeByte((byte)0);
                return;
            }
            output.writeVarInt(object.length + 1, true);
            output.writeInts(object, 0, object.length, false);
        }
        
        @Override
        public int[] read(final Kryo kryo, final Input input, final Class type) {
            final int length = input.readVarInt(true);
            if (length == 0) {
                return null;
            }
            return input.readInts(length - 1, false);
        }
        
        @Override
        public int[] copy(final Kryo kryo, final int[] original) {
            final int[] copy = new int[original.length];
            System.arraycopy(original, 0, copy, 0, copy.length);
            return copy;
        }
    }
    
    public static class FloatArraySerializer extends Serializer<float[]>
    {
        public FloatArraySerializer() {
            this.setAcceptsNull(true);
        }
        
        @Override
        public void write(final Kryo kryo, final Output output, final float[] object) {
            if (object == null) {
                output.writeByte((byte)0);
                return;
            }
            output.writeVarInt(object.length + 1, true);
            output.writeFloats(object, 0, object.length);
        }
        
        @Override
        public float[] read(final Kryo kryo, final Input input, final Class type) {
            final int length = input.readVarInt(true);
            if (length == 0) {
                return null;
            }
            return input.readFloats(length - 1);
        }
        
        @Override
        public float[] copy(final Kryo kryo, final float[] original) {
            final float[] copy = new float[original.length];
            System.arraycopy(original, 0, copy, 0, copy.length);
            return copy;
        }
    }
    
    public static class LongArraySerializer extends Serializer<long[]>
    {
        public LongArraySerializer() {
            this.setAcceptsNull(true);
        }
        
        @Override
        public void write(final Kryo kryo, final Output output, final long[] object) {
            if (object == null) {
                output.writeByte((byte)0);
                return;
            }
            output.writeVarInt(object.length + 1, true);
            output.writeLongs(object, 0, object.length, false);
        }
        
        @Override
        public long[] read(final Kryo kryo, final Input input, final Class type) {
            final int length = input.readVarInt(true);
            if (length == 0) {
                return null;
            }
            return input.readLongs(length - 1, false);
        }
        
        @Override
        public long[] copy(final Kryo kryo, final long[] original) {
            final long[] copy = new long[original.length];
            System.arraycopy(original, 0, copy, 0, copy.length);
            return copy;
        }
    }
    
    public static class ShortArraySerializer extends Serializer<short[]>
    {
        public ShortArraySerializer() {
            this.setAcceptsNull(true);
        }
        
        @Override
        public void write(final Kryo kryo, final Output output, final short[] object) {
            if (object == null) {
                output.writeByte((byte)0);
                return;
            }
            output.writeVarInt(object.length + 1, true);
            output.writeShorts(object, 0, object.length);
        }
        
        @Override
        public short[] read(final Kryo kryo, final Input input, final Class type) {
            final int length = input.readVarInt(true);
            if (length == 0) {
                return null;
            }
            return input.readShorts(length - 1);
        }
        
        @Override
        public short[] copy(final Kryo kryo, final short[] original) {
            final short[] copy = new short[original.length];
            System.arraycopy(original, 0, copy, 0, copy.length);
            return copy;
        }
    }
    
    public static class CharArraySerializer extends Serializer<char[]>
    {
        public CharArraySerializer() {
            this.setAcceptsNull(true);
        }
        
        @Override
        public void write(final Kryo kryo, final Output output, final char[] object) {
            if (object == null) {
                output.writeByte((byte)0);
                return;
            }
            output.writeVarInt(object.length + 1, true);
            output.writeChars(object, 0, object.length);
        }
        
        @Override
        public char[] read(final Kryo kryo, final Input input, final Class type) {
            final int length = input.readVarInt(true);
            if (length == 0) {
                return null;
            }
            return input.readChars(length - 1);
        }
        
        @Override
        public char[] copy(final Kryo kryo, final char[] original) {
            final char[] copy = new char[original.length];
            System.arraycopy(original, 0, copy, 0, copy.length);
            return copy;
        }
    }
    
    public static class DoubleArraySerializer extends Serializer<double[]>
    {
        public DoubleArraySerializer() {
            this.setAcceptsNull(true);
        }
        
        @Override
        public void write(final Kryo kryo, final Output output, final double[] object) {
            if (object == null) {
                output.writeByte((byte)0);
                return;
            }
            output.writeVarInt(object.length + 1, true);
            output.writeDoubles(object, 0, object.length);
        }
        
        @Override
        public double[] read(final Kryo kryo, final Input input, final Class type) {
            final int length = input.readVarInt(true);
            if (length == 0) {
                return null;
            }
            return input.readDoubles(length - 1);
        }
        
        @Override
        public double[] copy(final Kryo kryo, final double[] original) {
            final double[] copy = new double[original.length];
            System.arraycopy(original, 0, copy, 0, copy.length);
            return copy;
        }
    }
    
    public static class BooleanArraySerializer extends Serializer<boolean[]>
    {
        public BooleanArraySerializer() {
            this.setAcceptsNull(true);
        }
        
        @Override
        public void write(final Kryo kryo, final Output output, final boolean[] object) {
            if (object == null) {
                output.writeByte((byte)0);
                return;
            }
            output.writeVarInt(object.length + 1, true);
            for (int i = 0, n = object.length; i < n; ++i) {
                output.writeBoolean(object[i]);
            }
        }
        
        @Override
        public boolean[] read(final Kryo kryo, final Input input, final Class type) {
            int length = input.readVarInt(true);
            if (length == 0) {
                return null;
            }
            final boolean[] array = new boolean[--length];
            for (int i = 0; i < length; ++i) {
                array[i] = input.readBoolean();
            }
            return array;
        }
        
        @Override
        public boolean[] copy(final Kryo kryo, final boolean[] original) {
            final boolean[] copy = new boolean[original.length];
            System.arraycopy(original, 0, copy, 0, copy.length);
            return copy;
        }
    }
    
    public static class StringArraySerializer extends Serializer<String[]>
    {
        public StringArraySerializer() {
            this.setAcceptsNull(true);
        }
        
        @Override
        public void write(final Kryo kryo, final Output output, final String[] object) {
            if (object == null) {
                output.writeByte((byte)0);
                return;
            }
            output.writeVarInt(object.length + 1, true);
            if (kryo.getReferences() && kryo.getReferenceResolver().useReferences(String.class)) {
                final Serializer serializer = kryo.getSerializer(String.class);
                for (int i = 0, n = object.length; i < n; ++i) {
                    kryo.writeObjectOrNull(output, object[i], serializer);
                }
            }
            else {
                for (int j = 0, n2 = object.length; j < n2; ++j) {
                    output.writeString(object[j]);
                }
            }
        }
        
        @Override
        public String[] read(final Kryo kryo, final Input input, final Class type) {
            int length = input.readVarInt(true);
            if (length == 0) {
                return null;
            }
            final String[] array = new String[--length];
            if (kryo.getReferences() && kryo.getReferenceResolver().useReferences(String.class)) {
                final Serializer serializer = kryo.getSerializer(String.class);
                for (int i = 0; i < length; ++i) {
                    array[i] = kryo.readObjectOrNull(input, String.class, serializer);
                }
            }
            else {
                for (int j = 0; j < length; ++j) {
                    array[j] = input.readString();
                }
            }
            return array;
        }
        
        @Override
        public String[] copy(final Kryo kryo, final String[] original) {
            final String[] copy = new String[original.length];
            System.arraycopy(original, 0, copy, 0, copy.length);
            return copy;
        }
    }
    
    public static class ObjectArraySerializer extends Serializer<Object[]>
    {
        private boolean elementsAreSameType;
        private boolean elementsCanBeNull;
        private final Class type;
        
        public ObjectArraySerializer(final Kryo kryo, final Class type) {
            this.setAcceptsNull(this.elementsCanBeNull = true);
            this.type = type;
            final Class componentType = type.getComponentType();
            final boolean isFinal = 0x0 != (componentType.getModifiers() & 0x10);
            if (isFinal) {
                this.setElementsAreSameType(true);
            }
        }
        
        @Override
        public void write(final Kryo kryo, final Output output, final Object[] object) {
            if (object == null) {
                output.writeByte((byte)0);
                return;
            }
            final int n = object.length;
            output.writeVarInt(n + 1, true);
            final Class elementClass = object.getClass().getComponentType();
            if (this.elementsAreSameType || kryo.isFinal(elementClass)) {
                final Serializer elementSerializer = kryo.getSerializer(elementClass);
                if (this.elementsCanBeNull) {
                    for (int i = 0; i < n; ++i) {
                        kryo.writeObjectOrNull(output, object[i], elementSerializer);
                    }
                }
                else {
                    for (int i = 0; i < n; ++i) {
                        kryo.writeObject(output, object[i], elementSerializer);
                    }
                }
            }
            else {
                for (int j = 0; j < n; ++j) {
                    kryo.writeClassAndObject(output, object[j]);
                }
            }
        }
        
        @Override
        public Object[] read(final Kryo kryo, final Input input, final Class type) {
            int n = input.readVarInt(true);
            if (n == 0) {
                return null;
            }
            --n;
            final Object[] object = (Object[])Array.newInstance(type.getComponentType(), n);
            kryo.reference(object);
            final Class elementClass = type.getComponentType();
            if (this.elementsAreSameType || kryo.isFinal(elementClass)) {
                final Serializer elementSerializer = kryo.getSerializer(elementClass);
                if (this.elementsCanBeNull) {
                    for (int i = 0; i < n; ++i) {
                        object[i] = kryo.readObjectOrNull(input, (Class<Object>)elementClass, elementSerializer);
                    }
                }
                else {
                    for (int i = 0; i < n; ++i) {
                        object[i] = kryo.readObject(input, (Class<Object>)elementClass, elementSerializer);
                    }
                }
            }
            else {
                for (int j = 0; j < n; ++j) {
                    object[j] = kryo.readClassAndObject(input);
                }
            }
            return object;
        }
        
        @Override
        public Object[] copy(final Kryo kryo, final Object[] original) {
            final int n = original.length;
            final Object[] copy = (Object[])Array.newInstance(original.getClass().getComponentType(), n);
            kryo.reference(copy);
            for (int i = 0; i < n; ++i) {
                copy[i] = kryo.copy(original[i]);
            }
            return copy;
        }
        
        public void setElementsCanBeNull(final boolean elementsCanBeNull) {
            this.elementsCanBeNull = elementsCanBeNull;
        }
        
        public void setElementsAreSameType(final boolean elementsAreSameType) {
            this.elementsAreSameType = elementsAreSameType;
        }
    }
}

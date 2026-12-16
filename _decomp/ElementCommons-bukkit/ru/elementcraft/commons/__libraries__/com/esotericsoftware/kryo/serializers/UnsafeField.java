// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.serializers;

import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Input;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Output;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.KryoException;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.unsafe.UnsafeUtil;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util.Generics;
import java.lang.reflect.Field;

class UnsafeField extends ReflectField
{
    public UnsafeField(final Field field, final FieldSerializer serializer, final Generics.GenericType genericType) {
        super(field, serializer, genericType);
        this.offset = UnsafeUtil.unsafe.objectFieldOffset(field);
    }
    
    @Override
    public Object get(final Object object) throws IllegalAccessException {
        return UnsafeUtil.unsafe.getObject(object, this.offset);
    }
    
    @Override
    public void set(final Object object, final Object value) throws IllegalAccessException {
        UnsafeUtil.unsafe.putObject(object, this.offset, value);
    }
    
    @Override
    public void copy(final Object original, final Object copy) {
        try {
            UnsafeUtil.unsafe.putObject(copy, this.offset, this.fieldSerializer.kryo.copy(UnsafeUtil.unsafe.getObject(original, this.offset)));
        }
        catch (final KryoException ex) {
            ex.addTrace(this + " (" + this.fieldSerializer.type.getName() + ")");
            throw ex;
        }
        catch (final Throwable t) {
            final KryoException ex2 = new KryoException(t);
            ex2.addTrace(this + " (" + this.fieldSerializer.type.getName() + ")");
            throw ex2;
        }
    }
    
    static final class IntUnsafeField extends FieldSerializer.CachedField
    {
        public IntUnsafeField(final Field field) {
            super(field);
            this.offset = UnsafeUtil.unsafe.objectFieldOffset(field);
        }
        
        @Override
        public void write(final Output output, final Object object) {
            if (this.varEncoding) {
                output.writeVarInt(UnsafeUtil.unsafe.getInt(object, this.offset), false);
            }
            else {
                output.writeInt(UnsafeUtil.unsafe.getInt(object, this.offset));
            }
        }
        
        @Override
        public void read(final Input input, final Object object) {
            if (this.varEncoding) {
                UnsafeUtil.unsafe.putInt(object, this.offset, input.readVarInt(false));
            }
            else {
                UnsafeUtil.unsafe.putInt(object, this.offset, input.readInt());
            }
        }
        
        @Override
        public void copy(final Object original, final Object copy) {
            UnsafeUtil.unsafe.putInt(copy, this.offset, UnsafeUtil.unsafe.getInt(original, this.offset));
        }
    }
    
    static final class FloatUnsafeField extends FieldSerializer.CachedField
    {
        public FloatUnsafeField(final Field field) {
            super(field);
            this.offset = UnsafeUtil.unsafe.objectFieldOffset(field);
        }
        
        @Override
        public void write(final Output output, final Object object) {
            output.writeFloat(UnsafeUtil.unsafe.getFloat(object, this.offset));
        }
        
        @Override
        public void read(final Input input, final Object object) {
            UnsafeUtil.unsafe.putFloat(object, this.offset, input.readFloat());
        }
        
        @Override
        public void copy(final Object original, final Object copy) {
            UnsafeUtil.unsafe.putFloat(copy, this.offset, UnsafeUtil.unsafe.getFloat(original, this.offset));
        }
    }
    
    static final class ShortUnsafeField extends FieldSerializer.CachedField
    {
        public ShortUnsafeField(final Field field) {
            super(field);
            this.offset = UnsafeUtil.unsafe.objectFieldOffset(field);
        }
        
        @Override
        public void write(final Output output, final Object object) {
            output.writeShort(UnsafeUtil.unsafe.getShort(object, this.offset));
        }
        
        @Override
        public void read(final Input input, final Object object) {
            UnsafeUtil.unsafe.putShort(object, this.offset, input.readShort());
        }
        
        @Override
        public void copy(final Object original, final Object copy) {
            UnsafeUtil.unsafe.putShort(copy, this.offset, UnsafeUtil.unsafe.getShort(original, this.offset));
        }
    }
    
    static final class ByteUnsafeField extends FieldSerializer.CachedField
    {
        public ByteUnsafeField(final Field field) {
            super(field);
            this.offset = UnsafeUtil.unsafe.objectFieldOffset(field);
        }
        
        @Override
        public void write(final Output output, final Object object) {
            output.writeByte(UnsafeUtil.unsafe.getByte(object, this.offset));
        }
        
        @Override
        public void read(final Input input, final Object object) {
            UnsafeUtil.unsafe.putByte(object, this.offset, input.readByte());
        }
        
        @Override
        public void copy(final Object original, final Object copy) {
            UnsafeUtil.unsafe.putByte(copy, this.offset, UnsafeUtil.unsafe.getByte(original, this.offset));
        }
    }
    
    static final class BooleanUnsafeField extends FieldSerializer.CachedField
    {
        public BooleanUnsafeField(final Field field) {
            super(field);
            this.offset = UnsafeUtil.unsafe.objectFieldOffset(field);
        }
        
        @Override
        public void write(final Output output, final Object object) {
            output.writeBoolean(UnsafeUtil.unsafe.getBoolean(object, this.offset));
        }
        
        @Override
        public void read(final Input input, final Object object) {
            UnsafeUtil.unsafe.putBoolean(object, this.offset, input.readBoolean());
        }
        
        @Override
        public void copy(final Object original, final Object copy) {
            UnsafeUtil.unsafe.putBoolean(copy, this.offset, UnsafeUtil.unsafe.getBoolean(original, this.offset));
        }
    }
    
    static final class CharUnsafeField extends FieldSerializer.CachedField
    {
        public CharUnsafeField(final Field field) {
            super(field);
            this.offset = UnsafeUtil.unsafe.objectFieldOffset(field);
        }
        
        @Override
        public void write(final Output output, final Object object) {
            output.writeChar(UnsafeUtil.unsafe.getChar(object, this.offset));
        }
        
        @Override
        public void read(final Input input, final Object object) {
            UnsafeUtil.unsafe.putChar(object, this.offset, input.readChar());
        }
        
        @Override
        public void copy(final Object original, final Object copy) {
            UnsafeUtil.unsafe.putChar(copy, this.offset, UnsafeUtil.unsafe.getChar(original, this.offset));
        }
    }
    
    static final class LongUnsafeField extends FieldSerializer.CachedField
    {
        public LongUnsafeField(final Field field) {
            super(field);
            this.offset = UnsafeUtil.unsafe.objectFieldOffset(field);
        }
        
        @Override
        public void write(final Output output, final Object object) {
            if (this.varEncoding) {
                output.writeVarLong(UnsafeUtil.unsafe.getLong(object, this.offset), false);
            }
            else {
                output.writeLong(UnsafeUtil.unsafe.getLong(object, this.offset));
            }
        }
        
        @Override
        public void read(final Input input, final Object object) {
            if (this.varEncoding) {
                UnsafeUtil.unsafe.putLong(object, this.offset, input.readVarLong(false));
            }
            else {
                UnsafeUtil.unsafe.putLong(object, this.offset, input.readLong());
            }
        }
        
        @Override
        public void copy(final Object original, final Object copy) {
            UnsafeUtil.unsafe.putLong(copy, this.offset, UnsafeUtil.unsafe.getLong(original, this.offset));
        }
    }
    
    static final class DoubleUnsafeField extends FieldSerializer.CachedField
    {
        public DoubleUnsafeField(final Field field) {
            super(field);
            this.offset = UnsafeUtil.unsafe.objectFieldOffset(field);
        }
        
        @Override
        public void write(final Output output, final Object object) {
            output.writeDouble(UnsafeUtil.unsafe.getDouble(object, this.offset));
        }
        
        @Override
        public void read(final Input input, final Object object) {
            UnsafeUtil.unsafe.putDouble(object, this.offset, input.readDouble());
        }
        
        @Override
        public void copy(final Object original, final Object copy) {
            UnsafeUtil.unsafe.putDouble(copy, this.offset, UnsafeUtil.unsafe.getDouble(original, this.offset));
        }
    }
    
    static final class StringUnsafeField extends FieldSerializer.CachedField
    {
        public StringUnsafeField(final Field field) {
            super(field);
            this.offset = UnsafeUtil.unsafe.objectFieldOffset(field);
        }
        
        @Override
        public void write(final Output output, final Object object) {
            output.writeString((String)UnsafeUtil.unsafe.getObject(object, this.offset));
        }
        
        @Override
        public void read(final Input input, final Object object) {
            UnsafeUtil.unsafe.putObject(object, this.offset, input.readString());
        }
        
        @Override
        public void copy(final Object original, final Object copy) {
            UnsafeUtil.unsafe.putObject(copy, this.offset, UnsafeUtil.unsafe.getObject(original, this.offset));
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.serializers;

import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Input;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Output;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.KryoException;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util.Generics;
import java.lang.reflect.Field;

class AsmField extends ReflectField
{
    public AsmField(final Field field, final FieldSerializer serializer, final Generics.GenericType genericType) {
        super(field, serializer, genericType);
    }
    
    @Override
    public Object get(final Object object) throws IllegalAccessException {
        return this.access.get(object, this.accessIndex);
    }
    
    @Override
    public void set(final Object object, final Object value) throws IllegalAccessException {
        this.access.set(object, this.accessIndex, value);
    }
    
    @Override
    public void copy(final Object original, final Object copy) {
        try {
            this.access.set(copy, this.accessIndex, this.fieldSerializer.kryo.copy(this.access.get(original, this.accessIndex)));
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
    
    static final class IntAsmField extends FieldSerializer.CachedField
    {
        public IntAsmField(final Field field) {
            super(field);
        }
        
        @Override
        public void write(final Output output, final Object object) {
            if (this.varEncoding) {
                output.writeVarInt(this.access.getInt(object, this.accessIndex), false);
            }
            else {
                output.writeInt(this.access.getInt(object, this.accessIndex));
            }
        }
        
        @Override
        public void read(final Input input, final Object object) {
            if (this.varEncoding) {
                this.access.setInt(object, this.accessIndex, input.readVarInt(false));
            }
            else {
                this.access.setInt(object, this.accessIndex, input.readInt());
            }
        }
        
        @Override
        public void copy(final Object original, final Object copy) {
            this.access.setInt(copy, this.accessIndex, this.access.getInt(original, this.accessIndex));
        }
    }
    
    static final class FloatAsmField extends FieldSerializer.CachedField
    {
        public FloatAsmField(final Field field) {
            super(field);
        }
        
        @Override
        public void write(final Output output, final Object object) {
            output.writeFloat(this.access.getFloat(object, this.accessIndex));
        }
        
        @Override
        public void read(final Input input, final Object object) {
            this.access.setFloat(object, this.accessIndex, input.readFloat());
        }
        
        @Override
        public void copy(final Object original, final Object copy) {
            this.access.setFloat(copy, this.accessIndex, this.access.getFloat(original, this.accessIndex));
        }
    }
    
    static final class ShortAsmField extends FieldSerializer.CachedField
    {
        public ShortAsmField(final Field field) {
            super(field);
        }
        
        @Override
        public void write(final Output output, final Object object) {
            output.writeShort(this.access.getShort(object, this.accessIndex));
        }
        
        @Override
        public void read(final Input input, final Object object) {
            this.access.setShort(object, this.accessIndex, input.readShort());
        }
        
        @Override
        public void copy(final Object original, final Object copy) {
            this.access.setShort(copy, this.accessIndex, this.access.getShort(original, this.accessIndex));
        }
    }
    
    static final class ByteAsmField extends FieldSerializer.CachedField
    {
        public ByteAsmField(final Field field) {
            super(field);
        }
        
        @Override
        public void write(final Output output, final Object object) {
            output.writeByte(this.access.getByte(object, this.accessIndex));
        }
        
        @Override
        public void read(final Input input, final Object object) {
            this.access.setByte(object, this.accessIndex, input.readByte());
        }
        
        @Override
        public void copy(final Object original, final Object copy) {
            this.access.setByte(copy, this.accessIndex, this.access.getByte(original, this.accessIndex));
        }
    }
    
    static final class BooleanAsmField extends FieldSerializer.CachedField
    {
        public BooleanAsmField(final Field field) {
            super(field);
        }
        
        @Override
        public void write(final Output output, final Object object) {
            output.writeBoolean(this.access.getBoolean(object, this.accessIndex));
        }
        
        @Override
        public void read(final Input input, final Object object) {
            this.access.setBoolean(object, this.accessIndex, input.readBoolean());
        }
        
        @Override
        public void copy(final Object original, final Object copy) {
            this.access.setBoolean(copy, this.accessIndex, this.access.getBoolean(original, this.accessIndex));
        }
    }
    
    static final class CharAsmField extends FieldSerializer.CachedField
    {
        public CharAsmField(final Field field) {
            super(field);
        }
        
        @Override
        public void write(final Output output, final Object object) {
            output.writeChar(this.access.getChar(object, this.accessIndex));
        }
        
        @Override
        public void read(final Input input, final Object object) {
            this.access.setChar(object, this.accessIndex, input.readChar());
        }
        
        @Override
        public void copy(final Object original, final Object copy) {
            this.access.setChar(copy, this.accessIndex, this.access.getChar(original, this.accessIndex));
        }
    }
    
    static final class LongAsmField extends FieldSerializer.CachedField
    {
        public LongAsmField(final Field field) {
            super(field);
        }
        
        @Override
        public void write(final Output output, final Object object) {
            if (this.varEncoding) {
                output.writeVarLong(this.access.getLong(object, this.accessIndex), false);
            }
            else {
                output.writeLong(this.access.getLong(object, this.accessIndex));
            }
        }
        
        @Override
        public void read(final Input input, final Object object) {
            if (this.varEncoding) {
                this.access.setLong(object, this.accessIndex, input.readVarLong(false));
            }
            else {
                this.access.setLong(object, this.accessIndex, input.readLong());
            }
        }
        
        @Override
        public void copy(final Object original, final Object copy) {
            this.access.setLong(copy, this.accessIndex, this.access.getLong(original, this.accessIndex));
        }
    }
    
    static final class DoubleAsmField extends FieldSerializer.CachedField
    {
        public DoubleAsmField(final Field field) {
            super(field);
        }
        
        @Override
        public void write(final Output output, final Object object) {
            output.writeDouble(this.access.getDouble(object, this.accessIndex));
        }
        
        @Override
        public void read(final Input input, final Object object) {
            this.access.setDouble(object, this.accessIndex, input.readDouble());
        }
        
        @Override
        public void copy(final Object original, final Object copy) {
            this.access.setDouble(copy, this.accessIndex, this.access.getDouble(original, this.accessIndex));
        }
    }
    
    static final class StringAsmField extends FieldSerializer.CachedField
    {
        public StringAsmField(final Field field) {
            super(field);
        }
        
        @Override
        public void write(final Output output, final Object object) {
            output.writeString(this.access.getString(object, this.accessIndex));
        }
        
        @Override
        public void read(final Input input, final Object object) {
            this.access.set(object, this.accessIndex, input.readString());
        }
        
        @Override
        public void copy(final Object original, final Object copy) {
            this.access.set(copy, this.accessIndex, this.access.getString(original, this.accessIndex));
        }
    }
}

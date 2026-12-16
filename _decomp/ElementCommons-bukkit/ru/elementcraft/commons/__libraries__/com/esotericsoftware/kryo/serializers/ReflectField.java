// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.serializers;

import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util.Util;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Input;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Registration;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Serializer;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Kryo;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.KryoException;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Output;
import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util.Generics;

class ReflectField extends FieldSerializer.CachedField
{
    final FieldSerializer fieldSerializer;
    final Generics.GenericType genericType;
    
    ReflectField(final Field field, final FieldSerializer fieldSerializer, final Generics.GenericType genericType) {
        super(field);
        this.fieldSerializer = fieldSerializer;
        this.genericType = genericType;
    }
    
    public Object get(final Object object) throws IllegalAccessException {
        return this.field.get(object);
    }
    
    public void set(final Object object, final Object value) throws IllegalAccessException {
        this.field.set(object, value);
    }
    
    @Override
    public void write(final Output output, final Object object) {
        final Kryo kryo = this.fieldSerializer.kryo;
        try {
            final Object value = this.get(object);
            Serializer serializer = this.serializer;
            final Class concreteType = this.resolveFieldClass();
            if (concreteType == null) {
                if (value == null) {
                    kryo.writeClass(output, null);
                    return;
                }
                final Registration registration = kryo.writeClass(output, value.getClass());
                if (serializer == null) {
                    serializer = registration.getSerializer();
                }
                kryo.getGenerics().pushGenericType(this.genericType);
                kryo.writeObject(output, value, serializer);
            }
            else {
                if (serializer == null) {
                    serializer = kryo.getSerializer(concreteType);
                    if (this.valueClass != null && this.reuseSerializer) {
                        this.serializer = serializer;
                    }
                }
                kryo.getGenerics().pushGenericType(this.genericType);
                if (this.canBeNull) {
                    kryo.writeObjectOrNull(output, value, serializer);
                }
                else {
                    if (value == null) {
                        throw new KryoException("Field value cannot be null when canBeNull is false: " + this.name + " (" + object.getClass().getName() + ")");
                    }
                    kryo.writeObject(output, value, serializer);
                }
            }
            kryo.getGenerics().popGenericType();
        }
        catch (final IllegalAccessException ex) {
            throw new KryoException("Error accessing field: " + this.name + " (" + object.getClass().getName() + ")", ex);
        }
        catch (final KryoException ex2) {
            ex2.addTrace(this.name + " (" + object.getClass().getName() + ")");
            throw ex2;
        }
        catch (final StackOverflowError ex3) {
            throw new KryoException("A StackOverflow occurred. The most likely cause is that your data has a circular reference resulting in infinite recursion. Try enabling references with Kryo.setReferences(true). If your data structure is really more than " + kryo.getDepth() + " levels deep then try increasing your Java stack size.", ex3);
        }
        catch (final Throwable t) {
            final KryoException ex4 = new KryoException(t);
            ex4.addTrace(this.name + " (" + object.getClass().getName() + ")");
            throw ex4;
        }
    }
    
    @Override
    public void read(final Input input, final Object object) {
        final Kryo kryo = this.fieldSerializer.kryo;
        try {
            Serializer serializer = this.serializer;
            final Class concreteType = this.resolveFieldClass();
            Object value;
            if (concreteType == null) {
                final Registration registration = kryo.readClass(input);
                if (registration == null) {
                    this.set(object, null);
                    return;
                }
                if (serializer == null) {
                    serializer = registration.getSerializer();
                }
                kryo.getGenerics().pushGenericType(this.genericType);
                value = kryo.readObject(input, (Class<Object>)registration.getType(), serializer);
            }
            else {
                if (serializer == null) {
                    serializer = kryo.getSerializer(concreteType);
                    if (this.valueClass != null && this.reuseSerializer) {
                        this.serializer = serializer;
                    }
                }
                kryo.getGenerics().pushGenericType(this.genericType);
                if (this.canBeNull) {
                    value = kryo.readObjectOrNull(input, (Class<Object>)concreteType, serializer);
                }
                else {
                    value = kryo.readObject(input, (Class<Object>)concreteType, serializer);
                }
            }
            kryo.getGenerics().popGenericType();
            this.set(object, value);
        }
        catch (final IllegalAccessException ex) {
            throw new KryoException("Error accessing field: " + this.name + " (" + this.fieldSerializer.type.getName() + ")", ex);
        }
        catch (final KryoException ex2) {
            ex2.addTrace(this.name + " (" + this.fieldSerializer.type.getName() + ")");
            throw ex2;
        }
        catch (final Throwable t) {
            final KryoException ex3 = new KryoException(t);
            ex3.addTrace(this.name + " (" + this.fieldSerializer.type.getName() + ")");
            throw ex3;
        }
    }
    
    Class resolveFieldClass() {
        if (this.valueClass == null) {
            final Class fieldClass = this.genericType.resolve(this.fieldSerializer.kryo.getGenerics());
            if (fieldClass != null && this.fieldSerializer.kryo.isFinal(fieldClass)) {
                return this.field.getType().isArray() ? Util.getArrayType(fieldClass) : fieldClass;
            }
        }
        return this.valueClass;
    }
    
    @Override
    public void copy(final Object original, final Object copy) {
        try {
            this.set(copy, this.fieldSerializer.kryo.copy(this.get(original)));
        }
        catch (final IllegalAccessException ex) {
            throw new KryoException("Error accessing field: " + this.name + " (" + this.fieldSerializer.type.getName() + ")", ex);
        }
        catch (final KryoException ex2) {
            ex2.addTrace(this.name + " (" + this.fieldSerializer.type.getName() + ")");
            throw ex2;
        }
        catch (final Throwable t) {
            final KryoException ex3 = new KryoException(t);
            ex3.addTrace(this.name + " (" + this.fieldSerializer.type.getName() + ")");
            throw ex3;
        }
    }
    
    static final class IntReflectField extends FieldSerializer.CachedField
    {
        public IntReflectField(final Field field) {
            super(field);
        }
        
        @Override
        public void write(final Output output, final Object object) {
            try {
                if (this.varEncoding) {
                    output.writeVarInt(this.field.getInt(object), false);
                }
                else {
                    output.writeInt(this.field.getInt(object));
                }
            }
            catch (final Throwable t) {
                final KryoException ex = new KryoException(t);
                ex.addTrace(this.name + " (int)");
                throw ex;
            }
        }
        
        @Override
        public void read(final Input input, final Object object) {
            try {
                if (this.varEncoding) {
                    this.field.setInt(object, input.readVarInt(false));
                }
                else {
                    this.field.setInt(object, input.readInt());
                }
            }
            catch (final Throwable t) {
                final KryoException ex = new KryoException(t);
                ex.addTrace(this.name + " (int)");
                throw ex;
            }
        }
        
        @Override
        public void copy(final Object original, final Object copy) {
            try {
                this.field.setInt(copy, this.field.getInt(original));
            }
            catch (final Throwable t) {
                final KryoException ex = new KryoException(t);
                ex.addTrace(this.name + " (int)");
                throw ex;
            }
        }
    }
    
    static final class FloatReflectField extends FieldSerializer.CachedField
    {
        public FloatReflectField(final Field field) {
            super(field);
        }
        
        @Override
        public void write(final Output output, final Object object) {
            try {
                output.writeFloat(this.field.getFloat(object));
            }
            catch (final Throwable t) {
                final KryoException ex = new KryoException(t);
                ex.addTrace(this.name + " (float)");
                throw ex;
            }
        }
        
        @Override
        public void read(final Input input, final Object object) {
            try {
                this.field.setFloat(object, input.readFloat());
            }
            catch (final Throwable t) {
                final KryoException ex = new KryoException(t);
                ex.addTrace(this.name + " (float)");
                throw ex;
            }
        }
        
        @Override
        public void copy(final Object original, final Object copy) {
            try {
                this.field.setFloat(copy, this.field.getFloat(original));
            }
            catch (final Throwable t) {
                final KryoException ex = new KryoException(t);
                ex.addTrace(this.name + " (float)");
                throw ex;
            }
        }
    }
    
    static final class ShortReflectField extends FieldSerializer.CachedField
    {
        public ShortReflectField(final Field field) {
            super(field);
        }
        
        @Override
        public void write(final Output output, final Object object) {
            try {
                output.writeShort(this.field.getShort(object));
            }
            catch (final Throwable t) {
                final KryoException ex = new KryoException(t);
                ex.addTrace(this.name + " (short)");
                throw ex;
            }
        }
        
        @Override
        public void read(final Input input, final Object object) {
            try {
                this.field.setShort(object, input.readShort());
            }
            catch (final Throwable t) {
                final KryoException ex = new KryoException(t);
                ex.addTrace(this.name + " (short)");
                throw ex;
            }
        }
        
        @Override
        public void copy(final Object original, final Object copy) {
            try {
                this.field.setShort(copy, this.field.getShort(original));
            }
            catch (final Throwable t) {
                final KryoException ex = new KryoException(t);
                ex.addTrace(this.name + " (short)");
                throw ex;
            }
        }
    }
    
    static final class ByteReflectField extends FieldSerializer.CachedField
    {
        public ByteReflectField(final Field field) {
            super(field);
        }
        
        @Override
        public void write(final Output output, final Object object) {
            try {
                output.writeByte(this.field.getByte(object));
            }
            catch (final Throwable t) {
                final KryoException ex = new KryoException(t);
                ex.addTrace(this.name + " (byte)");
                throw ex;
            }
        }
        
        @Override
        public void read(final Input input, final Object object) {
            try {
                this.field.setByte(object, input.readByte());
            }
            catch (final Throwable t) {
                final KryoException ex = new KryoException(t);
                ex.addTrace(this.name + " (byte)");
                throw ex;
            }
        }
        
        @Override
        public void copy(final Object original, final Object copy) {
            try {
                this.field.setByte(copy, this.field.getByte(original));
            }
            catch (final Throwable t) {
                final KryoException ex = new KryoException(t);
                ex.addTrace(this.name + " (byte)");
                throw ex;
            }
        }
    }
    
    static final class BooleanReflectField extends FieldSerializer.CachedField
    {
        public BooleanReflectField(final Field field) {
            super(field);
        }
        
        @Override
        public void write(final Output output, final Object object) {
            try {
                output.writeBoolean(this.field.getBoolean(object));
            }
            catch (final Throwable t) {
                final KryoException ex = new KryoException(t);
                ex.addTrace(this.name + " (boolean)");
                throw ex;
            }
        }
        
        @Override
        public void read(final Input input, final Object object) {
            try {
                this.field.setBoolean(object, input.readBoolean());
            }
            catch (final Throwable t) {
                final KryoException ex = new KryoException(t);
                ex.addTrace(this.name + " (boolean)");
                throw ex;
            }
        }
        
        @Override
        public void copy(final Object original, final Object copy) {
            try {
                this.field.setBoolean(copy, this.field.getBoolean(original));
            }
            catch (final Throwable t) {
                final KryoException ex = new KryoException(t);
                ex.addTrace(this.name + " (boolean)");
                throw ex;
            }
        }
    }
    
    static final class CharReflectField extends FieldSerializer.CachedField
    {
        public CharReflectField(final Field field) {
            super(field);
        }
        
        @Override
        public void write(final Output output, final Object object) {
            try {
                output.writeChar(this.field.getChar(object));
            }
            catch (final Throwable t) {
                final KryoException ex = new KryoException(t);
                ex.addTrace(this.name + " (char)");
                throw ex;
            }
        }
        
        @Override
        public void read(final Input input, final Object object) {
            try {
                this.field.setChar(object, input.readChar());
            }
            catch (final Throwable t) {
                final KryoException ex = new KryoException(t);
                ex.addTrace(this.name + " (char)");
                throw ex;
            }
        }
        
        @Override
        public void copy(final Object original, final Object copy) {
            try {
                this.field.setChar(copy, this.field.getChar(original));
            }
            catch (final Throwable t) {
                final KryoException ex = new KryoException(t);
                ex.addTrace(this.name + " (char)");
                throw ex;
            }
        }
    }
    
    static final class LongReflectField extends FieldSerializer.CachedField
    {
        public LongReflectField(final Field field) {
            super(field);
        }
        
        @Override
        public void write(final Output output, final Object object) {
            try {
                if (this.varEncoding) {
                    output.writeVarLong(this.field.getLong(object), false);
                }
                else {
                    output.writeLong(this.field.getLong(object));
                }
            }
            catch (final Throwable t) {
                final KryoException ex = new KryoException(t);
                ex.addTrace(this.name + " (long)");
                throw ex;
            }
        }
        
        @Override
        public void read(final Input input, final Object object) {
            try {
                if (this.varEncoding) {
                    this.field.setLong(object, input.readVarLong(false));
                }
                else {
                    this.field.setLong(object, input.readLong());
                }
            }
            catch (final Throwable t) {
                final KryoException ex = new KryoException(t);
                ex.addTrace(this.name + " (long)");
                throw ex;
            }
        }
        
        @Override
        public void copy(final Object original, final Object copy) {
            try {
                this.field.setLong(copy, this.field.getLong(original));
            }
            catch (final Throwable t) {
                final KryoException ex = new KryoException(t);
                ex.addTrace(this.name + " (long)");
                throw ex;
            }
        }
    }
    
    static final class DoubleReflectField extends FieldSerializer.CachedField
    {
        public DoubleReflectField(final Field field) {
            super(field);
        }
        
        @Override
        public void write(final Output output, final Object object) {
            try {
                output.writeDouble(this.field.getDouble(object));
            }
            catch (final Throwable t) {
                final KryoException ex = new KryoException(t);
                ex.addTrace(this.name + " (double)");
                throw ex;
            }
        }
        
        @Override
        public void read(final Input input, final Object object) {
            try {
                this.field.setDouble(object, input.readDouble());
            }
            catch (final Throwable t) {
                final KryoException ex = new KryoException(t);
                ex.addTrace(this.name + " (double)");
                throw ex;
            }
        }
        
        @Override
        public void copy(final Object original, final Object copy) {
            try {
                this.field.setDouble(copy, this.field.getDouble(original));
            }
            catch (final Throwable t) {
                final KryoException ex = new KryoException(t);
                ex.addTrace(this.name + " (double)");
                throw ex;
            }
        }
    }
}

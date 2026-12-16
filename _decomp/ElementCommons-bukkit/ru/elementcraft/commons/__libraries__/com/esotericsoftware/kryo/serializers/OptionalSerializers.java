// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.serializers;

import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Input;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Output;
import java.util.OptionalDouble;
import java.util.OptionalLong;
import java.util.OptionalInt;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Serializer;
import java.util.Optional;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util.Util;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Kryo;

public final class OptionalSerializers
{
    public static void addDefaultSerializers(final Kryo kryo) {
        if (Util.isClassAvailable("java.util.Optional")) {
            kryo.addDefaultSerializer(Optional.class, OptionalSerializer.class);
        }
        if (Util.isClassAvailable("java.util.OptionalInt")) {
            kryo.addDefaultSerializer(OptionalInt.class, OptionalIntSerializer.class);
        }
        if (Util.isClassAvailable("java.util.OptionalLong")) {
            kryo.addDefaultSerializer(OptionalLong.class, OptionalLongSerializer.class);
        }
        if (Util.isClassAvailable("java.util.OptionalDouble")) {
            kryo.addDefaultSerializer(OptionalDouble.class, OptionalDoubleSerializer.class);
        }
    }
    
    public static class OptionalSerializer extends Serializer<Optional>
    {
        public OptionalSerializer() {
            this.setAcceptsNull(false);
        }
        
        @Override
        public void write(final Kryo kryo, final Output output, final Optional object) {
            final Object nullable = object.isPresent() ? object.get() : null;
            kryo.writeClassAndObject(output, nullable);
        }
        
        @Override
        public Optional read(final Kryo kryo, final Input input, final Class type) {
            return Optional.ofNullable(kryo.readClassAndObject(input));
        }
        
        @Override
        public Optional copy(final Kryo kryo, final Optional original) {
            if (original.isPresent()) {
                return Optional.of((Object)kryo.copy(original.get()));
            }
            return original;
        }
    }
    
    public static class OptionalIntSerializer extends ImmutableSerializer<OptionalInt>
    {
        @Override
        public void write(final Kryo kryo, final Output output, final OptionalInt object) {
            output.writeBoolean(object.isPresent());
            if (object.isPresent()) {
                output.writeInt(object.getAsInt());
            }
        }
        
        @Override
        public OptionalInt read(final Kryo kryo, final Input input, final Class type) {
            final boolean present = input.readBoolean();
            return present ? OptionalInt.of(input.readInt()) : OptionalInt.empty();
        }
    }
    
    public static class OptionalLongSerializer extends ImmutableSerializer<OptionalLong>
    {
        @Override
        public void write(final Kryo kryo, final Output output, final OptionalLong object) {
            output.writeBoolean(object.isPresent());
            if (object.isPresent()) {
                output.writeLong(object.getAsLong());
            }
        }
        
        @Override
        public OptionalLong read(final Kryo kryo, final Input input, final Class type) {
            final boolean present = input.readBoolean();
            return present ? OptionalLong.of(input.readLong()) : OptionalLong.empty();
        }
    }
    
    public static class OptionalDoubleSerializer extends ImmutableSerializer<OptionalDouble>
    {
        @Override
        public void write(final Kryo kryo, final Output output, final OptionalDouble object) {
            output.writeBoolean(object.isPresent());
            if (object.isPresent()) {
                output.writeDouble(object.getAsDouble());
            }
        }
        
        @Override
        public OptionalDouble read(final Kryo kryo, final Input input, final Class type) {
            final boolean present = input.readBoolean();
            return present ? OptionalDouble.of(input.readDouble()) : OptionalDouble.empty();
        }
    }
}

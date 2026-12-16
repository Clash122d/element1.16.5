// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.serializers;

import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.KryoException;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Input;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Output;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Kryo;

public class EnumNameSerializer extends ImmutableSerializer<Enum>
{
    private final Class<? extends Enum> enumType;
    
    public EnumNameSerializer(final Class<? extends Enum> enumType) {
        this.enumType = enumType;
    }
    
    @Override
    public void write(final Kryo kryo, final Output output, final Enum object) {
        output.writeString(object.name());
    }
    
    @Override
    public Enum read(final Kryo kryo, final Input input, final Class type) {
        final String name = input.readString();
        try {
            return (Enum)Enum.valueOf(this.enumType, name);
        }
        catch (final IllegalArgumentException ex) {
            throw new KryoException("Enum value not found with name: " + name, ex);
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.serializers;

import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Input;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Kryo;
import java.util.EnumMap;

public class EnumMapSerializer extends MapSerializer<EnumMap>
{
    private final Class<? extends Enum> enumType;
    
    public EnumMapSerializer(final Class<? extends Enum> enumType) {
        this.enumType = enumType;
    }
    
    @Override
    protected EnumMap create(final Kryo kryo, final Input input, final Class<? extends EnumMap> type, final int size) {
        return new EnumMap((Class<K>)this.enumType);
    }
    
    @Override
    protected EnumMap createCopy(final Kryo kryo, final EnumMap original) {
        return new EnumMap(original);
    }
}

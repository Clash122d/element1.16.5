// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.typeserializers;

import me.lucko.helper.config.objectmapping.ObjectMappingException;
import com.google.gson.JsonNull;
import me.lucko.helper.config.ConfigurationNode;
import com.google.gson.JsonElement;
import com.google.common.reflect.TypeToken;
import me.lucko.helper.gson.GsonSerializable;
import me.lucko.helper.config.objectmapping.serialize.TypeSerializer;

public final class HelperTypeSerializer implements TypeSerializer<GsonSerializable>
{
    private static final TypeToken<JsonElement> JSON_ELEMENT_TYPE;
    public static final HelperTypeSerializer INSTANCE;
    
    private HelperTypeSerializer() {
    }
    
    @Override
    public GsonSerializable deserialize(final TypeToken<?> type, final ConfigurationNode node) throws ObjectMappingException {
        return GsonSerializable.deserializeRaw(type.getRawType(), node.getValue(HelperTypeSerializer.JSON_ELEMENT_TYPE, (JsonElement)JsonNull.INSTANCE));
    }
    
    @Override
    public void serialize(final TypeToken<?> type, final GsonSerializable s, final ConfigurationNode node) throws ObjectMappingException {
        node.setValue(HelperTypeSerializer.JSON_ELEMENT_TYPE, s.serialize());
    }
    
    static {
        JSON_ELEMENT_TYPE = TypeToken.of((Class)JsonElement.class);
        INSTANCE = new HelperTypeSerializer();
    }
}

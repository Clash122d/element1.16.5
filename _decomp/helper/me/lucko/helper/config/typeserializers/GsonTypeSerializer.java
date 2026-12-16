// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.typeserializers;

import com.google.gson.JsonPrimitive;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;
import me.lucko.helper.config.objectmapping.ObjectMappingException;
import me.lucko.helper.gson.converter.GsonConverters;
import java.util.Map;
import com.google.gson.JsonObject;
import com.google.gson.JsonArray;
import com.google.gson.JsonNull;
import me.lucko.helper.config.ConfigurationNode;
import com.google.common.reflect.TypeToken;
import com.google.gson.JsonElement;
import me.lucko.helper.config.objectmapping.serialize.TypeSerializer;

public final class GsonTypeSerializer implements TypeSerializer<JsonElement>
{
    private static final TypeToken<JsonElement> TYPE;
    public static final GsonTypeSerializer INSTANCE;
    
    private GsonTypeSerializer() {
    }
    
    @Override
    public JsonElement deserialize(final TypeToken<?> type, final ConfigurationNode from) throws ObjectMappingException {
        if (from.getValue() == null) {
            return (JsonElement)JsonNull.INSTANCE;
        }
        if (from.isList()) {
            final List<? extends ConfigurationNode> childrenList = from.getChildrenList();
            final JsonArray array = new JsonArray();
            for (final ConfigurationNode node : childrenList) {
                array.add((JsonElement)node.getValue(GsonTypeSerializer.TYPE));
            }
            return (JsonElement)array;
        }
        if (from.hasMapChildren()) {
            final Map<Object, ? extends ConfigurationNode> childrenMap = from.getChildrenMap();
            final JsonObject object = new JsonObject();
            for (final Map.Entry<Object, ? extends ConfigurationNode> ent : childrenMap.entrySet()) {
                object.add(ent.getKey().toString(), (JsonElement)((ConfigurationNode)ent.getValue()).getValue(GsonTypeSerializer.TYPE));
            }
            return (JsonElement)object;
        }
        final Object val = from.getValue();
        try {
            return GsonConverters.IMMUTABLE.wrap(val);
        }
        catch (final IllegalArgumentException e) {
            throw new ObjectMappingException(e);
        }
    }
    
    @Override
    public void serialize(final TypeToken<?> type, final JsonElement from, final ConfigurationNode to) throws ObjectMappingException {
        if (from.isJsonPrimitive()) {
            final JsonPrimitive primitive = from.getAsJsonPrimitive();
            to.setValue(GsonConverters.IMMUTABLE.unwarpPrimitive(primitive));
        }
        else if (from.isJsonNull()) {
            to.setValue(null);
        }
        else if (from.isJsonArray()) {
            final JsonArray array = from.getAsJsonArray();
            to.setValue(ImmutableList.of());
            for (final JsonElement element : array) {
                this.serialize((TypeToken<?>)GsonTypeSerializer.TYPE, element, to.appendListNode());
            }
        }
        else {
            if (!from.isJsonObject()) {
                throw new ObjectMappingException("Unknown element type: " + from.getClass());
            }
            final JsonObject object = from.getAsJsonObject();
            to.setValue(ImmutableMap.of());
            for (final Map.Entry<String, JsonElement> ent : object.entrySet()) {
                this.serialize((TypeToken<?>)GsonTypeSerializer.TYPE, (JsonElement)ent.getValue(), to.getNode(ent.getKey()));
            }
        }
    }
    
    static {
        TYPE = TypeToken.of((Class)JsonElement.class);
        INSTANCE = new GsonTypeSerializer();
    }
}

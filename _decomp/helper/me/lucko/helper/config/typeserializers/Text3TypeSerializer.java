// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.typeserializers;

import me.lucko.helper.config.objectmapping.ObjectMappingException;
import me.lucko.helper.gson.GsonProvider;
import com.google.gson.JsonElement;
import me.lucko.helper.config.ConfigurationNode;
import com.google.common.reflect.TypeToken;
import me.lucko.helper.text3.Component;
import me.lucko.helper.config.objectmapping.serialize.TypeSerializer;

public class Text3TypeSerializer implements TypeSerializer<Component>
{
    public static final Text3TypeSerializer INSTANCE;
    
    private Text3TypeSerializer() {
    }
    
    @Override
    public Component deserialize(final TypeToken<?> typeToken, final ConfigurationNode node) throws ObjectMappingException {
        final JsonElement json = node.getValue((com.google.common.reflect.TypeToken<JsonElement>)TypeToken.of((Class)JsonElement.class));
        return (Component)GsonProvider.standard().fromJson(json, typeToken.getType());
    }
    
    @Override
    public void serialize(final TypeToken<?> typeToken, final Component component, final ConfigurationNode node) throws ObjectMappingException {
        final JsonElement element = GsonProvider.standard().toJsonTree((Object)component, typeToken.getType());
        node.setValue((com.google.common.reflect.TypeToken<JsonElement>)TypeToken.of((Class)JsonElement.class), element);
    }
    
    static {
        INSTANCE = new Text3TypeSerializer();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.typeserializers;

import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import me.lucko.helper.gson.GsonProvider;
import me.lucko.helper.text.serializer.ComponentSerializers;
import com.google.gson.JsonSerializationContext;
import me.lucko.helper.config.objectmapping.ObjectMappingException;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import me.lucko.helper.config.ConfigurationNode;
import com.google.common.reflect.TypeToken;
import me.lucko.helper.text.serializer.GsonComponentSerializer;
import me.lucko.helper.text.Component;
import me.lucko.helper.config.objectmapping.serialize.TypeSerializer;

@Deprecated
public class TextTypeSerializer implements TypeSerializer<Component>
{
    private static final GsonComponentSerializer DELEGATE;
    public static final TextTypeSerializer INSTANCE;
    
    private TextTypeSerializer() {
    }
    
    @Override
    public Component deserialize(final TypeToken<?> typeToken, final ConfigurationNode node) throws ObjectMappingException {
        final JsonElement json = node.getValue((com.google.common.reflect.TypeToken<JsonElement>)TypeToken.of((Class)JsonElement.class));
        return TextTypeSerializer.DELEGATE.deserialize(json, typeToken.getType(), (JsonDeserializationContext)new GsonContext());
    }
    
    @Override
    public void serialize(final TypeToken<?> typeToken, final Component component, final ConfigurationNode node) throws ObjectMappingException {
        final JsonElement element = TextTypeSerializer.DELEGATE.serialize(component, typeToken.getType(), (JsonSerializationContext)new GsonContext());
        node.setValue((com.google.common.reflect.TypeToken<JsonElement>)TypeToken.of((Class)JsonElement.class), element);
    }
    
    static {
        DELEGATE = (GsonComponentSerializer)ComponentSerializers.JSON;
        INSTANCE = new TextTypeSerializer();
    }
    
    private static final class GsonContext implements JsonSerializationContext, JsonDeserializationContext
    {
        public JsonElement serialize(final Object src) {
            return GsonProvider.standard().toJsonTree(src);
        }
        
        public JsonElement serialize(final Object src, final Type typeOfSrc) {
            return GsonProvider.standard().toJsonTree(src, typeOfSrc);
        }
        
        public <R> R deserialize(final JsonElement json, final Type typeOfT) throws JsonParseException {
            return (R)GsonProvider.standard().fromJson(json, typeOfT);
        }
    }
}

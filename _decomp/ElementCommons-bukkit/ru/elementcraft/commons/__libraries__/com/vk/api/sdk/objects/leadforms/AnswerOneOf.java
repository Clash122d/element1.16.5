// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.leadforms;

import ru.elementcraft.commons.__libraries__.com.google.gson.JsonObject;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonParseException;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonElement;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonDeserializer;

public interface AnswerOneOf
{
    default AnswerItem getLeadformsAnswerOneOfAsAnswerItem() {
        return (AnswerItem)this;
    }
    
    public static class Deserializer implements JsonDeserializer<AnswerOneOf>
    {
        @Override
        public AnswerOneOf deserialize(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws JsonParseException {
            String errorTrace = "";
            try {
                final JsonObject data = json.getAsJsonObject();
                return context.deserialize(data, AnswerItem.class);
            }
            catch (final Exception e) {
                errorTrace = e.getLocalizedMessage();
                throw new JsonParseException("Failed to deserialize AnswerOneOf object from JSON" + errorTrace);
            }
        }
    }
}

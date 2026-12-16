// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.prettycards;

import ru.elementcraft.commons.__libraries__.com.google.gson.JsonObject;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonParseException;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonElement;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonDeserializer;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.oneofs.StringOneOf;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.LinkButton;

public interface ButtonOneOf
{
    default LinkButton getPrettycardsButtonOneOfAsLinkButton() {
        return (LinkButton)this;
    }
    
    default StringOneOf getPrettycardsButtonOneOfAsString() {
        return (StringOneOf)this;
    }
    
    public static class Deserializer implements JsonDeserializer<ButtonOneOf>
    {
        @Override
        public ButtonOneOf deserialize(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws JsonParseException {
            String errorTrace = "";
            try {
                final String jsonValue = json.getAsString();
                final StringOneOf result = new StringOneOf();
                result.value = jsonValue;
                return result;
            }
            catch (final Exception e) {
                errorTrace = e.getLocalizedMessage();
                try {
                    final JsonObject data = json.getAsJsonObject();
                    return context.deserialize(data, LinkButton.class);
                }
                catch (final Exception e) {
                    errorTrace = e.getLocalizedMessage();
                    throw new JsonParseException("Failed to deserialize ButtonOneOf object from JSON" + errorTrace);
                }
            }
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonObject;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonParseException;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions.UnexpectedOneOfSubtypeException;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonElement;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonDeserializer;

public interface KeyboardButtonPropertyAction
{
    default KeyboardButtonActionLocation getMessagesKeyboardButtonPropertyActionAsKeyboardButtonActionLocation() {
        return (KeyboardButtonActionLocation)this;
    }
    
    default KeyboardButtonActionOpenApp getMessagesKeyboardButtonPropertyActionAsKeyboardButtonActionOpenApp() {
        return (KeyboardButtonActionOpenApp)this;
    }
    
    default KeyboardButtonActionOpenLink getMessagesKeyboardButtonPropertyActionAsKeyboardButtonActionOpenLink() {
        return (KeyboardButtonActionOpenLink)this;
    }
    
    default KeyboardButtonActionOpenPhoto getMessagesKeyboardButtonPropertyActionAsKeyboardButtonActionOpenPhoto() {
        return (KeyboardButtonActionOpenPhoto)this;
    }
    
    default KeyboardButtonActionText getMessagesKeyboardButtonPropertyActionAsKeyboardButtonActionText() {
        return (KeyboardButtonActionText)this;
    }
    
    default KeyboardButtonActionCallback getMessagesKeyboardButtonPropertyActionAsKeyboardButtonActionCallback() {
        return (KeyboardButtonActionCallback)this;
    }
    
    default KeyboardButtonActionVkpay getMessagesKeyboardButtonPropertyActionAsKeyboardButtonActionVkpay() {
        return (KeyboardButtonActionVkpay)this;
    }
    
    public static class Deserializer implements JsonDeserializer<KeyboardButtonPropertyAction>
    {
        private static final String discriminatorField = "type";
        private static final Map<String, Class<? extends KeyboardButtonPropertyAction>> subtypes;
        
        @Override
        public KeyboardButtonPropertyAction deserialize(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws JsonParseException {
            String errorTrace = "";
            try {
                final JsonObject data = json.getAsJsonObject();
                final String resultSubtypeValue = data.get("type").getAsString();
                if (Deserializer.subtypes.containsKey(resultSubtypeValue)) {
                    return context.deserialize(data, Deserializer.subtypes.get(resultSubtypeValue));
                }
                throw new JsonParseException("There is no discriminator field in JSON-object", new UnexpectedOneOfSubtypeException(resultSubtypeValue, Deserializer.class, Deserializer.subtypes.keySet()));
            }
            catch (final Exception e) {
                errorTrace = e.getLocalizedMessage();
                throw new JsonParseException("Failed to deserialize KeyboardButtonPropertyAction object from JSON" + errorTrace);
            }
        }
        
        static {
            subtypes = new HashMap<String, Class<? extends KeyboardButtonPropertyAction>>() {
                {
                    ((HashMap<String, Class<KeyboardButtonActionVkpay>>)this).put("vkpay", KeyboardButtonActionVkpay.class);
                    ((HashMap<String, Class<KeyboardButtonActionOpenLink>>)this).put("open_link", KeyboardButtonActionOpenLink.class);
                    ((HashMap<String, Class<KeyboardButtonActionOpenPhoto>>)this).put("open_photo", KeyboardButtonActionOpenPhoto.class);
                    ((HashMap<String, Class<KeyboardButtonActionCallback>>)this).put("callback", KeyboardButtonActionCallback.class);
                    ((HashMap<String, Class<KeyboardButtonActionLocation>>)this).put("location", KeyboardButtonActionLocation.class);
                    ((HashMap<String, Class<KeyboardButtonActionText>>)this).put("text", KeyboardButtonActionText.class);
                    ((HashMap<String, Class<KeyboardButtonActionOpenApp>>)this).put("open_app", KeyboardButtonActionOpenApp.class);
                }
            };
        }
    }
}

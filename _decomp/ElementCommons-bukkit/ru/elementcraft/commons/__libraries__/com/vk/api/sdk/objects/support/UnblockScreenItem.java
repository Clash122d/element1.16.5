// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.support;

import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonObject;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonParseException;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions.UnexpectedOneOfSubtypeException;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonElement;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonDeserializer;

public interface UnblockScreenItem
{
    default UnblockScreenTextBorderedFields getSupportUnblockScreenItemAsUnblockScreenTextBorderedFields() {
        return (UnblockScreenTextBorderedFields)this;
    }
    
    default UnblockScreenTextBackgroundFields getSupportUnblockScreenItemAsUnblockScreenTextBackgroundFields() {
        return (UnblockScreenTextBackgroundFields)this;
    }
    
    default UnblockScreenButtonUnblockFields getSupportUnblockScreenItemAsUnblockScreenButtonUnblockFields() {
        return (UnblockScreenButtonUnblockFields)this;
    }
    
    default UnblockScreenButtonSubmitFields getSupportUnblockScreenItemAsUnblockScreenButtonSubmitFields() {
        return (UnblockScreenButtonSubmitFields)this;
    }
    
    default UnblockScreenHeaderFields getSupportUnblockScreenItemAsUnblockScreenHeaderFields() {
        return (UnblockScreenHeaderFields)this;
    }
    
    default UnblockScreenModalButtonFields getSupportUnblockScreenItemAsUnblockScreenModalButtonFields() {
        return (UnblockScreenModalButtonFields)this;
    }
    
    default UnblockScreenTutorialFields getSupportUnblockScreenItemAsUnblockScreenTutorialFields() {
        return (UnblockScreenTutorialFields)this;
    }
    
    default UnblockScreenStepperFields getSupportUnblockScreenItemAsUnblockScreenStepperFields() {
        return (UnblockScreenStepperFields)this;
    }
    
    default UnblockScreenButtonFields getSupportUnblockScreenItemAsUnblockScreenButtonFields() {
        return (UnblockScreenButtonFields)this;
    }
    
    default UnblockScreenContentBlockFields getSupportUnblockScreenItemAsUnblockScreenContentBlockFields() {
        return (UnblockScreenContentBlockFields)this;
    }
    
    default UnblockScreenSlidersFields getSupportUnblockScreenItemAsUnblockScreenSlidersFields() {
        return (UnblockScreenSlidersFields)this;
    }
    
    default UnblockScreenEventsListFields getSupportUnblockScreenItemAsUnblockScreenEventsListFields() {
        return (UnblockScreenEventsListFields)this;
    }
    
    default UnblockScreenButtonSupportFields getSupportUnblockScreenItemAsUnblockScreenButtonSupportFields() {
        return (UnblockScreenButtonSupportFields)this;
    }
    
    public static class Deserializer implements JsonDeserializer<UnblockScreenItem>
    {
        private static final String discriminatorField = "type";
        private static final Map<String, Class<? extends UnblockScreenItem>> subtypes;
        
        @Override
        public UnblockScreenItem deserialize(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws JsonParseException {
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
                throw new JsonParseException("Failed to deserialize UnblockScreenItem object from JSON" + errorTrace);
            }
        }
        
        static {
            subtypes = new HashMap<String, Class<? extends UnblockScreenItem>>() {
                {
                    ((HashMap<String, Class<UnblockScreenTextBorderedFields>>)this).put("text_bordered", UnblockScreenTextBorderedFields.class);
                    ((HashMap<String, Class<UnblockScreenTextBackgroundFields>>)this).put("text_background", UnblockScreenTextBackgroundFields.class);
                    ((HashMap<String, Class<UnblockScreenStepperFields>>)this).put("stepper", UnblockScreenStepperFields.class);
                    ((HashMap<String, Class<UnblockScreenButtonSupportFields>>)this).put("support_button", UnblockScreenButtonSupportFields.class);
                    ((HashMap<String, Class<UnblockScreenEventsListFields>>)this).put("events_list", UnblockScreenEventsListFields.class);
                    ((HashMap<String, Class<UnblockScreenButtonUnblockFields>>)this).put("unblock_button", UnblockScreenButtonUnblockFields.class);
                    ((HashMap<String, Class<UnblockScreenModalButtonFields>>)this).put("modal_button", UnblockScreenModalButtonFields.class);
                    ((HashMap<String, Class<UnblockScreenHeaderFields>>)this).put("header", UnblockScreenHeaderFields.class);
                    ((HashMap<String, Class<UnblockScreenButtonFields>>)this).put("final_button", UnblockScreenButtonFields.class);
                    ((HashMap<String, Class<UnblockScreenContentBlockFields>>)this).put("ban_reason_content", UnblockScreenContentBlockFields.class);
                    ((HashMap<String, Class<UnblockScreenTutorialFields>>)this).put("tutorial", UnblockScreenTutorialFields.class);
                    ((HashMap<String, Class<UnblockScreenSlidersFields>>)this).put("sliders", UnblockScreenSlidersFields.class);
                    ((HashMap<String, Class<UnblockScreenButtonSubmitFields>>)this).put("button_submit", UnblockScreenButtonSubmitFields.class);
                }
            };
        }
    }
}

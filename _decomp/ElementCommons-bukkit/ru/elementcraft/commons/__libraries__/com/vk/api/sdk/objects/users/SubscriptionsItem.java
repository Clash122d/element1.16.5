// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users;

import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonObject;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonParseException;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions.UnexpectedOneOfSubtypeException;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonElement;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonDeserializer;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupFull;

public interface SubscriptionsItem
{
    default UserFull getUsersSubscriptionsItemAsUserFull() {
        return (UserFull)this;
    }
    
    default GroupFull getUsersSubscriptionsItemAsGroupFull() {
        return (GroupFull)this;
    }
    
    public static class Deserializer implements JsonDeserializer<SubscriptionsItem>
    {
        private static final String discriminatorField = "type";
        private static final Map<String, Class<? extends SubscriptionsItem>> subtypes;
        
        @Override
        public SubscriptionsItem deserialize(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws JsonParseException {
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
                throw new JsonParseException("Failed to deserialize SubscriptionsItem object from JSON" + errorTrace);
            }
        }
        
        static {
            subtypes = new HashMap<String, Class<? extends SubscriptionsItem>>() {
                {
                    ((HashMap<String, Class<UserFull>>)this).put("profile", UserFull.class);
                    ((HashMap<String, Class<GroupFull>>)this).put("page", GroupFull.class);
                    ((HashMap<String, Class<GroupFull>>)this).put("event", GroupFull.class);
                    ((HashMap<String, Class<UserFull>>)this).put("email", UserFull.class);
                    ((HashMap<String, Class<GroupFull>>)this).put("group", GroupFull.class);
                }
            };
        }
    }
}

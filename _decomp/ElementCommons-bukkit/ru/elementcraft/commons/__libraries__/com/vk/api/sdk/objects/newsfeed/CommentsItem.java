// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed;

import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonObject;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonParseException;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions.UnexpectedOneOfSubtypeException;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonElement;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonDeserializer;

public interface CommentsItem
{
    default CommentsItemTypeTopic getNewsfeedCommentsItemAsCommentsItemTypeTopic() {
        return (CommentsItemTypeTopic)this;
    }
    
    default CommentsItemTypePhoto getNewsfeedCommentsItemAsCommentsItemTypePhoto() {
        return (CommentsItemTypePhoto)this;
    }
    
    default CommentsItemTypeVideo getNewsfeedCommentsItemAsCommentsItemTypeVideo() {
        return (CommentsItemTypeVideo)this;
    }
    
    default CommentsItemTypeNotes getNewsfeedCommentsItemAsCommentsItemTypeNotes() {
        return (CommentsItemTypeNotes)this;
    }
    
    default CommentsItemTypePost getNewsfeedCommentsItemAsCommentsItemTypePost() {
        return (CommentsItemTypePost)this;
    }
    
    default CommentsItemTypeMarket getNewsfeedCommentsItemAsCommentsItemTypeMarket() {
        return (CommentsItemTypeMarket)this;
    }
    
    public static class Deserializer implements JsonDeserializer<CommentsItem>
    {
        private static final String discriminatorField = "type";
        private static final Map<String, Class<? extends CommentsItem>> subtypes;
        
        @Override
        public CommentsItem deserialize(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws JsonParseException {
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
                throw new JsonParseException("Failed to deserialize CommentsItem object from JSON" + errorTrace);
            }
        }
        
        static {
            subtypes = new HashMap<String, Class<? extends CommentsItem>>() {
                {
                    ((HashMap<String, Class<CommentsItemTypeMarket>>)this).put("market", CommentsItemTypeMarket.class);
                    ((HashMap<String, Class<CommentsItemTypeNotes>>)this).put("notes", CommentsItemTypeNotes.class);
                    ((HashMap<String, Class<CommentsItemTypePost>>)this).put("post", CommentsItemTypePost.class);
                    ((HashMap<String, Class<CommentsItemTypeTopic>>)this).put("topic", CommentsItemTypeTopic.class);
                    ((HashMap<String, Class<CommentsItemTypePhoto>>)this).put("photo", CommentsItemTypePhoto.class);
                    ((HashMap<String, Class<CommentsItemTypeVideo>>)this).put("video", CommentsItemTypeVideo.class);
                }
            };
        }
    }
}

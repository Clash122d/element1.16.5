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

public interface NewsfeedItem
{
    default ItemWallpost getNewsfeedNewsfeedItemAsItemWallpost() {
        return (ItemWallpost)this;
    }
    
    default ItemPhoto getNewsfeedNewsfeedItemAsItemPhoto() {
        return (ItemPhoto)this;
    }
    
    default ItemPhotoTag getNewsfeedNewsfeedItemAsItemPhotoTag() {
        return (ItemPhotoTag)this;
    }
    
    default ItemFriend getNewsfeedNewsfeedItemAsItemFriend() {
        return (ItemFriend)this;
    }
    
    default ItemAudio getNewsfeedNewsfeedItemAsItemAudio() {
        return (ItemAudio)this;
    }
    
    default ItemVideo getNewsfeedNewsfeedItemAsItemVideo() {
        return (ItemVideo)this;
    }
    
    default ItemTopic getNewsfeedNewsfeedItemAsItemTopic() {
        return (ItemTopic)this;
    }
    
    default ItemDigest getNewsfeedNewsfeedItemAsItemDigest() {
        return (ItemDigest)this;
    }
    
    default ItemPromoButton getNewsfeedNewsfeedItemAsItemPromoButton() {
        return (ItemPromoButton)this;
    }
    
    public static class Deserializer implements JsonDeserializer<NewsfeedItem>
    {
        private static final String discriminatorField = "type";
        private static final Map<String, Class<? extends NewsfeedItem>> subtypes;
        
        @Override
        public NewsfeedItem deserialize(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws JsonParseException {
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
                throw new JsonParseException("Failed to deserialize NewsfeedItem object from JSON" + errorTrace);
            }
        }
        
        static {
            subtypes = new HashMap<String, Class<? extends NewsfeedItem>>() {
                {
                    ((HashMap<String, Class<ItemWallpost>>)this).put("post", ItemWallpost.class);
                    ((HashMap<String, Class<ItemPhoto>>)this).put("wall_photo", ItemPhoto.class);
                    ((HashMap<String, Class<ItemPhotoTag>>)this).put("photo_tag", ItemPhotoTag.class);
                    ((HashMap<String, Class<ItemFriend>>)this).put("friend", ItemFriend.class);
                    ((HashMap<String, Class<ItemDigest>>)this).put("digest", ItemDigest.class);
                    ((HashMap<String, Class<ItemPhoto>>)this).put("photo", ItemPhoto.class);
                    ((HashMap<String, Class<ItemTopic>>)this).put("topic", ItemTopic.class);
                    ((HashMap<String, Class<ItemAudio>>)this).put("audio", ItemAudio.class);
                    ((HashMap<String, Class<ItemVideo>>)this).put("video", ItemVideo.class);
                    ((HashMap<String, Class<ItemPromoButton>>)this).put("promo_button", ItemPromoButton.class);
                }
            };
        }
    }
}

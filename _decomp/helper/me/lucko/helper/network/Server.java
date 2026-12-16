// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.network;

import me.lucko.helper.gson.GsonProvider;
import com.google.common.reflect.TypeToken;
import com.google.gson.JsonElement;
import me.lucko.helper.profiles.Profile;
import java.util.UUID;
import java.util.Map;
import me.lucko.helper.messaging.InstanceData;

public interface Server extends InstanceData
{
    boolean isOnline();
    
    long getLastPing();
    
    Map<UUID, Profile> getOnlinePlayers();
    
    int getMaxPlayers();
    
    boolean isFull();
    
    boolean isWhitelisted();
    
    Map<String, JsonElement> getRawMetadata();
    
    default <T> T getMetadata(final String key, final Class<T> type) {
        return this.getMetadata(key, (com.google.common.reflect.TypeToken<T>)TypeToken.of((Class)type));
    }
    
    default <T> T getMetadata(final String key, final TypeToken<T> type) {
        final JsonElement data = this.getRawMetadata().get(key);
        if (data == null) {
            return null;
        }
        return (T)GsonProvider.standard().fromJson(data, type.getType());
    }
}

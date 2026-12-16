// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.redis;

import java.util.Arrays;
import java.util.Optional;
import java.util.Locale;
import net.william278.husksync.libraries.gson.JsonSyntaxException;
import net.william278.husksync.HuskSync;
import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.libraries.gson.annotations.SerializedName;
import java.util.UUID;
import net.william278.husksync.adapter.Adaptable;

public class RedisMessage implements Adaptable
{
    @SerializedName("target_uuid")
    private UUID targetUuid;
    @SerializedName("payload")
    private byte[] payload;
    
    private RedisMessage(@NotNull final UUID targetUuid, final byte[] message) {
        this.setTargetUuid(targetUuid);
        this.setPayload(message);
    }
    
    public RedisMessage() {
    }
    
    @NotNull
    public static RedisMessage create(@NotNull final UUID targetUuid, final byte[] message) {
        return new RedisMessage(targetUuid, message);
    }
    
    @NotNull
    public static RedisMessage fromJson(@NotNull final HuskSync plugin, @NotNull final String json) throws JsonSyntaxException {
        return plugin.getGson().fromJson(json, RedisMessage.class);
    }
    
    public void dispatch(@NotNull final HuskSync plugin, @NotNull final Type type) {
        plugin.runAsync(() -> plugin.getRedisManager().sendMessage(type.getMessageChannel(plugin.getSettings().getClusterId()), plugin.getGson().toJson(this)));
    }
    
    @NotNull
    public UUID getTargetUuid() {
        return this.targetUuid;
    }
    
    public void setTargetUuid(@NotNull final UUID targetUuid) {
        this.targetUuid = targetUuid;
    }
    
    public byte[] getPayload() {
        return this.payload;
    }
    
    public void setPayload(final byte[] payload) {
        this.payload = payload;
    }
    
    public enum Type
    {
        UPDATE_USER_DATA, 
        REQUEST_USER_DATA, 
        RETURN_USER_DATA;
        
        @NotNull
        public String getMessageChannel(@NotNull final String clusterId) {
            return String.format("%s:%s:%s", "husksync:".toLowerCase(Locale.ENGLISH), clusterId.toLowerCase(Locale.ENGLISH), this.name().toLowerCase(Locale.ENGLISH));
        }
        
        public static Optional<Type> getTypeFromChannel(@NotNull final String channel, @NotNull final String clusterId) {
            return Arrays.stream(values()).filter(messageType -> messageType.getMessageChannel(clusterId).equalsIgnoreCase(channel)).findFirst();
        }
    }
}

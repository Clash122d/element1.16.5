// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.command.sender;

import me.lucko.spark.lib.protobuf.GeneratedMessageLite;
import me.lucko.spark.proto.SparkProtos;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonObject;
import me.lucko.spark.lib.adventure.text.Component;
import java.util.UUID;

public interface CommandSender
{
    String getName();
    
    UUID getUniqueId();
    
    void sendMessage(final Component p0);
    
    boolean hasPermission(final String p0);
    
    default Data toData() {
        return new Data(this.getName(), this.getUniqueId());
    }
    
    public static final class Data
    {
        private final String name;
        private final UUID uniqueId;
        
        public Data(final String name, final UUID uniqueId) {
            this.name = name;
            this.uniqueId = uniqueId;
        }
        
        public String getName() {
            return this.name;
        }
        
        public UUID getUniqueId() {
            return this.uniqueId;
        }
        
        public boolean isPlayer() {
            return this.uniqueId != null;
        }
        
        public JsonObject serialize() {
            final JsonObject user = new JsonObject();
            user.add("type", (JsonElement)new JsonPrimitive(this.isPlayer() ? "player" : "other"));
            user.add("name", (JsonElement)new JsonPrimitive(this.name));
            if (this.uniqueId != null) {
                user.add("uniqueId", (JsonElement)new JsonPrimitive(this.uniqueId.toString()));
            }
            return user;
        }
        
        public SparkProtos.CommandSenderMetadata toProto() {
            final SparkProtos.CommandSenderMetadata.Builder proto = SparkProtos.CommandSenderMetadata.newBuilder().setType(this.isPlayer() ? SparkProtos.CommandSenderMetadata.Type.PLAYER : SparkProtos.CommandSenderMetadata.Type.OTHER).setName(this.name);
            if (this.uniqueId != null) {
                proto.setUniqueId(this.uniqueId.toString());
            }
            return ((GeneratedMessageLite.Builder<SparkProtos.CommandSenderMetadata, BuilderType>)proto).build();
        }
        
        public static Data deserialize(final JsonElement element) {
            final JsonObject userObject = element.getAsJsonObject();
            final String user = userObject.get("name").getAsJsonPrimitive().getAsString();
            UUID uuid;
            if (userObject.has("uniqueId")) {
                uuid = UUID.fromString(userObject.get("uniqueId").getAsJsonPrimitive().getAsString());
            }
            else {
                uuid = null;
            }
            return new Data(user, uuid);
        }
    }
}

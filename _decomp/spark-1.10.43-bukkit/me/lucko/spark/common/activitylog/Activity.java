// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.activitylog;

import com.google.gson.JsonPrimitive;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.concurrent.TimeUnit;
import me.lucko.spark.common.command.sender.CommandSender;

public final class Activity
{
    public static final String DATA_TYPE_URL = "url";
    public static final String DATA_TYPE_FILE = "file";
    private final CommandSender.Data user;
    private final long time;
    private final String type;
    private final String dataType;
    private final String dataValue;
    
    public static Activity urlActivity(final CommandSender user, final long time, final String type, final String url) {
        return new Activity(user.toData(), time, type, "url", url);
    }
    
    public static Activity fileActivity(final CommandSender user, final long time, final String type, final String filePath) {
        return new Activity(user.toData(), time, type, "file", filePath);
    }
    
    private Activity(final CommandSender.Data user, final long time, final String type, final String dataType, final String dataValue) {
        this.user = user;
        this.time = time;
        this.type = type;
        this.dataType = dataType;
        this.dataValue = dataValue;
    }
    
    public CommandSender.Data getUser() {
        return this.user;
    }
    
    public long getTime() {
        return this.time;
    }
    
    public String getType() {
        return this.type;
    }
    
    public String getDataType() {
        return this.dataType;
    }
    
    public String getDataValue() {
        return this.dataValue;
    }
    
    public boolean shouldExpire() {
        return this.dataType.equals("url") && System.currentTimeMillis() - this.time > TimeUnit.DAYS.toMillis(60L);
    }
    
    public JsonObject serialize() {
        final JsonObject object = new JsonObject();
        object.add("user", (JsonElement)this.user.serialize());
        object.add("time", (JsonElement)new JsonPrimitive((Number)this.time));
        object.add("type", (JsonElement)new JsonPrimitive(this.type));
        final JsonObject data = new JsonObject();
        data.add("type", (JsonElement)new JsonPrimitive(this.dataType));
        data.add("value", (JsonElement)new JsonPrimitive(this.dataValue));
        object.add("data", (JsonElement)data);
        return object;
    }
    
    public static Activity deserialize(final JsonElement element) {
        final JsonObject object = element.getAsJsonObject();
        final CommandSender.Data user = CommandSender.Data.deserialize(object.get("user"));
        final long time = object.get("time").getAsJsonPrimitive().getAsLong();
        final String type = object.get("type").getAsJsonPrimitive().getAsString();
        final JsonObject dataObject = object.get("data").getAsJsonObject();
        final String dataType = dataObject.get("type").getAsJsonPrimitive().getAsString();
        final String dataValue = dataObject.get("value").getAsJsonPrimitive().getAsString();
        return new Activity(user, time, type, dataType, dataValue);
    }
}

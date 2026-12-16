// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.utils;

import com.google.gson.JsonPrimitive;
import com.google.gson.JsonNull;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public class EasyJsonObject
{
    JsonObject handle;
    
    public EasyJsonObject() {
        this.handle = new JsonObject();
    }
    
    public EasyJsonObject add(final String key, final JsonElement value) {
        this.handle.add(key, value);
        return this;
    }
    
    public EasyJsonObject add(final String key, final String value) {
        if (value == null) {
            return this.add(key, (JsonElement)JsonNull.INSTANCE);
        }
        return this.add(key, (JsonElement)new JsonPrimitive(value));
    }
    
    public EasyJsonObject add(final String key, final Number value) {
        if (value == null) {
            return this.add(key, (JsonElement)JsonNull.INSTANCE);
        }
        return this.add(key, (JsonElement)new JsonPrimitive(value));
    }
    
    public EasyJsonObject add(final String key, final Boolean value) {
        if (value == null) {
            return this.add(key, (JsonElement)JsonNull.INSTANCE);
        }
        return this.add(key, (JsonElement)new JsonPrimitive(value));
    }
    
    public JsonObject getHandle() {
        return this.handle;
    }
}

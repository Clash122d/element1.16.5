// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.utility.location;

import com.google.gson.JsonParseException;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonElement;
import com.google.gson.JsonSerializationContext;
import java.lang.reflect.Type;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonSerializer;
import org.bukkit.util.Vector;
import org.bukkit.Bukkit;
import org.bukkit.Location;

public class ZLocation
{
    public static final ZLocationSerializer SERIALIZER;
    private final String worldName;
    private final double x;
    private final double y;
    private final double z;
    private final float yaw;
    private final float pitch;
    private Location bukkitLocation;
    
    public ZLocation(final String worldName, final double x, final double y, final double z, final float yaw, final float pitch) {
        this.worldName = worldName;
        this.x = x;
        this.y = y;
        this.z = z;
        this.yaw = yaw;
        this.pitch = pitch;
    }
    
    public ZLocation(final Location location) {
        this(location.getWorld().getName(), location.getX(), location.getY(), location.getZ(), location.getYaw(), location.getPitch());
    }
    
    public String getWorldName() {
        return this.worldName;
    }
    
    public double getX() {
        return this.x;
    }
    
    public double getY() {
        return this.y;
    }
    
    public double getZ() {
        return this.z;
    }
    
    public float getYaw() {
        return this.yaw;
    }
    
    public float getPitch() {
        return this.pitch;
    }
    
    public Location bukkitLocation() {
        if (this.bukkitLocation != null) {
            return this.bukkitLocation;
        }
        return this.bukkitLocation = new Location(Bukkit.getWorld(this.worldName), this.x, this.y, this.z, this.yaw, this.pitch);
    }
    
    public Vector toVector() {
        return this.bukkitLocation().toVector();
    }
    
    static {
        SERIALIZER = new ZLocationSerializer();
    }
    
    static class ZLocationSerializer implements JsonSerializer<ZLocation>, JsonDeserializer<ZLocation>
    {
        public JsonElement serialize(final ZLocation src, final Type typeOfSrc, final JsonSerializationContext context) {
            final JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("world", src.getWorldName());
            jsonObject.addProperty("x", (Number)src.getX());
            jsonObject.addProperty("y", (Number)src.getY());
            jsonObject.addProperty("z", (Number)src.getZ());
            jsonObject.addProperty("yaw", (Number)src.getYaw());
            jsonObject.addProperty("pitch", (Number)src.getPitch());
            return (JsonElement)jsonObject;
        }
        
        public ZLocation deserialize(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws JsonParseException {
            final JsonObject jsonObject = json.getAsJsonObject();
            return new ZLocation(jsonObject.get("world").getAsString(), jsonObject.get("x").getAsDouble(), jsonObject.get("y").getAsDouble(), jsonObject.get("z").getAsDouble(), jsonObject.get("yaw").getAsFloat(), jsonObject.get("pitch").getAsFloat());
        }
    }
}

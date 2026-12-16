// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.serialize;

import javax.annotation.Nonnull;
import me.lucko.helper.gson.JsonBuilder;
import java.util.Objects;
import org.bukkit.Location;
import com.google.gson.JsonObject;
import com.google.common.base.Preconditions;
import com.google.gson.JsonElement;
import me.lucko.helper.gson.GsonSerializable;

public final class Direction implements GsonSerializable
{
    public static final Direction ZERO;
    private final float yaw;
    private final float pitch;
    
    public static Direction deserialize(final JsonElement element) {
        Preconditions.checkArgument(element.isJsonObject());
        final JsonObject object = element.getAsJsonObject();
        Preconditions.checkArgument(object.has("yaw"));
        Preconditions.checkArgument(object.has("pitch"));
        final float yaw = object.get("yaw").getAsFloat();
        final float pitch = object.get("pitch").getAsFloat();
        return of(yaw, pitch);
    }
    
    public static Direction of(final float yaw, final float pitch) {
        return new Direction(yaw, pitch);
    }
    
    public static Direction from(final Location location) {
        Objects.requireNonNull(location, "location");
        return of(location.getYaw(), location.getPitch());
    }
    
    private Direction(final float yaw, final float pitch) {
        this.yaw = yaw;
        this.pitch = pitch;
    }
    
    public float getYaw() {
        return this.yaw;
    }
    
    public float getPitch() {
        return this.pitch;
    }
    
    @Nonnull
    public JsonObject serialize() {
        return JsonBuilder.object().add("yaw", this.yaw).add("pitch", this.pitch).build();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Direction)) {
            return false;
        }
        final Direction other = (Direction)o;
        return Float.compare(this.getYaw(), other.getYaw()) == 0 && Float.compare(this.getPitch(), other.getPitch()) == 0;
    }
    
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + Float.floatToIntBits(this.getYaw());
        result = result * 59 + Float.floatToIntBits(this.getPitch());
        return result;
    }
    
    @Override
    public String toString() {
        return "Direction(yaw=" + this.getYaw() + ", pitch=" + this.getPitch() + ")";
    }
    
    static {
        ZERO = of(0.0f, 0.0f);
    }
}

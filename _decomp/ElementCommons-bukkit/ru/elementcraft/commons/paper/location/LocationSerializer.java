// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper.location;

import org.jetbrains.annotations.Nullable;
import org.bukkit.Server;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.Location;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\f
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0002\b\u0005\u0018\u0000 \u00042\u00020\u0001:\u0002\u0004\u0005B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006""" }, d2 = { "Lru/elementcraft/commons/paper/location/LocationSerializer;", "", "<init>", "()V", "Companion", "JsonLocation", "paper" })
public final class LocationSerializer
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private static final Gson gson;
    
    private LocationSerializer() {
    }
    
    public static final /* synthetic */ Gson access$getGson$cp() {
        return LocationSerializer.gson;
    }
    
    static {
        Companion = new Companion(null);
        gson = new Gson();
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000,
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0002\b\u0003
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u000e
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020	J\u0016\u0010
                                                       \u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                       \u0000¨\u0006\u000f""" }, d2 = { "Lru/elementcraft/commons/paper/location/LocationSerializer$Companion;", "", "<init>", "()V", "gson", "Lru/elementcraft/commons/__libraries__/com/google/gson/Gson;", "toString", "", "location", "Lorg/bukkit/Location;", "fromString", "Lru/elementcraft/commons/paper/location/UnmodifiableLocation;", "server", "Lorg/bukkit/Server;", "string", "paper" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final String toString(@NotNull final Location location) {
            Intrinsics.checkNotNullParameter(location, "location");
            final Gson access$getGson$cp = LocationSerializer.access$getGson$cp();
            final String name = location.getWorld().getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            final String json = access$getGson$cp.toJson(new JsonLocation(name, location.getX(), location.getY(), location.getZ(), location.getPitch(), location.getYaw()));
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            return json;
        }
        
        @NotNull
        public final UnmodifiableLocation fromString(@NotNull final Server server, @NotNull final String string) {
            Intrinsics.checkNotNullParameter(server, "server");
            Intrinsics.checkNotNullParameter(string, "string");
            final JsonLocation jsonLocation = LocationSerializer.access$getGson$cp().fromJson(string, JsonLocation.class);
            return UnmodifiableLocation.Companion.of(new Location(server.getWorld(jsonLocation.getWorld()), jsonLocation.getX(), jsonLocation.getY(), jsonLocation.getZ(), jsonLocation.getYaw(), jsonLocation.getPitch()));
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u00000
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0010\u000e
                                                       \u0000
                                                       \u0002\u0010\u0006
                                                       \u0002\b\u0003
                                                       \u0002\u0010\u0007
                                                       \u0002\b\u0016
                                                       \u0002\u0010\u000b
                                                       \u0002\b\u0002
                                                       \u0002\u0010\b
                                                       \u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020	\u0012\u0006\u0010
                                                       \u001a\u00020	¢\u0006\u0004\b\u000b\u0010\fJ	\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0019\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u001a\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u001b\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u001c\u001a\u00020	H\u00c6\u0003J	\u0010\u001d\u001a\u00020	H\u00c6\u0003JE\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020	2\b\b\u0002\u0010
                                                       \u001a\u00020	H\u00c6\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010"\u001a\u00020#H\u00d6\u0001J	\u0010$\u001a\u00020\u0003H\u00d6\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e
                                                       \u0000\u001a\u0004\b\r\u0010\u000e"\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\b\u001a\u00020	¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010
                                                       \u001a\u00020	¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0017\u0010\u0016¨\u0006%""" }, d2 = { "Lru/elementcraft/commons/paper/location/LocationSerializer$JsonLocation;", "", "world", "", "x", "", "y", "z", "pitch", "", "yaw", "<init>", "(Ljava/lang/String;DDDFF)V", "getWorld", "()Ljava/lang/String;", "setWorld", "(Ljava/lang/String;)V", "getX", "()D", "getY", "getZ", "getPitch", "()F", "getYaw", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "paper" })
    private static final class JsonLocation
    {
        @NotNull
        private String world;
        private final double x;
        private final double y;
        private final double z;
        private final float pitch;
        private final float yaw;
        
        public JsonLocation(@NotNull final String world, final double x, final double y, final double z, final float pitch, final float yaw) {
            Intrinsics.checkNotNullParameter(world, "world");
            this.world = world;
            this.x = x;
            this.y = y;
            this.z = z;
            this.pitch = pitch;
            this.yaw = yaw;
        }
        
        @NotNull
        public final String getWorld() {
            return this.world;
        }
        
        public final void setWorld(@NotNull final String <set-?>) {
            Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
            this.world = <set-?>;
        }
        
        public final double getX() {
            return this.x;
        }
        
        public final double getY() {
            return this.y;
        }
        
        public final double getZ() {
            return this.z;
        }
        
        public final float getPitch() {
            return this.pitch;
        }
        
        public final float getYaw() {
            return this.yaw;
        }
        
        @NotNull
        public final String component1() {
            return this.world;
        }
        
        public final double component2() {
            return this.x;
        }
        
        public final double component3() {
            return this.y;
        }
        
        public final double component4() {
            return this.z;
        }
        
        public final float component5() {
            return this.pitch;
        }
        
        public final float component6() {
            return this.yaw;
        }
        
        @NotNull
        public final JsonLocation copy(@NotNull final String world, final double x, final double y, final double z, final float pitch, final float yaw) {
            Intrinsics.checkNotNullParameter(world, "world");
            return new JsonLocation(world, x, y, z, pitch, yaw);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "JsonLocation(world=" + this.world + ", x=" + this.x + ", y=" + this.y + ", z=" + this.z + ", pitch=" + this.pitch + ", yaw=" + this.yaw;
        }
        
        @Override
        public int hashCode() {
            int result = this.world.hashCode();
            result = result * 31 + Double.hashCode(this.x);
            result = result * 31 + Double.hashCode(this.y);
            result = result * 31 + Double.hashCode(this.z);
            result = result * 31 + Float.hashCode(this.pitch);
            result = result * 31 + Float.hashCode(this.yaw);
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof JsonLocation)) {
                return false;
            }
            final JsonLocation jsonLocation = (JsonLocation)other;
            return Intrinsics.areEqual(this.world, jsonLocation.world) && Double.compare(this.x, jsonLocation.x) == 0 && Double.compare(this.y, jsonLocation.y) == 0 && Double.compare(this.z, jsonLocation.z) == 0 && Float.compare(this.pitch, jsonLocation.pitch) == 0 && Float.compare(this.yaw, jsonLocation.yaw) == 0;
        }
    }
}

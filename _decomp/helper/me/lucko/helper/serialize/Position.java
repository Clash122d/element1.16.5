// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.serialize;

import javax.annotation.Nonnull;
import me.lucko.helper.gson.JsonBuilder;
import com.flowpowered.math.vector.Vector3i;
import org.bukkit.block.BlockFace;
import me.lucko.helper.Helper;
import org.bukkit.block.Block;
import com.flowpowered.math.vector.Vector3d;
import org.bukkit.World;
import java.util.Objects;
import com.google.gson.JsonObject;
import com.google.common.base.Preconditions;
import com.google.gson.JsonElement;
import javax.annotation.Nullable;
import org.bukkit.Location;
import me.lucko.helper.gson.GsonSerializable;

public final class Position implements GsonSerializable
{
    private final double x;
    private final double y;
    private final double z;
    private final String world;
    @Nullable
    private Location bukkitLocation;
    
    public static Position deserialize(final JsonElement element) {
        Preconditions.checkArgument(element.isJsonObject());
        final JsonObject object = element.getAsJsonObject();
        Preconditions.checkArgument(object.has("x"));
        Preconditions.checkArgument(object.has("y"));
        Preconditions.checkArgument(object.has("z"));
        Preconditions.checkArgument(object.has("world"));
        final double x = object.get("x").getAsDouble();
        final double y = object.get("y").getAsDouble();
        final double z = object.get("z").getAsDouble();
        final String world = object.get("world").getAsString();
        return of(x, y, z, world);
    }
    
    public static Position of(final double x, final double y, final double z, final String world) {
        Objects.requireNonNull(world, "world");
        return new Position(x, y, z, world);
    }
    
    public static Position of(final double x, final double y, final double z, final World world) {
        Objects.requireNonNull(world, "world");
        return of(x, y, z, world.getName());
    }
    
    public static Position of(final Vector3d vector, final String world) {
        Objects.requireNonNull(vector, "vector");
        Objects.requireNonNull(world, "world");
        return of(vector.getX(), vector.getY(), vector.getZ(), world);
    }
    
    public static Position of(final Vector3d vector, final World world) {
        Objects.requireNonNull(vector, "vector");
        Objects.requireNonNull(world, "world");
        return of(vector.getX(), vector.getY(), vector.getZ(), world);
    }
    
    public static Position of(final Location location) {
        Objects.requireNonNull(location, "location");
        return of(location.getX(), location.getY(), location.getZ(), location.getWorld().getName());
    }
    
    public static Position of(final Block block) {
        Objects.requireNonNull(block, "block");
        return of(block.getLocation());
    }
    
    private Position(final double x, final double y, final double z, final String world) {
        this.bukkitLocation = null;
        this.x = x;
        this.y = y;
        this.z = z;
        this.world = world;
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
    
    public String getWorld() {
        return this.world;
    }
    
    public Vector3d toVector() {
        return new Vector3d(this.x, this.y, this.z);
    }
    
    public synchronized Location toLocation() {
        if (this.bukkitLocation == null) {
            this.bukkitLocation = new Location(Helper.worldNullable(this.world), this.x, this.y, this.z);
        }
        return this.bukkitLocation.clone();
    }
    
    public BlockPosition floor() {
        return BlockPosition.of(bukkitFloor(this.x), bukkitFloor(this.y), bukkitFloor(this.z), this.world);
    }
    
    public Position getRelative(final BlockFace face) {
        Objects.requireNonNull(face, "face");
        return of(this.x + face.getModX(), this.y + face.getModY(), this.z + face.getModZ(), this.world);
    }
    
    public Position getRelative(final BlockFace face, final double distance) {
        Objects.requireNonNull(face, "face");
        return of(this.x + face.getModX() * distance, this.y + face.getModY() * distance, this.z + face.getModZ() * distance, this.world);
    }
    
    public Position add(final Vector3i vector3i) {
        return this.add(vector3i.getX(), vector3i.getY(), vector3i.getZ());
    }
    
    public Position add(final Vector3d vector3d) {
        return this.add(vector3d.getX(), vector3d.getY(), vector3d.getZ());
    }
    
    public Position add(final double x, final double y, final double z) {
        return of(this.x + x, this.y + y, this.z + z, this.world);
    }
    
    public Position subtract(final Vector3i vector3i) {
        return this.subtract(vector3i.getX(), vector3i.getY(), vector3i.getZ());
    }
    
    public Position subtract(final Vector3d vector3d) {
        return this.subtract(vector3d.getX(), vector3d.getY(), vector3d.getZ());
    }
    
    public Position subtract(final double x, final double y, final double z) {
        return this.add(-x, -y, -z);
    }
    
    public Region regionWith(final Position other) {
        Objects.requireNonNull(other, "other");
        return Region.of(this, other);
    }
    
    public Point withDirection(final Direction direction) {
        return Point.of(this, direction);
    }
    
    @Nonnull
    public JsonObject serialize() {
        return JsonBuilder.object().add("x", this.x).add("y", this.y).add("z", this.z).add("world", this.world).build();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Position)) {
            return false;
        }
        final Position other = (Position)o;
        return Double.compare(this.getX(), other.getX()) == 0 && Double.compare(this.getY(), other.getY()) == 0 && Double.compare(this.getZ(), other.getZ()) == 0 && this.getWorld().equals(other.getWorld());
    }
    
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final long x = Double.doubleToLongBits(this.getX());
        final long y = Double.doubleToLongBits(this.getY());
        final long z = Double.doubleToLongBits(this.getZ());
        result = result * 59 + (int)(x >>> 32 ^ x);
        result = result * 59 + (int)(y >>> 32 ^ y);
        result = result * 59 + (int)(z >>> 32 ^ z);
        result = result * 59 + this.getWorld().hashCode();
        return result;
    }
    
    @Override
    public String toString() {
        return "Position(x=" + this.getX() + ", y=" + this.getY() + ", z=" + this.getZ() + ", world=" + this.getWorld() + ")";
    }
    
    private static int bukkitFloor(final double num) {
        final int floor = (int)num;
        return (floor == num) ? floor : (floor - (int)(Double.doubleToRawLongBits(num) >>> 63));
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.serialize;

import javax.annotation.Nonnull;
import me.lucko.helper.gson.JsonBuilder;
import com.google.gson.JsonObject;
import org.bukkit.World;
import java.util.Objects;
import com.google.gson.JsonElement;
import javax.annotation.Nullable;
import org.bukkit.Location;
import com.flowpowered.math.vector.Vector3d;
import me.lucko.helper.gson.GsonSerializable;

public final class VectorPoint implements GsonSerializable
{
    private final Vector3d position;
    private final Direction direction;
    @Nullable
    private Location bukkitLocation;
    
    public static VectorPoint deserialize(final JsonElement element) {
        final Vector3d position = VectorSerializers.deserialize3d(element);
        final Direction direction = Direction.deserialize(element);
        return of(position, direction);
    }
    
    public static VectorPoint of(final Vector3d position, final Direction direction) {
        Objects.requireNonNull(position, "position");
        Objects.requireNonNull(direction, "direction");
        return new VectorPoint(position, direction);
    }
    
    public static VectorPoint of(final Location location) {
        Objects.requireNonNull(location, "location");
        return of(Position.of(location).toVector(), Direction.from(location));
    }
    
    public static VectorPoint of(final Point point) {
        Objects.requireNonNull(point, "point");
        return of(point.getPosition().toVector(), point.getDirection());
    }
    
    private VectorPoint(final Vector3d position, final Direction direction) {
        this.bukkitLocation = null;
        this.position = position;
        this.direction = direction;
    }
    
    public Vector3d getPosition() {
        return this.position;
    }
    
    public Direction getDirection() {
        return this.direction;
    }
    
    public synchronized Location toLocation(final World world) {
        if (this.bukkitLocation == null || !this.bukkitLocation.getWorld().equals(world)) {
            this.bukkitLocation = new Location(world, this.position.getX(), this.position.getY(), this.position.getZ(), this.direction.getYaw(), this.direction.getPitch());
        }
        return this.bukkitLocation.clone();
    }
    
    public VectorPoint add(final double x, final double y, final double z) {
        return of(this.position.add(x, y, z), this.direction);
    }
    
    public VectorPoint subtract(final double x, final double y, final double z) {
        return of(this.position.sub(x, y, z), this.direction);
    }
    
    public Point withWorld(final String world) {
        Objects.requireNonNull(world, "world");
        return Point.of(Position.of(this.position, world), this.direction);
    }
    
    @Nonnull
    public JsonObject serialize() {
        return JsonBuilder.object().addAll(VectorSerializers.serialize(this.position)).addAll(this.direction.serialize()).build();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof VectorPoint)) {
            return false;
        }
        final VectorPoint other = (VectorPoint)o;
        return this.getPosition().equals(other.getPosition()) && this.getDirection().equals(other.getDirection());
    }
    
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getPosition().hashCode();
        result = result * 59 + this.getDirection().hashCode();
        return result;
    }
    
    @Override
    public String toString() {
        return "VectorPoint(position=" + this.getPosition() + ", direction=" + this.getDirection() + ")";
    }
}

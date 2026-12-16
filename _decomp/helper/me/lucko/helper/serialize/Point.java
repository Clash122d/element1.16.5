// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.serialize;

import javax.annotation.Nonnull;
import me.lucko.helper.gson.JsonBuilder;
import com.google.gson.JsonObject;
import me.lucko.helper.Helper;
import java.util.Objects;
import com.google.gson.JsonElement;
import javax.annotation.Nullable;
import org.bukkit.Location;
import me.lucko.helper.gson.GsonSerializable;

public final class Point implements GsonSerializable
{
    private final Position position;
    private final Direction direction;
    @Nullable
    private Location bukkitLocation;
    
    public static Point deserialize(final JsonElement element) {
        final Position position = Position.deserialize(element);
        final Direction direction = Direction.deserialize(element);
        return of(position, direction);
    }
    
    public static Point of(final Position position, final Direction direction) {
        Objects.requireNonNull(position, "position");
        Objects.requireNonNull(direction, "direction");
        return new Point(position, direction);
    }
    
    public static Point of(final Location location) {
        Objects.requireNonNull(location, "location");
        return of(Position.of(location), Direction.from(location));
    }
    
    private Point(final Position position, final Direction direction) {
        this.bukkitLocation = null;
        this.position = position;
        this.direction = direction;
    }
    
    public Position getPosition() {
        return this.position;
    }
    
    public Direction getDirection() {
        return this.direction;
    }
    
    public synchronized Location toLocation() {
        if (this.bukkitLocation == null) {
            this.bukkitLocation = new Location(Helper.worldNullable(this.position.getWorld()), this.position.getX(), this.position.getY(), this.position.getZ(), this.direction.getYaw(), this.direction.getPitch());
        }
        return this.bukkitLocation.clone();
    }
    
    public VectorPoint toVectorPoint() {
        return VectorPoint.of(this);
    }
    
    public Point add(final double x, final double y, final double z) {
        return this.position.add(x, y, z).withDirection(this.direction);
    }
    
    public Point subtract(final double x, final double y, final double z) {
        return this.position.subtract(x, y, z).withDirection(this.direction);
    }
    
    @Nonnull
    public JsonObject serialize() {
        return JsonBuilder.object().addAll(this.position.serialize()).addAll(this.direction.serialize()).build();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Point)) {
            return false;
        }
        final Point other = (Point)o;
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
        return "Point(position=" + this.getPosition() + ", direction=" + this.getDirection() + ")";
    }
}

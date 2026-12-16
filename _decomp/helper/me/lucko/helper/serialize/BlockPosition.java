// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.serialize;

import javax.annotation.Nonnull;
import me.lucko.helper.gson.JsonBuilder;
import org.bukkit.block.BlockFace;
import me.lucko.helper.Helper;
import org.bukkit.block.Block;
import com.flowpowered.math.vector.Vector3i;
import org.bukkit.World;
import java.util.Objects;
import com.google.gson.JsonObject;
import com.google.common.base.Preconditions;
import com.google.gson.JsonElement;
import javax.annotation.Nullable;
import org.bukkit.Location;
import me.lucko.helper.gson.GsonSerializable;

public final class BlockPosition implements GsonSerializable
{
    private final int x;
    private final int y;
    private final int z;
    private final String world;
    @Nullable
    private Location bukkitLocation;
    
    public static BlockPosition deserialize(final JsonElement element) {
        Preconditions.checkArgument(element.isJsonObject());
        final JsonObject object = element.getAsJsonObject();
        Preconditions.checkArgument(object.has("x"));
        Preconditions.checkArgument(object.has("y"));
        Preconditions.checkArgument(object.has("z"));
        Preconditions.checkArgument(object.has("world"));
        final int x = object.get("x").getAsInt();
        final int y = object.get("y").getAsInt();
        final int z = object.get("z").getAsInt();
        final String world = object.get("world").getAsString();
        return of(x, y, z, world);
    }
    
    public static BlockPosition of(final int x, final int y, final int z, final String world) {
        Objects.requireNonNull(world, "world");
        return new BlockPosition(x, y, z, world);
    }
    
    public static BlockPosition of(final int x, final int y, final int z, final World world) {
        Objects.requireNonNull(world, "world");
        return of(x, y, z, world.getName());
    }
    
    public static BlockPosition of(final Vector3i vector, final String world) {
        Objects.requireNonNull(world, "world");
        return of(vector.getX(), vector.getY(), vector.getZ(), world);
    }
    
    public static BlockPosition of(final Vector3i vector, final World world) {
        Objects.requireNonNull(world, "world");
        return of(vector.getX(), vector.getY(), vector.getZ(), world);
    }
    
    public static BlockPosition of(final Location location) {
        Objects.requireNonNull(location, "location");
        return of(location.getBlockX(), location.getBlockY(), location.getBlockZ(), location.getWorld().getName());
    }
    
    public static BlockPosition of(final Block block) {
        Objects.requireNonNull(block, "block");
        return of(block.getLocation());
    }
    
    private BlockPosition(final int x, final int y, final int z, final String world) {
        this.bukkitLocation = null;
        this.x = x;
        this.y = y;
        this.z = z;
        this.world = world;
    }
    
    public int getX() {
        return this.x;
    }
    
    public int getY() {
        return this.y;
    }
    
    public int getZ() {
        return this.z;
    }
    
    public String getWorld() {
        return this.world;
    }
    
    public synchronized Location toLocation() {
        if (this.bukkitLocation == null) {
            this.bukkitLocation = new Location(Helper.worldNullable(this.world), (double)this.x, (double)this.y, (double)this.z);
        }
        return this.bukkitLocation.clone();
    }
    
    public Vector3i toVector() {
        return new Vector3i(this.x, this.y, this.z);
    }
    
    public Block toBlock() {
        return this.toLocation().getBlock();
    }
    
    public Position toPosition() {
        return Position.of(this.x, this.y, this.z, this.world);
    }
    
    public Position toPositionCenter() {
        return Position.of(this.x + 0.5, this.y + 0.5, this.z + 0.5, this.world);
    }
    
    public ChunkPosition toChunk() {
        return ChunkPosition.of(this.x >> 4, this.z >> 4, this.world);
    }
    
    public boolean contains(final Position position) {
        return this.equals(position.floor());
    }
    
    public BlockPosition getRelative(final BlockFace face) {
        Objects.requireNonNull(face, "face");
        return of(this.x + face.getModX(), this.y + face.getModY(), this.z + face.getModZ(), this.world);
    }
    
    public BlockPosition getRelative(final BlockFace face, final int distance) {
        Objects.requireNonNull(face, "face");
        return of(this.x + face.getModX() * distance, this.y + face.getModY() * distance, this.z + face.getModZ() * distance, this.world);
    }
    
    public BlockPosition add(final Vector3i vector3i) {
        return this.add(vector3i.getX(), vector3i.getY(), vector3i.getZ());
    }
    
    public BlockPosition add(final int x, final int y, final int z) {
        return of(this.x + x, this.y + y, this.z + z, this.world);
    }
    
    public BlockPosition subtract(final Vector3i vector3i) {
        return this.subtract(vector3i.getX(), vector3i.getY(), vector3i.getZ());
    }
    
    public BlockPosition subtract(final int x, final int y, final int z) {
        return this.add(-x, -y, -z);
    }
    
    public BlockRegion regionWith(final BlockPosition other) {
        Objects.requireNonNull(other, "other");
        return BlockRegion.of(this, other);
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
        if (!(o instanceof BlockPosition)) {
            return false;
        }
        final BlockPosition other = (BlockPosition)o;
        return this.getX() == other.getX() && this.getY() == other.getY() && this.getZ() == other.getZ() && this.getWorld().equals(other.getWorld());
    }
    
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getX();
        result = result * 59 + this.getY();
        result = result * 59 + this.getZ();
        result = result * 59 + this.getWorld().hashCode();
        return result;
    }
    
    @Override
    public String toString() {
        return "BlockPosition(x=" + this.getX() + ", y=" + this.getY() + ", z=" + this.getZ() + ", world=" + this.getWorld() + ")";
    }
}

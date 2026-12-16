// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.serialize;

import javax.annotation.Nonnull;
import me.lucko.helper.gson.JsonBuilder;
import org.bukkit.block.BlockFace;
import me.lucko.helper.Helper;
import java.util.List;
import java.util.Collections;
import java.util.ArrayList;
import org.bukkit.Chunk;
import com.flowpowered.math.vector.Vector2i;
import org.bukkit.World;
import java.util.Objects;
import com.google.gson.JsonObject;
import com.google.common.base.Preconditions;
import com.google.gson.JsonElement;
import java.util.Collection;
import me.lucko.helper.cache.Lazy;
import me.lucko.helper.gson.GsonSerializable;

public final class ChunkPosition implements GsonSerializable
{
    private final int x;
    private final int z;
    private final String world;
    private final Lazy<Collection<BlockPosition>> blocks;
    
    public static ChunkPosition deserialize(final JsonElement element) {
        Preconditions.checkArgument(element.isJsonObject());
        final JsonObject object = element.getAsJsonObject();
        Preconditions.checkArgument(object.has("x"));
        Preconditions.checkArgument(object.has("z"));
        Preconditions.checkArgument(object.has("world"));
        final int x = object.get("x").getAsInt();
        final int z = object.get("z").getAsInt();
        final String world = object.get("world").getAsString();
        return of(x, z, world);
    }
    
    public static ChunkPosition of(final int x, final int z, final String world) {
        Objects.requireNonNull(world, "world");
        return new ChunkPosition(x, z, world);
    }
    
    public static ChunkPosition of(final int x, final int z, final World world) {
        Objects.requireNonNull(world, "world");
        return of(x, z, world.getName());
    }
    
    public static ChunkPosition of(final Vector2i vector, final String world) {
        Objects.requireNonNull(vector, "vector");
        Objects.requireNonNull(world, "world");
        return of(vector.getX(), vector.getY(), world);
    }
    
    public static ChunkPosition of(final Vector2i vector, final World world) {
        Objects.requireNonNull(vector, "vector");
        Objects.requireNonNull(world, "world");
        return of(vector.getX(), vector.getY(), world);
    }
    
    public static ChunkPosition of(final Chunk location) {
        Objects.requireNonNull(location, "location");
        return of(location.getX(), location.getZ(), location.getWorld().getName());
    }
    
    public static ChunkPosition of(final long encodedLong, final String world) {
        Objects.requireNonNull(world, "world");
        return of((int)encodedLong, (int)(encodedLong >> 32), world);
    }
    
    public static ChunkPosition of(final long encodedLong, final World world) {
        Objects.requireNonNull(world, "world");
        return of(encodedLong, world.getName());
    }
    
    private ChunkPosition(final int x, final int z, final String world) {
        this.blocks = Lazy.suppliedBy(() -> {
            final ArrayList<BlockPosition> blocks = new ArrayList<BlockPosition>(65536);
            for (int x2 = 0; x2 < 16; ++x2) {
                for (int z2 = 0; z2 < 16; ++z2) {
                    for (int y = 0; y < 256; ++y) {
                        blocks.add(this.getBlock(x2, y, z2));
                    }
                }
            }
            return Collections.unmodifiableList((List<?>)blocks);
        });
        this.x = x;
        this.z = z;
        this.world = world;
    }
    
    public int getX() {
        return this.x;
    }
    
    public int getZ() {
        return this.z;
    }
    
    public String getWorld() {
        return this.world;
    }
    
    public Vector2i toVector() {
        return new Vector2i(this.x, this.z);
    }
    
    public Chunk toChunk() {
        return Helper.world(this.world).get().getChunkAt(this.x, this.z);
    }
    
    public boolean contains(final BlockPosition block) {
        return this.equals(block.toChunk());
    }
    
    public boolean contains(final Position position) {
        return this.equals(position.floor().toChunk());
    }
    
    public BlockPosition getBlock(final int x, final int y, final int z) {
        return BlockPosition.of(this.x << 4 | (x & 0xF), y, this.z << 4 | (z & 0xF), this.world);
    }
    
    public Collection<BlockPosition> blocks() {
        return this.blocks.get();
    }
    
    public ChunkPosition getRelative(final BlockFace face) {
        Preconditions.checkArgument(face != BlockFace.UP && face != BlockFace.DOWN, (Object)"invalid face");
        return of(this.x + face.getModX(), this.z + face.getModZ(), this.world);
    }
    
    public ChunkPosition getRelative(final BlockFace face, final int distance) {
        Preconditions.checkArgument(face != BlockFace.UP && face != BlockFace.DOWN, (Object)"invalid face");
        return of(this.x + face.getModX() * distance, this.z + face.getModZ() * distance, this.world);
    }
    
    public ChunkPosition add(final Vector2i vector2i) {
        return this.add(vector2i.getX(), vector2i.getY());
    }
    
    public ChunkPosition add(final int x, final int z) {
        return of(this.x + x, this.z + z, this.world);
    }
    
    public ChunkPosition subtract(final Vector2i vector2i) {
        return this.subtract(vector2i.getX(), vector2i.getY());
    }
    
    public ChunkPosition subtract(final int x, final int z) {
        return this.add(-x, -z);
    }
    
    public long asEncodedLong() {
        return ((long)this.x & 0xFFFFFFFFL) | ((long)this.z & 0xFFFFFFFFL) << 32;
    }
    
    @Nonnull
    public JsonObject serialize() {
        return JsonBuilder.object().add("x", this.x).add("z", this.z).add("world", this.world).build();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ChunkPosition)) {
            return false;
        }
        final ChunkPosition other = (ChunkPosition)o;
        return this.getX() == other.getX() && this.getZ() == other.getZ() && this.getWorld().equals(other.getWorld());
    }
    
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getX();
        result = result * 59 + this.getZ();
        result = result * 59 + this.getWorld().hashCode();
        return result;
    }
    
    @Override
    public String toString() {
        return "ChunkPosition(x=" + this.getX() + ", z=" + this.getZ() + ", world=" + this.getWorld() + ")";
    }
}

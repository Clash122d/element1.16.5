// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.serialize;

import javax.annotation.Nonnull;
import me.lucko.helper.gson.JsonBuilder;
import java.util.Objects;
import com.google.gson.JsonObject;
import com.google.common.base.Preconditions;
import com.google.gson.JsonElement;
import me.lucko.helper.gson.GsonSerializable;

public final class ChunkRegion implements GsonSerializable
{
    private final ChunkPosition min;
    private final ChunkPosition max;
    private final int width;
    private final int depth;
    
    public static ChunkRegion deserialize(final JsonElement element) {
        Preconditions.checkArgument(element.isJsonObject());
        final JsonObject object = element.getAsJsonObject();
        Preconditions.checkArgument(object.has("min"));
        Preconditions.checkArgument(object.has("max"));
        final ChunkPosition a = ChunkPosition.deserialize(object.get("min"));
        final ChunkPosition b = ChunkPosition.deserialize(object.get("max"));
        return of(a, b);
    }
    
    public static ChunkRegion of(final ChunkPosition a, final ChunkPosition b) {
        Objects.requireNonNull(a, "a");
        Objects.requireNonNull(b, "b");
        if (!a.getWorld().equals(b.getWorld())) {
            throw new IllegalArgumentException("positions are in different worlds");
        }
        return new ChunkRegion(a, b);
    }
    
    private ChunkRegion(final ChunkPosition a, final ChunkPosition b) {
        this.min = ChunkPosition.of(Math.min(a.getX(), b.getX()), Math.min(a.getZ(), b.getZ()), a.getWorld());
        this.max = ChunkPosition.of(Math.max(a.getX(), b.getX()), Math.max(a.getZ(), b.getZ()), a.getWorld());
        this.width = this.max.getX() - this.min.getX();
        this.depth = this.max.getZ() - this.min.getZ();
    }
    
    public boolean inRegion(final ChunkPosition pos) {
        Objects.requireNonNull(pos, "pos");
        return pos.getWorld().equals(this.min.getWorld()) && this.inRegion(pos.getX(), pos.getZ());
    }
    
    public boolean inRegion(final int x, final int z) {
        return x >= this.min.getX() && x <= this.max.getX() && z >= this.min.getZ() && z <= this.max.getZ();
    }
    
    public ChunkPosition getMin() {
        return this.min;
    }
    
    public ChunkPosition getMax() {
        return this.max;
    }
    
    public int getWidth() {
        return this.width;
    }
    
    public int getDepth() {
        return this.depth;
    }
    
    @Nonnull
    public JsonObject serialize() {
        return JsonBuilder.object().add("min", this.min).add("max", this.max).build();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ChunkRegion)) {
            return false;
        }
        final ChunkRegion other = (ChunkRegion)o;
        return this.getMin().equals(other.getMin()) && this.getMax().equals(other.getMax());
    }
    
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getMin().hashCode();
        result = result * 59 + this.getMax().hashCode();
        return result;
    }
    
    @Override
    public String toString() {
        return "ChunkRegion(min=" + this.getMin() + ", max=" + this.getMax() + ")";
    }
}

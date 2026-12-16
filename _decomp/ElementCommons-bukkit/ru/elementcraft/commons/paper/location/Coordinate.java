// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper.location;

import org.jetbrains.annotations.Nullable;
import org.bukkit.block.Block;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.bukkit.World;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000.
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0002\b\u000b
                                                   \u0002\u0018\u0002
                                                   \u0002\b\b
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010	J	\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0015\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u0016\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u0017\u001a\u00020\u0005H\u00c6\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u001c\u001a\u00020\u0005H\u00d6\u0001J	\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b
                                                   \u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000f\u0010R\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f""" }, d2 = { "Lru/elementcraft/commons/paper/location/Coordinate;", "", "world", "Lorg/bukkit/World;", "x", "", "y", "z", "<init>", "(Lorg/bukkit/World;III)V", "getWorld", "()Lorg/bukkit/World;", "getX", "()I", "getY", "getZ", "block", "Lorg/bukkit/block/Block;", "getBlock", "()Lorg/bukkit/block/Block;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "paper" })
public final class Coordinate
{
    @NotNull
    private final World world;
    private final int x;
    private final int y;
    private final int z;
    
    public Coordinate(@NotNull final World world, final int x, final int y, final int z) {
        Intrinsics.checkNotNullParameter(world, "world");
        this.world = world;
        this.x = x;
        this.y = y;
        this.z = z;
    }
    
    @NotNull
    public final World getWorld() {
        return this.world;
    }
    
    public final int getX() {
        return this.x;
    }
    
    public final int getY() {
        return this.y;
    }
    
    public final int getZ() {
        return this.z;
    }
    
    @NotNull
    public final Block getBlock() {
        final Block block = this.world.getBlockAt(this.x, this.y, this.z);
        Intrinsics.checkNotNullExpressionValue(block, "getBlockAt(...)");
        return block;
    }
    
    @NotNull
    public final World component1() {
        return this.world;
    }
    
    public final int component2() {
        return this.x;
    }
    
    public final int component3() {
        return this.y;
    }
    
    public final int component4() {
        return this.z;
    }
    
    @NotNull
    public final Coordinate copy(@NotNull final World world, final int x, final int y, final int z) {
        Intrinsics.checkNotNullParameter(world, "world");
        return new Coordinate(world, x, y, z);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Coordinate(world=" + this.world + ", x=" + this.x + ", y=" + this.y + ", z=" + this.z;
    }
    
    @Override
    public int hashCode() {
        int result = this.world.hashCode();
        result = result * 31 + Integer.hashCode(this.x);
        result = result * 31 + Integer.hashCode(this.y);
        result = result * 31 + Integer.hashCode(this.z);
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Coordinate)) {
            return false;
        }
        final Coordinate coordinate = (Coordinate)other;
        return Intrinsics.areEqual(this.world, coordinate.world) && this.x == coordinate.x && this.y == coordinate.y && this.z == coordinate.z;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.astar.pathfinder;

import org.bukkit.Material;
import net.citizensnpcs.api.util.BoundingBox;
import org.bukkit.World;
import org.bukkit.Location;
import org.bukkit.ChunkSnapshot;

public class ChunkSnapshotBlockSource extends CachingChunkBlockSource<ChunkSnapshot>
{
    public ChunkSnapshotBlockSource(final Location location, final float radius) {
        super(location, radius);
    }
    
    public ChunkSnapshotBlockSource(final World world, final int x, final int z, final float radius) {
        super(world, x, z, radius);
    }
    
    @Override
    protected ChunkSnapshot getChunkObject(final int x, final int z) {
        return this.world.getChunkAt(x, z).getChunkSnapshot(false, false, false);
    }
    
    @Override
    protected BoundingBox getCollisionBox(final ChunkSnapshot chunk, final int x, final int y, final int z) {
        return null;
    }
    
    @Override
    protected int getLightLevel(final ChunkSnapshot chunk, final int x, final int y, final int z) {
        return Math.min(15, chunk.getBlockSkyLight(x, y, z) + chunk.getBlockEmittedLight(x, y, z));
    }
    
    @Override
    protected Material getType(final ChunkSnapshot chunk, final int x, final int y, final int z) {
        return chunk.getBlockType(x, y, z);
    }
}

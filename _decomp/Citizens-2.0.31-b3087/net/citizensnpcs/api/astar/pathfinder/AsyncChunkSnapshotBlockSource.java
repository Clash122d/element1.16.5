// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.astar.pathfinder;

import org.bukkit.Material;
import net.citizensnpcs.api.util.BoundingBox;
import java.util.concurrent.Callable;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.Location;
import org.bukkit.ChunkSnapshot;

public class AsyncChunkSnapshotBlockSource extends CachingChunkBlockSource<ChunkSnapshot>
{
    public AsyncChunkSnapshotBlockSource(final Location location, final float radius) {
        super(location, radius);
    }
    
    public AsyncChunkSnapshotBlockSource(final World world, final int x, final int z, final float radius) {
        super(world, x, z, radius);
    }
    
    @Override
    protected ChunkSnapshot getChunkObject(final int x, final int z) {
        final Callable<ChunkSnapshot> call = () -> this.world.getChunkAt(x, z).getChunkSnapshot(false, false, false);
        try {
            if (!Bukkit.isPrimaryThread()) {
                return Bukkit.getScheduler().callSyncMethod((Plugin)null, (Callable)call).get();
            }
            return call.call();
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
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

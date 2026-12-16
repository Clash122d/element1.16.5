// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.astar.pathfinder;

import org.bukkit.Material;
import net.citizensnpcs.api.util.BoundingBox;
import org.bukkit.World;
import org.bukkit.Location;
import org.bukkit.Chunk;

public class ChunkBlockSource extends CachingChunkBlockSource<Chunk>
{
    private static boolean SUPPORT_BOUNDING_BOX;
    
    public ChunkBlockSource(final Location location, final float radius) {
        super(location, radius);
    }
    
    public ChunkBlockSource(final World world, final int x, final int z, final float radius) {
        super(world, x, z, radius);
    }
    
    @Override
    protected Chunk getChunkObject(final int x, final int z) {
        return this.world.getChunkAt(x, z);
    }
    
    @Override
    protected BoundingBox getCollisionBox(final Chunk chunk, final int x, final int y, final int z) {
        if (!ChunkBlockSource.SUPPORT_BOUNDING_BOX) {
            return null;
        }
        try {
            return BoundingBox.convert(this.world.getBlockAt(x, y, z).getBoundingBox());
        }
        catch (final NoSuchMethodError e) {
            ChunkBlockSource.SUPPORT_BOUNDING_BOX = false;
            return null;
        }
    }
    
    @Override
    protected int getLightLevel(final Chunk chunk, final int x, final int y, final int z) {
        return chunk.getBlock(x, y, z).getLightLevel();
    }
    
    @Override
    protected Material getType(final Chunk chunk, final int x, final int y, final int z) {
        return chunk.getBlock(x, y, z).getType();
    }
    
    static {
        ChunkBlockSource.SUPPORT_BOUNDING_BOX = true;
    }
}

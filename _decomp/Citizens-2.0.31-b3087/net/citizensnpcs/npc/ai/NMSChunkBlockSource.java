// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.npc.ai;

import net.citizensnpcs.util.NMS;
import net.citizensnpcs.api.util.BoundingBox;
import org.bukkit.Chunk;
import org.bukkit.Location;
import net.citizensnpcs.api.astar.pathfinder.ChunkBlockSource;

public class NMSChunkBlockSource extends ChunkBlockSource
{
    public NMSChunkBlockSource(final Location location, final float radius) {
        super(location, radius);
    }
    
    @Override
    protected BoundingBox getCollisionBox(final Chunk chunk, final int x, final int y, final int z) {
        return NMS.getCollisionBox(chunk.getBlock(x, y, z));
    }
}

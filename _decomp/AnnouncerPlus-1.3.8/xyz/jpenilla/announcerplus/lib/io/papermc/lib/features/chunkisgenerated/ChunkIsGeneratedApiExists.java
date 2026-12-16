// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.io.papermc.lib.features.chunkisgenerated;

import org.bukkit.World;

public class ChunkIsGeneratedApiExists implements ChunkIsGenerated
{
    @Override
    public boolean isChunkGenerated(final World world, final int x, final int z) {
        return world.isChunkGenerated(x, z);
    }
}

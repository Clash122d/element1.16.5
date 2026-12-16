// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.io.papermc.lib.features.asyncchunks;

import org.bukkit.Chunk;
import java.util.concurrent.CompletableFuture;
import org.bukkit.World;

public class AsyncChunksPaper_15 implements AsyncChunks
{
    @Override
    public CompletableFuture<Chunk> getChunkAtAsync(final World world, final int x, final int z, final boolean gen, final boolean isUrgent) {
        return world.getChunkAtAsync(x, z, gen, isUrgent);
    }
}

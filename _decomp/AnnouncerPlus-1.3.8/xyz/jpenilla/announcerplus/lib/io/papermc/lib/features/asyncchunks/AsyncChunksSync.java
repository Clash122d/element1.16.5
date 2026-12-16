// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.io.papermc.lib.features.asyncchunks;

import xyz.jpenilla.announcerplus.lib.io.papermc.lib.PaperLib;
import org.bukkit.Chunk;
import java.util.concurrent.CompletableFuture;
import org.bukkit.World;

public class AsyncChunksSync implements AsyncChunks
{
    @Override
    public CompletableFuture<Chunk> getChunkAtAsync(final World world, final int x, final int z, final boolean gen, final boolean isUrgent) {
        if (!gen && !PaperLib.isChunkGenerated(world, x, z)) {
            return CompletableFuture.completedFuture((Chunk)null);
        }
        return CompletableFuture.completedFuture(world.getChunkAt(x, z));
    }
}

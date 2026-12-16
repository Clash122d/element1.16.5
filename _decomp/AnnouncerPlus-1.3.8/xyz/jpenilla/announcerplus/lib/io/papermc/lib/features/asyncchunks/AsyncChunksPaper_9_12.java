// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.io.papermc.lib.features.asyncchunks;

import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.io.papermc.lib.PaperLib;
import org.bukkit.Chunk;
import java.util.concurrent.CompletableFuture;
import org.bukkit.World;

public class AsyncChunksPaper_9_12 implements AsyncChunks
{
    @Override
    public CompletableFuture<Chunk> getChunkAtAsync(final World world, final int x, final int z, final boolean gen, final boolean isUrgent) {
        final CompletableFuture<Chunk> future = new CompletableFuture<Chunk>();
        if (!gen && PaperLib.getMinecraftVersion() >= 12 && !world.isChunkGenerated(x, z)) {
            future.complete(null);
        }
        else {
            final CompletableFuture<Chunk> obj = future;
            Objects.requireNonNull(obj);
            final World.ChunkLoadCallback chunkLoadCallback = obj::complete;
            world.getChunkAtAsync(x, z, chunkLoadCallback);
        }
        return future;
    }
}

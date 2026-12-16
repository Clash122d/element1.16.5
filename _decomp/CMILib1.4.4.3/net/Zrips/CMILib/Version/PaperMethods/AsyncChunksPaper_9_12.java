// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Version.PaperMethods;

import net.Zrips.CMILib.Version.Version;
import org.bukkit.Chunk;
import java.util.concurrent.CompletableFuture;
import org.bukkit.World;

public class AsyncChunksPaper_9_12 implements AsyncChunks
{
    @Override
    public CompletableFuture<Chunk> getChunkAtAsync(final World world, final int x, final int z, final boolean gen) {
        final CompletableFuture<Chunk> future = new CompletableFuture<Chunk>();
        if (!gen && Version.isCurrentEqualOrHigher(Version.v1_12_R1) && !world.isChunkGenerated(x, z)) {
            future.complete(null);
        }
        else {
            future.complete(null);
        }
        return future;
    }
}

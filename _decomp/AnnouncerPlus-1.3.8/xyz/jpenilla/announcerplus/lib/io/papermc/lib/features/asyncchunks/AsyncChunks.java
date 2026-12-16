// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.io.papermc.lib.features.asyncchunks;

import org.bukkit.Chunk;
import java.util.concurrent.CompletableFuture;
import org.bukkit.World;

public interface AsyncChunks
{
    default CompletableFuture<Chunk> getChunkAtAsync(final World world, final int x, final int z, final boolean gen) {
        return this.getChunkAtAsync(world, x, z, gen, false);
    }
    
    CompletableFuture<Chunk> getChunkAtAsync(final World p0, final int p1, final int p2, final boolean p3, final boolean p4);
}

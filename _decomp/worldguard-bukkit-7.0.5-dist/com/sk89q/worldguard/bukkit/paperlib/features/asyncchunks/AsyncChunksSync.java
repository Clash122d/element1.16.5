// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.paperlib.features.asyncchunks;

import com.sk89q.worldguard.bukkit.paperlib.PaperLib;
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

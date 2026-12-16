// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Version.PaperMethods;

import org.bukkit.Chunk;
import java.util.concurrent.CompletableFuture;
import org.bukkit.World;

public interface AsyncChunks
{
    CompletableFuture<Chunk> getChunkAtAsync(final World p0, final int p1, final int p2, final boolean p3);
}

// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Version.PaperMethods;

import org.bukkit.Chunk;
import java.util.concurrent.CompletableFuture;
import org.bukkit.World;
import java.lang.reflect.Method;

public class AsyncChunksPaper_13 implements AsyncChunks
{
    private static Method meth;
    
    @Override
    public CompletableFuture<Chunk> getChunkAtAsync(final World world, final int x, final int z, final boolean gen) {
        try {
            if (AsyncChunksPaper_13.meth == null) {
                AsyncChunksPaper_13.meth = world.getClass().getMethod("getChunkAtAsync", Integer.TYPE, Integer.TYPE, Boolean.TYPE);
            }
            return (CompletableFuture)AsyncChunksPaper_13.meth.invoke(world, x, z, gen);
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return null;
        }
    }
    
    static {
        AsyncChunksPaper_13.meth = null;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.api.branch;

import org.bukkit.entity.Player;
import org.bukkit.Chunk;
import java.io.IOException;
import org.bukkit.World;

public interface BranchMinecraft
{
    BranchNBT getChunkNBTFromDisk(final World p0, final int p1, final int p2) throws IOException;
    
    BranchChunk getChunkFromMemoryCache(final World p0, final int p1, final int p2);
    
    BranchChunk fromChunk(final World p0, final int p1, final int p2, final BranchNBT p3, final boolean p4);
    
    BranchChunkLight fromLight(final World p0, final BranchNBT p1);
    
    BranchChunkLight fromLight(final World p0);
    
    BranchChunk fromChunk(final World p0, final Chunk p1);
    
    BranchChunk.Status fromStatus(final BranchNBT p0);
    
    void injectPlayer(final Player p0);
}

// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.api.branch;

import java.util.function.Consumer;
import org.bukkit.entity.Player;

public interface BranchPacket
{
    void sendViewDistance(final Player p0, final int p1);
    
    void sendUnloadChunk(final Player p0, final int p1, final int p2);
    
    Consumer<Player> sendChunkAndLight(final BranchChunk p0, final BranchChunkLight p1, final boolean p2, final Consumer<Integer> p3);
    
    void sendKeepAlive(final Player p0, final long p1);
}

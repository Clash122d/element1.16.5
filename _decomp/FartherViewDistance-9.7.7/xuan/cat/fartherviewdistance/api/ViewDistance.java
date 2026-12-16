// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.api;

import xuan.cat.fartherviewdistance.code.data.PlayerChunkView;
import xuan.cat.fartherviewdistance.code.ChunkIndex;
import xuan.cat.fartherviewdistance.api.data.PlayerView;
import org.bukkit.entity.Player;

public final class ViewDistance
{
    private ViewDistance() {
    }
    
    public static PlayerView getPlayerView(final Player player) {
        final PlayerChunkView view = ChunkIndex.getChunkServer().getView(player);
        return (view != null) ? view.viewAPI : null;
    }
}

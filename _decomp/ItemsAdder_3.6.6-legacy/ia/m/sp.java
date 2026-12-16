// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.Iterator;
import ru.beykerykt.lightapi.chunks.ChunkInfo;
import ru.beykerykt.lightapi.LightAPI;
import ru.beykerykt.lightapi.LightType;
import org.bukkit.Location;

public class sp implements sn
{
    @Override
    public void e(final Location location, final int n) {
        LightAPI.createLight(location, LightType.BLOCK, n, true);
        final Iterator iterator = LightAPI.collectChunks(location, LightType.BLOCK, n).iterator();
        while (iterator.hasNext()) {
            LightAPI.updateChunk((ChunkInfo)iterator.next(), LightType.BLOCK);
        }
    }
    
    @Override
    public void N(final Location location) {
        LightAPI.deleteLight(location, LightType.BLOCK, true);
        final Iterator iterator = LightAPI.collectChunks(location, LightType.BLOCK, 15).iterator();
        while (iterator.hasNext()) {
            LightAPI.updateChunk((ChunkInfo)iterator.next(), LightType.BLOCK);
        }
    }
}

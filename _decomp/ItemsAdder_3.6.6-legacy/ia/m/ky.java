// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.Iterator;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.Block;

@Deprecated
public final class kY
{
    private final kZ KL;
    public static kY KM;
    
    kY() {
        this.KL = iR.l(kZ.class);
    }
    
    public static kY kt() {
        if (kY.KM == null) {
            kY.KM = new kY();
        }
        return kY.KM;
    }
    
    public static kZ ku() {
        return kt().KL;
    }
    
    public static void a(final Block block, final BlockData blockData) {
        final Location location = block.getLocation();
        final Iterator<Player> iterator = rs.J(location).iterator();
        while (iterator.hasNext()) {
            iterator.next().sendBlockChange(location, blockData);
        }
    }
}

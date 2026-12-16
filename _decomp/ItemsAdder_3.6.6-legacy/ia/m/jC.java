// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.event.Event;
import org.bukkit.entity.Entity;
import com.destroystokyo.paper.event.block.TNTPrimeEvent;
import com.destroystokyo.paper.event.block.TNTPrimeEvent$PrimeReason;
import org.bukkit.block.Block;

public class jc
{
    public static boolean aQ(final Block block) {
        return sf.a((Event)new TNTPrimeEvent(block, TNTPrimeEvent$PrimeReason.FIRE, (Entity)null));
    }
}

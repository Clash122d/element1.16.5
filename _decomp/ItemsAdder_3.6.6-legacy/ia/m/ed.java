// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.jetbrains.annotations.NotNull;
import org.bukkit.event.HandlerList;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;

public class eD extends Event
{
    public final Player tM;
    public final LivingEntity tN;
    
    public eD(final Player tm, final LivingEntity tn) {
        this.tM = tm;
        this.tN = tn;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        throw new RuntimeException("DUMMY EVENT TRIGGERED!");
    }
}

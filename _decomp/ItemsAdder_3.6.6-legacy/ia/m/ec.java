// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.jetbrains.annotations.NotNull;
import org.bukkit.event.HandlerList;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;

public class eC extends Event
{
    public final Player tL;
    
    public eC(final Player tl) {
        this.tL = tl;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        throw new RuntimeException("DUMMY EVENT TRIGGERED!");
    }
}

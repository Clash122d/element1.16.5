// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.jetbrains.annotations.NotNull;
import org.bukkit.event.HandlerList;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;

public class eE extends Event
{
    public final Player tO;
    public final Entity tP;
    public final boolean tQ;
    public final EquipmentSlot tR;
    
    eE(final Player to, final Entity tp, final boolean tq, final EquipmentSlot tr) {
        this.tO = to;
        this.tP = tp;
        this.tQ = tq;
        this.tR = tr;
    }
    
    public static eE a(final Player player, final Entity entity, final boolean b, final EquipmentSlot equipmentSlot) {
        return new eE(player, entity, b, equipmentSlot);
    }
    
    @NotNull
    public HandlerList getHandlers() {
        throw new RuntimeException("DUMMY EVENT TRIGGERED!");
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.jetbrains.annotations.NotNull;
import org.bukkit.event.HandlerList;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class iG extends Event implements Cancellable
{
    private final ItemStack DV;
    private final int DW;
    private final Player DX;
    private boolean cancelled;
    private static final HandlerList DY;
    
    public iG(final Player dx, final ItemStack dv, final int dw) {
        super(true);
        this.cancelled = false;
        this.DX = dx;
        this.DV = dv;
        this.DW = dw;
    }
    
    public iG(final Player player) {
        this(player, player.getInventory().getItemInMainHand(), player.getInventory().getHeldItemSlot());
    }
    
    public ItemStack getItemStack() {
        return this.DV;
    }
    
    public int jo() {
        return this.DW;
    }
    
    public Player getPlayer() {
        return this.DX;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean b) {
        this.cancelled = true;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return iG.DY;
    }
    
    public static HandlerList getHandlerList() {
        return iG.DY;
    }
    
    static {
        DY = new HandlerList();
    }
}

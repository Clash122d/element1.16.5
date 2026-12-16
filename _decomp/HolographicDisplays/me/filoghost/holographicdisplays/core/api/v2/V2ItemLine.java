// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.api.v2;

import com.gmail.filoghost.holographicdisplays.api.Hologram;
import org.bukkit.entity.Player;
import me.filoghost.holographicdisplays.core.base.BaseHologram;
import org.bukkit.inventory.ItemStack;
import com.gmail.filoghost.holographicdisplays.api.handler.PickupHandler;
import com.gmail.filoghost.holographicdisplays.api.handler.TouchHandler;
import com.gmail.filoghost.holographicdisplays.api.line.ItemLine;
import me.filoghost.holographicdisplays.core.base.BaseItemHologramLine;

class V2ItemLine extends BaseItemHologramLine implements ItemLine, V2HologramLine
{
    private final V2Hologram hologram;
    private TouchHandler touchHandler;
    private PickupHandler pickupHandler;
    
    V2ItemLine(final V2Hologram hologram, final ItemStack itemStack) {
        super(hologram, itemStack);
        this.hologram = hologram;
    }
    
    @Override
    public V2Hologram getParent() {
        return this.hologram;
    }
    
    @Override
    public void setTouchHandler(final TouchHandler touchHandler) {
        this.touchHandler = touchHandler;
    }
    
    @Override
    public TouchHandler getTouchHandler() {
        return this.touchHandler;
    }
    
    @Override
    public boolean hasClickCallback() {
        return this.touchHandler != null;
    }
    
    @Override
    protected void invokeExternalClickCallback(final Player player) {
        if (this.touchHandler != null) {
            this.touchHandler.onTouch(player);
        }
    }
    
    @Override
    public void setPickupHandler(final PickupHandler pickupHandler) {
        this.pickupHandler = pickupHandler;
    }
    
    @Override
    public PickupHandler getPickupHandler() {
        return this.pickupHandler;
    }
    
    @Override
    public boolean hasPickupCallback() {
        return this.pickupHandler != null;
    }
    
    @Override
    protected void invokeExternalPickupCallback(final Player player) {
        if (this.pickupHandler != null) {
            this.pickupHandler.onPickup(player);
        }
    }
}

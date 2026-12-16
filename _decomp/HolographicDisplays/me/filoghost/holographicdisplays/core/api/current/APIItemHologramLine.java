// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.api.current;

import me.filoghost.holographicdisplays.api.hologram.line.HologramLineClickEvent;
import me.filoghost.holographicdisplays.api.hologram.line.HologramLinePickupEvent;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;
import me.filoghost.holographicdisplays.core.CorePreconditions;
import me.filoghost.holographicdisplays.core.base.BaseHologram;
import org.bukkit.inventory.ItemStack;
import me.filoghost.holographicdisplays.api.hologram.line.HologramLineClickListener;
import me.filoghost.holographicdisplays.api.hologram.line.HologramLinePickupListener;
import me.filoghost.holographicdisplays.api.hologram.line.ItemHologramLine;
import me.filoghost.holographicdisplays.core.base.BaseItemHologramLine;

class APIItemHologramLine extends BaseItemHologramLine implements ItemHologramLine, APIHologramLine
{
    private HologramLinePickupListener pickupListener;
    private HologramLineClickListener clickListener;
    
    APIItemHologramLine(final APIHologram hologram, final ItemStack itemStack) {
        super(hologram, itemStack);
    }
    
    @Nullable
    @Override
    public HologramLinePickupListener getPickupListener() {
        CorePreconditions.checkMainThread();
        return this.pickupListener;
    }
    
    @Override
    public void setPickupListener(@Nullable final HologramLinePickupListener pickupListener) {
        CorePreconditions.checkMainThread();
        this.checkNotDeleted();
        this.pickupListener = pickupListener;
    }
    
    @Override
    public boolean hasPickupCallback() {
        return this.pickupListener != null;
    }
    
    @Override
    protected void invokeExternalPickupCallback(final Player player) {
        if (this.pickupListener != null) {
            this.pickupListener.onPickup(new SimpleHologramLinePickupEvent(player));
        }
    }
    
    @Nullable
    @Override
    public HologramLineClickListener getClickListener() {
        CorePreconditions.checkMainThread();
        return this.clickListener;
    }
    
    @Override
    public void setClickListener(@Nullable final HologramLineClickListener clickListener) {
        CorePreconditions.checkMainThread();
        this.checkNotDeleted();
        this.clickListener = clickListener;
        this.setChanged();
    }
    
    @Override
    public boolean hasClickCallback() {
        return this.clickListener != null;
    }
    
    @Override
    protected void invokeExternalClickCallback(final Player player) {
        if (this.clickListener != null) {
            this.clickListener.onClick(new SimpleHologramLineClickEvent(player));
        }
    }
}

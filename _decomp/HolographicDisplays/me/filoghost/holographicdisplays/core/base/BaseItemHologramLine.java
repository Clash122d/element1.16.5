// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.base;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.Preconditions;
import me.filoghost.holographicdisplays.core.CorePreconditions;
import org.jetbrains.annotations.Nullable;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.logging.Log;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public abstract class BaseItemHologramLine extends BaseClickableHologramLine
{
    private ItemStack itemStack;
    
    public BaseItemHologramLine(final BaseHologram hologram, final ItemStack itemStack) {
        super(hologram);
        this.setItemStack(itemStack);
    }
    
    public void onPickup(final Player player) {
        try {
            this.invokeExternalPickupCallback(player);
        }
        catch (final Throwable t) {
            Log.warning("The plugin " + this.getCreatorPlugin().getName() + " generated an exception when the player " + player.getName() + " picked up an item from a hologram.", t);
        }
    }
    
    public abstract boolean hasPickupCallback();
    
    protected abstract void invokeExternalPickupCallback(final Player p0);
    
    @Nullable
    public ItemStack getItemStack() {
        return this.clone(this.itemStack);
    }
    
    public void setItemStack(@Nullable final ItemStack itemStack) {
        CorePreconditions.checkMainThread();
        this.checkNotDeleted();
        if (itemStack != null) {
            Preconditions.checkArgument(0 < itemStack.getAmount() && itemStack.getAmount() <= 64, "itemStack.getAmount() must be between 1 and 64");
        }
        this.itemStack = this.clone(itemStack);
        this.setChanged();
    }
    
    private ItemStack clone(@Nullable final ItemStack itemStack) {
        return (itemStack != null) ? itemStack.clone() : null;
    }
    
    @Override
    public double getHeight() {
        return 0.7;
    }
    
    @Override
    public String toString() {
        return "ItemLine{itemStack=" + this.itemStack + "}";
    }
}

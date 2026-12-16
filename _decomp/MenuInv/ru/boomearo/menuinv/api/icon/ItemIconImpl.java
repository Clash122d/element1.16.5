// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api.icon;

import ru.boomearo.menuinv.api.Updatable;
import ru.boomearo.menuinv.api.Delayable;
import ru.boomearo.menuinv.api.InventoryPage;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import ru.boomearo.menuinv.api.InventoryPageImpl;
import com.google.common.base.Preconditions;
import ru.boomearo.menuinv.api.SlotElement;

public class ItemIconImpl extends SlotElement implements ItemIcon
{
    private long updateHandlerCooldown;
    private boolean handlerChangeForceUpdate;
    private boolean forceUpdate;
    private IconHandler iconHandler;
    
    public ItemIconImpl(final int position, final IconHandler iconHandler) {
        super(position);
        this.updateHandlerCooldown = System.currentTimeMillis();
        this.handlerChangeForceUpdate = true;
        this.forceUpdate = false;
        this.iconHandler = iconHandler;
    }
    
    @Override
    public void setIconHandler(final IconHandler iconHandler) {
        Preconditions.checkArgument(iconHandler != null, (Object)"iconHandler is null!");
        this.iconHandler = iconHandler;
        this.handlerChangeForceUpdate = true;
    }
    
    public ItemStack getItemStack(final InventoryPageImpl page, final boolean force, final boolean create, final UpdateExceptionHandler updateExceptionHandler) {
        if (this.handlerChangeForceUpdate) {
            this.handlerChangeForceUpdate = false;
            return this.getUpdatedItem(page, updateExceptionHandler);
        }
        final boolean updateForce = this.forceUpdate || force;
        try {
            if (((Delayable<InventoryPageImpl>)this.iconHandler).canUpdate(page, updateForce, this.updateHandlerCooldown) || create) {
                this.updateHandlerCooldown = System.currentTimeMillis();
                return this.getUpdatedItem(page, updateExceptionHandler);
            }
        }
        finally {
            this.forceUpdate = false;
        }
        return null;
    }
    
    private ItemStack getUpdatedItem(final InventoryPageImpl page, final UpdateExceptionHandler updateExceptionHandler) {
        try {
            final ItemStack itemStack = ((Updatable<ItemStack, InventoryPageImpl>)this.iconHandler).onUpdate(page, page.getPlayer());
            if (itemStack != null) {
                return itemStack;
            }
            return new ItemStack(Material.AIR, 1);
        }
        catch (final Exception e) {
            updateExceptionHandler.onException(page, page.getPlayer(), e);
            return null;
        }
    }
    
    @Override
    public void forceUpdate() {
        this.forceUpdate = true;
    }
    
    public long getUpdateHandlerCooldown() {
        return this.updateHandlerCooldown;
    }
    
    public boolean isHandlerChangeForceUpdate() {
        return this.handlerChangeForceUpdate;
    }
    
    @Override
    public boolean isForceUpdate() {
        return this.forceUpdate;
    }
    
    @Override
    public IconHandler getIconHandler() {
        return this.iconHandler;
    }
}

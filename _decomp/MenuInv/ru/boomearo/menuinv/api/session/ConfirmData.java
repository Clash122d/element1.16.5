// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api.session;

import org.bukkit.inventory.ItemStack;
import ru.boomearo.menuinv.api.InventoryPage;

public interface ConfirmData
{
    void executeConfirm(final InventoryPage p0);
    
    void executeCancel(final InventoryPage p0);
    
    ItemStack getConfirmItem(final InventoryPage p0);
    
    ItemStack getCancelItem(final InventoryPage p0);
    
    String getInventoryName(final InventorySession p0);
}

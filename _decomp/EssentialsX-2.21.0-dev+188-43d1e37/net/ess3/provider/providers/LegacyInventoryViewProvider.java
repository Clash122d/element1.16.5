// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider.providers;

import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryView;
import net.essentialsx.providers.ProviderData;
import net.ess3.provider.InventoryViewProvider;

@ProviderData(description = "Legacy InventoryView Abstract Class ABI Provider")
public class LegacyInventoryViewProvider implements InventoryViewProvider
{
    @Override
    public Inventory getTopInventory(final InventoryView view) {
        return view.getTopInventory();
    }
    
    @Override
    public Inventory getBottomInventory(final InventoryView view) {
        return view.getBottomInventory();
    }
    
    @Override
    public void setItem(final InventoryView view, final int slot, final ItemStack item) {
        view.setItem(slot, item);
    }
    
    @Override
    public void close(final InventoryView view) {
        view.close();
    }
}

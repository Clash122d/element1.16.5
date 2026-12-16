// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider;

import org.bukkit.inventory.InventoryView;
import org.bukkit.entity.Player;
import net.essentialsx.providers.NullableProvider;

@NullableProvider
public interface ContainerProvider extends Provider
{
    InventoryView openAnvil(final Player player);
    
    InventoryView openCartographyTable(final Player player);
    
    InventoryView openGrindstone(final Player player);
    
    InventoryView openLoom(final Player player);
    
    InventoryView openSmithingTable(final Player player);
    
    InventoryView openStonecutter(final Player player);
}

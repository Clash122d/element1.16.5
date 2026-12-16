// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider.providers;

import net.essentialsx.providers.ProviderTest;
import org.bukkit.entity.HumanEntity;
import org.bukkit.Location;
import org.bukkit.inventory.InventoryView;
import org.bukkit.entity.Player;
import net.essentialsx.providers.ProviderData;
import net.ess3.provider.ContainerProvider;

@ProviderData(description = "Paper Container Provider")
public class PaperContainerProvider implements ContainerProvider
{
    @Override
    public InventoryView openAnvil(final Player player) {
        return player.openAnvil((Location)null, true);
    }
    
    @Override
    public InventoryView openCartographyTable(final Player player) {
        return player.openCartographyTable((Location)null, true);
    }
    
    @Override
    public InventoryView openGrindstone(final Player player) {
        return player.openGrindstone((Location)null, true);
    }
    
    @Override
    public InventoryView openLoom(final Player player) {
        return player.openLoom((Location)null, true);
    }
    
    @Override
    public InventoryView openSmithingTable(final Player player) {
        return player.openSmithingTable((Location)null, true);
    }
    
    @Override
    public InventoryView openStonecutter(final Player player) {
        return player.openStonecutter((Location)null, true);
    }
    
    @ProviderTest
    public static boolean test() {
        try {
            HumanEntity.class.getDeclaredMethod("openCartographyTable", Location.class, Boolean.TYPE);
            return true;
        }
        catch (final NoSuchMethodException ignored) {
            return false;
        }
    }
}

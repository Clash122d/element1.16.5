// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.Core.OtherPlugins.Mimic;

import ia.m.eL;
import org.bukkit.inventory.ItemStack;
import ia.m.G;
import java.util.Collection;
import dev.lone.itemsadder.api.ItemsAdder;
import ru.endlesscode.mimic.items.BukkitItemsRegistry;

public class ItemsAdderItemsRegistryCreator implements BukkitItemsRegistry
{
    public boolean isEnabled() {
        return ItemsAdder.areItemsLoaded();
    }
    
    public String getId() {
        return "ia";
    }
    
    public Collection<String> getKnownIds() {
        return G.k().aq.keySet();
    }
    
    public ItemStack getItem(final String s, final Object o) {
        return this.getItem(s, 1);
    }
    
    public ItemStack getItem(final String s, final Object o, final int n) {
        return this.getItem(s, n);
    }
    
    public ItemStack getItem(final String s, final int amount) {
        final ItemStack z = G.k().z(s);
        z.setAmount(amount);
        return z;
    }
    
    public String getItemId(final ItemStack itemStack) {
        if (eL.isCustomItem(itemStack)) {
            return eL.r(itemStack);
        }
        return null;
    }
    
    public boolean isItemExists(final String s) {
        return G.k().o(s);
    }
    
    public ItemStack getItem(final String s) {
        return G.k().z(s);
    }
    
    public boolean isSameItem(final ItemStack itemStack, final String s) {
        return eL.d(itemStack, s);
    }
}

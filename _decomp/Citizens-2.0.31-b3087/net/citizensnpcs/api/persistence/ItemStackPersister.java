// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.persistence;

import net.citizensnpcs.api.util.ItemStorage;
import net.citizensnpcs.api.util.DataKey;
import org.bukkit.inventory.ItemStack;

public class ItemStackPersister implements Persister<ItemStack>
{
    @Override
    public ItemStack create(final DataKey root) {
        return ItemStorage.loadItemStack(root);
    }
    
    @Override
    public void save(final ItemStack instance, final DataKey root) {
        ItemStorage.saveItem(root, instance);
    }
}

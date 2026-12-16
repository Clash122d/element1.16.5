// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider.providers;

import org.bukkit.material.MaterialData;
import org.bukkit.material.SpawnEgg;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.EntityType;
import net.essentialsx.providers.ProviderData;
import net.ess3.provider.SpawnEggProvider;

@ProviderData(description = "1.8 Spawn Egg Provider")
public class LegacySpawnEggProvider implements SpawnEggProvider
{
    @Override
    public ItemStack createEggItem(final EntityType type) throws IllegalArgumentException {
        return new SpawnEgg(type).toItemStack();
    }
    
    @Override
    public EntityType getSpawnedType(final ItemStack eggItem) throws IllegalArgumentException {
        final MaterialData data = eggItem.getData();
        if (data instanceof SpawnEgg) {
            return ((SpawnEgg)data).getSpawnedType();
        }
        throw new IllegalArgumentException("Item is missing data");
    }
}

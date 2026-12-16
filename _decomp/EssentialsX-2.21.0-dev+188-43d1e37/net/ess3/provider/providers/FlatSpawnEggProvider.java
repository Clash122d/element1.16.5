// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider.providers;

import net.essentialsx.providers.ProviderTest;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.EntityType;
import net.essentialsx.providers.ProviderData;
import net.ess3.provider.SpawnEggProvider;

@ProviderData(description = "1.13+ Spawn Egg Provider", weight = 2)
public class FlatSpawnEggProvider implements SpawnEggProvider
{
    @Override
    public ItemStack createEggItem(final EntityType type) throws IllegalArgumentException {
        final Material material = Material.valueOf(type.name() + "_SPAWN_EGG");
        return new ItemStack(material);
    }
    
    @Override
    public EntityType getSpawnedType(final ItemStack eggItem) throws IllegalArgumentException {
        final String materialName = eggItem.getType().name();
        if (materialName.contains("_SPAWN_EGG")) {
            return EntityType.valueOf(materialName.replace("_SPAWN_EGG", ""));
        }
        throw new IllegalArgumentException("Not a spawn egg");
    }
    
    @ProviderTest
    public static boolean test() {
        try {
            final Material itMakesMeDeclareAVariable = Material.COW_SPAWN_EGG;
            return true;
        }
        catch (final Throwable ignored) {
            return false;
        }
    }
}

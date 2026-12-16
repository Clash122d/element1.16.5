// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.nms.refl.providers;

import net.essentialsx.providers.ProviderTest;
import net.ess3.nms.refl.SpawnEggRefl;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.EntityType;
import net.essentialsx.providers.ProviderData;
import net.ess3.provider.SpawnEggProvider;

@ProviderData(description = "1.9-1.12.2 Spawn Egg Provider", weight = 1)
public class ReflSpawnEggProvider implements SpawnEggProvider
{
    @Override
    public ItemStack createEggItem(final EntityType type) throws IllegalArgumentException {
        try {
            return new SpawnEggRefl(type).toItemStack();
        }
        catch (final Exception e) {
            throw new IllegalArgumentException(e.getMessage(), e.getCause());
        }
    }
    
    @Override
    public EntityType getSpawnedType(final ItemStack eggItem) throws IllegalArgumentException {
        try {
            return SpawnEggRefl.fromItemStack(eggItem).getSpawnedType();
        }
        catch (final Exception e) {
            throw new IllegalArgumentException(e.getMessage(), e.getCause());
        }
    }
    
    @ProviderTest
    public static boolean test() {
        try {
            Class.forName("org.bukkit.entity.Shulker");
            return true;
        }
        catch (final Throwable ignored) {
            return false;
        }
    }
}

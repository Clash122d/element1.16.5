// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider;

import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.EntityType;

public interface SpawnEggProvider extends Provider
{
    ItemStack createEggItem(final EntityType type) throws IllegalArgumentException;
    
    EntityType getSpawnedType(final ItemStack eggItem) throws IllegalArgumentException;
}

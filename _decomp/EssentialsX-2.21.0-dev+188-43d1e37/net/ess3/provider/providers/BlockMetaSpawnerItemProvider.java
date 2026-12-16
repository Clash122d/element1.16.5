// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider.providers;

import org.bukkit.block.BlockState;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.block.CreatureSpawner;
import org.bukkit.inventory.meta.BlockStateMeta;
import org.bukkit.entity.EntityType;
import org.bukkit.inventory.ItemStack;
import net.essentialsx.providers.ProviderData;
import net.ess3.provider.SpawnerItemProvider;

@ProviderData(description = "1.8.3+ Spawner Item Provider")
public class BlockMetaSpawnerItemProvider implements SpawnerItemProvider
{
    @Override
    public ItemStack setEntityType(final ItemStack is, final EntityType type) throws IllegalArgumentException {
        final BlockStateMeta bsm = (BlockStateMeta)is.getItemMeta();
        final BlockState bs = bsm.getBlockState();
        ((CreatureSpawner)bs).setSpawnedType(type);
        bsm.setBlockState(bs);
        is.setItemMeta((ItemMeta)bsm);
        return this.setDisplayName(is, type);
    }
    
    @Override
    public EntityType getEntityType(final ItemStack is) throws IllegalArgumentException {
        final BlockStateMeta bsm = (BlockStateMeta)is.getItemMeta();
        final CreatureSpawner bs = (CreatureSpawner)bsm.getBlockState();
        return bs.getSpawnedType();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.EntityType;
import org.bukkit.block.BlockState;
import com.earth2me.essentials.craftbukkit.Inventories;
import org.bukkit.inventory.ItemStack;
import org.bukkit.GameMode;
import java.util.Locale;
import net.ess3.provider.SpawnerItemProvider;
import org.bukkit.block.CreatureSpawner;
import net.ess3.provider.PersistentDataProvider;
import com.earth2me.essentials.utils.MaterialUtil;
import org.bukkit.event.block.BlockPlaceEvent;
import net.ess3.api.IEssentials;
import org.bukkit.event.Listener;

public class EssentialsBlockListener implements Listener
{
    private final transient IEssentials ess;
    
    public EssentialsBlockListener(final IEssentials ess) {
        this.ess = ess;
    }
    
    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onBlockPlace(final BlockPlaceEvent event) {
        final ItemStack is = event.getItemInHand();
        if (is.getType() == MaterialUtil.SPAWNER && this.ess.provider(PersistentDataProvider.class).getString(is, "convert") != null) {
            final BlockState blockState = event.getBlockPlaced().getState();
            if (blockState instanceof CreatureSpawner) {
                final CreatureSpawner spawner = (CreatureSpawner)blockState;
                final EntityType type = this.ess.provider(SpawnerItemProvider.class).getEntityType(event.getItemInHand());
                if (type != null && Mob.fromBukkitType(type) != null && this.ess.getUser(event.getPlayer()).isAuthorized("essentials.spawnerconvert." + Mob.fromBukkitType(type).name().toLowerCase(Locale.ENGLISH))) {
                    spawner.setSpawnedType(type);
                    spawner.update();
                }
            }
        }
        final User user = this.ess.getUser(event.getPlayer());
        if (user.hasUnlimited(is) && user.getBase().getGameMode() == GameMode.SURVIVAL) {
            this.ess.scheduleSyncDelayedTask(() -> {
                if (is != null && is.getType() != null && !MaterialUtil.isAir(is.getType())) {
                    final ItemStack cloneIs = is.clone();
                    cloneIs.setAmount(1);
                    Inventories.addItem(user.getBase(), cloneIs);
                    user.getBase().updateInventory();
                }
            });
        }
    }
}

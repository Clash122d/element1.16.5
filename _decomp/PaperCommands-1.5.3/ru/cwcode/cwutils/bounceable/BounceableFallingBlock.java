// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.bounceable;

import org.bukkit.event.entity.EntityEvent;
import org.bukkit.entity.Entity;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import org.bukkit.event.entity.EntityChangeBlockEvent;
import org.bukkit.entity.FallingBlock;

public interface BounceableFallingBlock extends Bounceable<FallingBlock, EntityChangeBlockEvent>
{
    default Class<FallingBlock> getEntityClass() {
        return FallingBlock.class;
    }
    
    default FallingBlock spawnEntity(final Location location, final Player player, final ItemStack itemStack) {
        return location.getWorld().spawnFallingBlock(location, itemStack.getType().createBlockData());
    }
    
    default void onExecute(final EntityChangeBlockEvent event) {
        event.setCancelled(true);
        event.getEntity().remove();
    }
}

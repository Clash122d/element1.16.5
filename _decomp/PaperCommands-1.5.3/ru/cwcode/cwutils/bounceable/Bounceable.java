// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.bounceable;

import org.bukkit.util.Vector;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import org.bukkit.event.entity.EntityEvent;
import org.bukkit.entity.Entity;

public interface Bounceable<T extends Entity, EVENT extends EntityEvent>
{
    void onExecute(final EVENT p0);
    
    default double getVelocityMultiplier() {
        return 1.0;
    }
    
    Class<T> getEntityClass();
    
    default T spawnEntity(final Location location, final Player player, final ItemStack itemStack) {
        return (T)location.getWorld().spawn(location, (Class)this.getEntityClass());
    }
    
    default void bounce(final Player player, final ItemStack itemStack) {
        final Location location = player.getEyeLocation();
        final Vector velocity = location.getDirection().normalize().multiply(this.getVelocityMultiplier());
        final T entity = this.spawnEntity(location, player, itemStack);
        entity.setVelocity(velocity);
        BounceableListener.addBouncedEntity(entity, this);
        itemStack.subtract();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.Collection;
import org.bukkit.event.entity.ProjectileHitEvent;
import java.util.Iterator;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.Event;
import java.util.List;

public class dA extends ei
{
    public final float rW;
    public final int rX;
    public final List<dB> rY;
    
    public dA(final float rw, final int rx, final List<dB> ry) {
        this.rW = rw;
        this.rX = rx;
        this.rY = ry;
    }
    
    @Override
    public ep a(final Event event, final eL el, final ItemStack itemStack, final Player player) {
        boolean b = false;
        for (final Entity entity : rs.b(player.getLocation(), this.rX)) {
            if (!(entity instanceof LivingEntity)) {
                continue;
            }
            if (entity == player) {
                continue;
            }
            if (this.rY.size() > 0 && !this.rY.contains(dB.H(entity))) {
                continue;
            }
            if (!rf.a((LivingEntity)player, (LivingEntity)entity, this.rX, this.rW)) {
                continue;
            }
            b = true;
        }
        return b ? ep.gv() : ep.gu();
    }
    
    @Override
    public ep a(final ProjectileHitEvent projectileHitEvent, final eL el, final ItemStack itemStack) {
        boolean b = false;
        Collection<Entity> collection;
        if (projectileHitEvent.getHitEntity() != null) {
            collection = rs.b(projectileHitEvent.getHitEntity().getLocation(), this.rX);
        }
        else {
            collection = rs.b(projectileHitEvent.getHitBlock().getLocation(), this.rX);
        }
        for (final Entity entity : collection) {
            if (!(entity instanceof LivingEntity)) {
                continue;
            }
            if (this.rY.size() > 0 && !this.rY.contains(dB.H(entity))) {
                continue;
            }
            if (!rf.a(projectileHitEvent.getEntity(), (LivingEntity)entity, this.rX, this.rW)) {
                continue;
            }
            b = true;
        }
        return b ? ep.gv() : ep.gu();
    }
}

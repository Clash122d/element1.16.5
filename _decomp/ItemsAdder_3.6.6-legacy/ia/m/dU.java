// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.Event;
import org.bukkit.Particle;

public class dU extends ei
{
    public final Particle sF;
    
    public dU(final Particle sf) {
        this.sF = sf;
    }
    
    @Override
    public ep a(final Event event, final eL el, final ItemStack itemStack, final Player player) {
        player.getWorld().spawnParticle(this.sF, player.getEyeLocation(), 40);
        return ep.gv();
    }
    
    @Override
    public ep a(final ProjectileHitEvent projectileHitEvent, final eL el, final ItemStack itemStack) {
        if (projectileHitEvent.getHitEntity() != null) {
            projectileHitEvent.getHitEntity().getWorld().spawnParticle(this.sF, projectileHitEvent.getHitEntity().getLocation(), 40);
        }
        else {
            projectileHitEvent.getHitBlock().getWorld().spawnParticle(this.sF, projectileHitEvent.getHitBlock().getLocation(), 40);
        }
        return ep.gv();
    }
}

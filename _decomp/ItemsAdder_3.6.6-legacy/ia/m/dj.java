// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.Event;

public class dJ extends ei
{
    public final int sk;
    public final boolean sl;
    public final boolean sm;
    
    public dJ(final int sk, final boolean sl, final boolean sm) {
        this.sk = sk;
        this.sl = sl;
        this.sm = sm;
    }
    
    @Override
    public ep a(final Event event, final eL el, final ItemStack itemStack, final Player player) {
        if (player.getWorld().createExplosion(player.getLocation(), (float)this.sk, this.sl, this.sm, (Entity)player)) {
            return ep.gv();
        }
        return ep.gu();
    }
    
    @Override
    public ep a(final Event event, final Block block, final eL el, final ItemStack itemStack, final Player player) {
        final World world = player.getWorld();
        if (block == null) {
            return ep.gu();
        }
        if (world.createExplosion(block.getLocation(), (float)this.sk, this.sl, this.sm, (Entity)player)) {
            return ep.gv();
        }
        return ep.gu();
    }
    
    @Override
    public ep a(final ProjectileHitEvent projectileHitEvent, final eL el, final ItemStack itemStack) {
        if (projectileHitEvent.getEntity().getWorld().createExplosion(projectileHitEvent.getEntity().getLocation(), (float)this.sk, this.sl, this.sm, (Entity)projectileHitEvent.getEntity().getShooter())) {
            return ep.gv();
        }
        return ep.gu();
    }
    
    @Override
    public ep a(final PlayerInteractEntityEvent playerInteractEntityEvent, final eL el, final ItemStack itemStack) {
        if (playerInteractEntityEvent.getRightClicked().getWorld().createExplosion(playerInteractEntityEvent.getRightClicked().getLocation(), (float)this.sk, this.sl, this.sm, (Entity)playerInteractEntityEvent.getPlayer())) {
            return ep.gv();
        }
        return ep.gu();
    }
    
    @Override
    public ep a(final EntityDamageByEntityEvent entityDamageByEntityEvent, final eL el, final ItemStack itemStack) {
        if (entityDamageByEntityEvent.getEntity().getWorld().createExplosion(entityDamageByEntityEvent.getEntity().getLocation(), (float)this.sk, this.sl, this.sm)) {
            return ep.gv();
        }
        return ep.gu();
    }
}

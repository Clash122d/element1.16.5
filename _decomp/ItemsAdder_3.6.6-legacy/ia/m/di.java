// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.entity.EntityType;
import org.bukkit.entity.Entity;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.block.Block;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.command.CommandSender;
import org.bukkit.Bukkit;
import org.apache.commons.lang.StringUtils;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.Event;

public class dI extends ei
{
    final ek sj;
    
    public dI(final ek sj) {
        this.sj = sj;
    }
    
    @Override
    public ep a(final Event event, final eL el, final ItemStack itemStack, final Player player) {
        final String replace = StringUtils.replace(StringUtils.replace(this.sj.tg, "{player}", player.getName()), "{debug-event-name}", event.getEventName());
        if (this.sj.th) {
            Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), replace);
        }
        else {
            player.performCommand(replace);
        }
        return ep.gv();
    }
    
    @Override
    public ep i(final PlayerInteractEvent playerInteractEvent, final eL el, final ItemStack itemStack) {
        Block block;
        if (playerInteractEvent.getClickedBlock() != null) {
            block = playerInteractEvent.getClickedBlock().getRelative(playerInteractEvent.getBlockFace());
        }
        else {
            block = mW.bg(playerInteractEvent.getPlayer());
        }
        if (block == null) {
            return ep.l(itemStack);
        }
        final String replace = StringUtils.replace(StringUtils.replace(StringUtils.replace(StringUtils.replace(StringUtils.replace(this.sj.tg, "{player}", playerInteractEvent.getPlayer().getName()), "{target-world}", block.getLocation().getWorld().getName()), "{target-x}", "" + block.getX()), "{target-y}", "" + block.getY()), "{target-z}", "" + block.getZ());
        if (this.sj.th) {
            Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), replace);
        }
        else {
            playerInteractEvent.getPlayer().performCommand(replace);
        }
        return ep.m(itemStack);
    }
    
    @Override
    public ep a(final EntityDamageByEntityEvent entityDamageByEntityEvent, final eL el, final ItemStack itemStack) {
        this.e((Player)entityDamageByEntityEvent.getDamager(), entityDamageByEntityEvent.getEntity());
        return ep.gv();
    }
    
    @Override
    public ep a(final PlayerInteractEntityEvent playerInteractEntityEvent, final eL el, final ItemStack itemStack) {
        this.e(playerInteractEntityEvent.getPlayer(), playerInteractEntityEvent.getRightClicked());
        return ep.gv();
    }
    
    @Override
    public ep a(final ProjectileHitEvent projectileHitEvent, final eL el, final ItemStack itemStack) {
        if (projectileHitEvent.getHitEntity() == null) {
            return ep.gu();
        }
        if (projectileHitEvent.getEntity().hasMetadata("playerName")) {
            final Player player = Bukkit.getServer().getPlayer(projectileHitEvent.getEntity().getMetadata("playerName").get(0).asString());
            if (player != null) {
                this.e(player, projectileHitEvent.getHitEntity());
            }
        }
        return ep.gv();
    }
    
    private void e(final Player player, final Entity entity) {
        String s = StringUtils.replace(this.sj.tg, "{player}", player.getName());
        if (entity.getType() == EntityType.PLAYER) {
            s = StringUtils.replace(s, "{target-player}", entity.getName());
        }
        final String replace = StringUtils.replace(StringUtils.replace(StringUtils.replace(StringUtils.replace(s, "{target-world}", entity.getLocation().getWorld().getName()), "{target-x}", "" + entity.getLocation().getBlockX()), "{target-y}", "" + entity.getLocation().getBlockY()), "{target-z}", "" + entity.getLocation().getBlockZ());
        if (this.sj.th) {
            Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), replace);
        }
        else {
            player.performCommand(replace);
        }
    }
}

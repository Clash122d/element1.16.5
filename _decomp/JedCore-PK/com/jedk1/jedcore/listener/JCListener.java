// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.listener;

import com.jedk1.jedcore.ability.firebending.FireBreath;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.ChatColor;
import com.jedk1.jedcore.JCMethods;
import org.bukkit.command.CommandSender;
import org.bukkit.scheduler.BukkitRunnable;
import com.projectkorra.projectkorra.ProjectKorra;
import com.projectkorra.projectkorra.event.BendingReloadEvent;
import com.jedk1.jedcore.ability.earthbending.MetalShred;
import com.jedk1.jedcore.ability.firebending.FireSki;
import com.jedk1.jedcore.ability.earthbending.EarthSurf;
import org.bukkit.event.player.PlayerToggleSprintEvent;
import com.projectkorra.projectkorra.event.HorizontalVelocityChangeEvent;
import com.jedk1.jedcore.ability.waterbending.IceWall;
import org.bukkit.event.entity.EntityExplodeEvent;
import com.jedk1.jedcore.ability.earthbending.MetalFragments;
import org.bukkit.event.block.BlockBreakEvent;
import com.jedk1.jedcore.ability.avatar.elementsphere.ESEarth;
import com.jedk1.jedcore.util.TempFallingBlock;
import org.bukkit.entity.FallingBlock;
import org.bukkit.event.entity.EntityChangeBlockEvent;
import com.jedk1.jedcore.ability.chiblocking.DaggerThrow;
import org.bukkit.entity.Arrow;
import com.jedk1.jedcore.ability.waterbending.IceClaws;
import com.jedk1.jedcore.ability.chiblocking.Backstab;
import com.jedk1.jedcore.ability.firebending.FirePunch;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.ability.IceAbility;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.EventPriority;
import org.bukkit.entity.Entity;
import com.jedk1.jedcore.ability.earthbending.MudSurge;
import org.bukkit.event.entity.EntityDamageEvent;
import com.jedk1.jedcore.ability.earthbending.LavaDisc;
import org.bukkit.event.block.BlockFromToEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.jedk1.jedcore.ability.earthbending.combo.MagmaBlast;
import com.projectkorra.projectkorra.earthbending.lava.LavaFlow;
import com.projectkorra.projectkorra.event.AbilityStartEvent;
import com.jedk1.jedcore.JedCore;
import org.bukkit.event.Listener;

public class JCListener implements Listener
{
    JedCore plugin;
    
    public JCListener(final JedCore plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler
    public void onAbilityStart(final AbilityStartEvent event) {
        if (event.isCancelled()) {
            return;
        }
        if (event.getAbility() instanceof LavaFlow) {
            final Player player = event.getAbility().getPlayer();
            final MagmaBlast mb = (MagmaBlast)CoreAbility.getAbility(player, (Class)MagmaBlast.class);
            if (mb != null && (mb.hasBlocks() || mb.shouldBlockLavaFlow())) {
                event.setCancelled(true);
                final LavaFlow flow = (LavaFlow)event.getAbility();
                flow.getBendingPlayer().removeCooldown((CoreAbility)flow);
            }
        }
    }
    
    @EventHandler
    public void onFlow(final BlockFromToEvent event) {
        if (!LavaDisc.canFlowFrom(event.getBlock())) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.LOW)
    public void onPlayerFallDamage(final EntityDamageEvent event) {
        if (!event.isCancelled() && event.getCause() == EntityDamageEvent.DamageCause.FALL) {
            final Entity entity = event.getEntity();
            if (entity instanceof final Player player) {
                if (MudSurge.onFallDamage(player)) {
                    event.setCancelled(true);
                }
            }
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL)
    public void onEntityDamage(final EntityDamageEvent event) {
        if (event.getCause().equals((Object)EntityDamageEvent.DamageCause.SUFFOCATION)) {
            final Entity entity2 = event.getEntity();
            if (entity2 instanceof final LivingEntity entity) {
                final Block block = entity.getEyeLocation().getBlock();
                if (TempBlockManager.isTempBlock(block) && IceAbility.isIce(block)) {
                    event.setCancelled(true);
                }
            }
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL)
    public void onEntityDamageByEntity(final EntityDamageByEntityEvent event) {
        if (event.getDamager() instanceof Player && event.getEntity() instanceof LivingEntity) {
            if (FirePunch.punch((Player)event.getDamager(), (LivingEntity)event.getEntity())) {
                event.setCancelled(true);
                return;
            }
            if (Backstab.punch((Player)event.getDamager(), (LivingEntity)event.getEntity())) {
                event.setDamage(Backstab.getDamage(event.getDamager().getWorld()));
                return;
            }
            if (IceClaws.freezeEntity((Player)event.getDamager(), (LivingEntity)event.getEntity())) {
                event.setCancelled(true);
                return;
            }
        }
        final Entity damager = event.getDamager();
        if (damager instanceof final Arrow arrow) {
            if (event.getEntity() instanceof final LivingEntity livingEntity) {
                if (arrow.hasMetadata("daggerthrow") && arrow.getShooter() instanceof Player) {
                    DaggerThrow.damageEntityFromArrow((Player)arrow.getShooter(), livingEntity, arrow);
                    event.setDamage(0.0);
                    event.setCancelled(true);
                }
                if (arrow.hasMetadata("metalhook")) {
                    arrow.remove();
                    event.setDamage(0.0);
                    event.setCancelled(true);
                }
            }
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL)
    public void EntityChangeBlockEvent(final EntityChangeBlockEvent event) {
        final Entity entity = event.getEntity();
        if (entity instanceof final FallingBlock fb) {
            final TempFallingBlock tfb = TempFallingBlock.get(fb);
            if (tfb != null) {
                if (tfb.getAbility() instanceof ESEarth) {
                    ESEarth.explodeEarth(tfb);
                }
                if (tfb.getAbility() instanceof MagmaBlast) {
                    MagmaBlast.blast(tfb);
                }
                tfb.remove();
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL)
    public void onBlockBreak(final BlockBreakEvent event) {
        MetalFragments.remove(event.getPlayer(), event.getBlock());
    }
    
    @EventHandler(priority = EventPriority.NORMAL)
    public void onEntityExplode(final EntityExplodeEvent event) {
        if (IceWall.checkExplosions(event.getLocation(), event.getEntity())) {
            event.blockList().clear();
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL)
    public void onCollisionWithEntity(final HorizontalVelocityChangeEvent event) {
        if (event.getEntity().getWorld() != event.getInstigator().getWorld()) {
            return;
        }
        IceWall.collisionDamage(event.getEntity(), event.getDistanceTraveled(), event.getDifference(), event.getInstigator());
    }
    
    @EventHandler(priority = EventPriority.NORMAL)
    public void onPlayerSprint(final PlayerToggleSprintEvent event) {
        if (!event.isSprinting()) {
            return;
        }
        if (CoreAbility.hasAbility(event.getPlayer(), (Class)EarthSurf.class)) {
            event.setCancelled(true);
            return;
        }
        if (CoreAbility.hasAbility(event.getPlayer(), (Class)FireSki.class)) {
            event.setCancelled(true);
            return;
        }
        MetalShred.startShred(event.getPlayer());
    }
    
    @EventHandler(priority = EventPriority.NORMAL)
    public void projectKorraReload(final BendingReloadEvent event) {
        final CommandSender sender = event.getSender();
        ProjectKorra.getCollisionManager().stopCollisionDetection();
        new BukkitRunnable() {
            public void run() {
                JCMethods.reload();
                sender.sendMessage(String.valueOf(ChatColor.DARK_AQUA) + "JedCore config reloaded.");
            }
        }.runTaskLater((Plugin)JedCore.plugin, 1L);
    }
    
    @EventHandler(priority = EventPriority.NORMAL)
    public void onChat(final AsyncPlayerChatEvent event) {
        final Player player = event.getPlayer();
        final String msg = event.getMessage();
        if (msg.toLowerCase().contains("bring fire and light together as one and allow the breath of color")) {
            FireBreath.toggleRainbowBreath(player, true);
            event.setCancelled(true);
        }
        if (msg.toLowerCase().contains("split the bond of fire and light and set the color free")) {
            FireBreath.toggleRainbowBreath(player, false);
            event.setCancelled(true);
        }
    }
}

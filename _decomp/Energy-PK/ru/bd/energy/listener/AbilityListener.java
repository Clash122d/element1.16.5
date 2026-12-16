// 
// Decompiled by Procyon v0.6.0
// 

package ru.bd.energy.listener;

import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.event.entity.EntityRegainHealthEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.entity.EntityShootBowEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import ru.bd.energy.ability.energyfists.EnergyFists;
import ru.bd.energy.ability.energytp.EnergyTp;
import ru.bd.energy.ability.energystate.EnergyState;
import ru.bd.energy.ability.energysphere.EnergySphere;
import ru.bd.energy.ability.powerfulsplash.PowerfulSplash;
import ru.bd.energy.ability.powervines.PowerVines;
import ru.bd.energy.ability.energyhole.EnergyHole;
import ru.bd.energy.ability.energydash.EnergyDash;
import org.bukkit.event.player.PlayerToggleSneakEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import ru.bd.energy.ability.escape.Escape;
import ru.bd.energy.ability.energyrage.EnergyRage;
import com.projectkorra.projectkorra.ability.CoreAbility;
import ru.bd.energy.ability.energyblast.EnergyBlast;
import com.projectkorra.projectkorra.BendingPlayer;
import com.projectkorra.projectkorra.PKListener;
import com.projectkorra.projectkorra.event.PlayerSwingEvent;
import org.bukkit.event.Listener;

public class AbilityListener implements Listener
{
    @EventHandler
    public void onSwing(final PlayerSwingEvent event) {
        final Player player = event.getPlayer();
        if (PKListener.getRightClickInteract().contains(player.getUniqueId())) {
            return;
        }
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer == null) {
            return;
        }
        if (bPlayer.getBoundAbilityName().equalsIgnoreCase(null)) {
            return;
        }
        final String abilityName = bPlayer.getBoundAbilityName();
        if (abilityName.equalsIgnoreCase("EnergyBlast")) {
            if (CoreAbility.hasAbility(player, (Class)EnergyBlast.class)) {
                ((EnergyBlast)CoreAbility.getAbility(player, (Class)EnergyBlast.class)).onClick();
            }
            else {
                new EnergyBlast(player);
            }
        }
        if (abilityName.equalsIgnoreCase("EnergyRage")) {
            new EnergyRage(player);
        }
        if (abilityName.equalsIgnoreCase("Escape")) {
            new Escape(player);
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onShift(final PlayerToggleSneakEvent event) {
        final Player player = event.getPlayer();
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer == null) {
            return;
        }
        if (bPlayer.getBoundAbilityName().equalsIgnoreCase(null)) {
            return;
        }
        final String abilityName = bPlayer.getBoundAbilityName();
        if (abilityName.equalsIgnoreCase("EnergyDash")) {
            if (!player.isOnGround()) {
                return;
            }
            new EnergyDash(player);
        }
        if (abilityName.equalsIgnoreCase("EnergyHole")) {
            new EnergyHole(player);
        }
        if (abilityName.equalsIgnoreCase("PowerVines") && player.isOnGround()) {
            new PowerVines(player);
        }
        if (abilityName.equalsIgnoreCase("PowerfulSplash")) {
            new PowerfulSplash(player);
        }
        if (abilityName.equalsIgnoreCase("EnergySphere")) {
            new EnergySphere(player);
        }
        if (abilityName.equalsIgnoreCase("EnergyState")) {
            new EnergyState(player);
        }
        if (abilityName.equalsIgnoreCase("EnergyTp")) {
            new EnergyTp(player);
        }
        if (abilityName.equalsIgnoreCase("EnergyFists")) {
            new EnergyFists(player);
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onEntityDamageByEntityEvent(final EntityDamageByEntityEvent e) {
        Player damager = null;
        if (e.getDamager() instanceof final Player player) {
            damager = player;
        }
        if (damager == null) {
            return;
        }
        if (damager.hasMetadata("NPC")) {
            return;
        }
        if (damager.isDead()) {
            return;
        }
        final EnergyFists energyFists = (EnergyFists)CoreAbility.getAbility(damager, (Class)EnergyFists.class);
        if (energyFists == null) {
            return;
        }
        energyFists.handleDamage((EntityDamageEvent)e);
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onEntityShootBowEvent(final EntityShootBowEvent e) {
        final LivingEntity entity = e.getEntity();
        if (entity instanceof final Player pl) {
            final boolean canUse = EnergyDash.canUseBow(pl);
            if (!canUse) {
                e.setCancelled(true);
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGH)
    public void onEntityDamageEvent(final EntityDamageEvent e) {
        final Entity entity = e.getEntity();
        if (entity instanceof final Player player) {
            final Escape escape = (Escape)CoreAbility.getAbility(player, (Class)Escape.class);
            if (escape != null) {
                e.setCancelled(true);
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
    public void onEntityRegainHealthEvent(final EntityRegainHealthEvent e) {
        final Entity entity = e.getEntity();
        if (!(entity instanceof Player)) {
            return;
        }
        final Player player = (Player)entity;
        final BendingPlayer bendingPlayer = BendingPlayer.getBendingPlayer(player.getUniqueId());
        if (bendingPlayer == null) {
            return;
        }
        if (bendingPlayer.isOnCooldown((Ability)CoreAbility.getAbility((Class)Escape.class))) {
            final double health = player.getHealth();
            final double newHealth = health + e.getAmount();
            if (newHealth >= 2.0) {
                e.setAmount(2.0 - health);
            }
        }
    }
}

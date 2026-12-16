// 
// Decompiled by Procyon v0.6.0
// 

package me.yujiro.dragon.listeners;

import org.bukkit.entity.Entity;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityToggleGlideEvent;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerToggleSneakEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import me.yujiro.dragon.abilities.DragonsBolt;
import me.yujiro.dragon.abilities.DragonsScales;
import me.yujiro.dragon.abilities.DragonsComet;
import me.yujiro.dragon.abilities.DragonsBreath;
import com.projectkorra.projectkorra.ability.CoreAbility;
import me.yujiro.dragon.abilities.DragonsJet;
import com.projectkorra.projectkorra.BendingPlayer;
import com.projectkorra.projectkorra.event.PlayerSwingEvent;
import org.bukkit.event.Listener;

public class AbilityListener implements Listener
{
    @EventHandler
    public void onSwing(final PlayerSwingEvent event) {
        final Player player = event.getPlayer();
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (event.isCancelled() || bPlayer == null) {
            return;
        }
        if (bPlayer.getBoundAbilityName().equalsIgnoreCase(null)) {
            return;
        }
        if (bPlayer.getBoundAbilityName().equalsIgnoreCase("DragonsJet")) {
            if (!CoreAbility.hasAbility(player, (Class)DragonsJet.class)) {
                new DragonsJet(player);
            }
            else {
                ((DragonsJet)CoreAbility.getAbility(player, (Class)DragonsJet.class)).onLeftClick();
            }
        }
        else if (bPlayer.getBoundAbilityName().equalsIgnoreCase("DragonsBreath")) {
            if (CoreAbility.hasAbility(player, (Class)DragonsBreath.class)) {
                ((DragonsBreath)CoreAbility.getAbility(player, (Class)DragonsBreath.class)).onClick();
            }
        }
        else if (bPlayer.getBoundAbilityName().equalsIgnoreCase("DragonsComet")) {
            if (CoreAbility.hasAbility(player, (Class)DragonsComet.class)) {
                ((DragonsComet)CoreAbility.getAbility(player, (Class)DragonsComet.class)).onClick();
            }
        }
        else if (bPlayer.getBoundAbilityName().equalsIgnoreCase("DragonsScales")) {
            if (CoreAbility.hasAbility(player, (Class)DragonsScales.class)) {
                ((DragonsScales)CoreAbility.getAbility(player, (Class)DragonsScales.class)).onClick();
            }
            else {
                new DragonsScales(player);
            }
        }
        else if (bPlayer.getBoundAbilityName().equalsIgnoreCase("DragonsBolt")) {
            new DragonsBolt(player);
        }
    }
    
    @EventHandler
    public void onShift(final PlayerToggleSneakEvent event) {
        final Player player = event.getPlayer();
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (event.isCancelled() || bPlayer == null) {
            return;
        }
        if (bPlayer.getBoundAbilityName().equalsIgnoreCase(null)) {
            return;
        }
        if (bPlayer.getBoundAbilityName().equalsIgnoreCase("DragonsBreath")) {
            new DragonsBreath(player);
        }
        else if (bPlayer.getBoundAbilityName().equalsIgnoreCase("DragonsComet")) {
            new DragonsComet(player);
        }
        else if (bPlayer.getBoundAbilityName().equalsIgnoreCase("DragonsScales") && CoreAbility.hasAbility(player, (Class)DragonsScales.class)) {
            ((DragonsScales)CoreAbility.getAbility(player, (Class)DragonsScales.class)).onShift();
        }
    }
    
    @EventHandler
    public void onRightClick(final PlayerInteractEvent event) {
        final Player player = event.getPlayer();
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (event.isCancelled() || bPlayer == null) {
            return;
        }
        if (bPlayer.getBoundAbilityName().equalsIgnoreCase(null)) {
            return;
        }
        if (event.getAction().equals((Object)Action.RIGHT_CLICK_BLOCK) && bPlayer.getBoundAbilityName().equalsIgnoreCase("DragonsJet") && CoreAbility.hasAbility(player, (Class)DragonsJet.class)) {
            ((DragonsJet)CoreAbility.getAbility(player, (Class)DragonsJet.class)).onRightClick();
        }
    }
    
    @EventHandler
    public void onGlide(final EntityToggleGlideEvent event) {
        final Player player = (Player)event.getEntity();
        if (CoreAbility.hasAbility(player, (Class)DragonsJet.class)) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler
    public void onGlideIntoWall(final EntityDamageEvent event) {
        final Entity entity = event.getEntity();
        if (!(entity instanceof Player)) {
            return;
        }
        final Player player = (Player)entity;
        if (!event.getCause().equals((Object)EntityDamageEvent.DamageCause.FLY_INTO_WALL)) {
            return;
        }
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (event.isCancelled() || bPlayer == null) {
            return;
        }
        if (CoreAbility.hasAbility(player, (Class)DragonsJet.class)) {
            event.setCancelled(true);
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package me.zeph.vulcan.listener;

import org.bukkit.block.BlockState;
import org.bukkit.Material;
import org.bukkit.event.block.BlockFromToEvent;
import org.bukkit.entity.FallingBlock;
import org.bukkit.event.entity.EntityChangeBlockEvent;
import java.util.Iterator;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.event.entity.EntityCombustEvent;
import org.bukkit.entity.Entity;
import org.bukkit.event.entity.EntityDamageEvent;
import me.zeph.vulcan.abilities.IgneousShift;
import org.bukkit.event.player.PlayerToggleSneakEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import me.zeph.vulcan.abilities.LavaPool;
import me.zeph.vulcan.abilities.Erupt;
import me.zeph.vulcan.abilities.LavaLine;
import me.zeph.vulcan.abilities.LavaTendril;
import com.projectkorra.projectkorra.ability.CoreAbility;
import me.zeph.vulcan.abilities.LavaStream;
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
        if (bPlayer.getBoundAbilityName().equalsIgnoreCase("LavaStream")) {
            final LavaStream lavaStream = (LavaStream)CoreAbility.getAbility(player, (Class)LavaStream.class);
            if (lavaStream != null) {
                lavaStream.onClick();
            }
        }
        else if (bPlayer.getBoundAbilityName().equalsIgnoreCase("LavaTendril")) {
            final LavaTendril lavaTendril = (LavaTendril)CoreAbility.getAbility(player, (Class)LavaTendril.class);
            if (lavaTendril != null) {
                lavaTendril.shootTendril();
            }
        }
        else if (bPlayer.getBoundAbilityName().equalsIgnoreCase("LavaLine")) {
            final LavaLine lavaLine = (LavaLine)CoreAbility.getAbility(player, (Class)LavaLine.class);
            if (lavaLine != null) {
                lavaLine.onClick();
            }
        }
        else if (bPlayer.getBoundAbilityName().equalsIgnoreCase("Erupt")) {
            final Erupt erupt = (Erupt)CoreAbility.getAbility(player, (Class)Erupt.class);
            if (erupt != null) {
                erupt.onClick();
            }
        }
        else if (bPlayer.getBoundAbilityName().equalsIgnoreCase("IgneousShift")) {
            new LavaPool(player);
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
        if (bPlayer.getBoundAbilityName().equalsIgnoreCase("Erupt")) {
            new Erupt(player);
        }
        else if (bPlayer.getBoundAbilityName().equalsIgnoreCase("IgneousShift")) {
            new IgneousShift(player);
        }
        else if (bPlayer.getBoundAbilityName().equalsIgnoreCase("LavaLine")) {
            new LavaLine(player);
        }
        else if (bPlayer.getBoundAbilityName().equalsIgnoreCase("LavaStream")) {
            new LavaStream(player);
        }
        else if (bPlayer.getBoundAbilityName().equalsIgnoreCase("LavaTendril")) {
            final LavaTendril lavaTendril = (LavaTendril)CoreAbility.getAbility(player, (Class)LavaTendril.class);
            if (lavaTendril == null) {
                new LavaTendril(player);
            }
            else {
                lavaTendril.getSource();
            }
        }
    }
    
    @EventHandler
    public void magmaWalk(final EntityDamageEvent event) {
        final Entity entity = event.getEntity();
        if (!(entity instanceof Player)) {
            return;
        }
        final Player player = (Player)entity;
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (event.isCancelled() || bPlayer == null) {
            return;
        }
        if (bPlayer.getBoundAbilityName().equalsIgnoreCase(null)) {
            return;
        }
        if (bPlayer.getBoundAbilityName().equalsIgnoreCase("IgneousShift") && (event.getCause().equals((Object)EntityDamageEvent.DamageCause.FIRE_TICK) || event.getCause().equals((Object)EntityDamageEvent.DamageCause.HOT_FLOOR) || event.getCause().equals((Object)EntityDamageEvent.DamageCause.LAVA))) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler
    public void stopLavaBurn(final EntityCombustEvent event) {
        final Entity entity = event.getEntity();
        if (entity instanceof final Player player) {
            for (final Block b : GeneralMethods.getBlocksAroundPoint(player.getLocation(), 2.0)) {
                if (b.hasMetadata("Lava")) {
                    event.setCancelled(true);
                }
            }
        }
    }
    
    @EventHandler
    public void onEntityChangeBlock(final EntityChangeBlockEvent event) {
        final Entity e = event.getEntity();
        if (e instanceof final FallingBlock fb) {
            if (fb.hasMetadata("MagmaMelt") || fb.hasMetadata("Erupt") || fb.hasMetadata("LavaLine")) {
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler
    public void onSpread(final BlockFromToEvent event) {
        final Material type = event.getBlock().getType();
        if (event.getBlock().hasMetadata("Lava") && type == Material.LAVA) {
            final BlockState state = event.getBlock().getState();
            if (state.getData().getData() != 1) {
                event.setCancelled(true);
            }
        }
    }
}

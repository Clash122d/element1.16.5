// 
// Decompiled by Procyon v0.6.0
// 

package me.xnuminousx.spirits.listeners;

import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import me.xnuminousx.spirits.ability.spirit.combo.Fuse;
import com.projectkorra.projectkorra.ability.CoreAbility;
import me.xnuminousx.spirits.ability.spirit.combo.Phase;
import org.bukkit.event.player.PlayerTeleportEvent;
import me.xnuminousx.spirits.ability.light.Orb;
import me.xnuminousx.spirits.ability.spirit.Vanish;
import me.xnuminousx.spirits.ability.water.Purify;
import me.xnuminousx.spirits.ability.water.Corrupt;
import me.xnuminousx.spirits.ability.spirit.Soar;
import me.xnuminousx.spirits.ability.dark.Intoxicate;
import me.xnuminousx.spirits.ability.light.Alleviate;
import me.xnuminousx.spirits.ability.spirit.Possess;
import org.bukkit.event.player.PlayerToggleSneakEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import me.xnuminousx.spirits.ability.dark.Strike;
import me.xnuminousx.spirits.ability.light.Shelter;
import me.xnuminousx.spirits.ability.dark.Shackle;
import me.xnuminousx.spirits.ability.spirit.Dash;
import com.projectkorra.projectkorra.BendingPlayer;
import com.projectkorra.projectkorra.event.PlayerSwingEvent;
import org.bukkit.event.Listener;

public class AbilityListener implements Listener
{
    private boolean isPossessing;
    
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
        if (bPlayer.getBoundAbilityName().equalsIgnoreCase("Agility")) {
            new Dash(player);
        }
        else if (bPlayer.getBoundAbilityName().equalsIgnoreCase("Shackle")) {
            new Shackle(player);
        }
        else if (bPlayer.getBoundAbilityName().equalsIgnoreCase("Shelter")) {
            new Shelter(player, Shelter.ShelterType.CLICK);
        }
        else if (bPlayer.getBoundAbilityName().equalsIgnoreCase("Strike")) {
            new Strike(player);
        }
    }
    
    @EventHandler
    public void onSneak(final PlayerToggleSneakEvent event) {
        final Player player = event.getPlayer();
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (event.isCancelled() || bPlayer == null) {
            return;
        }
        if (bPlayer.getBoundAbilityName().equalsIgnoreCase(null)) {
            return;
        }
        if (bPlayer.getBoundAbilityName().equalsIgnoreCase("Possess")) {
            if (!event.isSneaking()) {
                this.isPossessing = false;
                return;
            }
            new Possess(player);
            this.isPossessing = true;
        }
        else if (bPlayer.getBoundAbilityName().equalsIgnoreCase("Alleviate")) {
            new Alleviate(player);
        }
        else if (bPlayer.getBoundAbilityName().equalsIgnoreCase("Intoxicate")) {
            new Intoxicate(player);
        }
        else if (bPlayer.getBoundAbilityName().equalsIgnoreCase("Agility")) {
            new Soar(player);
        }
        else if (bPlayer.getBoundAbilityName().equalsIgnoreCase("Corrupt")) {
            new Corrupt(player);
        }
        else if (bPlayer.getBoundAbilityName().equalsIgnoreCase("Purify")) {
            new Purify(player);
        }
        else if (bPlayer.getBoundAbilityName().equalsIgnoreCase("Shelter")) {
            new Shelter(player, Shelter.ShelterType.SHIFT);
        }
        else if (bPlayer.getBoundAbilityName().equalsIgnoreCase("Vanish")) {
            new Vanish(player);
        }
        else if (bPlayer.getBoundAbilityName().equalsIgnoreCase("Orb")) {
            new Orb(player);
        }
    }
    
    @EventHandler
    public void onTeleport(final PlayerTeleportEvent event) {
        final Player player = event.getPlayer();
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (event.isCancelled() || bPlayer == null) {
            return;
        }
        if (bPlayer.getBoundAbilityName().equalsIgnoreCase(null)) {
            return;
        }
        if (event.getCause() != PlayerTeleportEvent.TeleportCause.SPECTATE) {
            return;
        }
        final Phase phase = (Phase)CoreAbility.getAbility(player, (Class)Phase.class);
        if (phase != null) {
            event.setCancelled(true);
            return;
        }
        final Fuse fuse = (Fuse)CoreAbility.getAbility(player, (Class)Fuse.class);
        if (fuse != null) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler
    public void onEntityDamage(final EntityDamageByEntityEvent event) {
        if (event.getDamager() instanceof final Player player) {
            final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
            final String boundAbility = bPlayer.getBoundAbilityName();
            if (boundAbility.equalsIgnoreCase("Possess") && this.isPossessing && event.getCause() == EntityDamageEvent.DamageCause.CONTACT) {
                event.setCancelled(true);
            }
        }
    }
}

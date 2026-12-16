// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementstatsfortop.listeners;

import lombok.Generated;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.event.AbilityStartEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Entity;
import ru.elementcraft.elementstatsfortop.StatsType;
import org.bukkit.entity.Projectile;
import org.bukkit.entity.AreaEffectCloud;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import ru.elementcraft.elementstatsfortop.managers.ConfigManager;
import ru.elementcraft.elementstatsfortop.managers.StatisticsManager;
import org.bukkit.event.Listener;

public class PlayerListener implements Listener
{
    private final StatisticsManager statisticsManager;
    private final ConfigManager configManager;
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onEntityDamageByEntityEvent(final EntityDamageByEntityEvent e) {
        if (e.isCancelled()) {
            return;
        }
        Player player = null;
        if (e.getEntity() instanceof final Player player2) {
            player = player2;
        }
        if (player == null) {
            return;
        }
        if (!player.isOnline()) {
            return;
        }
        if (player.isDead()) {
            return;
        }
        if (player.hasMetadata("NPC")) {
            return;
        }
        Player damager = null;
        if (e.getDamager() instanceof final Player player5) {
            damager = player5;
        }
        else {
            final Entity damager2 = e.getDamager();
            if (damager2 instanceof final AreaEffectCloud afc) {
                if (afc.getSource() instanceof final Player player3) {
                    damager = player3;
                }
            }
            else {
                final Entity damager3 = e.getDamager();
                if (damager3 instanceof final Projectile proj) {
                    if (proj.getShooter() instanceof final Player player4) {
                        damager = player4;
                    }
                }
            }
        }
        if (damager == null) {
            return;
        }
        if (!damager.isOnline()) {
            return;
        }
        if (damager.hasMetadata("NPC")) {
            return;
        }
        if (damager.isDead()) {
            return;
        }
        if (player == damager) {
            return;
        }
        if (e.getFinalDamage() <= 0.0) {
            return;
        }
        if (e.getFinalDamage() < player.getHealth()) {
            return;
        }
        this.statisticsManager.incrementStatistics(StatsType.KILLS, damager.getName(), player.getName());
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onAbilityStartEvent(final AbilityStartEvent e) {
        final Ability ability = e.getAbility();
        if (e.isPassive()) {
            return;
        }
        if (this.configManager.getIgnoredAbilities().contains(ability.getName())) {
            return;
        }
        if (e.getAbility().getCooldown() < 2000L) {
            return;
        }
        this.statisticsManager.incrementStatistics(StatsType.ABILITY_USAGES, e.getAbility().getPlayer().getName(), e.getAbility().getName());
    }
    
    @Generated
    public PlayerListener(final StatisticsManager statisticsManager, final ConfigManager configManager) {
        this.statisticsManager = statisticsManager;
        this.configManager = configManager;
    }
}

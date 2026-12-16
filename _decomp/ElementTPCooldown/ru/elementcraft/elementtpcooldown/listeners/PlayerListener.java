// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtpcooldown.listeners;

import lombok.Generated;
import me.realized.duels.api.event.spectate.SpectateStartEvent;
import me.realized.duels.api.event.request.RequestAcceptEvent;
import org.bukkit.event.EventHandler;
import ru.elementcraft.elementtpcooldown.model.PlayerData;
import org.bukkit.entity.Entity;
import org.bukkit.ChatColor;
import ru.elementcraft.elementtpcooldown.utils.WorldGuardUtils;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import ru.elementcraft.elementtpcooldown.ElementTPCooldown;
import ru.elementcraft.elementtpcooldown.model.CooldownLogic;
import org.bukkit.event.Listener;

public class PlayerListener implements Listener
{
    private final CooldownLogic cooldownLogic;
    private final ElementTPCooldown plugin;
    
    @EventHandler(ignoreCancelled = true)
    public void onEntityDamageByEntity(final EntityDamageByEntityEvent event) {
        final Entity entity = event.getEntity();
        if (!(entity instanceof Player)) {
            return;
        }
        final Player player = (Player)entity;
        final Entity damager = event.getDamager();
        if (!(damager instanceof Player)) {
            return;
        }
        final Player attacker = (Player)damager;
        final boolean isPvPAllowed = WorldGuardUtils.isPvpAllowed(player) && WorldGuardUtils.isPvpAllowed(attacker);
        if (!isPvPAllowed) {
            return;
        }
        final PlayerData playerData = this.cooldownLogic.getOrCreatePlayerData(player.getUniqueId());
        if (playerData.isOnCooldown()) {
            this.cooldownLogic.cancelAllCommands(player);
            player.sendMessage(ChatColor.translateAlternateColorCodes('&', this.plugin.getConfig().getString("messages.on-damage")));
        }
        final PlayerData attackerData = this.cooldownLogic.getOrCreatePlayerData(attacker.getUniqueId());
        if (attackerData.isOnCooldown()) {
            this.cooldownLogic.cancelAllCommands(attacker);
            attacker.sendMessage(ChatColor.translateAlternateColorCodes('&', this.plugin.getConfig().getString("messages.you-damager")));
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onRequestAcceptEvent(final RequestAcceptEvent event) {
        final Player source = event.getSource();
        final PlayerData sourceData = this.cooldownLogic.getOrCreatePlayerData(source.getUniqueId());
        if (sourceData.isOnCooldown()) {
            this.cooldownLogic.cancelAllCommands(source);
        }
        final Player target = event.getTarget();
        final PlayerData targetData = this.cooldownLogic.getOrCreatePlayerData(target.getUniqueId());
        if (targetData.isOnCooldown()) {
            this.cooldownLogic.cancelAllCommands(target);
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onSpectateStartEvent(final SpectateStartEvent event) {
        final Player source = event.getSource();
        final PlayerData sourceData = this.cooldownLogic.getOrCreatePlayerData(source.getUniqueId());
        if (sourceData.isOnCooldown()) {
            this.cooldownLogic.cancelAllCommands(source);
        }
    }
    
    @Generated
    public PlayerListener(final CooldownLogic cooldownLogic, final ElementTPCooldown plugin) {
        this.cooldownLogic = cooldownLogic;
        this.plugin = plugin;
    }
}

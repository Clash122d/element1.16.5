// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager.event;

import org.bukkit.projectiles.ProjectileSource;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.HumanEntity;
import fr.k0bus.creativemanager_libs.k0buscore.K0busCore;
import fr.k0bus.creativemanager.settings.Protections;
import fr.k0bus.creativemanager.CreativeManager;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.Listener;

public class PlayerHitEvent implements Listener
{
    private final boolean enableProjectile;
    
    public PlayerHitEvent(final boolean enableProjectile) {
        this.enableProjectile = enableProjectile;
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onEntityHit(final EntityDamageByEntityEvent e) {
        if (e.getDamager() instanceof Player) {
            final Player attacker = (Player)e.getDamager();
            if (attacker.getGameMode().equals((Object)GameMode.CREATIVE)) {
                if (e.getEntity() instanceof Player) {
                    if (!attacker.hasPermission("creativemanager.bypass.pvp") && CreativeManager.getSettings().getProtection(Protections.PVP)) {
                        if (CreativeManager.getSettings().getBoolean("send-player-messages")) {
                            K0busCore.sendMessage((HumanEntity)attacker, CreativeManager.TAG + CreativeManager.getLang().getString("permission.hit.player"));
                        }
                        e.setCancelled(true);
                    }
                }
                else {
                    if (e.getEntity().getType().equals((Object)EntityType.ARMOR_STAND)) {
                        return;
                    }
                    if (!attacker.hasPermission("creativemanager.bypass.pve") && CreativeManager.getSettings().getProtection(Protections.PVE)) {
                        if (CreativeManager.getSettings().getBoolean("send-player-messages")) {
                            K0busCore.sendMessage((HumanEntity)attacker, CreativeManager.TAG + CreativeManager.getLang().getString("permission.hit.monster"));
                        }
                        e.setCancelled(true);
                    }
                }
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onProjectileHit(final ProjectileHitEvent e) {
        if (!this.enableProjectile) {
            return;
        }
        final ProjectileSource source = e.getEntity().getShooter();
        if (source instanceof Player) {
            final Player attacker = (Player)source;
            if (attacker.getGameMode().equals((Object)GameMode.CREATIVE)) {
                if (e.getHitEntity() instanceof Player) {
                    if (!attacker.hasPermission("creativemanager.bypass.pvp") && CreativeManager.getSettings().getProtection(Protections.PVP)) {
                        if (CreativeManager.getSettings().getBoolean("send-player-messages")) {
                            K0busCore.sendMessage((HumanEntity)attacker, CreativeManager.TAG + CreativeManager.getLang().getString("permission.hit.player"));
                        }
                        e.setCancelled(true);
                    }
                }
                else if (!attacker.hasPermission("creativemanager.bypass.pve") && CreativeManager.getSettings().getProtection(Protections.PVE)) {
                    if (e.getHitEntity() == null) {
                        return;
                    }
                    if (CreativeManager.getSettings().getBoolean("send-player-messages")) {
                        K0busCore.sendMessage((HumanEntity)attacker, CreativeManager.TAG + CreativeManager.getLang().getString("permission.hit.monster"));
                    }
                    e.setCancelled(true);
                }
            }
        }
    }
}

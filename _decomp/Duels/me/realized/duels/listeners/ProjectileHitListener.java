// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.listeners;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.projectiles.ProjectileSource;
import org.bukkit.entity.Entity;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.arena.ArenaManagerImpl;
import me.realized.duels.config.Lang;
import me.realized.duels.config.Config;
import org.bukkit.event.Listener;

public class ProjectileHitListener implements Listener
{
    private final Config config;
    private final Lang lang;
    private final ArenaManagerImpl arenaManager;
    
    public ProjectileHitListener(final DuelsPlugin plugin) {
        this.config = plugin.getConfiguration();
        this.lang = plugin.getLang();
        this.arenaManager = plugin.getArenaManager();
        if (plugin.getConfiguration().isProjectileHitMessageEnabled()) {
            Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)plugin);
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void on(final EntityDamageByEntityEvent event) {
        if (!(event.getEntity() instanceof LivingEntity)) {
            return;
        }
        final Entity damager = event.getDamager();
        if (!(damager instanceof Projectile) || !this.config.getProjectileHitMessageTypes().contains(damager.getType().name())) {
            return;
        }
        final ProjectileSource source = ((Projectile)damager).getShooter();
        if (!(source instanceof Player)) {
            return;
        }
        final Player player = (Player)source;
        if (!this.arenaManager.isInMatch(player)) {
            return;
        }
        final LivingEntity entity = (LivingEntity)event.getEntity();
        final double health = Math.max(Math.ceil(entity.getHealth() - event.getFinalDamage()) * 0.5, 0.0);
        this.lang.sendMessage((CommandSender)player, "DUEL.projectile-hit-message", "name", entity.getName(), "health", health);
    }
}

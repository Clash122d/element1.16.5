// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.listeners;

import java.lang.ref.WeakReference;
import org.bukkit.event.player.PlayerQuitEvent;
import me.realized.duels.api.event.match.MatchStartEvent;
import java.util.Iterator;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.EnderPearl;
import org.bukkit.entity.EntityType;
import org.bukkit.event.entity.ProjectileLaunchEvent;
import java.util.Collection;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.HashMultimap;
import me.realized.duels.DuelsPlugin;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Multimap;
import me.realized.duels.arena.ArenaManagerImpl;
import org.bukkit.event.Listener;

public class EnderpearlListener implements Listener
{
    private static final long PEARL_EXPIRY = 60000L;
    private final ArenaManagerImpl arenaManager;
    private final Multimap<UUID, Pearl> pearls;
    
    public EnderpearlListener(final DuelsPlugin plugin) {
        this.pearls = (Multimap<UUID, Pearl>)HashMultimap.create();
        this.arenaManager = plugin.getArenaManager();
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)plugin);
    }
    
    private void removeExpired(final Player player) {
        final Collection<Pearl> pearls = this.pearls.asMap().get(player.getUniqueId());
        if (pearls == null || pearls.isEmpty()) {
            return;
        }
        final long now = System.currentTimeMillis();
        pearls.removeIf(pearl -> now - pearl.creation > 60000L);
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void on(final ProjectileLaunchEvent event) {
        if (event.getEntityType() != EntityType.ENDER_PEARL) {
            return;
        }
        final EnderPearl enderPearl = (EnderPearl)event.getEntity();
        if (!(enderPearl.getShooter() instanceof Player)) {
            return;
        }
        final Player player = (Player)enderPearl.getShooter();
        if (this.arenaManager.isInMatch(player)) {
            return;
        }
        this.removeExpired(player);
        this.pearls.put((Object)player.getUniqueId(), (Object)new Pearl(enderPearl));
    }
    
    @EventHandler
    public void on(final ProjectileHitEvent event) {
        if (!(event.getEntity() instanceof EnderPearl)) {
            return;
        }
        final EnderPearl enderPearl = (EnderPearl)event.getEntity();
        if (!(enderPearl.getShooter() instanceof Player)) {
            return;
        }
        final Collection<Pearl> pearls = this.pearls.asMap().get(((Player)enderPearl.getShooter()).getUniqueId());
        if (pearls == null || pearls.isEmpty()) {
            return;
        }
        final Iterator<Pearl> iterator = pearls.iterator();
        while (iterator.hasNext()) {
            final Pearl pearl = iterator.next();
            if (enderPearl.equals(pearl.pearl.get())) {
                iterator.remove();
                break;
            }
        }
    }
    
    @EventHandler
    public void on(final MatchStartEvent event) {
        for (final Player player : event.getPlayers()) {
            final Collection<Pearl> pearls = this.pearls.asMap().remove(player.getUniqueId());
            if (pearls != null) {
                if (!pearls.isEmpty()) {
                    pearls.forEach(pearl -> {
                        final EnderPearl enderPearl = pearl.pearl.get();
                        if (enderPearl != null && !enderPearl.isDead()) {
                            enderPearl.remove();
                        }
                        return;
                    });
                }
            }
        }
    }
    
    @EventHandler
    public void on(final PlayerQuitEvent event) {
        this.pearls.asMap().remove(event.getPlayer().getUniqueId());
    }
    
    private static class Pearl
    {
        private final long creation;
        private final WeakReference<EnderPearl> pearl;
        
        public Pearl(final EnderPearl pearl) {
            this.creation = System.currentTimeMillis();
            this.pearl = new WeakReference<EnderPearl>(pearl);
        }
    }
}

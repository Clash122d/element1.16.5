// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.listeners;

import org.bukkit.entity.LivingEntity;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.AreaEffectCloudApplyEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import me.realized.duels.util.compat.CompatUtil;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.spectate.SpectateManagerImpl;
import me.realized.duels.arena.ArenaManagerImpl;

public class LingerPotionListener
{
    private final ArenaManagerImpl arenaManager;
    private final SpectateManagerImpl spectateManager;
    
    public LingerPotionListener(final DuelsPlugin plugin) {
        this.arenaManager = plugin.getArenaManager();
        this.spectateManager = plugin.getSpectateManager();
        if (CompatUtil.isPre1_9()) {
            return;
        }
        Bukkit.getPluginManager().registerEvents((Listener)new Post1_9Listener(), (Plugin)plugin);
    }
    
    public class Post1_9Listener implements Listener
    {
        @EventHandler
        public void on(final AreaEffectCloudApplyEvent event) {
            if (!(event.getEntity().getSource() instanceof Player)) {
                return;
            }
            final Player player = (Player)event.getEntity().getSource();
            if (!LingerPotionListener.this.arenaManager.isInMatch(player)) {
                return;
            }
            event.getAffectedEntities().removeIf(entity -> entity instanceof Player && LingerPotionListener.this.spectateManager.isSpectating((Player)entity));
        }
    }
}

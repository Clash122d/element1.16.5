// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.hooks.permission;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import me.jasperjh.animatedscoreboard.objects.ScoreboardPlayer;
import org.bukkit.entity.Player;
import org.anjocaido.groupmanager.events.GMUserEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import me.jasperjh.animatedscoreboard.AnimatedScoreboard;
import org.bukkit.event.Listener;
import me.jasperjh.animatedscoreboard.hooks.PluginHook;

public class GroupManagerHook extends PluginHook implements Listener
{
    public GroupManagerHook(final AnimatedScoreboard plugin) {
        super(plugin);
    }
    
    @Override
    public String getName() {
        return "GroupManager";
    }
    
    @Override
    public boolean canEnable() {
        return Bukkit.getPluginManager().isPluginEnabled(this.getName());
    }
    
    @Override
    public void enable() {
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)this.plugin);
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onUpdate(final GMUserEvent event) {
        final Player player = event.getUser().getBukkitPlayer();
        if (player == null || !player.isOnline()) {
            return;
        }
        final ScoreboardPlayer scoreboardPlayer = this.plugin.getScoreboardHandler().getPlayer(player);
        if (scoreboardPlayer != null) {
            scoreboardPlayer.recalculateScoreboard(player.getWorld());
        }
    }
}

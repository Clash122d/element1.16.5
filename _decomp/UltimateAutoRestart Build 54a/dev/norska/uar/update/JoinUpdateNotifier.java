// 
// Decompiled by Procyon v0.6.0
// 

package dev.norska.uar.update;

import org.bukkit.event.EventHandler;
import org.bukkit.plugin.Plugin;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.event.player.PlayerJoinEvent;
import dev.norska.uar.UltimateAutoRestart;
import org.bukkit.event.Listener;

public class JoinUpdateNotifier implements Listener
{
    private final UltimateAutoRestart main;
    
    public JoinUpdateNotifier(final UltimateAutoRestart main) {
        this.main = main;
    }
    
    @EventHandler
    public void onJoin(final PlayerJoinEvent e) {
        if (!this.main.getNHandler().getUpdateHandler().getNotifyForUpdates()) {
            return;
        }
        final Player p = e.getPlayer();
        if (p.isOp() && this.main.getNHandler().getUpdateHandler().getUpdateAvailable()) {
            new BukkitRunnable() {
                public void run() {
                    JoinUpdateNotifier.this.main.getNHandler().getUpdateHandler().sendUpdateMessage(JoinUpdateNotifier.this.main, (CommandSender)p, true);
                }
            }.runTaskLater((Plugin)this.main, 60L);
        }
    }
}

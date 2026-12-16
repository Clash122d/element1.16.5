// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.BossBar;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import net.Zrips.CMILib.Version.Schedulers.CMIScheduler;
import org.bukkit.event.player.PlayerJoinEvent;
import net.Zrips.CMILib.CMILib;
import org.bukkit.event.Listener;

public class BossBarListener implements Listener
{
    private CMILib plugin;
    
    public BossBarListener(final CMILib plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onPlayerJoinBossBar(final PlayerJoinEvent event) {
        final Player player = event.getPlayer();
        CMIScheduler.get().runTaskLater(new Runnable() {
            @Override
            public void run() {
                BossBarListener.this.plugin.getBossBarManager().updateGlobalBars(player);
            }
        }, 5L);
    }
}

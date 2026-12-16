// 
// Decompiled by Procyon v0.6.0
// 

package pk.ajneb97.managers;

import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import pk.ajneb97.PlayerKits;

public class PlayerDataSaveTask
{
    private PlayerKits plugin;
    private boolean stop;
    
    public PlayerDataSaveTask(final PlayerKits plugin) {
        this.plugin = plugin;
        this.stop = false;
    }
    
    public void end() {
        this.stop = true;
    }
    
    public void start() {
        final int timeSeconds = this.plugin.getConfig().getInt("Config.player_data_save_time");
        new BukkitRunnable() {
            public void run() {
                if (PlayerDataSaveTask.this.stop) {
                    this.cancel();
                }
                else {
                    PlayerDataSaveTask.this.execute();
                }
            }
        }.runTaskTimerAsynchronously((Plugin)this.plugin, 0L, 20L * timeSeconds);
    }
    
    public void execute() {
        this.plugin.getJugadorManager().guardarJugadores();
    }
}

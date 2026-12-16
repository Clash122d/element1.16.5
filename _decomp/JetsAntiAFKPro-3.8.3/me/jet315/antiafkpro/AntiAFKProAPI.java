// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro;

import java.util.Iterator;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import me.jet315.antiafkpro.manager.AFKPlayer;
import java.util.HashMap;
import me.jet315.antiafkpro.database.DataController;
import me.jet315.antiafkpro.manager.PlayerController;

public class AntiAFKProAPI
{
    private PlayerController playerController;
    private DataController dataController;
    private HashMap<Integer, AFKPlayer> top100;
    
    public AntiAFKProAPI(final PlayerController playerController, final DataController dataController) {
        this.top100 = new HashMap<Integer, AFKPlayer>();
        this.playerController = playerController;
        this.dataController = dataController;
    }
    
    public AFKPlayer getAFKPlayer(final Player player) {
        if (player == null || !player.isOnline()) {
            return null;
        }
        return this.playerController.getAFKPlayer(player);
    }
    
    public HashMap<Integer, AFKPlayer> getTop100() {
        return this.top100;
    }
    
    public void refreshTop100AFKPlayers() {
        this.top100.clear();
        Bukkit.getScheduler().runTaskAsynchronously(Bukkit.getPluginManager().getPlugin("JetsAntiAFKPro"), (Runnable)new Runnable() {
            int c = 1;
            
            @Override
            public void run() {
                if (AntiAFKProAPI.this.dataController == null) {
                    return;
                }
                final Iterator<AFKPlayer> iterator = AntiAFKProAPI.this.dataController.getDatabase().getTop100PlayTimes().iterator();
                while (iterator.hasNext()) {
                    AntiAFKProAPI.this.top100.put(this.c, iterator.next());
                    ++this.c;
                }
            }
        });
    }
}

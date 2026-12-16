// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.managers;

import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerJoinEvent;
import net.diecode.killermoney.objects.KMPlayer;
import java.util.UUID;
import java.util.HashMap;
import org.bukkit.event.Listener;

public class KMPlayerManager implements Listener
{
    public static HashMap<UUID, KMPlayer> kmPlayers;
    
    @EventHandler
    public void onPlayerJoin(final PlayerJoinEvent e) {
        final UUID pUUID = e.getPlayer().getUniqueId();
        if (!KMPlayerManager.kmPlayers.containsKey(pUUID)) {
            KMPlayerManager.kmPlayers.put(pUUID, new KMPlayer(e.getPlayer()));
        }
    }
    
    @EventHandler
    public void onPlayerQuit(final PlayerQuitEvent e) {
        final UUID pUUID = e.getPlayer().getUniqueId();
        KMPlayerManager.kmPlayers.remove(pUUID);
    }
    
    public static HashMap<UUID, KMPlayer> getKMPlayers() {
        return KMPlayerManager.kmPlayers;
    }
    
    public static KMPlayer getKMPlayer(final Player p) {
        return KMPlayerManager.kmPlayers.get(p.getUniqueId());
    }
    
    static {
        KMPlayerManager.kmPlayers = new HashMap<UUID, KMPlayer>();
    }
}

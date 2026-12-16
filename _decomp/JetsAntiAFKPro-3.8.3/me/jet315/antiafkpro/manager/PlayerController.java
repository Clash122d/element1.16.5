// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.manager;

import org.bukkit.entity.Player;
import java.util.UUID;
import java.util.HashMap;

public class PlayerController
{
    private HashMap<UUID, AFKPlayer> onlinePlayers;
    
    public PlayerController() {
        this.onlinePlayers = new HashMap<UUID, AFKPlayer>();
    }
    
    public void addAFKPlayer(final AFKPlayer value) {
        this.onlinePlayers.put(value.getPlayersUUID(), value);
    }
    
    public void removeAFKPlayer(final AFKPlayer afkPlayer) {
        this.onlinePlayers.remove(afkPlayer.getPlayersUUID());
    }
    
    public AFKPlayer getAFKPlayer(final Player player) {
        return this.onlinePlayers.get(player.getUniqueId());
    }
    
    public HashMap<UUID, AFKPlayer> getOnlinePlayers() {
        return this.onlinePlayers;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.comprador.service;

import ru.cwcode.cwutils.scheduler.annotationRepeatable.Repeat;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.persistence.PersistentDataHolder;
import ru.cwcode.tkach.comprador.Keys;
import org.bukkit.event.player.PlayerJoinEvent;
import java.util.concurrent.ConcurrentHashMap;
import ru.cwcode.tkach.comprador.data.player.PlayerData;
import org.bukkit.entity.Player;
import java.util.Map;
import lombok.Generated;
import java.util.logging.Logger;
import ru.cwcode.tkach.minedi.annotation.Service;
import org.bukkit.event.Listener;

@Service
public class PlayerDataService implements Listener
{
    @Generated
    private static final Logger log;
    Map<Player, PlayerData> playerData;
    
    public PlayerDataService() {
        this.playerData = new ConcurrentHashMap<Player, PlayerData>();
    }
    
    public PlayerData getPlayerData(final Player player) {
        return this.playerData.get(player);
    }
    
    @EventHandler
    void onJoin(final PlayerJoinEvent event) {
        this.playerData.put(event.getPlayer(), Keys.PLAYER_DATA.get((PersistentDataHolder)event.getPlayer()).orElse(new PlayerData()));
    }
    
    @EventHandler
    void onQuit(final PlayerQuitEvent event) {
        final PlayerData playerData = this.playerData.remove(event.getPlayer());
        if (playerData != null && playerData.getHasChanges().compareAndSet(true, false)) {
            Keys.PLAYER_DATA.set((PersistentDataHolder)event.getPlayer(), playerData);
        }
    }
    
    @Repeat(async = true, delay = 20L)
    private void saveAll() {
        this.playerData.forEach((player, data) -> {
            try {
                if (data.getHasChanges().compareAndSet(true, false)) {
                    Keys.PLAYER_DATA.set((PersistentDataHolder)player, data);
                }
            }
            catch (final Exception e) {
                PlayerDataService.log.warning("Exception during saving user data %s: %s".formatted(player.getName(), e.getMessage()));
            }
        });
    }
    
    static {
        log = Logger.getLogger(PlayerDataService.class.getName());
    }
}

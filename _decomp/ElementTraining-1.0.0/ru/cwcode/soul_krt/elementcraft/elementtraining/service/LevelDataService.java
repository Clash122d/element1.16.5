// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.service;

import java.util.concurrent.CompletableFuture;
import org.bukkit.entity.Player;
import java.util.HashMap;
import java.util.Map;
import ru.cwcode.tkach.minedi.annotation.Service;

@Service
public class LevelDataService
{
    private TrainingSQLService trainingSQLService;
    private final Map<String, Integer> levelsCache;
    
    private LevelDataService() {
        this.levelsCache = new HashMap<String, Integer>();
    }
    
    public void onQuit(final Player player) {
        final String playerName = player.getName();
        this.levelsCache.remove(playerName);
    }
    
    public int getMaxPassedLevelCached(final Player player) {
        final String playerName = player.getName();
        return this.levelsCache.getOrDefault(playerName, 0);
    }
    
    public CompletableFuture<Integer> getMaxPassedLevel(final String player) {
        if (!this.trainingSQLService.isConnected()) {
            return CompletableFuture.completedFuture(-1);
        }
        if (this.levelsCache.containsKey(player)) {
            return CompletableFuture.completedFuture(this.levelsCache.get(player));
        }
        return CompletableFuture.supplyAsync(() -> this.trainingSQLService.getMaxPassedLevel(player)).thenApply(level -> {
            this.levelsCache.put(player, level);
            return level;
        });
    }
    
    public CompletableFuture<Integer> getMaxPassedLevel(final Player player) {
        final String playerName = player.getName();
        return this.getMaxPassedLevel(playerName);
    }
    
    public CompletableFuture<Boolean> setMaxPassedLevel(final String player, final int level) {
        if (!this.trainingSQLService.isConnected()) {
            return CompletableFuture.completedFuture(false);
        }
        return CompletableFuture.supplyAsync(() -> this.trainingSQLService.setMaxPassedLevel(player, level)).thenApply(isUpdated -> {
            if (!isUpdated) {
                return Boolean.valueOf(false);
            }
            else {
                this.levelsCache.put(player, level);
                return Boolean.valueOf(true);
            }
        });
    }
    
    public CompletableFuture<Boolean> setMaxPassedLevel(final Player player, final int level) {
        final String playerName = player.getName();
        return this.setMaxPassedLevel(playerName, level);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.upgrade.gem;

import java.util.concurrent.CompletableFuture;
import org.bukkit.entity.Player;
import java.util.Collection;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import java.util.HashMap;
import java.util.Map;
import com.projectkorra.projectkorra.ProjectKorra;
import lombok.Generated;
import java.util.logging.Logger;

public class GemUpgradeService
{
    @Generated
    private static final Logger log;
    private final ProjectKorra projectKorra;
    private final Map<String, Integer> gemsCache;
    
    public GemUpgradeService(final ProjectKorra projectKorra) {
        this.gemsCache = new HashMap<String, Integer>();
        this.projectKorra = projectKorra;
        Bukkit.getPluginManager().registerEvents((Listener)new GemUpgradeListener(this), (Plugin)projectKorra);
        if (!ProjectKorra.getGemUpgradeSqlService().isConnected()) {
            return;
        }
        Bukkit.getScheduler().runTaskAsynchronously((Plugin)projectKorra, this::updateCache);
    }
    
    private void updateCache() {
        final Map<String, Integer> newGemsCache = ProjectKorra.getGemUpgradeSqlService().getGems(Bukkit.getOnlinePlayers());
        this.gemsCache.clear();
        this.gemsCache.putAll(newGemsCache);
        Bukkit.getScheduler().runTaskLaterAsynchronously((Plugin)this.projectKorra, this::updateCache, 20L);
    }
    
    public void onQuit(final Player player) {
        this.gemsCache.remove(player.getName());
    }
    
    public int getCachedGems(final String player) {
        return this.gemsCache.getOrDefault(player, 0);
    }
    
    public int getCachedGems(final Player player) {
        return this.getCachedGems(player.getName());
    }
    
    public CompletableFuture<Integer> getGems(final String player) {
        return CompletableFuture.supplyAsync(() -> ProjectKorra.getGemUpgradeSqlService().getGems(player));
    }
    
    public CompletableFuture<Integer> getGems(final Player player) {
        return this.getGems(player.getName());
    }
    
    public CompletableFuture<Boolean> giveGems(final String player, final int amount) {
        return CompletableFuture.supplyAsync(() -> ProjectKorra.getGemUpgradeSqlService().giveGems(player, amount));
    }
    
    public CompletableFuture<Boolean> giveGems(final Player player, final int amount) {
        return this.giveGems(player.getName(), amount);
    }
    
    public CompletableFuture<Boolean> takeGems(final String player, final int amount) {
        return CompletableFuture.supplyAsync(() -> ProjectKorra.getGemUpgradeSqlService().takeGems(player, amount));
    }
    
    public CompletableFuture<Boolean> takeGems(final Player player, final int amount) {
        return this.takeGems(player.getName(), amount);
    }
    
    static {
        log = Logger.getLogger(GemUpgradeService.class.getName());
    }
}

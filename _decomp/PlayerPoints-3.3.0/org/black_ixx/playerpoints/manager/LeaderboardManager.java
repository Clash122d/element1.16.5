// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.manager;

import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerJoinEvent;
import org.black_ixx.playerpoints.config.SettingKey;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import java.util.HashMap;
import java.util.ArrayList;
import org.black_ixx.playerpoints.libs.rosegarden.RosePlugin;
import java.util.UUID;
import java.util.Map;
import org.black_ixx.playerpoints.models.SortedPlayer;
import java.util.List;
import org.black_ixx.playerpoints.libs.rosegarden.scheduler.task.ScheduledTask;
import org.bukkit.event.Listener;
import org.black_ixx.playerpoints.libs.rosegarden.manager.Manager;

public class LeaderboardManager extends Manager implements Listener
{
    private ScheduledTask refreshTask;
    private final DataManager dataManager;
    private long refreshInterval;
    private List<SortedPlayer> leaderboard;
    private long lastLeaderboardRefreshTime;
    private boolean usedLeaderboardSinceLastRefresh;
    private Map<UUID, Long> positions;
    private long lastPositionsRefreshTime;
    private boolean usedPositionsSinceLastRefresh;
    
    public LeaderboardManager(final RosePlugin rosePlugin) {
        super(rosePlugin);
        this.dataManager = rosePlugin.getManager(DataManager.class);
        this.leaderboard = new ArrayList<SortedPlayer>();
        this.positions = new HashMap<UUID, Long>();
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)this.rosePlugin);
    }
    
    @Override
    public void reload() {
        if (!SettingKey.LEADERBOARD_DISABLE.get()) {
            this.refreshTask = this.rosePlugin.getScheduler().runTaskTimerAsync(this::refresh, 10L, 20L);
            this.refreshInterval = SettingKey.LEADERBOARD_PLACEHOLDER_REFRESH_INTERVAL.get() * 1000;
        }
    }
    
    @Override
    public void disable() {
        this.leaderboard.clear();
        this.positions.clear();
        if (this.refreshTask != null) {
            this.refreshTask.cancel();
            this.refreshTask = null;
        }
    }
    
    public void refresh() {
        if (this.usedLeaderboardSinceLastRefresh && System.currentTimeMillis() - this.lastLeaderboardRefreshTime >= this.refreshInterval) {
            this.usedLeaderboardSinceLastRefresh = false;
            this.lastLeaderboardRefreshTime = System.currentTimeMillis();
            this.leaderboard = this.dataManager.getTopSortedPoints(SettingKey.LEADERBOARD_PLACEHOLDER_ENTRIES.get());
        }
        if (this.usedPositionsSinceLastRefresh && System.currentTimeMillis() - this.lastPositionsRefreshTime >= this.refreshInterval) {
            this.usedPositionsSinceLastRefresh = false;
            this.lastPositionsRefreshTime = System.currentTimeMillis();
            this.positions = this.dataManager.getOnlineTopSortedPointPositions();
        }
    }
    
    public List<SortedPlayer> getLeaderboard() {
        this.usedLeaderboardSinceLastRefresh = true;
        return this.leaderboard;
    }
    
    public Long getPlayerLeaderboardPosition(final UUID uuid) {
        this.usedPositionsSinceLastRefresh = true;
        return this.positions.get(uuid);
    }
    
    @EventHandler
    public void onPlayerJoin(final PlayerJoinEvent event) {
        this.usedPositionsSinceLastRefresh = true;
    }
}

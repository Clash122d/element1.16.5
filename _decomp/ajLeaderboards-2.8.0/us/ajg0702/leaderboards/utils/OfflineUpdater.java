// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.utils;

import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayDeque;
import javax.annotation.Nullable;
import us.ajg0702.leaderboards.commands.base.CommandSender;
import us.ajg0702.leaderboards.LeaderboardPlugin;
import org.bukkit.OfflinePlayer;
import java.util.Deque;

public class OfflineUpdater
{
    private final Deque<OfflinePlayer> offlinePlayerQueue;
    private final LeaderboardPlugin plugin;
    private final CommandSender reportTo;
    private final int started;
    private final String board;
    private long startedTime;
    
    public OfflineUpdater(final LeaderboardPlugin plugin, final String board, final OfflinePlayer[] players, @Nullable final CommandSender reportTo) {
        this.offlinePlayerQueue = new ArrayDeque<OfflinePlayer>();
        this.plugin = plugin;
        this.board = board;
        this.reportTo = reportTo;
        this.offlinePlayerQueue.addAll(Arrays.asList(players));
        this.started = this.offlinePlayerQueue.size();
        Bukkit.getScheduler().runTaskAsynchronously((Plugin)this.plugin, () -> {
            this.startedTime = System.currentTimeMillis();
            while (!this.offlinePlayerQueue.isEmpty() && !plugin.isShuttingDown()) {
                final OfflinePlayer player = this.offlinePlayerQueue.pop();
                plugin.getCache().updateStat(board, player);
            }
            if (plugin.isShuttingDown()) {
                plugin.getLogger().info("[OfflineUpdater] " + board + ": Canceling due to plugin shutdown");
            }
            else {
                final long duration = System.currentTimeMillis() - this.startedTime;
                final double durationSeconds = Math.round(duration / 10.0) / 100.0;
                plugin.getLogger().info("[OfflineUpdater] " + board + ": Finished in " + durationSeconds + "s " + duration);
                if (reportTo != null) {
                    reportTo.sendMessage(LeaderboardPlugin.message("&aFinished updating all offline players for &f" + board + " &ain&f " + durationSeconds + "&as"));
                }
            }
            plugin.getOfflineUpdaters().remove(board, this);
        });
    }
    
    public double getProgressPercent() {
        return this.offlinePlayerQueue.size() / (double)this.started;
    }
    
    public int getRemainingPlayers() {
        return this.offlinePlayerQueue.size();
    }
    
    public int getDonePlayers() {
        return this.started - this.offlinePlayerQueue.size();
    }
    
    public int getStarted() {
        return this.started;
    }
    
    public boolean isDone() {
        return this.getRemainingPlayers() == 0;
    }
    
    public void progressLog() {
        this.plugin.getLogger().info("[OfflineUpdater] " + this.board + ": " + Math.round(this.getProgressPercent() * 1000.0) / 10L + "% done (" + this.getRemainingPlayers() + " / " + this.getStarted());
    }
}

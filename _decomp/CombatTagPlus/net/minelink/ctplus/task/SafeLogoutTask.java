// 
// Decompiled by Procyon v0.6.0
// 

package net.minelink.ctplus.task;

import java.util.HashMap;
import org.bukkit.util.NumberConversions;
import java.util.Iterator;
import org.bukkit.scheduler.BukkitScheduler;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import net.minelink.ctplus.CombatTagPlus;
import java.util.UUID;
import java.util.Map;
import org.bukkit.scheduler.BukkitRunnable;

public final class SafeLogoutTask extends BukkitRunnable
{
    private static final Map<UUID, SafeLogoutTask> tasks;
    private final CombatTagPlus plugin;
    private final UUID playerId;
    private final Location loc;
    private final long logoutTime;
    private int remainingSeconds;
    private boolean finished;
    
    SafeLogoutTask(final CombatTagPlus plugin, final Player player, final long logoutTime) {
        this.remainingSeconds = Integer.MAX_VALUE;
        this.plugin = plugin;
        this.playerId = player.getUniqueId();
        this.loc = player.getLocation();
        this.logoutTime = logoutTime;
    }
    
    public static void run(final CombatTagPlus plugin, final Player player) {
        if (hasTask(player)) {
            return;
        }
        final long logoutTime = System.currentTimeMillis() + plugin.getSettings().getLogoutWaitTime() * 1000L;
        final SafeLogoutTask task = new SafeLogoutTask(plugin, player, logoutTime);
        task.runTaskTimer((Plugin)plugin, 0L, 5L);
        SafeLogoutTask.tasks.put(player.getUniqueId(), task);
    }
    
    public static boolean hasTask(final Player player) {
        final SafeLogoutTask task = SafeLogoutTask.tasks.get(player.getUniqueId());
        if (task == null) {
            return false;
        }
        final BukkitScheduler s = Bukkit.getScheduler();
        if (s.isQueued(task.getTaskId()) || s.isCurrentlyRunning(task.getTaskId())) {
            return true;
        }
        SafeLogoutTask.tasks.remove(player.getUniqueId());
        return false;
    }
    
    public static boolean isFinished(final Player player) {
        return hasTask(player) && SafeLogoutTask.tasks.get(player.getUniqueId()).finished;
    }
    
    public static boolean cancel(final Player player) {
        if (!hasTask(player)) {
            return false;
        }
        Bukkit.getScheduler().cancelTask(SafeLogoutTask.tasks.get(player.getUniqueId()).getTaskId());
        SafeLogoutTask.tasks.remove(player.getUniqueId());
        return true;
    }
    
    public static void purgeFinished() {
        final Iterator<SafeLogoutTask> iterator = SafeLogoutTask.tasks.values().iterator();
        final BukkitScheduler s = Bukkit.getScheduler();
        while (iterator.hasNext()) {
            final int taskId = iterator.next().getTaskId();
            if (!s.isQueued(taskId) && !s.isCurrentlyRunning(taskId)) {
                iterator.remove();
            }
        }
    }
    
    private int getRemainingSeconds() {
        final long currentTime = System.currentTimeMillis();
        return (this.logoutTime > currentTime) ? NumberConversions.ceil((this.logoutTime - currentTime) / 1000.0) : 0;
    }
    
    public void run() {
        final Player player = this.plugin.getPlayerCache().getPlayer(this.playerId);
        if (player == null) {
            this.cancel();
            return;
        }
        if (this.hasMoved(player)) {
            if (!this.plugin.getSettings().getLogoutCancelledMessage().isEmpty()) {
                player.sendMessage(this.plugin.getSettings().getLogoutCancelledMessage());
            }
            this.cancel();
            return;
        }
        final int remainingSeconds = this.getRemainingSeconds();
        if (remainingSeconds <= 0) {
            this.finished = true;
            this.plugin.getTagManager().untag(this.playerId);
            if (!this.plugin.getSettings().getLogoutSuccessMessage().isEmpty()) {
                player.kickPlayer(this.plugin.getSettings().getLogoutSuccessMessage());
            }
            this.cancel();
            return;
        }
        if (remainingSeconds < this.remainingSeconds) {
            final String remaining = this.plugin.getSettings().formatDuration(remainingSeconds);
            if (!this.plugin.getSettings().getLogoutPendingMessage().isEmpty()) {
                player.sendMessage(this.plugin.getSettings().getLogoutPendingMessage().replace("{remaining}", remaining));
            }
            this.remainingSeconds = remainingSeconds;
        }
    }
    
    private boolean hasMoved(final Player player) {
        final Location l = player.getLocation();
        return this.loc.getWorld() != l.getWorld() || this.loc.getBlockX() != l.getBlockX() || this.loc.getBlockY() != l.getBlockY() || this.loc.getBlockZ() != l.getBlockZ();
    }
    
    static {
        tasks = new HashMap<UUID, SafeLogoutTask>();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package net.minelink.ctplus.task;

import java.util.HashMap;
import net.minelink.ctplus.Tag;
import net.minelink.ctplus.util.BarUtils;
import java.util.Iterator;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitScheduler;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import net.minelink.ctplus.CombatTagPlus;
import java.util.UUID;
import java.util.Map;
import org.bukkit.scheduler.BukkitRunnable;

public final class TagUpdateTask extends BukkitRunnable
{
    private static final Map<UUID, Integer> tasks;
    private final CombatTagPlus plugin;
    private final UUID playerId;
    
    private TagUpdateTask(final CombatTagPlus plugin, final Player player) {
        this.plugin = plugin;
        this.playerId = player.getUniqueId();
    }
    
    public static void run(final CombatTagPlus plugin, final Player p) {
        if (plugin.getNpcPlayerHelper().isNpc(p)) {
            return;
        }
        final BukkitScheduler s = Bukkit.getScheduler();
        s.scheduleSyncDelayedTask((Plugin)plugin, (Runnable)new Runnable() {
            @Override
            public void run() {
                if (!plugin.getTagManager().isTagged(p.getUniqueId()) || !p.isOnline()) {
                    return;
                }
                final UUID playerId = p.getUniqueId();
                Integer taskId = TagUpdateTask.tasks.get(playerId);
                if (taskId != null && (s.isQueued((int)taskId) || s.isCurrentlyRunning((int)taskId))) {
                    return;
                }
                taskId = new TagUpdateTask(plugin, p).runTaskTimer((Plugin)plugin, 0L, 5L).getTaskId();
                TagUpdateTask.tasks.put(playerId, taskId);
            }
        });
    }
    
    public static void purgeFinished() {
        final Iterator<Integer> iterator = TagUpdateTask.tasks.values().iterator();
        final BukkitScheduler s = Bukkit.getScheduler();
        while (iterator.hasNext()) {
            final int taskId = iterator.next();
            if (!s.isQueued(taskId) && !s.isCurrentlyRunning(taskId)) {
                iterator.remove();
            }
        }
    }
    
    public static void cancelTasks(final CombatTagPlus plugin) {
        final Iterator<UUID> iterator = TagUpdateTask.tasks.keySet().iterator();
        while (iterator.hasNext()) {
            final UUID uuid = iterator.next();
            final Player player = plugin.getPlayerCache().getPlayer(uuid);
            if (player != null && plugin.getSettings().useBarApi() && BarUtils.hasBar(player)) {
                BarUtils.removeBar(player);
            }
            final int taskId = TagUpdateTask.tasks.get(uuid);
            final BukkitScheduler s = Bukkit.getScheduler();
            if (s.isQueued(taskId) || s.isCurrentlyRunning(taskId)) {
                s.cancelTask(taskId);
            }
            iterator.remove();
        }
    }
    
    public void run() {
        final Player player = this.plugin.getPlayerCache().getPlayer(this.playerId);
        if (player == null) {
            this.cancel();
            return;
        }
        if (this.plugin.getSettings().useBarApi() && BarUtils.hasBar(player)) {
            BarUtils.removeBar(player);
        }
        final Tag tag = this.plugin.getTagManager().getTag(this.playerId);
        if (tag == null || tag.isExpired()) {
            if (this.plugin.getSettings().useBarApi()) {
                BarUtils.setMessage(player, this.plugin.getSettings().getBarApiEndedMessage(), 1);
            }
            if (!this.plugin.getSettings().getUntagMessage().isEmpty()) {
                player.sendMessage(this.plugin.getSettings().getUntagMessage());
            }
            this.cancel();
            return;
        }
        if (this.plugin.getSettings().useBarApi()) {
            final int remainingDuration = tag.getTagDuration();
            final int tagDuration = this.plugin.getSettings().getTagDuration();
            final float percent = remainingDuration / (float)tagDuration * 100.0f;
            final String remaining = this.plugin.getSettings().formatDuration(remainingDuration);
            final String message = this.plugin.getSettings().getBarApiCountdownMessage().replace("{remaining}", remaining);
            BarUtils.setMessage(player, message, percent);
        }
    }
    
    static {
        tasks = new HashMap<UUID, Integer>();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.objectholders;

import org.bukkit.event.server.PluginDisableEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerJoinEvent;
import com.loohp.imageframe.nms.NMS;
import java.util.function.BiConsumer;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.bukkit.plugin.Plugin;
import com.loohp.imageframe.ImageFrame;
import org.bukkit.Bukkit;
import java.util.concurrent.Executors;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.Queue;
import org.bukkit.entity.Player;
import java.util.Map;
import org.bukkit.event.Listener;

public class RateLimitedPacketSendingManager implements Listener
{
    private final Map<Player, Long> loginTime;
    private final Map<Player, Queue<ScheduleEntry>> playerPacketQueue;
    private final ExecutorService packetSendingService;
    
    public RateLimitedPacketSendingManager() {
        this.loginTime = new ConcurrentHashMap<Player, Long>();
        this.playerPacketQueue = new ConcurrentHashMap<Player, Queue<ScheduleEntry>>();
        this.packetSendingService = Executors.newFixedThreadPool(4);
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)ImageFrame.plugin);
        Scheduler.runTaskTimerAsynchronously((Plugin)ImageFrame.plugin, () -> this.run(), 0L, 1L);
        for (final Player player : Bukkit.getOnlinePlayers()) {
            this.playerPacketQueue.put(player, new ConcurrentLinkedQueue<ScheduleEntry>());
        }
    }
    
    public boolean queue(final Player player, final Object packet, final BiConsumer<Player, Boolean> completionCallback) {
        final Queue<ScheduleEntry> queue = this.playerPacketQueue.get(player);
        if (queue != null) {
            return queue.add(new ScheduleEntry(packet, completionCallback));
        }
        if (completionCallback != null) {
            completionCallback.accept(player, false);
        }
        return false;
    }
    
    private void run() {
        final int rateLimit = ImageFrame.rateLimit;
        final long now = System.currentTimeMillis();
        for (final Map.Entry<Player, Queue<ScheduleEntry>> entry : this.playerPacketQueue.entrySet()) {
            final Player player = entry.getKey();
            if (now - this.loginTime.getOrDefault(player, now) < 500L) {
                continue;
            }
            final Queue<ScheduleEntry> queue = entry.getValue();
            for (int counter = 0; rateLimit < 0 || counter < rateLimit; ++counter) {
                final ScheduleEntry scheduleEntry = queue.poll();
                if (scheduleEntry == null) {
                    break;
                }
                this.packetSendingService.execute(() -> {
                    NMS.getInstance().sendPacket(player, scheduleEntry.getPacket());
                    final BiConsumer<Player, Boolean> completionCallback = scheduleEntry.getCompletionCallback();
                    if (completionCallback != null) {
                        completionCallback.accept(player, true);
                    }
                    return;
                });
            }
        }
    }
    
    @EventHandler
    public void onJoin(final PlayerJoinEvent event) {
        final Player player = event.getPlayer();
        this.loginTime.put(player, System.currentTimeMillis());
        this.playerPacketQueue.put(player, new ConcurrentLinkedQueue<ScheduleEntry>());
    }
    
    @EventHandler
    public void onQuit(final PlayerQuitEvent event) {
        final Player player = event.getPlayer();
        this.loginTime.remove(player);
        this.playerPacketQueue.remove(player);
    }
    
    @EventHandler
    public void onPluginDisable(final PluginDisableEvent event) {
        if (event.getPlugin().equals((Object)ImageFrame.plugin)) {
            this.packetSendingService.shutdown();
        }
    }
    
    public static class ScheduleEntry
    {
        private final Object packet;
        private final BiConsumer<Player, Boolean> completionCallback;
        
        public ScheduleEntry(final Object packet, final BiConsumer<Player, Boolean> completionCallback) {
            this.packet = packet;
            this.completionCallback = completionCallback;
        }
        
        public Object getPacket() {
            return this.packet;
        }
        
        public BiConsumer<Player, Boolean> getCompletionCallback() {
            return this.completionCallback;
        }
    }
}

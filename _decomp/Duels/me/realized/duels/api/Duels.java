// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.api;

import org.bukkit.scheduler.BukkitTask;
import org.bukkit.event.Listener;
import me.realized.duels.api.command.SubCommand;
import me.realized.duels.api.request.RequestManager;
import me.realized.duels.api.queue.sign.QueueSignManager;
import me.realized.duels.api.queue.DQueueManager;
import me.realized.duels.api.spectate.SpectateManager;
import me.realized.duels.api.kit.KitManager;
import me.realized.duels.api.arena.ArenaManager;
import org.jetbrains.annotations.NotNull;
import me.realized.duels.api.user.UserManager;
import org.bukkit.plugin.Plugin;

public interface Duels extends Plugin
{
    @NotNull
    UserManager getUserManager();
    
    @NotNull
    ArenaManager getArenaManager();
    
    @NotNull
    KitManager getKitManager();
    
    @NotNull
    SpectateManager getSpectateManager();
    
    @NotNull
    DQueueManager getQueueManager();
    
    @NotNull
    QueueSignManager getQueueSignManager();
    
    @NotNull
    RequestManager getRequestManager();
    
    boolean registerSubCommand(@NotNull final String p0, @NotNull final SubCommand p1);
    
    void registerListener(@NotNull final Listener p0);
    
    boolean reload();
    
    BukkitTask doSync(@NotNull final Runnable p0);
    
    BukkitTask doSyncAfter(@NotNull final Runnable p0, final long p1);
    
    BukkitTask doSyncRepeat(@NotNull final Runnable p0, final long p1, final long p2);
    
    BukkitTask doAsync(@NotNull final Runnable p0);
    
    BukkitTask doAsyncAfter(@NotNull final Runnable p0, final long p1);
    
    BukkitTask doAsyncRepeat(@NotNull final Runnable p0, final long p1, final long p2);
    
    void cancelTask(@NotNull final BukkitTask p0);
    
    void cancelTask(final int p0);
    
    void info(@NotNull final String p0);
    
    void warn(@NotNull final String p0);
    
    void error(@NotNull final String p0);
    
    void error(@NotNull final String p0, @NotNull final Throwable p1);
    
    String getVersion();
}

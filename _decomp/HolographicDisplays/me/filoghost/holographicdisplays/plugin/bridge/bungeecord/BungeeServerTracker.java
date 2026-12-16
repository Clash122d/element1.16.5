// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.bridge.bungeecord;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.ping.PingResponse;
import java.io.IOException;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.logging.Log;
import java.net.UnknownHostException;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.ping.PingParseException;
import me.filoghost.holographicdisplays.common.DebugLogger;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.ping.MinecraftServerPinger;
import me.filoghost.holographicdisplays.plugin.config.ServerAddress;
import java.util.Iterator;
import me.filoghost.holographicdisplays.plugin.config.Settings;
import org.jetbrains.annotations.NotNull;
import org.bukkit.Bukkit;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.bukkit.plugin.Plugin;

public class BungeeServerTracker
{
    private static final long UNTRACK_AFTER_TIME_WITHOUT_REQUESTS;
    private final Plugin plugin;
    private final ConcurrentMap<String, TrackedServer> trackedServers;
    private final BungeeMessenger bungeeMessenger;
    private int taskID;
    
    public BungeeServerTracker(final Plugin plugin) {
        this.taskID = -1;
        this.plugin = plugin;
        this.trackedServers = new ConcurrentHashMap<String, TrackedServer>();
        this.bungeeMessenger = BungeeMessenger.registerNew(plugin, this::updateServerInfoFromBungee);
    }
    
    public void restart(final int updateInterval, final TimeUnit timeUnit) {
        this.trackedServers.clear();
        if (this.taskID != -1) {
            Bukkit.getScheduler().cancelTask(this.taskID);
        }
        this.taskID = Bukkit.getScheduler().scheduleSyncRepeatingTask(this.plugin, this::runPeriodicUpdateTask, 1L, timeUnit.toSeconds(updateInterval) * 20L);
    }
    
    public ServerInfo getCurrentServerInfo(@NotNull final String serverName) {
        if (!Settings.pingerEnabled && !this.trackedServers.containsKey(serverName)) {
            this.bungeeMessenger.sendPlayerCountRequest(serverName);
        }
        final TrackedServer trackedServer = this.trackedServers.computeIfAbsent(serverName, x$0 -> new TrackedServer(x$0));
        trackedServer.updateLastRequest();
        return trackedServer.serverInfo;
    }
    
    private void runPeriodicUpdateTask() {
        this.removeUnusedServers();
        if (Settings.pingerEnabled) {
            Bukkit.getScheduler().runTaskAsynchronously(this.plugin, () -> {
                this.trackedServers.values().iterator();
                final Iterator iterator2;
                while (iterator2.hasNext()) {
                    final TrackedServer trackedServer = iterator2.next();
                    this.updateServerInfoWithPinger(trackedServer);
                }
            });
        }
        else {
            for (final String serverName : this.trackedServers.keySet()) {
                this.bungeeMessenger.sendPlayerCountRequest(serverName);
            }
        }
    }
    
    private void updateServerInfoWithPinger(final TrackedServer trackedServer) {
        final ServerAddress serverAddress = Settings.pingerServerAddresses.get(trackedServer.serverName);
        if (serverAddress != null) {
            trackedServer.serverInfo = this.pingServer(serverAddress);
        }
        else {
            trackedServer.serverInfo = ServerInfo.offline("[Unknown server: " + trackedServer.serverName + "]");
        }
    }
    
    private void updateServerInfoFromBungee(final String serverName, final int onlinePlayers) {
        final TrackedServer trackedServer = this.trackedServers.get(serverName);
        if (trackedServer != null) {
            trackedServer.serverInfo = ServerInfo.online(onlinePlayers, 0, "");
        }
    }
    
    private ServerInfo pingServer(final ServerAddress serverAddress) {
        try {
            final PingResponse data = MinecraftServerPinger.ping(serverAddress.getAddress(), serverAddress.getPort(), Settings.pingerTimeout);
            return ServerInfo.online(data.getOnlinePlayers(), data.getMaxPlayers(), data.getMotd());
        }
        catch (final PingParseException e) {
            DebugLogger.warning("Received invalid JSON response from IP \"" + serverAddress + "\": " + e.getJsonString());
            return ServerInfo.online(0, 0, "Invalid ping response (" + e.getMessage() + ")");
        }
        catch (final IOException e2) {
            if (e2 instanceof SocketTimeoutException || e2 instanceof ConnectException) {
                DebugLogger.warning("Couldn't fetch data from " + serverAddress + ".", e2);
            }
            else if (e2 instanceof UnknownHostException) {
                Log.warning("Couldn't fetch data from " + serverAddress + ": unknown host address.");
            }
            else {
                Log.warning("Couldn't fetch data from " + serverAddress + ".", e2);
            }
            return ServerInfo.offline(Settings.pingerOfflineMotd);
        }
    }
    
    private void removeUnusedServers() {
        final long now = System.currentTimeMillis();
        this.trackedServers.values().removeIf(trackedServer -> {
            if (now - trackedServer.lastRequest > BungeeServerTracker.UNTRACK_AFTER_TIME_WITHOUT_REQUESTS) {
                DebugLogger.info("Untracked unused server \"" + trackedServer.serverName + "\".");
                return true;
            }
            else {
                return false;
            }
        });
    }
    
    static {
        UNTRACK_AFTER_TIME_WITHOUT_REQUESTS = TimeUnit.MINUTES.toMillis(10L);
    }
    
    private static class TrackedServer
    {
        private final String serverName;
        private volatile ServerInfo serverInfo;
        private volatile long lastRequest;
        
        private TrackedServer(final String serverName) {
            this.serverName = serverName;
            this.serverInfo = ServerInfo.offline(Settings.pingerOfflineMotd);
        }
        
        private void updateLastRequest() {
            this.lastRequest = System.currentTimeMillis();
        }
    }
}

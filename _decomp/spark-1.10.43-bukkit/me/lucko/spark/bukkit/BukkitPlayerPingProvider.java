// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.bukkit;

import java.util.Iterator;
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import org.bukkit.entity.Player;
import org.bukkit.Server;
import me.lucko.spark.common.monitor.ping.PlayerPingProvider;

public class BukkitPlayerPingProvider implements PlayerPingProvider
{
    private final Server server;
    
    public static boolean isSupported() {
        try {
            Player.Spigot.class.getMethod("getPing", (Class<?>[])new Class[0]);
            return true;
        }
        catch (final Exception e) {
            return false;
        }
    }
    
    public BukkitPlayerPingProvider(final Server server) {
        this.server = server;
    }
    
    @Override
    public Map<String, Integer> poll() {
        final ImmutableMap.Builder<String, Integer> builder = (ImmutableMap.Builder<String, Integer>)ImmutableMap.builder();
        for (final Player player : this.server.getOnlinePlayers()) {
            builder.put((Object)player.getName(), (Object)player.spigot().getPing());
        }
        return (Map<String, Integer>)builder.build();
    }
}

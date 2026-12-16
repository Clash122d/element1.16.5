// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.messaging.bungee;

import com.google.common.io.ByteArrayDataInput;
import java.util.function.Predicate;
import com.google.common.io.ByteArrayDataOutput;
import java.util.UUID;
import java.util.List;
import java.util.Map;
import me.lucko.helper.promise.Promise;
import javax.annotation.Nonnull;
import org.bukkit.entity.Player;

public interface BungeeCord
{
    public static final String ALL_SERVERS = "ALL";
    public static final String ONLINE_SERVERS = "ONLINE";
    
    void connect(@Nonnull final Player p0, @Nonnull final String p1);
    
    void connectOther(@Nonnull final String p0, @Nonnull final String p1);
    
    @Nonnull
    Promise<Map.Entry<String, Integer>> ip(@Nonnull final Player p0);
    
    @Nonnull
    Promise<Integer> playerCount(@Nonnull final String p0);
    
    @Nonnull
    Promise<List<String>> playerList(@Nonnull final String p0);
    
    @Nonnull
    Promise<List<String>> getServers();
    
    void message(@Nonnull final String p0, @Nonnull final String p1);
    
    @Nonnull
    Promise<String> getServer();
    
    @Nonnull
    Promise<UUID> uuid(@Nonnull final Player p0);
    
    @Nonnull
    Promise<UUID> uuidOther(@Nonnull final String p0);
    
    @Nonnull
    Promise<Map.Entry<String, Integer>> serverIp(@Nonnull final String p0);
    
    void kickPlayer(@Nonnull final String p0, @Nonnull final String p1);
    
    void forward(@Nonnull final String p0, @Nonnull final String p1, @Nonnull final byte[] p2);
    
    void forward(@Nonnull final String p0, @Nonnull final String p1, @Nonnull final ByteArrayDataOutput p2);
    
    void forwardToPlayer(@Nonnull final String p0, @Nonnull final String p1, @Nonnull final byte[] p2);
    
    void forwardToPlayer(@Nonnull final String p0, @Nonnull final String p1, @Nonnull final ByteArrayDataOutput p2);
    
    void registerForwardCallbackRaw(@Nonnull final String p0, @Nonnull final Predicate<byte[]> p1);
    
    void registerForwardCallback(@Nonnull final String p0, @Nonnull final Predicate<ByteArrayDataInput> p1);
}

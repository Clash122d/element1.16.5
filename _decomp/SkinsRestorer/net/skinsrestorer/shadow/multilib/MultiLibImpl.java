// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.multilib;

import java.util.Collection;
import java.util.function.BiConsumer;
import java.nio.charset.StandardCharsets;
import java.util.function.Consumer;
import org.bukkit.plugin.Plugin;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import org.bukkit.entity.Player;
import org.bukkit.Chunk;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.Location;
import org.bukkit.World;

public interface MultiLibImpl
{
    boolean isChunkExternal(final World p0, final int p1, final int p2);
    
    boolean isChunkExternal(final Location p0);
    
    boolean isChunkExternal(final Entity p0);
    
    boolean isChunkExternal(final Block p0);
    
    boolean isChunkExternal(final Chunk p0);
    
    boolean isChunkLocal(final World p0, final int p1, final int p2);
    
    boolean isChunkLocal(final Location p0);
    
    boolean isChunkLocal(final Entity p0);
    
    boolean isChunkLocal(final Block p0);
    
    boolean isChunkLocal(final Chunk p0);
    
    boolean isExternalPlayer(final Player p0);
    
    boolean isLocalPlayer(final Player p0);
    
    @NotNull
    String getLocalServerName();
    
    @Nullable
    String getExternalServerName(final Player p0);
    
    String getData(final Player p0, final String p1);
    
    void setData(final Player p0, final String p1, final String p2);
    
    String getPersistentData(final Player p0, final String p1);
    
    void setPersistentData(final Player p0, final String p1, final String p2);
    
    void on(final Plugin p0, final String p1, final Consumer<byte[]> p2);
    
    default void onString(final Plugin plugin, final String channel, final Consumer<String> callback) {
        this.on(plugin, channel, bytes -> callback.accept(new String(bytes, StandardCharsets.UTF_8)));
    }
    
    void on(final Plugin p0, final String p1, final BiConsumer<byte[], BiConsumer<String, byte[]>> p2);
    
    default void onString(final Plugin plugin, final String channel, final BiConsumer<String, BiConsumer<String, String>> callbackWithReply) {
        this.on(plugin, channel, (bytes, reply) -> callbackWithReply.accept(new String(bytes, StandardCharsets.UTF_8), (replyChannel, string) -> reply.accept(replyChannel, string.getBytes(StandardCharsets.UTF_8))));
    }
    
    void notify(final String p0, final byte[] p1);
    
    default void notify(final String channel, final String data) {
        this.notify(channel, data.getBytes(StandardCharsets.UTF_8));
    }
    
    void notify(final Chunk p0, final String p1, final byte[] p2);
    
    default void notify(final Chunk chunk, final String channel, final String data) {
        this.notify(chunk, channel, data.getBytes(StandardCharsets.UTF_8));
    }
    
    void notifyOwningServer(final Chunk p0, final String p1, final byte[] p2);
    
    default void notifyOwningServer(final Chunk chunk, final String channel, final String data) {
        this.notifyOwningServer(chunk, channel, data.getBytes(StandardCharsets.UTF_8));
    }
    
    void notifyOwningServer(final Player p0, final String p1, final byte[] p2);
    
    default void notifyOwningServer(final Player player, final String channel, final String data) {
        this.notifyOwningServer(player, channel, data.getBytes(StandardCharsets.UTF_8));
    }
    
    void chatOnOtherServers(final Player p0, final String p1);
    
    Collection<? extends Player> getAllOnlinePlayers();
    
    default Collection<? extends Player> getLocalOnlinePlayers() {
        return this.getAllOnlinePlayers();
    }
    
    DataStorageImpl getDataStorage();
}

// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.multilib.multipaper;

import net.skinsrestorer.shadow.multilib.DataStorageImpl;
import java.util.Collection;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import org.bukkit.plugin.Plugin;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import org.bukkit.Bukkit;
import org.bukkit.Chunk;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Player;
import net.skinsrestorer.shadow.multilib.MultiLibImpl;

public class MultiPaperImpl implements MultiLibImpl
{
    private final MultiPaperDataStorageImpl dataStorage;
    
    public MultiPaperImpl() {
        this.dataStorage = new MultiPaperDataStorageImpl();
        try {
            Player.class.getMethod("isExternalPlayer", (Class<?>[])new Class[0]);
        }
        catch (final NoSuchMethodException e) {
            throw new IllegalStateException("Not a MultiPaper environment", e);
        }
    }
    
    @Override
    public boolean isChunkExternal(final World world, final int cx, final int cz) {
        return world.isChunkExternal(cx, cz);
    }
    
    @Override
    public boolean isChunkExternal(final Location location) {
        return location.isChunkExternal();
    }
    
    @Override
    public boolean isChunkExternal(final Entity entity) {
        return entity.isInExternalChunk();
    }
    
    @Override
    public boolean isChunkExternal(final Block block) {
        return block.isInExternalChunk();
    }
    
    @Override
    public boolean isChunkExternal(final Chunk chunk) {
        return chunk.isExternalChunk();
    }
    
    @Override
    public boolean isChunkLocal(final World world, final int cx, final int cz) {
        return world.isChunkLocal(cx, cz);
    }
    
    @Override
    public boolean isChunkLocal(final Location location) {
        return location.isChunkLocal();
    }
    
    @Override
    public boolean isChunkLocal(final Entity entity) {
        return entity.isInLocalChunk();
    }
    
    @Override
    public boolean isChunkLocal(final Block block) {
        return block.isInLocalChunk();
    }
    
    @Override
    public boolean isChunkLocal(final Chunk chunk) {
        return chunk.isLocalChunk();
    }
    
    @Override
    public boolean isExternalPlayer(final Player player) {
        return player.isExternalPlayer();
    }
    
    @Override
    public boolean isLocalPlayer(final Player player) {
        return player.isLocalPlayer();
    }
    
    @NotNull
    @Override
    public String getLocalServerName() {
        return Bukkit.getLocalServerName();
    }
    
    @Override
    public String getExternalServerName(final Player player) {
        return player.getExternalServerName();
    }
    
    @Override
    public String getData(final Player player, final String key) {
        return player.getData(key);
    }
    
    @Override
    public void setData(final Player player, final String key, final String value) {
        player.setData(key, value);
    }
    
    @Override
    public String getPersistentData(final Player player, final String key) {
        return player.getPersistentData(key);
    }
    
    @Override
    public void setPersistentData(final Player player, final String key, final String value) {
        player.setPersistentData(key, value);
    }
    
    @Override
    public void on(final Plugin plugin, final String channel, final Consumer<byte[]> callback) {
        Bukkit.getMultiPaperNotificationManager().on(plugin, channel, (Consumer)callback);
    }
    
    @Override
    public void onString(final Plugin plugin, final String channel, final Consumer<String> callback) {
        Bukkit.getMultiPaperNotificationManager().onString(plugin, channel, (Consumer)callback);
    }
    
    @Override
    public void on(final Plugin plugin, final String channel, final BiConsumer<byte[], BiConsumer<String, byte[]>> callbackWithReply) {
        Bukkit.getMultiPaperNotificationManager().on(plugin, channel, (BiConsumer)callbackWithReply);
    }
    
    @Override
    public void onString(final Plugin plugin, final String channel, final BiConsumer<String, BiConsumer<String, String>> callbackWithReply) {
        Bukkit.getMultiPaperNotificationManager().onString(plugin, channel, (BiConsumer)callbackWithReply);
    }
    
    @Override
    public void notify(final String channel, final byte[] data) {
        Bukkit.getMultiPaperNotificationManager().notify(channel, data);
    }
    
    @Override
    public void notify(final String channel, final String data) {
        Bukkit.getMultiPaperNotificationManager().notify(channel, data);
    }
    
    @Override
    public void notify(final Chunk chunk, final String channel, final byte[] data) {
        Bukkit.getMultiPaperNotificationManager().notify(chunk, channel, data);
    }
    
    @Override
    public void notify(final Chunk chunk, final String channel, final String data) {
        Bukkit.getMultiPaperNotificationManager().notify(chunk, channel, data);
    }
    
    @Override
    public void notifyOwningServer(final Chunk chunk, final String channel, final byte[] data) {
        Bukkit.getMultiPaperNotificationManager().notifyOwningServer(chunk, channel, data);
    }
    
    @Override
    public void notifyOwningServer(final Chunk chunk, final String channel, final String data) {
        Bukkit.getMultiPaperNotificationManager().notifyOwningServer(chunk, channel, data);
    }
    
    @Override
    public void notifyOwningServer(final Player player, final String channel, final byte[] data) {
        Bukkit.getMultiPaperNotificationManager().notifyOwningServer(player, channel, data);
    }
    
    @Override
    public void notifyOwningServer(final Player player, final String channel, final String data) {
        Bukkit.getMultiPaperNotificationManager().notifyOwningServer(player, channel, data);
    }
    
    @Override
    public void chatOnOtherServers(final Player player, final String message) {
        player.chatOnOtherServers(message);
    }
    
    @Override
    public Collection<? extends Player> getAllOnlinePlayers() {
        return Bukkit.getAllOnlinePlayers();
    }
    
    @Override
    public Collection<? extends Player> getLocalOnlinePlayers() {
        return Bukkit.getLocalOnlinePlayers();
    }
    
    @Override
    public DataStorageImpl getDataStorage() {
        return this.dataStorage;
    }
}

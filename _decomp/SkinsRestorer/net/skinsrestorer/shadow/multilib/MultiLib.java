// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.multilib;

import java.util.Collection;
import java.util.function.BiConsumer;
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
import net.skinsrestorer.shadow.multilib.bukkit.BukkitImpl;
import net.skinsrestorer.shadow.multilib.multipaper.MultiPaperImpl;

public class MultiLib
{
    private static MultiLibImpl multiLib;
    
    private static MultiLibImpl get() {
        if (MultiLib.multiLib != null) {
            return MultiLib.multiLib;
        }
        try {
            return MultiLib.multiLib = new MultiPaperImpl();
        }
        catch (final Exception ex) {
            return MultiLib.multiLib = new BukkitImpl();
        }
    }
    
    public static boolean isMultiPaper() {
        return !(get() instanceof BukkitImpl);
    }
    
    public static boolean isChunkExternal(final World world, final int cx, final int cz) {
        return get().isChunkExternal(world, cx, cz);
    }
    
    public static boolean isChunkExternal(final Location location) {
        return get().isChunkExternal(location);
    }
    
    public static boolean isChunkExternal(final Entity entity) {
        return get().isChunkExternal(entity);
    }
    
    public static boolean isChunkExternal(final Block block) {
        return get().isChunkExternal(block);
    }
    
    public static boolean isChunkExternal(final Chunk chunk) {
        return get().isChunkExternal(chunk);
    }
    
    public static boolean isChunkLocal(final World world, final int cx, final int cz) {
        return get().isChunkLocal(world, cx, cz);
    }
    
    public static boolean isChunkLocal(final Location location) {
        return get().isChunkLocal(location);
    }
    
    public static boolean isChunkLocal(final Entity entity) {
        return get().isChunkLocal(entity);
    }
    
    public static boolean isChunkLocal(final Block block) {
        return get().isChunkLocal(block);
    }
    
    public static boolean isChunkLocal(final Chunk chunk) {
        return get().isChunkLocal(chunk);
    }
    
    public static boolean isExternalPlayer(final Player player) {
        return get().isExternalPlayer(player);
    }
    
    public static boolean isLocalPlayer(final Player player) {
        return get().isLocalPlayer(player);
    }
    
    @NotNull
    public static String getLocalServerName() {
        return get().getLocalServerName();
    }
    
    @Nullable
    public static String getExternalServerName(final Player player) {
        return get().getExternalServerName(player);
    }
    
    public static String getData(final Player player, final String key) {
        return get().getData(player, key);
    }
    
    public static void setData(final Player player, final String key, final String value) {
        get().setData(player, key, value);
    }
    
    public static String getPersistentData(final Player player, final String key) {
        return get().getPersistentData(player, key);
    }
    
    public static void setPersistentData(final Player player, final String key, final String value) {
        get().setPersistentData(player, key, value);
    }
    
    public static void on(final Plugin plugin, final String channel, final Consumer<byte[]> callback) {
        get().on(plugin, channel, callback);
    }
    
    public static void onString(final Plugin plugin, final String channel, final Consumer<String> callback) {
        get().onString(plugin, channel, callback);
    }
    
    public static void on(final Plugin plugin, final String channel, final BiConsumer<byte[], BiConsumer<String, byte[]>> callbackWithReply) {
        get().on(plugin, channel, callbackWithReply);
    }
    
    public static void onString(final Plugin plugin, final String channel, final BiConsumer<String, BiConsumer<String, String>> callbackWithReply) {
        get().onString(plugin, channel, callbackWithReply);
    }
    
    public static void notify(final String channel, final byte[] data) {
        get().notify(channel, data);
    }
    
    public static void notify(final String channel, final String data) {
        get().notify(channel, data);
    }
    
    public static void notify(final Chunk chunk, final String channel, final byte[] data) {
        get().notify(chunk, channel, data);
    }
    
    public static void notify(final Chunk chunk, final String channel, final String data) {
        get().notify(chunk, channel, data);
    }
    
    public static void notifyOwningServer(final Chunk chunk, final String channel, final byte[] data) {
        get().notifyOwningServer(chunk, channel, data);
    }
    
    public static void notifyOwningServer(final Chunk chunk, final String channel, final String data) {
        get().notifyOwningServer(chunk, channel, data);
    }
    
    public static void notifyOwningServer(final Player player, final String channel, final byte[] data) {
        get().notifyOwningServer(player, channel, data);
    }
    
    public static void notifyOwningServer(final Player player, final String channel, final String data) {
        get().notifyOwningServer(player, channel, data);
    }
    
    public static void chatOnOtherServers(final Player player, final String message) {
        get().chatOnOtherServers(player, message);
    }
    
    public static Collection<? extends Player> getAllOnlinePlayers() {
        return get().getAllOnlinePlayers();
    }
    
    public static Collection<? extends Player> getLocalOnlinePlayers() {
        return get().getLocalOnlinePlayers();
    }
    
    public static DataStorageImpl getDataStorage() {
        return get().getDataStorage();
    }
}

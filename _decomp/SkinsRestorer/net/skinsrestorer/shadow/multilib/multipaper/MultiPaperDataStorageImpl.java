// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.multilib.multipaper;

import java.util.Map;
import org.bukkit.Bukkit;
import java.util.concurrent.CompletableFuture;
import net.skinsrestorer.shadow.multilib.DataStorageImpl;

public class MultiPaperDataStorageImpl implements DataStorageImpl
{
    @Override
    public CompletableFuture<String> get(final String key) {
        return Bukkit.getMultiPaperDataStorage().get(key);
    }
    
    @Override
    public CompletableFuture<String> get(final String key, final String def) {
        return Bukkit.getMultiPaperDataStorage().get(key, def);
    }
    
    @Override
    public CompletableFuture<Long> getLong(final String key) {
        return Bukkit.getMultiPaperDataStorage().getLong(key);
    }
    
    @Override
    public CompletableFuture<Long> getLong(final String key, final long def) {
        return Bukkit.getMultiPaperDataStorage().getLong(key, def);
    }
    
    @Override
    public CompletableFuture<Integer> getInt(final String key) {
        return Bukkit.getMultiPaperDataStorage().getInt(key);
    }
    
    @Override
    public CompletableFuture<Integer> getInt(final String key, final int def) {
        return Bukkit.getMultiPaperDataStorage().getInt(key, def);
    }
    
    @Override
    public CompletableFuture<Double> getDouble(final String key) {
        return Bukkit.getMultiPaperDataStorage().getDouble(key);
    }
    
    @Override
    public CompletableFuture<Double> getDouble(final String key, final double def) {
        return Bukkit.getMultiPaperDataStorage().getDouble(key, def);
    }
    
    @Override
    public CompletableFuture<Map<String, String>> list() {
        return Bukkit.getMultiPaperDataStorage().list();
    }
    
    @Override
    public CompletableFuture<Map<String, String>> list(final String keyPrefix) {
        return Bukkit.getMultiPaperDataStorage().list(keyPrefix);
    }
    
    @Override
    public CompletableFuture<String> set(final String key, final String value) {
        return Bukkit.getMultiPaperDataStorage().set(key, value);
    }
    
    @Override
    public CompletableFuture<Long> set(final String key, final long value) {
        return Bukkit.getMultiPaperDataStorage().set(key, value);
    }
    
    @Override
    public CompletableFuture<Integer> set(final String key, final int value) {
        return Bukkit.getMultiPaperDataStorage().set(key, value);
    }
    
    @Override
    public CompletableFuture<Double> set(final String key, final double value) {
        return Bukkit.getMultiPaperDataStorage().set(key, value);
    }
    
    @Override
    public CompletableFuture<String> add(final String key, final String increment) {
        return Bukkit.getMultiPaperDataStorage().add(key, increment);
    }
    
    @Override
    public CompletableFuture<Long> add(final String key, final long increment) {
        return Bukkit.getMultiPaperDataStorage().add(key, increment);
    }
    
    @Override
    public CompletableFuture<Integer> add(final String key, final int increment) {
        return Bukkit.getMultiPaperDataStorage().add(key, increment);
    }
    
    @Override
    public CompletableFuture<Double> add(final String key, final double increment) {
        return Bukkit.getMultiPaperDataStorage().add(key, increment);
    }
}

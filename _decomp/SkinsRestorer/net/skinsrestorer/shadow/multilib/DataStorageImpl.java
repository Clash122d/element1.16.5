// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.multilib;

import net.skinsrestorer.shadow.multilib.util.DataStorageCache;
import org.bukkit.plugin.Plugin;
import java.util.Map;
import java.util.function.Function;
import java.util.concurrent.CompletableFuture;

public interface DataStorageImpl
{
    CompletableFuture<String> get(final String p0);
    
    default CompletableFuture<String> get(final String key, final String def) {
        return this.get(key).thenApply(value -> (value != null) ? value : def);
    }
    
    default CompletableFuture<Long> getLong(final String key) {
        return this.get(key).thenApply((Function<? super String, ? extends Long>)Long::parseLong);
    }
    
    default CompletableFuture<Long> getLong(final String key, final long def) {
        return this.getLong(key).exceptionally(throwable -> def);
    }
    
    default CompletableFuture<Integer> getInt(final String key) {
        return this.get(key).thenApply((Function<? super String, ? extends Integer>)Integer::parseInt);
    }
    
    default CompletableFuture<Integer> getInt(final String key, final int def) {
        return this.getInt(key).exceptionally(throwable -> def);
    }
    
    default CompletableFuture<Double> getDouble(final String key) {
        return this.get(key).thenApply((Function<? super String, ? extends Double>)Double::parseDouble);
    }
    
    default CompletableFuture<Double> getDouble(final String key, final double def) {
        return this.getDouble(key).exceptionally(throwable -> def);
    }
    
    default CompletableFuture<Map<String, String>> list() {
        return this.list(null);
    }
    
    CompletableFuture<Map<String, String>> list(final String p0);
    
    CompletableFuture<String> set(final String p0, final String p1);
    
    default CompletableFuture<Long> set(final String key, final long value) {
        return this.set(key, Long.toString(value)).thenApply((Function<? super String, ? extends Long>)Long::parseLong);
    }
    
    default CompletableFuture<Integer> set(final String key, final int value) {
        return this.set(key, Integer.toString(value)).thenApply((Function<? super String, ? extends Integer>)Integer::parseInt);
    }
    
    default CompletableFuture<Double> set(final String key, final double value) {
        return this.set(key, Double.toString(value)).thenApply((Function<? super String, ? extends Double>)Double::parseDouble);
    }
    
    CompletableFuture<String> add(final String p0, final String p1);
    
    default CompletableFuture<Long> add(final String key, final long increment) {
        return this.add(key, Long.toString(increment)).thenApply((Function<? super String, ? extends Long>)Long::parseLong);
    }
    
    default CompletableFuture<Integer> add(final String key, final int increment) {
        return this.add(key, Integer.toString(increment)).thenApply((Function<? super String, ? extends Integer>)Integer::parseInt);
    }
    
    default CompletableFuture<Double> add(final String key, final double increment) {
        return this.add(key, Double.toString(increment)).thenApply((Function<? super String, ? extends Double>)Double::parseDouble);
    }
    
    default DataStorageCache createCache(final Plugin plugin, final String keyPrefix) {
        return new DataStorageCache(plugin, keyPrefix, this);
    }
}

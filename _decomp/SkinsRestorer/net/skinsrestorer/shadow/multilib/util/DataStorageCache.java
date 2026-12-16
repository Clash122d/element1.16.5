// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.multilib.util;

import java.util.Iterator;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import java.util.Objects;
import net.skinsrestorer.shadow.multilib.MultiLib;
import java.util.HashMap;
import org.bukkit.plugin.Plugin;
import java.util.Map;
import net.skinsrestorer.shadow.multilib.DataStorageImpl;

public class DataStorageCache
{
    private static final String CHANNEL = "multilib:datastoragecacheupdate";
    private final String keyPrefix;
    private final DataStorageImpl dataStorage;
    private final Map<String, String> cache;
    
    public DataStorageCache(final Plugin plugin, final String keyPrefix, final DataStorageImpl dataStorage) {
        this.cache = new HashMap<String, String>();
        this.keyPrefix = keyPrefix;
        this.dataStorage = dataStorage;
        MultiLib.onString(plugin, "multilib:datastoragecacheupdate", key -> {
            if (key.startsWith(keyPrefix)) {
                dataStorage.get(key).thenAccept(value -> {
                    if (value == null) {
                        this.cache.remove(key);
                    }
                    else {
                        this.cache.put(key, value);
                    }
                });
            }
            return;
        });
        final CompletableFuture<Map<String, String>> list = dataStorage.list(keyPrefix);
        final Map<String, String> cache = this.cache;
        Objects.requireNonNull(cache);
        list.thenAccept((Consumer<? super Map<String, String>>)cache::putAll).join();
    }
    
    private void checkKey(final String key) throws IllegalArgumentException {
        if (!key.startsWith(this.keyPrefix)) {
            throw new IllegalArgumentException((Object)key + " does not have the prefix " + (Object)this.keyPrefix);
        }
    }
    
    public String get(final String key) {
        this.checkKey(key);
        return this.cache.get(key);
    }
    
    public String get(final String key, final String def) {
        final String value = this.get(key);
        return (value != null) ? value : def;
    }
    
    public long getLong(final String key) throws NumberFormatException {
        return Long.parseLong(this.get(key));
    }
    
    public long getLong(final String key, final long def) {
        try {
            return this.getLong(key);
        }
        catch (final NumberFormatException e) {
            return def;
        }
    }
    
    public int getInt(final String key) throws NumberFormatException {
        return Integer.parseInt(this.get(key));
    }
    
    public int getInt(final String key, final int def) {
        try {
            return this.getInt(key);
        }
        catch (final NumberFormatException e) {
            return def;
        }
    }
    
    public double getDouble(final String key) throws NumberFormatException, NullPointerException {
        return Double.parseDouble(this.get(key));
    }
    
    public double getDouble(final String key, final double def) {
        try {
            return this.getDouble(key);
        }
        catch (final NumberFormatException | NullPointerException e) {
            return def;
        }
    }
    
    public Map<String, String> list(final String keyPrefix) {
        this.checkKey(keyPrefix);
        final Map<String, String> list = new HashMap<String, String>();
        for (final Map.Entry<String, String> entry : this.cache.entrySet()) {
            if (entry.getKey() != null && entry.getKey().startsWith(keyPrefix)) {
                list.put(entry.getKey(), entry.getValue());
            }
        }
        return list;
    }
    
    public void set(final String key, final String value) {
        this.cache.put(key, value);
        this.dataStorage.set(key, value).thenAccept(newValue -> this.cache.put(key, newValue)).thenRun(() -> MultiLib.notify("multilib:datastoragecacheupdate", key));
    }
    
    public void set(final String key, final long value) {
        this.set(key, Long.toString(value));
    }
    
    public void set(final String key, final int value) {
        this.set(key, Integer.toString(value));
    }
    
    public void set(final String key, final double value) {
        this.set(key, Double.toString(value));
    }
    
    public void add(final String key, final String increment) {
        this.cache.put(key, StringAddition.add(key, increment));
        this.dataStorage.add(key, increment).thenAccept(newValue -> this.cache.put(key, newValue)).thenRun(() -> MultiLib.notify("multilib:datastoragecacheupdate", key));
    }
    
    public void add(final String key, final long increment) {
        this.add(key, Long.toString(increment));
    }
    
    public void add(final String key, final int increment) {
        this.add(key, Integer.toString(increment));
    }
    
    public void add(final String key, final double increment) {
        this.add(key, Double.toString(increment));
    }
}

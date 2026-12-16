// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.multilib.bukkit;

import java.util.concurrent.TimeUnit;
import org.bukkit.entity.Player;
import java.util.function.BiConsumer;
import java.util.Objects;
import java.util.Iterator;
import org.bukkit.configuration.InvalidConfigurationException;
import java.io.IOException;
import org.bukkit.configuration.file.YamlConfiguration;
import java.io.File;
import java.util.HashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.Map;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.UUID;

public class StoredData
{
    private long lastLogin;
    private final UUID uuid;
    private final ScheduledThreadPoolExecutor scheduler;
    private final Map<String, String> data;
    private final Map<String, String> persistentData;
    private boolean needsSaving;
    private ScheduledFuture<?> saveFuture;
    
    public StoredData(final UUID uuid, final long lastLogin, final ScheduledThreadPoolExecutor scheduler) {
        this.data = new HashMap<String, String>();
        this.persistentData = new HashMap<String, String>();
        this.needsSaving = false;
        this.saveFuture = null;
        this.uuid = uuid;
        this.lastLogin = lastLogin;
        this.scheduler = scheduler;
        this.load();
    }
    
    private File getFile() {
        return new File("multilib-data/" + this.uuid + ".json");
    }
    
    private void load() {
        if (this.getFile().isFile()) {
            try {
                final YamlConfiguration configuration = new YamlConfiguration();
                configuration.load(this.getFile());
                for (final String key : configuration.getKeys(true)) {
                    this.persistentData.put(key, configuration.getString(key));
                }
            }
            catch (final IOException | InvalidConfigurationException e) {
                e.printStackTrace();
            }
        }
    }
    
    public void save() {
        if (this.needsSaving) {
            final YamlConfiguration configuration = new YamlConfiguration();
            final Map<String, String> persistentData = this.persistentData;
            final YamlConfiguration obj = configuration;
            Objects.requireNonNull(obj);
            persistentData.forEach(obj::set);
            try {
                configuration.save(this.getFile());
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
            this.needsSaving = false;
        }
    }
    
    private void checkIfPlayerChanged(final Player player) {
        if (this.lastLogin != player.getLastLogin()) {
            this.lastLogin = player.getLastLogin();
            this.data.clear();
        }
    }
    
    public String getData(final Player player, final String key) {
        this.checkIfPlayerChanged(player);
        return this.data.get(key);
    }
    
    public void setData(final Player player, final String key, final String value) {
        this.checkIfPlayerChanged(player);
        this.data.put(key, value);
    }
    
    public String getPersistentData(final String key) {
        return this.persistentData.get(key);
    }
    
    public void setPersistentData(final String key, final String value) {
        this.persistentData.put(key, value);
        this.needsSaving = true;
        if (this.saveFuture == null || this.saveFuture.isDone() || this.saveFuture.isCancelled()) {
            this.saveFuture = this.scheduler.schedule(this::save, 60L, TimeUnit.SECONDS);
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.storage;

import java.util.Iterator;
import com.google.common.collect.Maps;
import org.bukkit.configuration.file.YamlConfiguration;
import java.util.Collections;
import java.util.Map;
import java.io.File;
import java.util.concurrent.CompletableFuture;
import java.util.UUID;
import me.jasperjh.animatedscoreboard.AnimatedScoreboard;
import me.jasperjh.animatedscoreboard.config.PluginConfig;

public class FileStorage implements PlayerStorage
{
    private PluginConfig playerConfig;
    
    @Override
    public boolean setup(final AnimatedScoreboard plugin) {
        this.playerConfig = new PluginConfig(plugin, "playerdata");
        return true;
    }
    
    @Override
    public CompletableFuture<Boolean> isScoreboardEnabled(final UUID uuid) {
        return CompletableFuture.supplyAsync(() -> this.playerConfig.getBoolean("enabled." + uuid, true));
    }
    
    @Override
    public void setScoreboardEnabled(final UUID uuid, final boolean enabled) {
        if (AnimatedScoreboard.getInstance().isDisabling()) {
            this.save(uuid, enabled);
        }
        else {
            CompletableFuture.runAsync(() -> this.save(uuid, enabled));
        }
    }
    
    private void save(final UUID uuid, final boolean enabled) {
        this.playerConfig.set("enabled." + uuid, enabled);
    }
    
    @Override
    public void close() {
        this.playerConfig.saveConfig();
    }
    
    @Override
    public boolean isValid(final AnimatedScoreboard plugin) {
        return true;
    }
    
    @Override
    public boolean exists(final AnimatedScoreboard plugin) {
        return new File(plugin.getDataFolder(), "playerdata.yml").exists();
    }
    
    @Override
    public Map<UUID, Boolean> clearAll(final AnimatedScoreboard plugin) {
        final File file = new File(plugin.getDataFolder(), "playerdata.yml");
        if (!file.exists()) {
            return Collections.emptyMap();
        }
        final YamlConfiguration configuration = YamlConfiguration.loadConfiguration(file);
        if (!configuration.contains("enabled") || !configuration.isConfigurationSection("enabled")) {
            file.delete();
            return Collections.emptyMap();
        }
        final Map<UUID, Boolean> data = Maps.newHashMap();
        for (final String key : configuration.getConfigurationSection("enabled").getKeys(false)) {
            final UUID uuid = UUID.fromString(key);
            data.put(uuid, configuration.getBoolean("enabled." + uuid));
        }
        this.playerConfig = null;
        file.delete();
        return data;
    }
    
    @Override
    public void importAll(final Map<UUID, Boolean> data) {
        for (final Map.Entry<UUID, Boolean> entry : data.entrySet()) {
            this.playerConfig.set("enabled." + entry.getKey(), entry.getValue());
        }
        this.playerConfig.saveConfig();
    }
}

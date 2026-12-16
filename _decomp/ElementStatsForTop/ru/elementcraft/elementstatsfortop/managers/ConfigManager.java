// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementstatsfortop.managers;

import lombok.Generated;
import java.util.Iterator;
import org.bukkit.configuration.ConfigurationSection;
import java.util.List;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.ChatColor;
import java.util.Collection;
import java.io.File;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.HashMap;
import java.util.HashSet;
import ru.elementcraft.elementstatsfortop.StatisticsRewards;
import ru.elementcraft.elementstatsfortop.StatsType;
import java.util.Map;
import java.util.Set;

public class ConfigManager
{
    private int maxGlobalKillAmount;
    private long maxGlobalKillTime;
    private int maxLocalKillAmount;
    private long maxLocalKillTime;
    private int maxGlobalAbilityUsageAmount;
    private long maxGlobalAbilityUsageTime;
    private long maxGlobalAbilityUsageCooldown;
    private int maxLocalAbilityUsageAmount;
    private long maxLocalAbilityUsageTime;
    private long maxLocalAbilityUsageCooldown;
    private Set<String> ignoredAbilities;
    private Map<StatsType, StatisticsRewards> rewards;
    private Map<String, String> messages;
    
    public ConfigManager() {
        this.maxGlobalKillAmount = 4;
        this.maxGlobalKillTime = 120000L;
        this.maxLocalKillAmount = 10;
        this.maxLocalKillTime = 60000L;
        this.maxGlobalAbilityUsageAmount = 30;
        this.maxGlobalAbilityUsageTime = 60000L;
        this.maxGlobalAbilityUsageCooldown = 600000L;
        this.maxLocalAbilityUsageAmount = 5;
        this.maxLocalAbilityUsageTime = 20000L;
        this.maxLocalAbilityUsageCooldown = 600000L;
        this.ignoredAbilities = new HashSet<String>();
        this.rewards = new HashMap<StatsType, StatisticsRewards>();
        this.messages = new HashMap<String, String>();
    }
    
    public void load(final JavaPlugin plugin) {
        final File configFile = new File(String.valueOf(plugin.getDataFolder()) + File.separator + "config.yml");
        if (!configFile.exists()) {
            plugin.getLogger().info("Configuration not found, creating a new one...");
            plugin.saveDefaultConfig();
        }
        plugin.reloadConfig();
        final FileConfiguration configuration = plugin.getConfig();
        this.maxGlobalKillAmount = configuration.getInt("settings.max_global_kill_amount");
        this.maxGlobalKillTime = configuration.getLong("settings.max_global_kill_time");
        this.maxLocalKillAmount = configuration.getInt("settings.max_local_kill_amount");
        this.maxLocalKillTime = configuration.getLong("settings.max_local_kill_time");
        this.maxGlobalAbilityUsageAmount = configuration.getInt("settings.max_global_ability_usage_amount");
        this.maxGlobalAbilityUsageTime = configuration.getLong("settings.max_global_ability_usage_time");
        this.maxGlobalAbilityUsageCooldown = configuration.getLong("settings.max_global_ability_usage_cooldown");
        this.maxLocalAbilityUsageAmount = configuration.getInt("settings.max_local_ability_usage_amount");
        this.maxLocalAbilityUsageTime = configuration.getLong("settings.max_local_ability_usage_time");
        this.maxLocalAbilityUsageCooldown = configuration.getLong("settings.max_local_ability_usage_cooldown");
        this.ignoredAbilities = new HashSet<String>(configuration.getStringList("settings.ignored_abilities"));
        final Map<StatsType, StatisticsRewards> rewards = new HashMap<StatsType, StatisticsRewards>();
        final StatsType[] values = StatsType.values();
        for (int length = values.length, i = 0; i < length; ++i) {
            final StatsType type = values[i];
            final List<String> first = configuration.getStringList("settings.rewards." + type.name().toLowerCase() + ".first");
            final List<String> second = configuration.getStringList("settings.rewards." + type.name().toLowerCase() + ".second");
            final List<String> third = configuration.getStringList("settings.rewards." + type.name().toLowerCase() + ".third");
            final List<String> other = configuration.getStringList("settings.rewards." + type.name().toLowerCase() + ".other");
            rewards.put(type, new StatisticsRewards(type, first, second, third, other));
        }
        this.rewards = rewards;
        final HashMap<String, String> tmp = new HashMap<String, String>();
        final ConfigurationSection messagesSection = configuration.getConfigurationSection("messages");
        if (messagesSection != null) {
            for (final String key : messagesSection.getKeys(false)) {
                final String message = messagesSection.getString(key);
                final String coloredMessage = ChatColor.translateAlternateColorCodes('&', message);
                tmp.put(key, coloredMessage);
            }
        }
        this.messages = tmp;
    }
    
    public String getMessage(final String key) {
        final String message = this.messages.get(key);
        if (message == null) {
            return "<invalid message translate key '" + key + "'>";
        }
        return message;
    }
    
    public StatisticsRewards getStatisticsRewards(final StatsType type) {
        return this.rewards.get(type);
    }
    
    @Generated
    public int getMaxGlobalKillAmount() {
        return this.maxGlobalKillAmount;
    }
    
    @Generated
    public long getMaxGlobalKillTime() {
        return this.maxGlobalKillTime;
    }
    
    @Generated
    public int getMaxLocalKillAmount() {
        return this.maxLocalKillAmount;
    }
    
    @Generated
    public long getMaxLocalKillTime() {
        return this.maxLocalKillTime;
    }
    
    @Generated
    public int getMaxGlobalAbilityUsageAmount() {
        return this.maxGlobalAbilityUsageAmount;
    }
    
    @Generated
    public long getMaxGlobalAbilityUsageTime() {
        return this.maxGlobalAbilityUsageTime;
    }
    
    @Generated
    public long getMaxGlobalAbilityUsageCooldown() {
        return this.maxGlobalAbilityUsageCooldown;
    }
    
    @Generated
    public int getMaxLocalAbilityUsageAmount() {
        return this.maxLocalAbilityUsageAmount;
    }
    
    @Generated
    public long getMaxLocalAbilityUsageTime() {
        return this.maxLocalAbilityUsageTime;
    }
    
    @Generated
    public long getMaxLocalAbilityUsageCooldown() {
        return this.maxLocalAbilityUsageCooldown;
    }
    
    @Generated
    public Set<String> getIgnoredAbilities() {
        return this.ignoredAbilities;
    }
    
    @Generated
    public Map<StatsType, StatisticsRewards> getRewards() {
        return this.rewards;
    }
    
    @Generated
    public Map<String, String> getMessages() {
        return this.messages;
    }
}

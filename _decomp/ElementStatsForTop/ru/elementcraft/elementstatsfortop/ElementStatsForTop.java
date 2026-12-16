// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementstatsfortop;

import lombok.Generated;
import org.bukkit.command.CommandExecutor;
import ru.elementcraft.elementstatsfortop.commands.CommandElementStatsForTopExecutor;
import org.bukkit.event.Listener;
import ru.elementcraft.elementstatsfortop.listeners.PlayerListener;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.elementstatsfortop.tasks.SaveTask;
import ru.elementcraft.elementstatsfortop.placeholders.StatisticsPlaceholder;
import ru.elementcraft.elementstatsfortop.managers.StatisticsManager;
import ru.elementcraft.elementstatsfortop.database.DatabaseRepository;
import ru.elementcraft.elementstatsfortop.managers.ConfigManager;
import org.bukkit.plugin.java.JavaPlugin;

public class ElementStatsForTop extends JavaPlugin
{
    private static ElementStatsForTop instance;
    private ConfigManager configManager;
    private DatabaseRepository databaseRepository;
    private StatisticsManager statisticsManager;
    private StatisticsPlaceholder statisticsPlaceholder;
    private SaveTask saveTask;
    
    public void onEnable() {
        ElementStatsForTop.instance = this;
        (this.configManager = new ConfigManager()).load(this);
        (this.databaseRepository = new DatabaseRepository()).load(this);
        (this.statisticsManager = new StatisticsManager(this.getLogger(), this.configManager, this.databaseRepository)).load();
        (this.statisticsPlaceholder = new StatisticsPlaceholder(this.statisticsManager)).register();
        (this.saveTask = new SaveTask(this.statisticsManager)).runTaskTimerAsynchronously((Plugin)this, 6000L, 6000L);
        this.getServer().getPluginManager().registerEvents((Listener)new PlayerListener(this.statisticsManager, this.configManager), (Plugin)this);
        this.getCommand("elementstatsfortop").setExecutor((CommandExecutor)new CommandElementStatsForTopExecutor(this.configManager, this.statisticsManager));
        this.getLogger().info("\u041f\u043b\u0430\u0433\u0438\u043d \u0443\u0441\u043f\u0435\u0448\u043d\u043e \u0437\u0430\u043f\u0443\u0449\u0435\u043d.");
    }
    
    public void onDisable() {
        this.saveTask.cancel();
        this.statisticsPlaceholder.unregister();
        this.statisticsManager.unload();
        this.databaseRepository.unload();
        this.getLogger().info("\u041f\u043b\u0430\u0433\u0438\u043d \u0443\u0441\u043f\u0435\u0448\u043d\u043e \u0432\u044b\u043a\u043b\u044e\u0447\u0435\u043d.");
    }
    
    @Generated
    public ConfigManager getConfigManager() {
        return this.configManager;
    }
    
    @Generated
    public DatabaseRepository getDatabaseRepository() {
        return this.databaseRepository;
    }
    
    @Generated
    public StatisticsManager getStatisticsManager() {
        return this.statisticsManager;
    }
    
    @Generated
    public StatisticsPlaceholder getStatisticsPlaceholder() {
        return this.statisticsPlaceholder;
    }
    
    @Generated
    public SaveTask getSaveTask() {
        return this.saveTask;
    }
    
    @Generated
    public static ElementStatsForTop getInstance() {
        return ElementStatsForTop.instance;
    }
}

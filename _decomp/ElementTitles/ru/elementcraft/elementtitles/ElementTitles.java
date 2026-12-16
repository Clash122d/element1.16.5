// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtitles;

import ru.elementcraft.elementtitles.api.Title;
import lombok.Generated;
import org.bukkit.command.CommandSender;
import java.util.List;
import java.util.ArrayList;
import java.util.logging.Level;
import ru.elementcraft.elementtitles.api.TPlayer;
import java.util.Iterator;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import ru.elementcraft.elementtitles.listeners.PlayerListener;
import org.bukkit.command.CommandExecutor;
import ru.elementcraft.elementtitles.commands.TitlesCommand;
import org.bukkit.configuration.Configuration;
import java.io.File;
import ru.elementcraft.elementtitles.inventory.InventoryManager;
import ru.elementcraft.elementtitles.api.TitleSelector;
import org.bukkit.configuration.file.YamlConfiguration;
import ru.elementcraft.elementtitles.database.StorageExecutions;
import org.bukkit.plugin.java.JavaPlugin;

public class ElementTitles extends JavaPlugin
{
    private static ElementTitles instance;
    private StorageExecutions storageExecutions;
    private YamlConfiguration menuConfig;
    private TitleSelector titleSelector;
    private Economy economy;
    private ElementTitlesPlaceholder elementTitlesPlaceholder;
    private InventoryManager inventoryManager;
    
    public void onEnable() {
        (ElementTitles.instance = this).saveDefaultConfig();
        final File menuFile = new File(this.getDataFolder(), "menu.yml");
        if (!menuFile.exists()) {
            this.saveResource("menu.yml", false);
        }
        this.menuConfig = YamlConfiguration.loadConfiguration(menuFile);
        final FileConfiguration config = this.getConfig();
        this.storageExecutions = new StorageExecutions(this.getLogger(), config.getString("mysql-host"), config.getString("mysql-username"), config.getString("mysql-password"), config.getString("mysql-database"), config.getString("mysql-port"));
        this.titleSelector = new TitleSelector((Configuration)config);
        this.economy = new Economy.PointsEconomy();
        this.inventoryManager = new InventoryManager(this, this.getLogger(), this.titleSelector, this.storageExecutions, this.menuConfig, this.economy);
        this.getCommand("titles").setExecutor((CommandExecutor)new TitlesCommand(this.storageExecutions, this.titleSelector, this.inventoryManager));
        this.executionCommands(config);
        (this.elementTitlesPlaceholder = new ElementTitlesPlaceholder(this.storageExecutions, this.titleSelector)).register();
        this.getServer().getPluginManager().registerEvents((Listener)new PlayerListener(this.storageExecutions), (Plugin)this);
        Bukkit.getScheduler().runTaskTimerAsynchronously((Plugin)this, () -> {
            Bukkit.getOnlinePlayers().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Player player = iterator.next();
                final TPlayer tPlayer = this.getTPlayer(player);
                this.titleSelector.getTitles().stream().filter(title -> !tPlayer.getTitles().contains(title.getNumber())).filter(title -> player.hasPermission(title.getGlobalPermission())).forEach(title -> this.storageExecutions.set(player.getName(), title.getNumber()));
            }
        }, 0L, 20L);
    }
    
    public void onDisable() {
        this.elementTitlesPlaceholder.unregister();
        if (this.storageExecutions != null && !this.storageExecutions.getStorage().isClosed()) {
            try {
                this.storageExecutions.getStorage().close();
            }
            catch (final Exception exception) {
                this.getLogger().log(Level.SEVERE, "Error during close storage", exception);
            }
        }
        Bukkit.getScheduler().cancelTasks((Plugin)this);
    }
    
    private TPlayer getTPlayer(final Player player) {
        final TPlayer tPlayer = this.storageExecutions.getTPlayer(player.getName());
        if (tPlayer != null) {
            return tPlayer;
        }
        return new TPlayer(player.getName(), new ArrayList<String>(), null);
    }
    
    private void executionCommands(final FileConfiguration config) {
        if (config.getBoolean("execution_commands.enable")) {
            Bukkit.getScheduler().runTaskTimer((Plugin)this, () -> {
                config.getStringList("execution_commands.commands").iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final String command = iterator.next();
                    Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), command);
                }
            }, 0L, 20L * config.getLong("execution_commands.interval"));
        }
    }
    
    @Generated
    public StorageExecutions getStorageExecutions() {
        return this.storageExecutions;
    }
    
    @Generated
    public YamlConfiguration getMenuConfig() {
        return this.menuConfig;
    }
    
    @Generated
    public TitleSelector getTitleSelector() {
        return this.titleSelector;
    }
    
    @Generated
    public Economy getEconomy() {
        return this.economy;
    }
    
    @Generated
    public ElementTitlesPlaceholder getElementTitlesPlaceholder() {
        return this.elementTitlesPlaceholder;
    }
    
    @Generated
    public InventoryManager getInventoryManager() {
        return this.inventoryManager;
    }
    
    @Generated
    public static ElementTitles getInstance() {
        return ElementTitles.instance;
    }
}

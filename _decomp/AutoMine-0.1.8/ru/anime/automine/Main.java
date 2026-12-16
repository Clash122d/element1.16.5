// 
// Decompiled by Procyon v0.6.0
// 

package ru.anime.automine;

import java.util.HashMap;
import org.bukkit.scheduler.BukkitScheduler;
import java.io.IOException;
import ru.anime.automine.automine.LoadAutoMine;
import org.bukkit.Bukkit;
import ru.anime.automine.event.BreakBlock;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import ru.anime.automine.event.ClickBlock;
import org.bukkit.command.CommandExecutor;
import ru.anime.automine.command.AutoMineCommand;
import ru.anime.automine.util.AutoMinePlaceholder;
import ru.anime.automine.automine.AutoMine;
import java.util.Map;
import org.bukkit.configuration.file.FileConfiguration;
import java.io.File;
import org.bukkit.plugin.java.JavaPlugin;

public final class Main extends JavaPlugin
{
    private static Main instance;
    private static File AutoMines;
    private static FileConfiguration cfg;
    public static Map<String, AutoMine> autoMines;
    private AutoMinePlaceholder placeholderExpansion;
    
    public static Main getInstance() {
        return Main.instance;
    }
    
    public void onEnable() {
        this.saveDefaultConfig();
        Main.cfg = this.getConfig();
        (Main.instance = this).createAutoMinesFile(true);
        this.getLogger().info("AutoMine Start!");
        this.getCommand("automine").setExecutor((CommandExecutor)new AutoMineCommand());
        this.getServer().getPluginManager().registerEvents((Listener)new ClickBlock(), (Plugin)this);
        this.getServer().getPluginManager().registerEvents((Listener)new BreakBlock(), (Plugin)this);
        if (Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null) {
            (this.placeholderExpansion = new AutoMinePlaceholder(this)).register();
        }
        else {
            this.getLogger().warning("PlaceholderAPI \u043d\u0435 \u043e\u0431\u043d\u0430\u0440\u0443\u0436\u0435\u043d! \u041d\u0435\u043a\u043e\u0442\u043e\u0440\u044b\u0435 \u0444\u0443\u043d\u043a\u0446\u0438\u0438 \u043c\u043e\u0433\u0443\u0442 \u0431\u044b\u0442\u044c \u043d\u0435\u0434\u043e\u0441\u0442\u0443\u043f\u043d\u044b.");
        }
        Bukkit.getScheduler().runTaskTimer((Plugin)this, this::tick, 0L, 20L);
    }
    
    public void onDisable() {
        this.getLogger().info("Stop!");
        if (this.placeholderExpansion != null) {
            this.placeholderExpansion.unregister();
        }
        Main.autoMines.values().forEach(AutoMine::stop);
    }
    
    public void reload() {
        Main.autoMines.values().forEach(AutoMine::stop);
        Main.autoMines.clear();
        this.reloadConfig();
        Main.cfg = this.getConfig();
        this.createAutoMinesFile(false);
    }
    
    private void createAutoMinesFile(final Boolean firstStart) {
        try {
            final File autoMinesFile = Main.AutoMines = new File(this.getDataFolder(), "AutoMines.yml");
            if (!autoMinesFile.getParentFile().exists()) {
                autoMinesFile.getParentFile().mkdirs();
            }
            if (autoMinesFile.createNewFile()) {
                this.getLogger().info("\u0424\u0430\u0439\u043b AutoMines.yml \u0443\u0441\u043f\u0435\u0448\u043d\u043e \u0441\u043e\u0437\u0434\u0430\u043d");
                if (firstStart) {
                    this.getLogger().info("\u0428\u0430\u0445\u0442\u0430 \u0437\u0430\u0433\u0440\u0443\u0437\u0438\u0442\u0441\u044f \u0447\u0435\u0440\u0435\u0437 15 \u0441\u0435\u043a\u0443\u043d\u0434!");
                    final BukkitScheduler scheduler = Bukkit.getServer().getScheduler();
                    scheduler.runTaskLater((Plugin)this, () -> LoadAutoMine.loadAutoMines(Main.AutoMines), 300L);
                }
                else {
                    LoadAutoMine.loadAutoMines(Main.AutoMines);
                }
            }
            else if (firstStart) {
                this.getLogger().info("\u0428\u0430\u0445\u0442\u0430 \u0437\u0430\u0433\u0440\u0443\u0437\u0438\u0442\u0441\u044f \u0447\u0435\u0440\u0435\u0437 15 \u0441\u0435\u043a\u0443\u043d\u0434!");
                final BukkitScheduler scheduler = Bukkit.getServer().getScheduler();
                scheduler.runTaskLater((Plugin)this, () -> LoadAutoMine.loadAutoMines(Main.AutoMines), 300L);
            }
            else {
                LoadAutoMine.loadAutoMines(Main.AutoMines);
            }
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    private void tick() {
        Main.autoMines.values().forEach(AutoMine::tick);
    }
    
    public static File getAutoMines() {
        return Main.AutoMines;
    }
    
    public static FileConfiguration getCfg() {
        return Main.cfg;
    }
    
    static {
        Main.autoMines = new HashMap<String, AutoMine>();
    }
}

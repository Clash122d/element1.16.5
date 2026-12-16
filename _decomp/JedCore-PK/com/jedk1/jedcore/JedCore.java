// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore;

import java.util.Iterator;
import org.bukkit.configuration.ConfigurationSection;
import java.util.HashMap;
import org.bukkit.ChatColor;
import java.util.Map;
import org.bukkit.configuration.file.FileConfiguration;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.UnmodifiableIterator;
import com.jedk1.jedcore.util.CollisionInitializer;
import ru.elementcraft.commons.__libraries__.com.google.common.reflect.ClassPath;
import java.io.IOException;
import com.jedk1.jedcore.util.MetricsLite;
import com.jedk1.jedcore.util.FireTick;
import com.jedk1.jedcore.command.Commands;
import com.jedk1.jedcore.ability.waterbending.HealingWaters;
import com.jedk1.jedcore.ability.firebending.LightningBurst;
import com.jedk1.jedcore.ability.firebending.FirePunch;
import com.jedk1.jedcore.util.TempFallingBlock;
import org.bukkit.Bukkit;
import com.jedk1.jedcore.util.CooldownEnforcer;
import com.jedk1.jedcore.util.ChiRestrictor;
import com.jedk1.jedcore.listener.JCListener;
import com.jedk1.jedcore.listener.CommandListener;
import org.bukkit.event.Listener;
import com.jedk1.jedcore.listener.AbilityListener;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.jedk1.jedcore.util.UpdateChecker;
import org.bukkit.World;
import java.io.File;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import org.bukkit.plugin.Plugin;
import org.bukkit.configuration.file.YamlConfiguration;
import java.util.logging.Logger;
import org.bukkit.plugin.java.JavaPlugin;

public class JedCore extends JavaPlugin
{
    public static JedCore plugin;
    public static Logger log;
    public static String dev;
    public static String version;
    public static boolean logDebug;
    public static YamlConfiguration extraScoreboard;
    
    public static void logDebug(final String message) {
        if (JedCore.logDebug) {
            JedCore.plugin.getLogger().info(message);
        }
    }
    
    public void onEnable() {
        if (!this.isJava8orHigher()) {
            this.getLogger().info("JedCore requires Java 8+! Disabling JedCore...");
            this.getServer().getPluginManager().disablePlugin((Plugin)this);
            return;
        }
        JedCore.plugin = this;
        JedCore.log = this.getLogger();
        new JedCoreConfig(this);
        this.saveResource("extraScoreboard.yml", false);
        JedCore.extraScoreboard = YamlConfiguration.loadConfiguration(new File(String.valueOf(this.getDataFolder()) + File.separator + "extraScoreboard.yml"));
        JedCore.logDebug = JedCoreConfig.getConfig((World)null).getBoolean("Properties.LogDebug");
        UpdateChecker.fetch();
        if (!this.isSpigot()) {
            JedCore.log.info("Bukkit detected, JedCore will not function properly.");
        }
        JedCore.dev = this.getDescription().getAuthors().toString().replace("[", "").replace("]", "");
        JedCore.version = this.getDescription().getVersion();
        JCMethods.registerDisabledWorlds();
        CoreAbility.registerPluginAbilities((JavaPlugin)JedCore.plugin, "com.jedk1.jedcore.ability");
        this.getServer().getPluginManager().registerEvents((Listener)new AbilityListener(this), (Plugin)this);
        this.getServer().getPluginManager().registerEvents((Listener)new CommandListener(this), (Plugin)this);
        this.getServer().getPluginManager().registerEvents((Listener)new JCListener(this), (Plugin)this);
        this.getServer().getPluginManager().registerEvents((Listener)new ChiRestrictor(), (Plugin)this);
        this.getServer().getPluginManager().registerEvents((Listener)new CooldownEnforcer(), (Plugin)this);
        Bukkit.getScheduler().runTaskTimer((Plugin)this, TempFallingBlock::manage, 20L, 20L);
        Bukkit.getScheduler().runTaskTimer((Plugin)this, () -> {
            FirePunch.display(Bukkit.getServer());
            LightningBurst.progressAll();
            HealingWaters.heal(Bukkit.getServer());
            return;
        }, 1L, 1L);
        new Commands();
        FireTick.loadMethod();
        Bukkit.getScheduler().runTaskLater((Plugin)this, () -> {
            JCMethods.registerCombos();
            this.initializeCollisions();
            return;
        }, 1L);
        try {
            final MetricsLite metrics = new MetricsLite((Plugin)this);
            metrics.start();
            JedCore.log.info("Initialized Metrics.");
        }
        catch (final IOException e) {
            JedCore.log.info("Failed to submit statistics for MetricsLite.");
        }
    }
    
    public void initializeCollisions() {
        final boolean enabled = this.getConfig().getBoolean("Properties.AbilityCollisions.Enabled");
        if (!enabled) {
            this.getLogger().info("Collisions disabled.");
            return;
        }
        try {
            final ClassPath cp = ClassPath.from(this.getClassLoader());
            for (final ClassPath.ClassInfo info : cp.getTopLevelClassesRecursive("com.jedk1.jedcore.ability")) {
                try {
                    final Class<? extends CoreAbility> abilityClass = (Class<? extends CoreAbility>)Class.forName(info.getName());
                    if (abilityClass == null) {
                        continue;
                    }
                    final CollisionInitializer initializer = new CollisionInitializer((Class<T>)abilityClass);
                    initializer.initialize();
                }
                catch (final Exception ex) {}
            }
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    private boolean isSpigot() {
        return JedCore.plugin.getServer().getVersion().toLowerCase().contains("spigot");
    }
    
    private boolean isJava8orHigher() {
        final String[] versionTokens = System.getProperty("java.version").split("\\.|_|-b");
        final int main = Integer.parseInt(versionTokens[0]);
        if (main > 1) {
            return true;
        }
        final int major = Integer.parseInt(versionTokens[1]);
        return major >= 8;
    }
    
    public void onDisable() {
        TempFallingBlock.removeAllFallingBlocks();
    }
    
    private static Map<String, ChatColor> loadOtherCooldowns(final FileConfiguration configuration) {
        final ConfigurationSection section = configuration.getConfigurationSection("Settings.OtherCooldowns");
        final Map<String, ChatColor> otherAbilities = new HashMap<String, ChatColor>();
        for (final String ability : section.getKeys(false)) {
            final ConfigurationSection abilitySection = section.getConfigurationSection(ability);
            if (abilitySection == null) {
                continue;
            }
            final boolean enabled = abilitySection.getBoolean("Enabled", true);
            if (!enabled) {
                continue;
            }
            final String colorString = abilitySection.getString("Color");
            ChatColor color = null;
            if (colorString != null) {
                color = ChatColor.valueOf(colorString);
            }
            otherAbilities.put(ability, color);
        }
        return otherAbilities;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.protect;

import org.bukkit.event.HandlerList;
import java.util.Iterator;
import org.bukkit.entity.Player;
import com.earth2me.essentials.utils.VersionUtil;
import org.bukkit.event.Listener;
import java.util.logging.Level;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.Plugin;
import com.earth2me.essentials.EssentialsLogger;
import java.util.EnumMap;
import com.earth2me.essentials.metrics.MetricsWrapper;
import org.bukkit.Material;
import java.util.List;
import java.util.Map;
import org.bukkit.plugin.java.JavaPlugin;

public class EssentialsProtect extends JavaPlugin implements IProtect
{
    private final Map<ProtectConfig, Boolean> settingsBoolean;
    private final Map<ProtectConfig, String> settingsString;
    private final Map<ProtectConfig, List<Material>> settingsList;
    private final EmergencyListener emListener;
    private EssentialsConnect ess;
    private transient MetricsWrapper metrics;
    
    public EssentialsProtect() {
        this.settingsBoolean = new EnumMap<ProtectConfig, Boolean>(ProtectConfig.class);
        this.settingsString = new EnumMap<ProtectConfig, String>(ProtectConfig.class);
        this.settingsList = new EnumMap<ProtectConfig, List<Material>>(ProtectConfig.class);
        this.emListener = new EmergencyListener(this);
        this.ess = null;
        this.metrics = null;
    }
    
    public void onEnable() {
        EssentialsLogger.updatePluginLogger((Plugin)this);
        final PluginManager pm = this.getServer().getPluginManager();
        final Plugin essPlugin = pm.getPlugin("Essentials");
        if (essPlugin == null || !essPlugin.isEnabled()) {
            this.enableEmergencyMode(pm);
            return;
        }
        this.initialize(pm, essPlugin);
        if (this.metrics == null) {
            this.metrics = new MetricsWrapper((JavaPlugin)this, 3816, false);
        }
    }
    
    private void initialize(final PluginManager pm, final Plugin essPlugin) {
        this.getLogger().log(Level.INFO, "Continuing to enable Protect.");
        this.ess = new EssentialsConnect(essPlugin, (Plugin)this);
        final EssentialsProtectBlockListener blockListener = new EssentialsProtectBlockListener(this);
        pm.registerEvents((Listener)blockListener, (Plugin)this);
        final EssentialsProtectEntityListener entityListener = new EssentialsProtectEntityListener(this);
        pm.registerEvents((Listener)entityListener, (Plugin)this);
        if (VersionUtil.getServerBukkitVersion().isHigherThan(VersionUtil.v1_13_2_R01)) {
            final EssentialsProtectEntityListener_1_13_2_R1 entityListener_1_13_2_r1 = new EssentialsProtectEntityListener_1_13_2_R1(this);
            pm.registerEvents((Listener)entityListener_1_13_2_r1, (Plugin)this);
        }
        if (VersionUtil.getServerBukkitVersion().isHigherThan(VersionUtil.v1_14_R01)) {
            final EssentialsProtectEntityListener_1_14_R1 entityListener_1_14_r1 = new EssentialsProtectEntityListener_1_14_R1(this);
            pm.registerEvents((Listener)entityListener_1_14_r1, (Plugin)this);
        }
        if (VersionUtil.getServerBukkitVersion().isHigherThanOrEqualTo(VersionUtil.v1_16_1_R01)) {
            final EssentialsProtectBlockListener_1_16_R1 blockListener_1_16_r1 = new EssentialsProtectBlockListener_1_16_R1(this);
            pm.registerEvents((Listener)blockListener_1_16_r1, (Plugin)this);
        }
        final EssentialsProtectWeatherListener weatherListener = new EssentialsProtectWeatherListener(this);
        pm.registerEvents((Listener)weatherListener, (Plugin)this);
    }
    
    private void enableEmergencyMode(final PluginManager pm) {
        pm.registerEvents((Listener)this.emListener, (Plugin)this);
        for (final Player player : this.getServer().getOnlinePlayers()) {
            player.sendMessage("Essentials Protect is in emergency mode. Check your log for errors.");
        }
        this.getLogger().log(Level.SEVERE, "Essentials not installed or failed to load. Essentials Protect is in emergency mode now.");
    }
    
    void disableEmergencyMode() {
        final PluginManager pm = this.getServer().getPluginManager();
        final Plugin essPlugin = pm.getPlugin("Essentials");
        if (essPlugin == null || !essPlugin.isEnabled()) {
            this.getLogger().log(Level.SEVERE, "Tried to disable emergency mode, but Essentials still isn't enabled!");
            return;
        }
        HandlerList.unregisterAll((Listener)this.emListener);
        for (final Player player : this.getServer().getOnlinePlayers()) {
            player.sendMessage("Essentials Protect is no longer in emergency mode.");
        }
        this.getLogger().log(Level.SEVERE, "Essentials was loaded late! Essentials Protect is no longer in emergency mode.");
        this.initialize(pm, essPlugin);
    }
    
    public EssentialsConnect getEssentialsConnect() {
        return this.ess;
    }
    
    public Map<ProtectConfig, Boolean> getSettingsBoolean() {
        return this.settingsBoolean;
    }
    
    public Map<ProtectConfig, String> getSettingsString() {
        return this.settingsString;
    }
    
    public Map<ProtectConfig, List<Material>> getSettingsList() {
        return this.settingsList;
    }
    
    public boolean getSettingBool(final ProtectConfig protectConfig) {
        final Boolean bool = this.settingsBoolean.get(protectConfig);
        return (bool == null) ? protectConfig.getDefaultValueBoolean() : bool;
    }
    
    public String getSettingString(final ProtectConfig protectConfig) {
        final String str = this.settingsString.get(protectConfig);
        return (str == null) ? protectConfig.getDefaultValueString() : str;
    }
}

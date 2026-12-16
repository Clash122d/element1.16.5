// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.enums;

import org.bukkit.plugin.java.JavaPlugin;
import me.jasperjh.animatedscoreboard.AnimatedScoreboard;

public enum ConfigSetting
{
    PLACEHOLDERS("placeholderapi", true), 
    CHECK_UPDATES("check_updates", true), 
    DEBUG_MODE("debug_mode", false), 
    TRIGGERS("enable-triggers", true), 
    FORCE_LEGACY("force-legacy", false), 
    HEX_IN_PLACEHOLDERS("hex-in-placeholders", true);
    
    private String path;
    private boolean defaultSetting;
    
    public boolean getValue() {
        return ((AnimatedScoreboard)JavaPlugin.getPlugin((Class)AnimatedScoreboard.class)).getConfigFile().getBoolean(this.path, this.defaultSetting);
    }
    
    private ConfigSetting(final String path, final boolean defaultSetting) {
        this.path = path;
        this.defaultSetting = defaultSetting;
    }
}

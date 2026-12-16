// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.patch.vulkan;

import lombok.Generated;
import java.util.Iterator;
import java.util.Collection;
import org.bukkit.configuration.file.FileConfiguration;
import me.frep.vulcan.api.event.VulcanFlagEvent;
import java.util.function.Predicate;
import java.time.Duration;
import com.projectkorra.projectkorra.patch.PatchConfig;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

public class VulcanBypassManager
{
    private final Plugin plugin;
    private VulcanListener vulcanListener;
    
    public void setup() {
        try {
            this.vulcanListener = new VulcanListener();
            this.plugin.getServer().getPluginManager().registerEvents((Listener)this.vulcanListener, this.plugin);
            this.applyBypasses(this.vulcanListener, PatchConfig.getConfig());
        }
        catch (final Throwable $ex) {
            throw $ex;
        }
    }
    
    public void applyTempBypass(final Duration bypassTime, final Predicate<VulcanFlagEvent> bypassDetector) {
        this.vulcanListener.applyTempBypass(bypassTime, bypassDetector);
    }
    
    public void applyBypass(final Predicate<VulcanFlagEvent> bypassDetector) {
        this.vulcanListener.applyBypass(bypassDetector);
    }
    
    public void removeBypass(final Predicate<VulcanFlagEvent> bypassDetector) {
        this.vulcanListener.removeBypass(bypassDetector);
    }
    
    private void applyBypasses(final VulcanListener vulcanListener, final FileConfiguration config) {
        for (String abilityName : config.getConfigurationSection("vulcan.bypasses").getKeys(false)) {
            vulcanListener.registerRule(abilityName, config.getStringList("vulcan.bypasses." + abilityName));
        }
    }
    
    @Generated
    public VulcanBypassManager(final Plugin plugin) {
        this.plugin = plugin;
    }
}

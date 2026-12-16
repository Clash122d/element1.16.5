// 
// Decompiled by Procyon v0.6.0
// 

package wgextender;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import java.util.Collection;
import com.sk89q.worldguard.protection.flags.Flags;
import com.sk89q.worldguard.WorldGuard;
import org.bukkit.configuration.file.YamlConfiguration;
import java.util.HashSet;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Set;
import com.sk89q.worldguard.protection.flags.Flag;
import java.util.Map;
import java.io.File;

public class Config
{
    protected static final String miscPvPFlagOperationModeAllow = "allow";
    protected static final String miscPvPFlagOperationModeDeny = "deny";
    protected static final String miscPvPFlagOperationModeDefault = "default";
    protected final File configfile;
    public boolean claimExpandSelectionVertical;
    public boolean claimBlockLimitsEnabled;
    public Map<String, Integer> claimBlockLimins;
    public boolean checkLavaFlow;
    public boolean checkWaterFlow;
    public boolean checkOtherLiquidFlow;
    public boolean checkFireSpreadToRegion;
    public boolean disableFireSpreadInRegion;
    public boolean disableBlockBurnInRegion;
    public boolean checkExplosionBlockDamage;
    public boolean checkExplosionEntityDamage;
    public boolean claimAutoFlagsEnabled;
    public Map<Flag<?>, String> claimAutoFlags;
    public boolean restrictCommandsInRegionEnabled;
    public Set<String> restrictedCommandsInRegion;
    public boolean extendedWorldEditWandEnabled;
    public Boolean miscDefaultPvPFlagOperationMode;
    
    public Config(final WGExtender plugin) {
        this.claimExpandSelectionVertical = false;
        this.claimBlockLimitsEnabled = false;
        this.claimBlockLimins = new LinkedHashMap<String, Integer>();
        this.checkLavaFlow = false;
        this.checkWaterFlow = false;
        this.checkOtherLiquidFlow = false;
        this.checkFireSpreadToRegion = false;
        this.disableFireSpreadInRegion = false;
        this.disableBlockBurnInRegion = false;
        this.checkExplosionBlockDamage = false;
        this.checkExplosionEntityDamage = false;
        this.claimAutoFlagsEnabled = false;
        this.claimAutoFlags = new HashMap<Flag<?>, String>();
        this.restrictCommandsInRegionEnabled = false;
        this.restrictedCommandsInRegion = new HashSet<String>();
        this.extendedWorldEditWandEnabled = false;
        this.miscDefaultPvPFlagOperationMode = null;
        this.configfile = new File(plugin.getDataFolder(), "config.yml");
    }
    
    public void loadConfig() {
        this.loadcfg();
        this.savecfg();
    }
    
    private void loadcfg() {
        final FileConfiguration config = (FileConfiguration)YamlConfiguration.loadConfiguration(this.configfile);
        this.claimExpandSelectionVertical = config.getBoolean("claim.vertexpand", this.claimExpandSelectionVertical);
        this.claimBlockLimitsEnabled = config.getBoolean("claim.blocklimits.enabled", this.claimBlockLimitsEnabled);
        this.claimBlockLimins.clear();
        final ConfigurationSection blimitscs = config.getConfigurationSection("claim.blocklimits.limits");
        if (blimitscs != null) {
            for (final String group : blimitscs.getKeys(false)) {
                this.claimBlockLimins.put(group.toLowerCase(), blimitscs.getInt(group));
            }
        }
        this.checkLavaFlow = config.getBoolean("regionprotect.flow.lava", this.checkLavaFlow);
        this.checkWaterFlow = config.getBoolean("regionprotect.flow.water", this.checkWaterFlow);
        this.checkOtherLiquidFlow = config.getBoolean("regionprotect.flow.other", this.checkOtherLiquidFlow);
        this.checkFireSpreadToRegion = config.getBoolean("regionprotect.fire.spread.toregion", this.checkFireSpreadToRegion);
        this.disableFireSpreadInRegion = config.getBoolean("regionprotect.fire.spread.inregion", this.disableFireSpreadInRegion);
        this.disableBlockBurnInRegion = config.getBoolean("regionprotect.fire.burn", this.disableBlockBurnInRegion);
        this.checkExplosionBlockDamage = config.getBoolean("regionprotect.explosion.block", this.checkExplosionBlockDamage);
        this.checkExplosionEntityDamage = config.getBoolean("regionprotect.explosion.entity", this.checkExplosionEntityDamage);
        this.claimAutoFlagsEnabled = config.getBoolean("autoflags.enabled", this.claimAutoFlagsEnabled);
        this.claimAutoFlags.clear();
        final ConfigurationSection aflagscs = config.getConfigurationSection("autoflags.flags");
        if (aflagscs != null) {
            for (final String sflag : aflagscs.getKeys(false)) {
                final Flag<?> flag = (Flag<?>)Flags.fuzzyMatchFlag(WorldGuard.getInstance().getFlagRegistry(), sflag);
                if (flag != null) {
                    this.claimAutoFlags.put(flag, aflagscs.getString(sflag));
                }
            }
        }
        this.restrictCommandsInRegionEnabled = config.getBoolean("restrictcommands.enabled", this.restrictCommandsInRegionEnabled);
        this.restrictedCommandsInRegion = new HashSet<String>(config.getStringList("restrictcommands.commands"));
        this.extendedWorldEditWandEnabled = config.getBoolean("extendedwewand", this.extendedWorldEditWandEnabled);
        final String miscPvpModeStr = config.getString("misc.pvpmode", "default");
        if (miscPvpModeStr.equalsIgnoreCase("allow")) {
            this.miscDefaultPvPFlagOperationMode = Boolean.TRUE;
        }
        else if (miscPvpModeStr.equalsIgnoreCase("deny")) {
            this.miscDefaultPvPFlagOperationMode = Boolean.FALSE;
        }
        else {
            this.miscDefaultPvPFlagOperationMode = null;
        }
    }
    
    private void savecfg() {
        final FileConfiguration config = (FileConfiguration)new YamlConfiguration();
        config.set("claim.vertexpand", (Object)this.claimExpandSelectionVertical);
        config.set("claim.blocklimits.enabled", (Object)this.claimBlockLimitsEnabled);
        if (this.claimBlockLimins.isEmpty()) {
            config.createSection("claim.blocklimits.limits");
        }
        for (Map.Entry<String, Integer> entry : this.claimBlockLimins.entrySet()) {
            config.set("claim.blocklimits.limits." + (String)entry.getKey(), (Object)entry.getValue());
        }
        config.set("regionprotect.flow.lava", (Object)this.checkLavaFlow);
        config.set("regionprotect.flow.water", (Object)this.checkWaterFlow);
        config.set("regionprotect.flow.other", (Object)this.checkOtherLiquidFlow);
        config.set("regionprotect.fire.spread.toregion", (Object)this.checkFireSpreadToRegion);
        config.set("regionprotect.fire.spread.inregion", (Object)this.disableFireSpreadInRegion);
        config.set("regionprotect.fire.burn", (Object)this.disableBlockBurnInRegion);
        config.set("regionprotect.explosion.block", (Object)this.checkExplosionBlockDamage);
        config.set("regionprotect.explosion.entity", (Object)this.checkExplosionEntityDamage);
        config.set("autoflags.enabled", (Object)this.claimAutoFlagsEnabled);
        if (this.claimAutoFlags.isEmpty()) {
            config.createSection("autoflags.flags");
        }
        for (Map.Entry<Flag<?>, String> entry2 : this.claimAutoFlags.entrySet()) {
            config.set("autoflags.flags." + entry2.getKey().getName(), (Object)entry2.getValue());
        }
        config.set("restrictcommands.enabled", (Object)this.restrictCommandsInRegionEnabled);
        config.set("restrictcommands.commands", (Object)new ArrayList(this.restrictedCommandsInRegion));
        config.set("extendedwewand", (Object)this.extendedWorldEditWandEnabled);
        config.set("misc.pvpmode", (Object)((this.miscDefaultPvPFlagOperationMode != null) ? (this.miscDefaultPvPFlagOperationMode ? "allow" : "deny") : "default"));
        try {
            config.save(this.configfile);
        }
        catch (final IOException ex) {}
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.plugin;

import eu.decentsoftware.holograms.api.commands.DecentCommand;
import eu.decentsoftware.holograms.api.commands.CommandManager;
import eu.decentsoftware.holograms.api.DecentHolograms;
import eu.decentsoftware.holograms.libs.nbtapi.NBT;
import eu.decentsoftware.holograms.plugin.commands.HologramsCommand;
import eu.decentsoftware.holograms.plugin.features.HealingDisplayFeature;
import eu.decentsoftware.holograms.api.features.AbstractFeature;
import eu.decentsoftware.holograms.plugin.features.DamageDisplayFeature;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import eu.decentsoftware.holograms.api.DecentHologramsAPI;
import eu.decentsoftware.holograms.api.utils.reflect.Version;
import org.bukkit.plugin.java.JavaPlugin;

public class DecentHologramsPlugin extends JavaPlugin
{
    private boolean unsupportedServerVersion;
    
    public DecentHologramsPlugin() {
        this.unsupportedServerVersion = false;
    }
    
    public void onLoad() {
        if (Version.CURRENT == null) {
            this.unsupportedServerVersion = true;
            return;
        }
        DecentHologramsAPI.onLoad(this);
    }
    
    public void onEnable() {
        if (this.unsupportedServerVersion) {
            this.getLogger().severe("Unsupported server version detected: " + Bukkit.getServer().getVersion());
            this.getLogger().severe("Plugin will now be disabled.");
            Bukkit.getPluginManager().disablePlugin((Plugin)this);
            return;
        }
        DecentHologramsAPI.onEnable();
        final DecentHolograms decentHolograms = DecentHologramsAPI.get();
        decentHolograms.getFeatureManager().registerFeature(new DamageDisplayFeature());
        decentHolograms.getFeatureManager().registerFeature(new HealingDisplayFeature());
        final CommandManager commandManager = decentHolograms.getCommandManager();
        final DecentCommand mainCommand = new HologramsCommand();
        commandManager.setMainCommand(mainCommand);
        commandManager.registerCommand(mainCommand);
        NBT.preloadApi();
    }
    
    public void onDisable() {
        if (this.unsupportedServerVersion) {
            return;
        }
        DecentHologramsAPI.onDisable();
    }
}

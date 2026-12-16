// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.Core.OtherPlugins.rwg;

import net.sourcewriters.spigot.rwg.legacy.api.RealisticWorldGenerator;
import net.sourcewriters.spigot.rwg.legacy.api.compatibility.IPluginPackage;
import org.bukkit.plugin.Plugin;
import net.sourcewriters.spigot.rwg.legacy.api.compatibility.ICompatibilityManager;
import net.sourcewriters.spigot.rwg.legacy.api.compatibility.CompatibilityAddon;

public final class RwgAddon extends CompatibilityAddon
{
    public static final String NAMESPACE = "ia";
    
    public RwgAddon(final ICompatibilityManager compatibilityManager, final Plugin plugin, final IPluginPackage pluginPackage) {
        super(compatibilityManager, plugin, pluginPackage);
    }
    
    protected void onEnable(final RealisticWorldGenerator realisticWorldGenerator, final IPluginPackage pluginPackage) {
        new RwgPlacer(realisticWorldGenerator, this);
        new RwgParser(realisticWorldGenerator, this);
        new RwgBlockSaver(realisticWorldGenerator, this);
    }
    
    protected void onDisable(final RealisticWorldGenerator realisticWorldGenerator, final IPluginPackage pluginPackage) {
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.Core.OtherPlugins;

import org.bukkit.World;
import org.bukkit.Bukkit;
import com.infernalsuite.aswm.api.SlimePlugin;

public class AdvancedSlimePaperWrapper
{
    private final SlimePlugin slimeWorldManager;
    public static AdvancedSlimePaperWrapper inst;
    
    public static void init() {
        if (Bukkit.getPluginManager().getPlugin("SlimeWorldManager") == null) {
            return;
        }
        AdvancedSlimePaperWrapper.inst = new AdvancedSlimePaperWrapper();
    }
    
    public AdvancedSlimePaperWrapper() {
        this.slimeWorldManager = (SlimePlugin)Bukkit.getPluginManager().getPlugin("SlimeWorldManager");
    }
    
    public static boolean isSlimeWorld(final World world) {
        return AdvancedSlimePaperWrapper.inst != null && AdvancedSlimePaperWrapper.inst.isSlimeWorldImpl(world);
    }
    
    boolean isSlimeWorldImpl(final World world) {
        return this.slimeWorldManager.getWorld(world.getName()) != null;
    }
}

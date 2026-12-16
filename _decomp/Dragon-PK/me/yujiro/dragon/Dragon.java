// 
// Decompiled by Procyon v0.6.0
// 

package me.yujiro.dragon;

import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import me.yujiro.dragon.listeners.AbilityListener;
import me.yujiro.dragon.abilities.DragonsScales;
import com.projectkorra.projectkorra.ProjectKorra;
import com.projectkorra.projectkorra.ability.CoreAbility;
import me.yujiro.dragon.config.Config;
import org.bukkit.plugin.java.JavaPlugin;

public final class Dragon extends JavaPlugin
{
    public static Dragon plugin;
    
    public void onEnable() {
        Dragon.plugin = this;
        new Config(this);
        CoreAbility.registerPluginAbilities((JavaPlugin)Dragon.plugin, "me.yujiro.dragon.abilities");
        this.registerListeners();
        ProjectKorra.getCollisionInitializer().addSmallAbility(CoreAbility.getAbility((Class)DragonsScales.class));
        ProjectKorra.getCollisionInitializer().addLargeAbility(CoreAbility.getAbility((Class)DragonsScales.class));
        Dragon.plugin.getLogger().info("Successfully enabled Dragon.");
    }
    
    public void onDisable() {
        Dragon.plugin.getLogger().info("Successfully disabled Dragon.");
    }
    
    public static Dragon getInstance() {
        return Dragon.plugin;
    }
    
    private void registerListeners() {
        this.getServer().getPluginManager().registerEvents((Listener)new AbilityListener(), (Plugin)this);
    }
}

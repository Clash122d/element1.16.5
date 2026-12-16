// 
// Decompiled by Procyon v0.6.0
// 

package me.xnuminousx.spirits;

import me.xnuminousx.spirits.listeners.PassiveListener;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import me.xnuminousx.spirits.listeners.AbilityListener;
import com.projectkorra.projectkorra.ability.CoreAbility;
import me.xnuminousx.spirits.elements.SpiritElement;
import me.xnuminousx.spirits.config.Config;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin
{
    public static Main plugin;
    
    public static Main getInstance() {
        return Main.plugin;
    }
    
    public void onEnable() {
        Main.plugin = this;
        new Config(this);
        new SpiritElement();
        CoreAbility.registerPluginAbilities((JavaPlugin)Main.plugin, "me.xnuminousx.spirits.ability");
        this.registerListeners();
        Main.plugin.getLogger().info("Successfully enabled Spirits " + Methods.getVersion());
    }
    
    public void onDisable() {
        Main.plugin.getLogger().info("Successfully disabled Spirits " + Methods.getVersion());
    }
    
    public void registerListeners() {
        this.getServer().getPluginManager().registerEvents((Listener)new AbilityListener(), (Plugin)this);
        this.getServer().getPluginManager().registerEvents((Listener)new PassiveListener(), (Plugin)this);
    }
}

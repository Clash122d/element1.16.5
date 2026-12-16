// 
// Decompiled by Procyon v0.6.0
// 

package ru.bd.energy;

import org.bukkit.entity.Entity;
import org.bukkit.command.CommandExecutor;
import ru.bd.energy.ability.energystate.EnergyStateListener;
import ru.bd.energy.listener.Handler;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import ru.bd.energy.listener.AbilityListener;
import org.bukkit.Bukkit;
import com.projectkorra.projectkorra.ability.CoreAbility;
import ru.bd.energy.config.Config;
import org.bukkit.plugin.java.JavaPlugin;

public final class Energy extends JavaPlugin
{
    public static Energy plugin;
    
    public void onEnable() {
        Energy.plugin = this;
        new Config(this);
        CoreAbility.registerPluginAbilities((JavaPlugin)this, "ru.bd.energy");
        Bukkit.getPluginManager().registerEvents((Listener)new AbilityListener(), (Plugin)this);
        Bukkit.getPluginManager().registerEvents((Listener)new Handler(), (Plugin)this);
        Bukkit.getPluginManager().registerEvents((Listener)new EnergyStateListener((Plugin)this), (Plugin)this);
        this.getCommand("removeheads").setExecutor((CommandExecutor)new RemoveHeadsCommand());
    }
    
    public void onDisable() {
        HeadsContainer.getAll().forEach(Entity::remove);
    }
}

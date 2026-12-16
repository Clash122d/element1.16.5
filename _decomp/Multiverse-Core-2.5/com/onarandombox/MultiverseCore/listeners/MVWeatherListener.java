// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.listeners;

import org.bukkit.event.weather.ThunderChangeEvent;
import org.bukkit.event.EventHandler;
import com.onarandombox.MultiverseCore.api.MultiverseWorld;
import org.bukkit.event.weather.WeatherChangeEvent;
import com.onarandombox.MultiverseCore.MultiverseCore;
import org.bukkit.event.Listener;

public class MVWeatherListener implements Listener
{
    private MultiverseCore plugin;
    
    public MVWeatherListener(final MultiverseCore plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler
    public void weatherChange(final WeatherChangeEvent event) {
        if (event.isCancelled()) {
            return;
        }
        final MultiverseWorld world = this.plugin.getMVWorldManager().getMVWorld(event.getWorld().getName());
        if (world != null) {
            event.setCancelled(event.toWeatherState() && !world.isWeatherEnabled());
        }
    }
    
    @EventHandler
    public void thunderChange(final ThunderChangeEvent event) {
        if (event.isCancelled()) {
            return;
        }
        final MultiverseWorld world = this.plugin.getMVWorldManager().getMVWorld(event.getWorld().getName());
        if (world != null) {
            event.setCancelled(event.toThunderState() && !world.isWeatherEnabled());
        }
    }
}

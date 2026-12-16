// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.protect;

import org.bukkit.event.weather.ThunderChangeEvent;
import org.bukkit.event.weather.LightningStrikeEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.weather.WeatherChangeEvent;
import org.bukkit.event.Listener;

public class EssentialsProtectWeatherListener implements Listener
{
    private final IProtect prot;
    
    EssentialsProtectWeatherListener(final IProtect prot) {
        this.prot = prot;
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onWeatherChange(final WeatherChangeEvent event) {
        if (this.prot.getSettingBool(ProtectConfig.disable_weather_storm) && event.toWeatherState()) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onLightningStrike(final LightningStrikeEvent event) {
        if (this.prot.getSettingBool(ProtectConfig.disable_weather_lightning)) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onThunderChange(final ThunderChangeEvent event) {
        if (this.prot.getSettingBool(ProtectConfig.disable_weather_thunder) && event.toThunderState()) {
            event.setCancelled(true);
        }
    }
}

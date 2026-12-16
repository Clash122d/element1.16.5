// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.spigot;

import net.skinsrestorer.shadow.javax.inject.Inject;
import java.util.Iterator;
import net.skinsrestorer.shared.config.ServerConfig;
import org.bukkit.entity.Player;
import org.bukkit.entity.Entity;
import net.skinsrestorer.shadow.configme.SettingsManager;
import net.skinsrestorer.bukkit.utils.SchedulerProvider;

public class SpigotPassengerUtil
{
    private final SchedulerProvider scheduler;
    private final SettingsManager settings;
    
    public static boolean isAvailable() {
        try {
            Entity.class.getMethod("getPassengers", (Class<?>[])new Class[0]);
            return true;
        }
        catch (final NoSuchMethodException e) {
            return false;
        }
    }
    
    public void ejectPassengers(final Player player) {
        final Entity vehicle = player.getVehicle();
        if (this.settings.getProperty(ServerConfig.DISMOUNT_PLAYER_ON_UPDATE) && vehicle != null) {
            vehicle.removePassenger((Entity)player);
            if (this.settings.getProperty(ServerConfig.REMOUNT_PLAYER_ON_UPDATE)) {
                this.scheduler.runSyncToEntityDelayed((Entity)player, () -> {
                    if (vehicle.isValid()) {
                        vehicle.addPassenger((Entity)player);
                    }
                    return;
                }, 1L);
            }
        }
        if (this.settings.getProperty(ServerConfig.DISMOUNT_PASSENGERS_ON_UPDATE) && !player.isEmpty()) {
            for (final Entity passenger : player.getPassengers()) {
                player.removePassenger(passenger);
            }
        }
    }
    
    @Inject
    public SpigotPassengerUtil(final SchedulerProvider scheduler, final SettingsManager settings) {
        this.scheduler = scheduler;
        this.settings = settings;
    }
}

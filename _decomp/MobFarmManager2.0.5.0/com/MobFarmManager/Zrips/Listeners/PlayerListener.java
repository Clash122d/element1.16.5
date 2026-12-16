// 
// Decompiled by Procyon v0.6.0
// 

package com.MobFarmManager.Zrips.Listeners;

import java.util.Iterator;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import com.MobFarmManager.Zrips.MFM;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.event.Listener;

public class PlayerListener implements Listener
{
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onCreatureSpawn(final CreatureSpawnEvent creatureSpawnEvent) {
        final LivingEntity entity = creatureSpawnEvent.getEntity();
        if (entity == null) {
            return;
        }
        if (MFM.getInstance().getConfigManager().getIgnoredWorlds().contains(((Entity)entity).getLocation().getWorld().getName())) {
            return;
        }
        if (!MFM.getInstance().getConfigManager().isEntitySpawnPreventMobBuild()) {
            return;
        }
        switch (creatureSpawnEvent.getSpawnReason()) {
            case BUILD_SNOWMAN:
            case BUILD_IRONGOLEM:
            case BUILD_WITHER: {
                if (cancelCreation((Entity)entity)) {
                    creatureSpawnEvent.setCancelled(true);
                    break;
                }
                break;
            }
        }
    }
    
    private static boolean cancelCreation(final Entity entity) {
        final Location location = entity.getLocation();
        double n = 30.0;
        Player player = null;
        for (final Player player2 : Bukkit.getOnlinePlayers()) {
            if (!player2.getWorld().getName().equals(location.getWorld().getName())) {
                continue;
            }
            final double distance = player2.getLocation().distance(location);
            if (n <= distance) {
                continue;
            }
            n = distance;
            player = player2;
        }
        return player != null && n < 30.0 && !player.hasPermission("mfm.build." + entity.getType().name().toLowerCase().replace("_", ""));
    }
}

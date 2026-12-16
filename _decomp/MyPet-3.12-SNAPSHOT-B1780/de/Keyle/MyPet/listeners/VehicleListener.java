// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.listeners;

import org.bukkit.Location;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.EventHandler;
import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.entity.Horse;
import org.bukkit.entity.Player;
import org.bukkit.event.vehicle.VehicleEnterEvent;
import org.bukkit.event.Listener;

public class VehicleListener implements Listener
{
    @EventHandler
    public void on(final VehicleEnterEvent event) {
        if (event.getEntered() instanceof Player && !(event.getVehicle() instanceof Horse)) {
            final Player player = (Player)event.getEntered();
            if (MyPetApi.getMyPetManager().hasActiveMyPet(player)) {
                final MyPet pet = MyPetApi.getMyPetManager().getMyPet(player);
                if (pet.getStatus() == MyPet.PetState.Here) {
                    pet.removePet(true);
                }
            }
        }
        if (event.getEntered() instanceof MyPetBukkitEntity) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler
    public void onSuffocate(final EntityDamageEvent event) {
        if (event.getCause() == EntityDamageEvent.DamageCause.SUFFOCATION && event.getEntity() instanceof Player && event.getEntity().getVehicle() instanceof MyPetBukkitEntity) {
            final Location loc = event.getEntity().getLocation();
            if (MyPetApi.getCompatUtil().isCompatible("1.12")) {
                if (loc.getWorld().getWorldBorder().isInside(loc)) {
                    event.setCancelled(true);
                }
            }
            else {
                final double locX = loc.getX();
                final double centerX = loc.getWorld().getWorldBorder().getCenter().getX();
                final double locZ = loc.getZ();
                final double centerZ = loc.getWorld().getWorldBorder().getCenter().getZ();
                final double borderSize = loc.getWorld().getWorldBorder().getSize();
                if (locX < centerX + borderSize && locX > centerX - borderSize && locZ < centerZ + borderSize && locZ > centerZ - borderSize) {
                    event.setCancelled(true);
                }
            }
        }
    }
}

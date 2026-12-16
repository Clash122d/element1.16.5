// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.util;

import java.util.List;
import java.util.Iterator;
import org.bukkit.entity.Player;
import org.bukkit.entity.Entity;

public class PassengerUtil
{
    public long getEntityVehicleCount(final Entity entity) {
        long vehicleCount = 0L;
        final Entity currentVehicle = entity.getVehicle();
        if (currentVehicle == null) {
            return vehicleCount;
        }
        if (currentVehicle instanceof Player) {
            ++vehicleCount;
        }
        return vehicleCount + this.getEntityVehicleCount(currentVehicle);
    }
    
    public long getEntityPassengerCount(final Entity entity) {
        long passengerCount = 0L;
        for (final Entity currentPassenger : entity.getPassengers()) {
            if (currentPassenger instanceof Player) {
                ++passengerCount;
            }
            passengerCount += this.getEntityPassengerCount(currentPassenger);
        }
        return passengerCount;
    }
    
    public boolean isEntityInPassengerList(final Entity entity, final Entity passenger) {
        final List<Entity> currentPassengers = entity.getPassengers();
        if (currentPassengers.contains(passenger)) {
            return true;
        }
        for (final Entity currentPassenger : currentPassengers) {
            if (this.isEntityInPassengerList(currentPassenger, passenger)) {
                return true;
            }
        }
        return false;
    }
    
    public Entity getTopEntityPassenger(final Entity entity) {
        if (entity == null || entity.getPassengers().isEmpty()) {
            return entity;
        }
        return this.getTopEntityPassenger(entity.getPassengers().get(0));
    }
    
    public Entity getBottomEntityVehicle(final Entity entity) {
        if (entity == null || entity.getVehicle() == null) {
            return entity;
        }
        return this.getBottomEntityVehicle(entity.getVehicle());
    }
}

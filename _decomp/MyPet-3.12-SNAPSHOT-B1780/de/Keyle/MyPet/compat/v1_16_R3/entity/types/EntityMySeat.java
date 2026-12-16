// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_16_R3.entity.types;

import net.minecraft.server.v1_16_R3.FluidType;
import net.minecraft.server.v1_16_R3.Tag;
import org.bukkit.event.entity.CreatureSpawnEvent;
import net.minecraft.server.v1_16_R3.Entity;
import net.minecraft.server.v1_16_R3.World;
import net.minecraft.server.v1_16_R3.EntityArmorStand;

public class EntityMySeat extends EntityArmorStand
{
    public EntityMySeat(final World level, final double x, final double y, final double z) {
        super(level, x, y, z);
        this.setSilent(true);
        this.setNoGravity(true);
        this.setSmall(true);
        this.setMarker(true);
        this.setInvisible(true);
        this.setInvulnerable(true);
        this.persist = false;
    }
    
    public static boolean mountToPet(final Entity passenger, final Entity myPet) {
        final Entity seat = (Entity)new EntityMySeat(myPet.world, myPet.locX(), myPet.locY(), myPet.locZ());
        if (myPet.world.addEntity(seat, CreatureSpawnEvent.SpawnReason.CUSTOM)) {
            if (seat.startRiding(myPet)) {
                if (passenger.startRiding(seat)) {
                    return true;
                }
                seat.stopRiding();
            }
            seat.die();
        }
        return false;
    }
    
    public void tick() {
        super.tick();
        if (this.getPassengers().isEmpty()) {
            this.stopRiding();
            this.die();
        }
        else if (this.getVehicle() == null) {
            this.ejectPassengers();
            this.die();
        }
    }
    
    public boolean bt() {
        return this.getVehicle() != null && this.getVehicle().bt();
    }
    
    public boolean a(final Tag<FluidType> tag) {
        return false;
    }
}

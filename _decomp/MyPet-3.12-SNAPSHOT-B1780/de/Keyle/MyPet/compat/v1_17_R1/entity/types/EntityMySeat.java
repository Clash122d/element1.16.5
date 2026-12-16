// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_17_R1.entity.types;

import net.minecraft.world.level.material.FluidType;
import net.minecraft.tags.Tag;
import org.bukkit.event.entity.CreatureSpawnEvent;
import net.minecraft.world.entity.Entity;
import org.bukkit.craftbukkit.v1_17_R1.entity.CraftLivingEntity;
import net.minecraft.world.level.World;
import net.minecraft.world.entity.decoration.EntityArmorStand;

public class EntityMySeat extends EntityArmorStand
{
    public EntityMySeat(final World level, final double x, final double y, final double z) {
        super(level, x, y, z);
        this.setSilent(true);
        this.setNoGravity(true);
        this.setSmall(true);
        this.setMarker(true);
        ((CraftLivingEntity)this.getBukkitEntity()).setInvisible(true);
        this.setInvulnerable(true);
        this.persist = false;
    }
    
    public static boolean mountToPet(final Entity passenger, final Entity myPet) {
        final EntityMySeat seat = new EntityMySeat(myPet.t, myPet.locX(), myPet.locY(), myPet.locZ());
        if (myPet.t.addEntity((Entity)seat, CreatureSpawnEvent.SpawnReason.CUSTOM)) {
            if (seat.startRiding(myPet)) {
                if (passenger.startRiding((Entity)seat)) {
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
    
    public boolean bC() {
        return this.getVehicle() != null && this.getVehicle().bC();
    }
    
    public boolean a(final Tag<FluidType> tag) {
        return false;
    }
}

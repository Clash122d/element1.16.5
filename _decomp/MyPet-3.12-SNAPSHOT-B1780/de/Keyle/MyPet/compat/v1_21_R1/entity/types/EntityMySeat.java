// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R1.entity.types;

import net.minecraft.world.level.material.FluidType;
import net.minecraft.tags.TagKey;
import org.bukkit.event.entity.CreatureSpawnEvent;
import net.minecraft.world.entity.Entity;
import org.bukkit.craftbukkit.v1_21_R1.entity.CraftLivingEntity;
import net.minecraft.world.level.World;
import net.minecraft.world.entity.decoration.EntityArmorStand;

public class EntityMySeat extends EntityArmorStand
{
    public EntityMySeat(final World level, final double x, final double y, final double z) {
        super(level, x, y, z);
        this.e(true);
        this.f(true);
        this.u(true);
        this.v(true);
        ((CraftLivingEntity)this.getBukkitEntity()).setInvisible(true);
        this.n(true);
        this.persist = false;
    }
    
    public static void mountToPet(final Entity passenger, final Entity myPet) {
        final EntityMySeat seat = new EntityMySeat(myPet.dO(), myPet.dt(), myPet.dv(), myPet.dz());
        if (myPet.dO().addFreshEntity((Entity)seat, CreatureSpawnEvent.SpawnReason.CUSTOM)) {
            if (seat.n(myPet)) {
                if (passenger.n((Entity)seat)) {
                    return;
                }
                seat.ad();
            }
            seat.aq();
        }
    }
    
    public void l() {
        super.l();
        if (this.cS().isEmpty()) {
            this.ad();
            this.aq();
        }
        else if (this.dc() == null) {
            this.bI();
            this.aq();
        }
    }
    
    public boolean bU() {
        return this.dc() == null || this.dc().bU();
    }
    
    public boolean a(final TagKey<FluidType> tag) {
        return false;
    }
}

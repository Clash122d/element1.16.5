// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R3.entity.types;

import net.minecraft.world.level.material.FluidType;
import net.minecraft.tags.TagKey;
import org.bukkit.event.entity.CreatureSpawnEvent;
import net.minecraft.world.entity.Entity;
import org.bukkit.craftbukkit.v1_20_R3.entity.CraftLivingEntity;
import net.minecraft.world.level.World;
import net.minecraft.world.entity.decoration.EntityArmorStand;

public class EntityMySeat extends EntityArmorStand
{
    public EntityMySeat(final World level, final double x, final double y, final double z) {
        super(level, x, y, z);
        this.d(true);
        this.e(true);
        this.t(true);
        this.u(true);
        ((CraftLivingEntity)this.getBukkitEntity()).setInvisible(true);
        this.m(true);
        this.persist = false;
    }
    
    public static void mountToPet(final Entity passenger, final Entity myPet) {
        final EntityMySeat seat = new EntityMySeat(myPet.dM(), myPet.dr(), myPet.dt(), myPet.dx());
        if (myPet.dM().addFreshEntity((Entity)seat, CreatureSpawnEvent.SpawnReason.CUSTOM)) {
            if (seat.n(myPet)) {
                if (passenger.n((Entity)seat)) {
                    return;
                }
                seat.ac();
            }
            seat.am();
        }
    }
    
    public void l() {
        super.l();
        if (this.cP().isEmpty()) {
            this.ac();
            this.am();
        }
        else if (this.cZ() == null) {
            this.bB();
            this.am();
        }
    }
    
    public boolean bQ() {
        return this.cZ() == null || this.cZ().bQ();
    }
    
    public boolean a(final TagKey<FluidType> tag) {
        return false;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R2.entity.types;

import net.minecraft.world.level.material.FluidType;
import net.minecraft.tags.TagKey;
import org.bukkit.event.entity.CreatureSpawnEvent;
import net.minecraft.world.entity.Entity;
import org.bukkit.craftbukkit.v1_21_R2.entity.CraftLivingEntity;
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
        final EntityMySeat seat = new EntityMySeat(myPet.dW(), myPet.dB(), myPet.dD(), myPet.dH());
        if (myPet.dW().addFreshEntity((Entity)seat, CreatureSpawnEvent.SpawnReason.CUSTOM)) {
            if (seat.a(myPet, true)) {
                if (passenger.a((Entity)seat, true)) {
                    return;
                }
                seat.ae();
            }
            seat.at();
        }
    }
    
    public void h() {
        super.h();
        if (this.cZ().isEmpty()) {
            this.ae();
            this.at();
        }
        else if (this.dl() == null) {
            this.bP();
            this.at();
        }
    }
    
    public boolean cb() {
        return this.dl() == null || this.dl().cb();
    }
    
    public boolean a(final TagKey<FluidType> tag) {
        return false;
    }
}

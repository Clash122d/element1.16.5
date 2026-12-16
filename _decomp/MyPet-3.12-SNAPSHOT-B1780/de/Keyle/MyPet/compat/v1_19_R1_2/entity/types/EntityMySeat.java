// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_19_R1_2.entity.types;

import net.minecraft.world.level.material.FluidType;
import net.minecraft.tags.TagKey;
import org.bukkit.event.entity.CreatureSpawnEvent;
import net.minecraft.world.entity.Entity;
import org.bukkit.craftbukkit.v1_19_R1.entity.CraftLivingEntity;
import net.minecraft.world.level.World;
import net.minecraft.world.entity.decoration.EntityArmorStand;

public class EntityMySeat extends EntityArmorStand
{
    public EntityMySeat(final World level, final double x, final double y, final double z) {
        super(level, x, y, z);
        this.d(true);
        this.e(true);
        this.a(true);
        this.t(true);
        ((CraftLivingEntity)this.getBukkitEntity()).setInvisible(true);
        this.m(true);
        this.persist = false;
    }
    
    public static boolean mountToPet(final Entity passenger, final Entity myPet) {
        final EntityMySeat seat = new EntityMySeat(myPet.s, myPet.df(), myPet.dh(), myPet.dl());
        if (myPet.s.addFreshEntity((Entity)seat, CreatureSpawnEvent.SpawnReason.CUSTOM)) {
            if (seat.k(myPet)) {
                if (passenger.k((Entity)seat)) {
                    return true;
                }
                seat.p();
            }
            seat.ah();
        }
        return false;
    }
    
    public void k() {
        super.k();
        if (this.cI().isEmpty()) {
            this.p();
            this.ah();
        }
        else if (this.cQ() == null) {
            this.bv();
            this.ah();
        }
    }
    
    public boolean bK() {
        return this.cQ() != null && this.cQ().bK();
    }
    
    public boolean a(final TagKey<FluidType> tag) {
        return false;
    }
}

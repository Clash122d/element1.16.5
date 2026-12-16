// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_19_R3.entity.types;

import net.minecraft.world.level.material.FluidType;
import net.minecraft.tags.TagKey;
import org.bukkit.event.entity.CreatureSpawnEvent;
import net.minecraft.world.entity.Entity;
import org.bukkit.craftbukkit.v1_19_R3.entity.CraftLivingEntity;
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
    
    public static boolean mountToPet(final Entity passenger, final Entity myPet) {
        final EntityMySeat seat = new EntityMySeat(myPet.H, myPet.dl(), myPet.dn(), myPet.dr());
        if (myPet.H.addFreshEntity((Entity)seat, CreatureSpawnEvent.SpawnReason.CUSTOM)) {
            if (seat.k(myPet)) {
                if (passenger.k((Entity)seat)) {
                    return true;
                }
                seat.bz();
            }
            seat.ai();
        }
        return false;
    }
    
    public void l() {
        super.l();
        if (this.cM().isEmpty()) {
            this.bz();
            this.ai();
        }
        else if (this.cV() == null) {
            this.bx();
            this.ai();
        }
    }
    
    public boolean bN() {
        return this.cV() == null || this.cV().bN();
    }
    
    public boolean a(final TagKey<FluidType> tag) {
        return false;
    }
}

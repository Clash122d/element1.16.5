// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R1.entity.types;

import net.minecraft.world.level.material.FluidType;
import net.minecraft.tags.TagKey;
import org.bukkit.event.entity.CreatureSpawnEvent;
import net.minecraft.world.entity.Entity;
import org.bukkit.craftbukkit.v1_20_R1.entity.CraftLivingEntity;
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
        final EntityMySeat seat = new EntityMySeat(myPet.dI(), myPet.dn(), myPet.dp(), myPet.dt());
        if (myPet.dI().addFreshEntity((Entity)seat, CreatureSpawnEvent.SpawnReason.CUSTOM)) {
            if (seat.k(myPet)) {
                if (passenger.k((Entity)seat)) {
                    return;
                }
                seat.Y();
            }
            seat.ai();
        }
    }
    
    public void l() {
        super.l();
        if (this.cN().isEmpty()) {
            this.Y();
            this.ai();
        }
        else if (this.cW() == null) {
            this.bz();
            this.ai();
        }
    }
    
    public boolean bO() {
        return this.cW() == null || this.cW().bO();
    }
    
    public boolean a(final TagKey<FluidType> tag) {
        return false;
    }
}

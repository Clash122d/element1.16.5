// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R4.entity.types;

import net.minecraft.world.level.material.FluidType;
import net.minecraft.tags.TagKey;
import org.bukkit.event.entity.CreatureSpawnEvent;
import net.minecraft.world.entity.Entity;
import org.bukkit.craftbukkit.v1_20_R4.entity.CraftLivingEntity;
import net.minecraft.world.level.World;
import net.minecraft.world.entity.decoration.EntityArmorStand;

public class EntityMySeat extends EntityArmorStand
{
    public EntityMySeat(final World level, final double x, final double y, final double z) {
        super(level, x, y, z);
        this.e(true);
        this.f(true);
        this.t(true);
        this.u(true);
        ((CraftLivingEntity)this.getBukkitEntity()).setInvisible(true);
        this.n(true);
        this.persist = false;
    }
    
    public static void mountToPet(final Entity passenger, final Entity myPet) {
        final EntityMySeat seat = new EntityMySeat(myPet.dP(), myPet.du(), myPet.dw(), myPet.dA());
        if (myPet.dP().addFreshEntity((Entity)seat, CreatureSpawnEvent.SpawnReason.CUSTOM)) {
            if (seat.n(myPet)) {
                if (passenger.n((Entity)seat)) {
                    return;
                }
                seat.ac();
            }
            seat.ao();
        }
    }
    
    public void l() {
        super.l();
        if (this.cS().isEmpty()) {
            this.ac();
            this.ao();
        }
        else if (this.dc() == null) {
            this.bH();
            this.ao();
        }
    }
    
    public boolean bT() {
        return this.dc() == null || this.dc().bT();
    }
    
    public boolean a(final TagKey<FluidType> tag) {
        return false;
    }
}

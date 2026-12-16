// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.mcv.v1_20.object;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.phys.Vec3D;
import org.jetbrains.annotations.NotNull;
import net.minecraft.world.entity.EnumMoveType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.attributes.GenericAttributes;
import net.minecraft.world.level.World;
import org.bukkit.craftbukkit.v1_20_R1.CraftWorld;
import org.bukkit.Location;
import net.minecraft.world.entity.decoration.EntityArmorStand;

public class SeatEntity extends EntityArmorStand
{
    private boolean rotate;
    
    public SeatEntity(final Location location) {
        super((World)((CraftWorld)location.getWorld()).getHandle(), location.getX(), location.getY(), location.getZ());
        this.rotate = false;
        this.persist = false;
        this.j(true);
        this.e(true);
        this.u(true);
        this.m(true);
        this.t(true);
        this.s(true);
        this.a(location.getYaw(), location.getPitch());
        this.o(this.M = this.dy());
        this.a(GenericAttributes.a).a(1.0);
        this.a("GSit_sit");
    }
    
    public void startRotate() {
        this.rotate = true;
    }
    
    public void l() {
        if (!this.bs() || !this.valid || !this.rotate) {
            return;
        }
        final Entity rider = this.cO();
        if (rider == null) {
            return;
        }
        this.a_(rider.dy());
        this.M = this.dy();
    }
    
    public void a(@NotNull final EnumMoveType moverType, @NotNull final Vec3D movement) {
    }
    
    public boolean damageEntity0(@NotNull final DamageSource damageSource, final float damage) {
        return false;
    }
    
    public boolean a(@NotNull final DamageSource damageSource, final float damage) {
        return false;
    }
    
    public boolean cq() {
        return false;
    }
    
    public boolean dW() {
        return false;
    }
    
    public boolean bO() {
        return false;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.mcv.v1_21_2.object;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.server.level.WorldServer;
import net.minecraft.world.phys.Vec3D;
import org.jetbrains.annotations.NotNull;
import net.minecraft.world.entity.EnumMoveType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.attributes.GenericAttributes;
import net.minecraft.world.level.World;
import org.bukkit.craftbukkit.v1_21_R2.CraftWorld;
import org.bukkit.Location;
import net.minecraft.world.entity.decoration.EntityArmorStand;

public class SeatEntity extends EntityArmorStand
{
    private boolean rotate;
    private Runnable runnable;
    
    public SeatEntity(final Location location) {
        super((World)((CraftWorld)location.getWorld()).getHandle(), location.getX(), location.getY(), location.getZ());
        this.rotate = false;
        this.runnable = null;
        this.persist = false;
        this.k(true);
        this.f(true);
        this.v(true);
        this.n(true);
        this.u(true);
        this.b(true);
        this.b(location.getYaw(), location.getPitch());
        this.r(this.N = this.dM());
        this.g(GenericAttributes.s).a(1.0);
        this.a("GSit_sit");
    }
    
    public void startRotate() {
        this.rotate = true;
    }
    
    public void h() {
        if (this.runnable != null) {
            this.runnable.run();
        }
        if (!this.bL() || !this.valid || !this.rotate) {
            return;
        }
        final Entity rider = this.da();
        if (rider == null) {
            return;
        }
        this.v(rider.dM());
        this.N = this.dM();
    }
    
    public void setRunnable(final Runnable runnable) {
        this.runnable = runnable;
    }
    
    public void a(@NotNull final EnumMoveType moverType, @NotNull final Vec3D movement) {
    }
    
    public boolean a(@NotNull final WorldServer world, @NotNull final DamageSource source, final float amount) {
        return false;
    }
    
    protected void bW() {
    }
    
    public boolean el() {
        return false;
    }
    
    public boolean cb() {
        return false;
    }
}

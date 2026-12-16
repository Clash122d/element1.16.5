// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.mcv.v1_21_5.object;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.server.level.WorldServer;
import net.minecraft.world.phys.Vec3D;
import org.jetbrains.annotations.NotNull;
import net.minecraft.world.entity.EnumMoveType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.attributes.GenericAttributes;
import net.minecraft.world.level.World;
import org.bukkit.craftbukkit.v1_21_R4.CraftWorld;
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
        this.u(true);
        this.m(true);
        this.t(true);
        this.b(true);
        this.b(location.getYaw(), location.getPitch());
        this.s(this.N = this.dL());
        this.g(GenericAttributes.s).a(1.0);
        this.a("GSit_sit");
    }
    
    public void startRotate() {
        this.rotate = true;
    }
    
    public void g() {
        if (this.runnable != null) {
            this.runnable.run();
        }
        if (!this.bJ() || !this.valid || !this.rotate) {
            return;
        }
        final Entity rider = this.cZ();
        if (rider == null) {
            return;
        }
        this.w(rider.dL());
        this.N = this.dL();
    }
    
    public void setRunnable(final Runnable runnable) {
        this.runnable = runnable;
    }
    
    public void a(@NotNull final EnumMoveType moverType, @NotNull final Vec3D movement) {
    }
    
    public boolean a(@NotNull final WorldServer world, @NotNull final DamageSource source, final float amount) {
        return false;
    }
    
    protected void bV() {
    }
    
    public boolean em() {
        return false;
    }
    
    public boolean ca() {
        return false;
    }
}

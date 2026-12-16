// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_18_R2.util;

import net.minecraft.world.entity.ai.attributes.GenericAttributes;
import org.bukkit.entity.Entity;
import net.citizensnpcs.util.NMS;
import net.minecraft.util.MathHelper;
import java.util.Random;
import net.minecraft.world.entity.monster.EntitySlime;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EntityInsentient;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.ai.control.ControllerMove;

public class EntityMoveControl extends ControllerMove
{
    protected EntityLiving entity;
    private int jumpTicks;
    protected boolean moving;
    protected double speedMod;
    protected double tx;
    protected double ty;
    protected double tz;
    
    public EntityMoveControl(final EntityLiving entityinsentient) {
        super((EntityInsentient)((entityinsentient instanceof EntityInsentient) ? ((EntityInsentient)entityinsentient) : new EntitySlime(EntityTypes.aD, entityinsentient.s)));
        this.entity = entityinsentient;
        this.tx = entityinsentient.dc();
        this.ty = entityinsentient.de();
        this.tz = entityinsentient.di();
    }
    
    public double c() {
        return this.speedMod;
    }
    
    public double d() {
        return this.tx;
    }
    
    public double e() {
        return this.ty;
    }
    
    public double f() {
        return this.tz;
    }
    
    public boolean b() {
        return this.moving;
    }
    
    protected int jumpTicks() {
        return new Random().nextInt(20) + 10;
    }
    
    protected float a(final float f, final float f1, final float f2) {
        float f3 = MathHelper.g(f1 - f);
        if (f3 > f2) {
            f3 = f2;
        }
        if (f3 < -f2) {
            f3 = -f2;
        }
        float f4 = f + f3;
        if (f4 < 0.0f) {
            f4 += 360.0f;
        }
        else if (f4 > 360.0f) {
            f4 -= 360.0f;
        }
        return f4;
    }
    
    public void a(final double d0, final double d1, final double d2, final double d3) {
        this.tx = d0;
        this.ty = d1;
        this.tz = d2;
        this.speedMod = d3;
        this.moving = true;
    }
    
    private boolean shouldJump() {
        return this.entity instanceof EntitySlime && this.jumpTicks-- <= 0;
    }
    
    public void a() {
        this.entity.bq = 0.0f;
        if (this.moving) {
            this.moving = false;
            final double dX = this.tx - this.entity.dc();
            final double dZ = this.tz - this.entity.di();
            final double dY = this.ty - this.entity.de();
            final double dXZ = Math.sqrt(dX * dX + dZ * dZ);
            if (Math.abs(dY) < 1.0 && dXZ < 0.01) {
                return;
            }
            if (dXZ > 0.4) {
                final float f = (float)Math.toDegrees(MathHelper.d(dZ, dX)) - 90.0f;
                this.entity.o(this.a(this.entity.dn(), f, 90.0f));
                NMS.setHeadYaw((Entity)this.entity.getBukkitEntity(), this.entity.dn());
            }
            final float movement = (float)(this.speedMod * this.entity.a(GenericAttributes.d).f());
            this.entity.r(movement);
            this.entity.bq = movement;
            if (this.shouldJump() || (dY >= NMS.getStepHeight((Entity)this.entity.getBukkitEntity()) && dXZ < 0.4)) {
                this.jumpTicks = this.jumpTicks();
                this.jumpTicks /= 3;
                this.entity.q(true);
            }
        }
    }
}

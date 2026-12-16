// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_8_R3.util;

import java.util.Random;
import net.minecraft.server.v1_8_R3.AttributeInstance;
import net.citizensnpcs.nms.v1_8_R3.entity.EntityHumanNPC;
import net.minecraft.server.v1_8_R3.GenericAttributes;
import org.bukkit.entity.Entity;
import net.citizensnpcs.util.NMS;
import net.minecraft.server.v1_8_R3.MathHelper;
import net.minecraft.server.v1_8_R3.EntitySlime;
import net.minecraft.server.v1_8_R3.EntityInsentient;
import net.minecraft.server.v1_8_R3.EntityLiving;
import net.minecraft.server.v1_8_R3.ControllerMove;

public class PlayerControllerMove extends ControllerMove
{
    protected EntityLiving a;
    protected double b;
    protected double c;
    protected double d;
    protected double e;
    protected boolean f;
    private int h;
    
    public PlayerControllerMove(final EntityLiving entityinsentient) {
        super((EntityInsentient)((entityinsentient instanceof EntityInsentient) ? ((EntityInsentient)entityinsentient) : new EntitySlime(entityinsentient.world)));
        this.a = entityinsentient;
        this.b = entityinsentient.locX;
        this.c = entityinsentient.locY;
        this.d = entityinsentient.locZ;
    }
    
    public boolean a() {
        return this.f;
    }
    
    public void a(final double d0, final double d1, final double d2, final double d3) {
        this.b = d0;
        this.c = d1;
        this.d = d2;
        this.e = d3;
        this.f = true;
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
    
    public double b() {
        return this.e;
    }
    
    public void c() {
        this.a.ba = 0.0f;
        if (this.f) {
            this.f = false;
            final double dX = this.b - this.a.locX;
            final double dZ = this.d - this.a.locZ;
            final double dY = this.c - this.a.locY;
            final double dXZ = Math.sqrt(dX * dX + dZ * dZ);
            if (Math.abs(dY) < 1.0 && dXZ < 0.025) {
                return;
            }
            final float f = (float)Math.toDegrees(Math.atan2(dZ, dX)) - 90.0f;
            this.a.yaw = this.a(this.a.yaw, f, 90.0f);
            NMS.setHeadYaw((Entity)this.a.getBukkitEntity(), this.a.yaw);
            final AttributeInstance speed = this.a.getAttributeInstance(GenericAttributes.MOVEMENT_SPEED);
            speed.setValue(0.1 * this.e);
            final float movement = (float)(this.e * speed.getValue()) * 10.0f;
            this.a.k(movement);
            this.a.ba = movement;
            if (this.shouldSlimeJump() || (dY >= NMS.getStepHeight((Entity)this.a.getBukkitEntity()) && dXZ < 0.4)) {
                this.h = this.cg();
                this.h /= 3;
                if (this.a instanceof EntityHumanNPC) {
                    ((EntityHumanNPC)this.a).getControllerJump().a();
                }
                else {
                    ((EntityInsentient)this.a).getControllerJump().a();
                }
            }
        }
    }
    
    protected int cg() {
        return new Random().nextInt(20) + 10;
    }
    
    public double d() {
        return this.b;
    }
    
    public double e() {
        return this.c;
    }
    
    public double f() {
        return this.d;
    }
    
    private boolean shouldSlimeJump() {
        return this.a instanceof EntitySlime && this.h-- <= 0;
    }
}

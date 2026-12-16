// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_12_R1.util;

import java.util.Random;
import net.minecraft.server.v1_12_R1.AttributeInstance;
import net.citizensnpcs.nms.v1_12_R1.entity.EntityHumanNPC;
import net.minecraft.server.v1_12_R1.GenericAttributes;
import org.bukkit.entity.Entity;
import net.citizensnpcs.util.NMS;
import net.minecraft.server.v1_12_R1.MathHelper;
import net.minecraft.server.v1_12_R1.EntitySlime;
import net.minecraft.server.v1_12_R1.EntityInsentient;
import net.minecraft.server.v1_12_R1.EntityLiving;
import net.minecraft.server.v1_12_R1.ControllerMove;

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
    
    public void a() {
        this.a.bg = 0.0f;
        if (this.f) {
            this.f = false;
            final int i = MathHelper.floor(this.a.getBoundingBox().b + 0.5);
            final double d0 = this.b - this.a.locX;
            final double d2 = this.d - this.a.locZ;
            final double d3 = this.c - i;
            final double d4 = d0 * d0 + d3 * d3 + d2 * d2;
            if (d4 < 2.500000277905201E-7) {
                this.a.bf = 0.0f;
                return;
            }
            final float f = (float)Math.toDegrees(Math.atan2(d2, d0)) - 90.0f;
            this.a.yaw = this.a(this.a.yaw, f, 90.0f);
            NMS.setHeadYaw((Entity)this.a.getBukkitEntity(), this.a.yaw);
            final AttributeInstance speed = this.a.getAttributeInstance(GenericAttributes.MOVEMENT_SPEED);
            if (!(this.a instanceof EntitySlime)) {
                speed.setValue(0.1 * this.e);
            }
            final float movement = (float)(this.e * speed.getValue()) * 10.0f;
            this.a.k(movement);
            this.a.bg = movement;
            if (this.shouldSlimeJump() || (d3 >= NMS.getStepHeight((Entity)this.a.getBukkitEntity()) && d0 * d0 + d2 * d2 < 1.0)) {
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
    
    public boolean b() {
        return this.f;
    }
    
    public double c() {
        return this.e;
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

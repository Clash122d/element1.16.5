// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R2.entity.ai.movement;

import net.minecraft.util.MathHelper;
import net.minecraft.world.entity.ai.attributes.GenericAttributes;
import net.minecraft.world.entity.EntityInsentient;
import de.Keyle.MyPet.compat.v1_20_R2.entity.EntityMyPet;
import net.minecraft.world.entity.ai.control.ControllerMove;

public class MyPetFlyingMoveControl extends ControllerMove
{
    private final float maxTurn;
    
    public MyPetFlyingMoveControl(final EntityMyPet entitywinged, final float maxTurn) {
        super((EntityInsentient)entitywinged);
        this.maxTurn = maxTurn;
    }
    
    public void a() {
        if (this.k == ControllerMove.Operation.b) {
            this.k = ControllerMove.Operation.a;
            float speed = (float)this.d.eQ().a(GenericAttributes.d).f();
            final double d0 = this.e - this.d.dq();
            final double d2 = this.f - this.d.ds();
            final double d3 = this.g - this.d.dw();
            final double d4 = Math.sqrt(d0 * d0 + d3 * d3);
            final double d5 = Math.sqrt(d0 * d0 + d2 * d2 + d3 * d3);
            if (d4 < 2.500000277905201E-7) {
                this.d.A(0.0f);
                return;
            }
            if (Math.abs(d4) > 9.999999747378752E-6) {
                final float f = (float)(MathHelper.d(d3, d0) * 57.2957763671875) - 90.0f;
                this.d.r(this.a(this.d.dB(), f, 90.0f));
                final float f2 = (float)(-(MathHelper.d(-d2, d4) * 57.2957763671875));
                this.d.s(this.a(this.d.dD(), f2, this.maxTurn));
                this.d.w(speed);
                this.d.f(this.d.do().a((double)speed));
            }
            if (d2 != 0.0) {
                if (this.d.aA()) {
                    speed = 0.47f;
                }
                this.d.f(this.d.do().b(0.0, speed * (d2 / d5) * 0.1, 0.0));
            }
        }
        else {
            this.d.B(0.0f);
            this.d.A(0.0f);
        }
    }
}

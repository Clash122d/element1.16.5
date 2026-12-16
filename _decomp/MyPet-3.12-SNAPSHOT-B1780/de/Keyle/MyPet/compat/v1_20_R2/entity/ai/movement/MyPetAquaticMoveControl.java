// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R2.entity.ai.movement;

import net.minecraft.util.MathHelper;
import net.minecraft.world.entity.ai.attributes.GenericAttributes;
import net.minecraft.world.entity.EntityInsentient;
import de.Keyle.MyPet.compat.v1_20_R2.entity.EntityMyPet;
import net.minecraft.world.entity.ai.control.ControllerMove;

public class MyPetAquaticMoveControl extends ControllerMove
{
    private final EntityMyPet fish;
    
    public MyPetAquaticMoveControl(final EntityMyPet entityfish) {
        super((EntityInsentient)entityfish);
        this.fish = entityfish;
    }
    
    public void a() {
        if (this.k == ControllerMove.Operation.b && !this.fish.L().l()) {
            final float f = (float)(this.h * this.fish.eQ().a(GenericAttributes.d).f());
            final double d0 = this.e - this.fish.dq();
            final double d2 = this.f - this.fish.ds();
            final double d3 = this.g - this.fish.dw();
            this.fish.w(MathHelper.i(0.125f, this.fish.fe(), f));
            if (this.fish.ba()) {
                this.fish.f(this.fish.do().d((double)f, 1.0, (double)f));
            }
            if (d0 != 0.0 || d3 != 0.0) {
                final float f2 = (float)(MathHelper.d(d3, d0) * 57.2957763671875) - 90.0f;
                this.fish.r(this.a(this.fish.dB(), f2, 90.0f));
                this.fish.aU = this.fish.dB();
            }
            if (d2 != 0.0) {
                final double d4 = Math.sqrt(d0 * d0 + d2 * d2 + d3 * d3);
                this.fish.f(this.fish.do().b(0.0, this.fish.fe() * (d2 / d4) * 0.1, 0.0));
            }
        }
        else {
            if (this.fish.ba()) {
                this.fish.o(this.fish.do().c, -0.0045, this.fish.do().e);
            }
            this.fish.w(0.0f);
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_19_R1_2.entity.ai.movement;

import net.minecraft.util.MathHelper;
import net.minecraft.world.entity.ai.attributes.GenericAttributes;
import net.minecraft.world.entity.EntityInsentient;
import de.Keyle.MyPet.compat.v1_19_R1_2.entity.EntityMyPet;
import net.minecraft.world.entity.ai.control.ControllerMove;

public class MyPetAquaticMoveControl extends ControllerMove
{
    private final EntityMyPet fish;
    
    public MyPetAquaticMoveControl(final EntityMyPet entityfish) {
        super((EntityInsentient)entityfish);
        this.fish = entityfish;
    }
    
    public void a() {
        if (this.k == ControllerMove.Operation.b && !this.fish.D().l()) {
            final float f = (float)(this.h * this.fish.ex().a(GenericAttributes.d).f());
            final double d0 = this.e - this.fish.df();
            final double d2 = this.f - this.fish.dh();
            final double d3 = this.g - this.fish.dl();
            this.fish.r(MathHelper.i(0.125f, this.fish.eK(), f));
            if (this.fish.aU()) {
                this.fish.f(this.fish.dd().d((double)f, 1.0, (double)f));
            }
            if (d0 != 0.0 || d3 != 0.0) {
                final float f2 = (float)(MathHelper.d(d3, d0) * 57.2957763671875) - 90.0f;
                this.fish.o(this.a(this.fish.dq(), f2, 90.0f));
                this.fish.aX = this.fish.dq();
            }
            if (d2 != 0.0) {
                final double d4 = Math.sqrt(d0 * d0 + d2 * d2 + d3 * d3);
                this.fish.f(this.fish.dd().b(0.0, this.fish.eK() * (d2 / d4) * 0.1, 0.0));
            }
        }
        else {
            if (this.fish.aU()) {
                this.fish.n(this.fish.dd().c, -0.0045, this.fish.dd().e);
            }
            this.fish.r(0.0f);
        }
    }
}

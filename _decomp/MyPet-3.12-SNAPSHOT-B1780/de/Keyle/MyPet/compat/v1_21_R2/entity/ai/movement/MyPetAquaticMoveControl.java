// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R2.entity.ai.movement;

import net.minecraft.util.MathHelper;
import net.minecraft.world.entity.ai.attributes.GenericAttributes;
import net.minecraft.world.entity.EntityInsentient;
import de.Keyle.MyPet.compat.v1_21_R2.entity.EntityMyPet;
import net.minecraft.world.entity.ai.control.ControllerMove;

public class MyPetAquaticMoveControl extends ControllerMove
{
    private final EntityMyPet fish;
    
    public MyPetAquaticMoveControl(final EntityMyPet entityfish) {
        super((EntityInsentient)entityfish);
        this.fish = entityfish;
    }
    
    public void a() {
        if (this.k == ControllerMove.Operation.b && !this.fish.L().m()) {
            final float f = (float)(this.h * this.fish.eY().a(GenericAttributes.v).g());
            final double d0 = this.e - this.fish.dB();
            final double d2 = this.f - this.fish.dD();
            final double d3 = this.g - this.fish.dH();
            this.fish.C(MathHelper.h(0.125f, this.fish.fp(), f));
            if (this.fish.bm()) {
                this.fish.h(this.fish.dz().d((double)f, 1.0, (double)f));
            }
            if (d0 != 0.0 || d3 != 0.0) {
                final float f2 = (float)(MathHelper.d(d3, d0) * 57.2957763671875) - 90.0f;
                this.fish.v(this.b(this.fish.dM(), f2, 90.0f));
                this.fish.aX = this.fish.dM();
            }
            if (d2 != 0.0) {
                final double d4 = Math.sqrt(d0 * d0 + d2 * d2 + d3 * d3);
                this.fish.h(this.fish.dz().b(0.0, this.fish.fp() * (d2 / d4) * 0.1, 0.0));
            }
        }
        else {
            if (this.fish.bm()) {
                this.fish.n(this.fish.dz().d, -0.0045, this.fish.dz().f);
            }
            this.fish.C(0.0f);
        }
    }
}

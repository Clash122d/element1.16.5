// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R1.entity.ai.movement;

import net.minecraft.util.MathHelper;
import net.minecraft.world.entity.ai.attributes.GenericAttributes;
import net.minecraft.world.entity.EntityInsentient;
import de.Keyle.MyPet.compat.v1_21_R1.entity.EntityMyPet;
import net.minecraft.world.entity.ai.control.ControllerMove;

public class MyPetAquaticMoveControl extends ControllerMove
{
    private final EntityMyPet fish;
    
    public MyPetAquaticMoveControl(final EntityMyPet entityfish) {
        super((EntityInsentient)entityfish);
        this.fish = entityfish;
    }
    
    public void a() {
        if (this.k == ControllerMove.Operation.b && !this.fish.N().l()) {
            final float f = (float)(this.h * this.fish.eS().a(GenericAttributes.v).f());
            final double d0 = this.e - this.fish.dt();
            final double d2 = this.f - this.fish.dv();
            final double d3 = this.g - this.fish.dz();
            this.fish.A(MathHelper.i(0.125f, this.fish.fj(), f));
            if (this.fish.bi()) {
                this.fish.i(this.fish.dr().d((double)f, 1.0, (double)f));
            }
            if (d0 != 0.0 || d3 != 0.0) {
                final float f2 = (float)(MathHelper.d(d3, d0) * 57.2957763671875) - 90.0f;
                this.fish.t(this.a(this.fish.dE(), f2, 90.0f));
                this.fish.aY = this.fish.dE();
            }
            if (d2 != 0.0) {
                final double d4 = Math.sqrt(d0 * d0 + d2 * d2 + d3 * d3);
                this.fish.i(this.fish.dr().b(0.0, this.fish.fj() * (d2 / d4) * 0.1, 0.0));
            }
        }
        else {
            if (this.fish.bi()) {
                this.fish.n(this.fish.dr().c, -0.0045, this.fish.dr().e);
            }
            this.fish.A(0.0f);
        }
    }
}

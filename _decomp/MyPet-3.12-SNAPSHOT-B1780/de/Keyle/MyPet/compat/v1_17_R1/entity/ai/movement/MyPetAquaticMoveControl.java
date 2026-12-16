// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_17_R1.entity.ai.movement;

import net.minecraft.util.MathHelper;
import net.minecraft.world.entity.ai.attributes.GenericAttributes;
import net.minecraft.world.entity.EntityInsentient;
import de.Keyle.MyPet.compat.v1_17_R1.entity.EntityMyPet;
import net.minecraft.world.entity.ai.control.ControllerMove;

public class MyPetAquaticMoveControl extends ControllerMove
{
    private final EntityMyPet fish;
    
    public MyPetAquaticMoveControl(final EntityMyPet entityfish) {
        super((EntityInsentient)entityfish);
        this.fish = entityfish;
    }
    
    public void a() {
        if (this.k == ControllerMove.Operation.b && !this.fish.getNavigation().m()) {
            final float f = (float)(this.h * this.fish.getAttributeMap().a(GenericAttributes.d).getValue());
            final double d0 = this.e - this.fish.locX();
            final double d2 = this.f - this.fish.locY();
            final double d3 = this.g - this.fish.locZ();
            this.fish.r(MathHelper.h(0.125f, this.fish.ew(), f));
            if (this.fish.aO()) {
                this.fish.setMot(this.fish.getMot().d((double)f, 1.0, (double)f));
            }
            if (d0 != 0.0 || d3 != 0.0) {
                final float f2 = (float)(MathHelper.d(d3, d0) * 57.2957763671875) - 90.0f;
                this.fish.setYRot(this.a(this.fish.getYRot(), f2, 90.0f));
                this.fish.aX = this.fish.getYRot();
            }
            if (d2 != 0.0) {
                final double d4 = Math.sqrt(d0 * d0 + d2 * d2 + d3 * d3);
                this.fish.setMot(this.fish.getMot().add(0.0, this.fish.ew() * (d2 / d4) * 0.1, 0.0));
            }
        }
        else {
            if (this.fish.aO()) {
                this.fish.setMot(this.fish.getMot().b, -0.0045, this.fish.getMot().d);
            }
            this.fish.r(0.0f);
        }
    }
}

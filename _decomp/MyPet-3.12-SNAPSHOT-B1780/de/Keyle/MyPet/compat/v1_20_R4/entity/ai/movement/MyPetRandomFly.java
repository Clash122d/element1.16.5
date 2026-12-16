// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R4.entity.ai.movement;

import net.minecraft.world.entity.ai.util.AirAndWaterRandomPos;
import net.minecraft.world.entity.EntityCreature;
import net.minecraft.world.entity.ai.util.HoverRandomPos;
import net.minecraft.world.phys.Vec3D;
import de.Keyle.MyPet.compat.v1_20_R4.entity.EntityMyPet;
import de.Keyle.MyPet.api.util.Compat;

@Compat("v1_20_R4")
public class MyPetRandomFly extends MyPetRandomStroll
{
    protected EntityMyPet petEntity;
    
    public MyPetRandomFly(final EntityMyPet petEntity, final int startDistance) {
        super(petEntity, startDistance);
        this.petEntity = petEntity;
    }
    
    @Override
    protected Vec3D getPosition() {
        final Vec3D vec3d = this.petEntity.f(0.0f);
        final boolean flag = true;
        final Vec3D vec3d2 = HoverRandomPos.a((EntityCreature)this.petEntity, 8, 7, vec3d.c, vec3d.e, 1.5707964f, 3, 1);
        return (vec3d2 != null) ? vec3d2 : AirAndWaterRandomPos.a((EntityCreature)this.petEntity, 8, 4, -2, vec3d.c, vec3d.e, 1.5707963705062866);
    }
    
    @Override
    protected void applySpeed() {
        final double walkSpeed = this.owner.gd().g + 0.4f;
        this.nav.getParameters().addSpeedModifier("RandomStroll", walkSpeed);
    }
}

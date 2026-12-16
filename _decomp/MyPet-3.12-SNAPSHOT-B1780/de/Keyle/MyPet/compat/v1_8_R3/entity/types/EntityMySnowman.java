// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_8_R3.entity.types;

import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_8_R3.World;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_8_R3.entity.EntityMyPet;

@EntitySize(width = 0.7f, height = 1.7f)
public class EntityMySnowman extends EntityMyPet
{
    public EntityMySnowman(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getDeathSound() {
        return "step.snow";
    }
    
    @Override
    protected String getHurtSound() {
        return "step.snow";
    }
    
    @Override
    protected String getLivingSound() {
        return "step.snow";
    }
    
    @Override
    public void playStepSound() {
        this.makeSound("step.snow", 0.15f, 1.0f);
    }
}

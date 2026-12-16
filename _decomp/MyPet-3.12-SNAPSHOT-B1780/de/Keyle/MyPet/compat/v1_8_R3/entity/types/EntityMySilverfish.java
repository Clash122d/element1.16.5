// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_8_R3.entity.types;

import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_8_R3.World;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_8_R3.entity.EntityMyPet;

@EntitySize(width = 0.4f, height = 0.1f)
public class EntityMySilverfish extends EntityMyPet
{
    public EntityMySilverfish(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getDeathSound() {
        return "mob.silverfish.kill";
    }
    
    @Override
    protected String getHurtSound() {
        return "mob.silverfish.hit";
    }
    
    @Override
    protected String getLivingSound() {
        return "mob.silverfish.say";
    }
    
    @Override
    public void playStepSound() {
        this.makeSound("mob.silverfish.step", 1.0f, 1.0f);
    }
    
    @Override
    public void setPathfinder() {
        super.setPathfinder();
        this.petPathfinderSelector.removeGoal("LookAtPlayer");
        this.petPathfinderSelector.removeGoal("RandomLookaround");
    }
}

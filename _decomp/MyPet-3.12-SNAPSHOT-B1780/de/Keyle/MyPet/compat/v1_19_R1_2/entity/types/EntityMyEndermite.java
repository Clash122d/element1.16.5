// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_19_R1_2.entity.types;

import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_19_R1_2.entity.EntityMyPet;

@EntitySize(width = 0.4f, height = 0.1f)
public class EntityMyEndermite extends EntityMyPet
{
    public EntityMyEndermite(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.endermite.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.endermite.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.endermite.ambient";
    }
    
    @Override
    public void playPetStepSound() {
        this.makeSound("entity.endermite.step", 1.0f, 1.0f);
    }
    
    @Override
    public void setPathfinder() {
        super.setPathfinder();
        this.petPathfinderSelector.removeGoal("LookAtPlayer");
        this.petPathfinderSelector.removeGoal("RandomLookaround");
    }
}

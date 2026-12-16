// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_17_R1.entity.ai.movement;

import de.Keyle.MyPet.compat.v1_17_R1.entity.EntityMyPet;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.ai.AIGoal;

@Compat("v1_17_R1")
public class RandomLookaround implements AIGoal
{
    protected EntityMyPet petEntity;
    protected double directionX;
    protected double directionZ;
    protected int ticksUntilStopLookingAround;
    
    public RandomLookaround(final EntityMyPet petEntity) {
        this.ticksUntilStopLookingAround = 0;
        this.petEntity = petEntity;
    }
    
    @Override
    public boolean shouldStart() {
        return (this.petEntity.getMyPetTarget() == null || this.petEntity.getMyPetTarget().isDead()) && !this.petEntity.isVehicle() && this.petEntity.getRandom().nextFloat() < 0.02f;
    }
    
    @Override
    public boolean shouldFinish() {
        return this.ticksUntilStopLookingAround <= 0 || this.petEntity.isVehicle();
    }
    
    @Override
    public void start() {
        final double circumference = 6.283185307179586 * this.petEntity.getRandom().nextDouble();
        this.directionX = Math.cos(circumference);
        this.directionZ = Math.sin(circumference);
        this.ticksUntilStopLookingAround = 20 + this.petEntity.getRandom().nextInt(20);
    }
    
    @Override
    public void tick() {
        --this.ticksUntilStopLookingAround;
        this.petEntity.getControllerLook().a(this.petEntity.locX() + this.directionX, this.petEntity.locY() + this.petEntity.getHeadHeight(), this.petEntity.locZ() + this.directionZ, (float)this.petEntity.eZ(), (float)this.petEntity.eZ());
    }
}

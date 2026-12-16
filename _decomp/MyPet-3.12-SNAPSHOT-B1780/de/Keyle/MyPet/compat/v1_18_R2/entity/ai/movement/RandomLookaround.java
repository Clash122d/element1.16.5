// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_18_R2.entity.ai.movement;

import de.Keyle.MyPet.compat.v1_18_R2.entity.EntityMyPet;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.ai.AIGoal;

@Compat("v1_18_R2")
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
        return (this.petEntity.getMyPetTarget() == null || this.petEntity.getMyPetTarget().isDead()) && !this.petEntity.bG() && this.petEntity.dL().nextFloat() < 0.02f;
    }
    
    @Override
    public boolean shouldFinish() {
        return this.ticksUntilStopLookingAround <= 0 || this.petEntity.bG();
    }
    
    @Override
    public void start() {
        final double circumference = 6.283185307179586 * this.petEntity.dL().nextDouble();
        this.directionX = Math.cos(circumference);
        this.directionZ = Math.sin(circumference);
        this.ticksUntilStopLookingAround = 20 + this.petEntity.dL().nextInt(20);
    }
    
    @Override
    public void tick() {
        --this.ticksUntilStopLookingAround;
        this.petEntity.z().a(this.petEntity.dc() + this.directionX, this.petEntity.de() + this.petEntity.cy(), this.petEntity.di() + this.directionZ, (float)this.petEntity.T(), (float)this.petEntity.T());
    }
}

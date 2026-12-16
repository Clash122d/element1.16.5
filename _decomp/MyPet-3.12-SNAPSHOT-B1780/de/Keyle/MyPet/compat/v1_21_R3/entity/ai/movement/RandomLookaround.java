// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R3.entity.ai.movement;

import de.Keyle.MyPet.compat.v1_21_R3.entity.EntityMyPet;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.ai.AIGoal;

@Compat("v1_21_R3")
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
        return (this.petEntity.getMyPetTarget() == null || this.petEntity.getMyPetTarget().isDead()) && !this.petEntity.ca() && this.petEntity.dY().i() < 0.02f;
    }
    
    @Override
    public boolean shouldFinish() {
        return this.ticksUntilStopLookingAround <= 0 || this.petEntity.ca();
    }
    
    @Override
    public void start() {
        final double circumference = 6.283185307179586 * this.petEntity.dY().j();
        this.directionX = Math.cos(circumference);
        this.directionZ = Math.sin(circumference);
        this.ticksUntilStopLookingAround = 20 + this.petEntity.dY().a(20);
    }
    
    @Override
    public void tick() {
        --this.ticksUntilStopLookingAround;
        this.petEntity.L().a(this.petEntity.dA() + this.directionX, this.petEntity.dC() + this.petEntity.cS(), this.petEntity.dG() + this.directionZ, (float)this.petEntity.ad(), (float)this.petEntity.ad());
    }
}

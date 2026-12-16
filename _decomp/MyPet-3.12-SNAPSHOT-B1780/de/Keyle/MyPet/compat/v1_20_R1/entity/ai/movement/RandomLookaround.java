// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R1.entity.ai.movement;

import de.Keyle.MyPet.compat.v1_20_R1.entity.EntityMyPet;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.ai.AIGoal;

@Compat("v1_20_R1")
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
        return (this.petEntity.getMyPetTarget() == null || this.petEntity.getMyPetTarget().isDead()) && !this.petEntity.bN() && this.petEntity.ec().i() < 0.02f;
    }
    
    @Override
    public boolean shouldFinish() {
        return this.ticksUntilStopLookingAround <= 0 || this.petEntity.bN();
    }
    
    @Override
    public void start() {
        final double circumference = 6.283185307179586 * this.petEntity.ec().j();
        this.directionX = Math.cos(circumference);
        this.directionZ = Math.sin(circumference);
        this.ticksUntilStopLookingAround = 20 + this.petEntity.ec().a(20);
    }
    
    @Override
    public void tick() {
        --this.ticksUntilStopLookingAround;
        this.petEntity.E().a(this.petEntity.dn() + this.directionX, this.petEntity.dp() + this.petEntity.cF(), this.petEntity.dt() + this.directionZ, (float)this.petEntity.X(), (float)this.petEntity.X());
    }
}

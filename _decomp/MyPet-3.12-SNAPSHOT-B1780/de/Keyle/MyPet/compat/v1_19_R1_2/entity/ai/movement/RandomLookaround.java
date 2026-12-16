// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_19_R1_2.entity.ai.movement;

import de.Keyle.MyPet.compat.v1_19_R1_2.entity.EntityMyPet;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.ai.AIGoal;

@Compat("v1_19_R1_2")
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
        return (this.petEntity.getMyPetTarget() == null || this.petEntity.getMyPetTarget().isDead()) && !this.petEntity.bJ() && this.petEntity.dQ().i() < 0.02f;
    }
    
    @Override
    public boolean shouldFinish() {
        return this.ticksUntilStopLookingAround <= 0 || this.petEntity.bJ();
    }
    
    @Override
    public void start() {
        final double circumference = 6.283185307179586 * this.petEntity.dQ().j();
        this.directionX = Math.cos(circumference);
        this.directionZ = Math.sin(circumference);
        this.ticksUntilStopLookingAround = 20 + this.petEntity.dQ().a(20);
    }
    
    @Override
    public void tick() {
        --this.ticksUntilStopLookingAround;
        this.petEntity.z().a(this.petEntity.df() + this.directionX, this.petEntity.dh() + this.petEntity.cA(), this.petEntity.dl() + this.directionZ, (float)this.petEntity.U(), (float)this.petEntity.U());
    }
}

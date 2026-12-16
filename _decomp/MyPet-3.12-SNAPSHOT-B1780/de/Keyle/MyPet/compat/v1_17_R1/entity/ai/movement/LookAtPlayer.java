// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_17_R1.entity.ai.movement;

import net.minecraft.world.entity.Entity;
import de.Keyle.MyPet.compat.v1_17_R1.entity.EntityMyPet;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.ai.AIGoal;

@Compat("v1_17_R1")
public class LookAtPlayer implements AIGoal
{
    private final EntityMyPet petEntity;
    protected Entity targetPlayer;
    private final float range;
    private int ticksUntilStopLooking;
    private final float lookAtPlayerChance;
    
    public LookAtPlayer(final EntityMyPet petEntity, final float range) {
        this.petEntity = petEntity;
        this.range = range;
        this.lookAtPlayerChance = 0.02f;
    }
    
    public LookAtPlayer(final EntityMyPet petEntity, final float range, final float lookAtPlayerChance) {
        this.petEntity = petEntity;
        this.range = range;
        this.lookAtPlayerChance = lookAtPlayerChance;
    }
    
    @Override
    public boolean shouldStart() {
        if (this.petEntity.getRandom().nextFloat() >= this.lookAtPlayerChance) {
            return false;
        }
        if (this.petEntity.getMyPetTarget() != null && !this.petEntity.getMyPetTarget().isDead()) {
            return false;
        }
        if (this.petEntity.isVehicle()) {
            return false;
        }
        this.targetPlayer = (Entity)this.petEntity.t.findNearbyPlayer((Entity)this.petEntity, (double)this.range);
        return this.targetPlayer != null;
    }
    
    @Override
    public boolean shouldFinish() {
        return !this.targetPlayer.isAlive() || this.petEntity.f(this.targetPlayer) > this.range || this.petEntity.isVehicle() || this.ticksUntilStopLooking <= 0;
    }
    
    @Override
    public void start() {
        this.ticksUntilStopLooking = 40 + this.petEntity.getRandom().nextInt(40);
    }
    
    @Override
    public void finish() {
        this.targetPlayer = null;
    }
    
    @Override
    public void tick() {
        this.petEntity.getControllerLook().a(this.targetPlayer.locX(), this.targetPlayer.locY() + this.targetPlayer.getHeadHeight(), this.targetPlayer.locZ(), (float)this.petEntity.eZ(), (float)this.petEntity.eZ());
        --this.ticksUntilStopLooking;
    }
}

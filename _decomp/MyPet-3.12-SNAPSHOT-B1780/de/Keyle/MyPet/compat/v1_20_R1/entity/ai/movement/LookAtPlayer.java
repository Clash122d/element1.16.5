// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R1.entity.ai.movement;

import net.minecraft.world.entity.Entity;
import de.Keyle.MyPet.compat.v1_20_R1.entity.EntityMyPet;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.ai.AIGoal;

@Compat("v1_20_R1")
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
        if (this.petEntity.ec().i() >= this.lookAtPlayerChance) {
            return false;
        }
        if (this.petEntity.getMyPetTarget() != null && !this.petEntity.getMyPetTarget().isDead()) {
            return false;
        }
        if (this.petEntity.bN()) {
            return false;
        }
        this.targetPlayer = (Entity)this.petEntity.dI().a((Entity)this.petEntity, (double)this.range);
        return this.targetPlayer != null;
    }
    
    @Override
    public boolean shouldFinish() {
        return !this.targetPlayer.bs() || this.petEntity.f(this.targetPlayer) > this.range || this.petEntity.bN() || this.ticksUntilStopLooking <= 0;
    }
    
    @Override
    public void start() {
        this.ticksUntilStopLooking = 40 + this.petEntity.ec().a(40);
    }
    
    @Override
    public void finish() {
        this.targetPlayer = null;
    }
    
    @Override
    public void tick() {
        this.petEntity.E().a(this.targetPlayer.dn(), this.targetPlayer.dp() + this.targetPlayer.cF(), this.targetPlayer.dt(), (float)this.petEntity.X(), (float)this.petEntity.X());
        --this.ticksUntilStopLooking;
    }
}

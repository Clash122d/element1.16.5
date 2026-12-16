// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_19_R1_2.entity.ai.movement;

import net.minecraft.world.entity.Entity;
import de.Keyle.MyPet.compat.v1_19_R1_2.entity.EntityMyPet;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.ai.AIGoal;

@Compat("v1_19_R1_2")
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
        if (this.petEntity.dQ().i() >= this.lookAtPlayerChance) {
            return false;
        }
        if (this.petEntity.getMyPetTarget() != null && !this.petEntity.getMyPetTarget().isDead()) {
            return false;
        }
        if (this.petEntity.bJ()) {
            return false;
        }
        this.targetPlayer = (Entity)this.petEntity.s.a((Entity)this.petEntity, (double)this.range);
        return this.targetPlayer != null;
    }
    
    @Override
    public boolean shouldFinish() {
        return !this.targetPlayer.bo() || this.petEntity.f(this.targetPlayer) > this.range || this.petEntity.bJ() || this.ticksUntilStopLooking <= 0;
    }
    
    @Override
    public void start() {
        this.ticksUntilStopLooking = 40 + this.petEntity.dQ().a(40);
    }
    
    @Override
    public void finish() {
        this.targetPlayer = null;
    }
    
    @Override
    public void tick() {
        this.petEntity.z().a(this.targetPlayer.df(), this.targetPlayer.dh() + this.targetPlayer.cA(), this.targetPlayer.dl(), (float)this.petEntity.U(), (float)this.petEntity.U());
        --this.ticksUntilStopLooking;
    }
}

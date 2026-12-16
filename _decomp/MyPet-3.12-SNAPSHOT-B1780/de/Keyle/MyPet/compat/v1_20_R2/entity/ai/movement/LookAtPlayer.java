// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R2.entity.ai.movement;

import net.minecraft.world.entity.Entity;
import de.Keyle.MyPet.compat.v1_20_R2.entity.EntityMyPet;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.ai.AIGoal;

@Compat("v1_20_R2")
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
        if (this.petEntity.ef().i() >= this.lookAtPlayerChance) {
            return false;
        }
        if (this.petEntity.getMyPetTarget() != null && !this.petEntity.getMyPetTarget().isDead()) {
            return false;
        }
        if (this.petEntity.bO()) {
            return false;
        }
        this.targetPlayer = (Entity)this.petEntity.dL().a((Entity)this.petEntity, (double)this.range);
        return this.targetPlayer != null;
    }
    
    @Override
    public boolean shouldFinish() {
        return !this.targetPlayer.bv() || this.petEntity.f(this.targetPlayer) > this.range || this.petEntity.bO() || this.ticksUntilStopLooking <= 0;
    }
    
    @Override
    public void start() {
        this.ticksUntilStopLooking = 40 + this.petEntity.ef().a(40);
    }
    
    @Override
    public void finish() {
        this.targetPlayer = null;
    }
    
    @Override
    public void tick() {
        this.petEntity.G().a(this.targetPlayer.dq(), this.targetPlayer.ds() + this.targetPlayer.cH(), this.targetPlayer.dw(), (float)this.petEntity.Y(), (float)this.petEntity.Y());
        --this.ticksUntilStopLooking;
    }
}

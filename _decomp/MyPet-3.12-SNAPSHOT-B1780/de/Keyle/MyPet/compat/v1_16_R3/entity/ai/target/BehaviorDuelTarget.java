// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_16_R3.entity.ai.target;

import org.bukkit.entity.LivingEntity;
import de.Keyle.MyPet.api.entity.ai.target.TargetPriority;
import net.minecraft.server.v1_16_R3.EntityLiving;
import net.minecraft.server.v1_16_R3.Entity;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftLivingEntity;
import java.util.Iterator;
import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import de.Keyle.MyPet.api.skill.skilltree.Skill;
import de.Keyle.MyPet.skill.skills.BehaviorImpl;
import de.Keyle.MyPet.api.skill.skills.Behavior;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftPlayer;
import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;
import net.minecraft.server.v1_16_R3.EntityPlayer;
import de.Keyle.MyPet.compat.v1_16_R3.entity.EntityMyPet;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.ai.AIGoal;

@Compat("v1_16_R3")
public class BehaviorDuelTarget implements AIGoal
{
    private final MyPet myPet;
    private final EntityMyPet petEntity;
    private final EntityPlayer petOwnerEntity;
    private MyPetMinecraftEntity target;
    private MyPetMinecraftEntity duelOpponent;
    private final float range;
    
    public BehaviorDuelTarget(final EntityMyPet petEntity, final float range) {
        this.duelOpponent = null;
        this.petEntity = petEntity;
        this.petOwnerEntity = ((CraftPlayer)petEntity.getOwner().getPlayer()).getHandle();
        this.myPet = petEntity.getMyPet();
        this.range = range;
    }
    
    @Override
    public boolean shouldStart() {
        final Behavior behaviorSkill = this.myPet.getSkills().get(Behavior.class);
        if (!behaviorSkill.isActive() || behaviorSkill.getBehavior() != Behavior.BehaviorMode.Duel) {
            return false;
        }
        if (this.myPet.getDamage() <= 0.0 && this.myPet.getRangedDamage() <= 0.0) {
            return false;
        }
        if (!this.petEntity.canMove()) {
            return false;
        }
        if (this.petEntity.hasTarget()) {
            return false;
        }
        if (this.duelOpponent != null) {
            this.target = this.duelOpponent;
            return true;
        }
        for (final EntityMyPet entityMyPet : this.petEntity.world.a((Class)EntityMyPet.class, this.petOwnerEntity.getBoundingBox().grow((double)this.range, (double)this.range, (double)this.range))) {
            final MyPet targetMyPet = entityMyPet.getMyPet();
            if (entityMyPet != this.petEntity && entityMyPet.isAlive()) {
                if (!targetMyPet.getSkills().isActive(BehaviorImpl.class)) {
                    continue;
                }
                if (targetMyPet.getEntity().isPresent() && !targetMyPet.getEntity().get().canMove()) {
                    continue;
                }
                final BehaviorImpl targetbehavior = targetMyPet.getSkills().get(BehaviorImpl.class);
                if (targetbehavior.getBehavior() != Behavior.BehaviorMode.Duel) {
                    continue;
                }
                if (targetMyPet.getDamage() == 0.0) {
                    continue;
                }
                this.target = entityMyPet;
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean shouldFinish() {
        if (!this.petEntity.canMove()) {
            return true;
        }
        if (!this.petEntity.hasTarget()) {
            return true;
        }
        final EntityLiving target = ((CraftLivingEntity)this.petEntity.getMyPetTarget()).getHandle();
        final Behavior behaviorSkill = this.myPet.getSkills().get(Behavior.class);
        return behaviorSkill.getBehavior() != Behavior.BehaviorMode.Duel || (this.myPet.getDamage() <= 0.0 && this.myPet.getRangedDamage() <= 0.0) || target.world != this.petEntity.world || this.petEntity.h((Entity)target) > 400.0 || this.petEntity.h((Entity)((CraftPlayer)this.petEntity.getOwner().getPlayer()).getHandle()) > 600.0;
    }
    
    @Override
    public void start() {
        this.petEntity.setMyPetTarget((LivingEntity)this.target.getBukkitEntity(), TargetPriority.Duel);
        this.setDuelOpponent(this.target);
        if (this.target.getTargetSelector().hasGoal("DuelTarget")) {
            final BehaviorDuelTarget duelGoal = (BehaviorDuelTarget)this.target.getTargetSelector().getGoal("DuelTarget");
            duelGoal.setDuelOpponent(this.petEntity);
        }
    }
    
    @Override
    public void finish() {
        this.petEntity.forgetTarget();
        this.duelOpponent = null;
        this.target = null;
    }
    
    public MyPetMinecraftEntity getDuelOpponent() {
        return this.duelOpponent;
    }
    
    public void setDuelOpponent(final MyPetMinecraftEntity opponent) {
        this.duelOpponent = opponent;
    }
}

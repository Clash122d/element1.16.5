// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_16_R3.entity.ai.target;

import de.Keyle.MyPet.api.entity.ai.target.TargetPriority;
import org.bukkit.entity.LivingEntity;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftLivingEntity;
import java.util.Iterator;
import de.Keyle.MyPet.MyPetApi;
import net.minecraft.server.v1_16_R3.Entity;
import net.minecraft.server.v1_16_R3.EntityMonster;
import de.Keyle.MyPet.api.skill.skills.Behavior;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftPlayer;
import net.minecraft.server.v1_16_R3.EntityLiving;
import net.minecraft.server.v1_16_R3.EntityPlayer;
import de.Keyle.MyPet.compat.v1_16_R3.entity.EntityMyPet;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.ai.AIGoal;

@Compat("v1_16_R3")
public class BehaviorFarmTarget implements AIGoal
{
    private final MyPet myPet;
    private final EntityMyPet petEntity;
    private final EntityPlayer petOwnerEntity;
    private EntityLiving target;
    private final float range;
    
    public BehaviorFarmTarget(final EntityMyPet petEntity, final float range) {
        this.petEntity = petEntity;
        this.petOwnerEntity = ((CraftPlayer)petEntity.getOwner().getPlayer()).getHandle();
        this.myPet = petEntity.getMyPet();
        this.range = range;
    }
    
    @Override
    public boolean shouldStart() {
        final Behavior behaviorSkill = this.myPet.getSkills().get(Behavior.class);
        if (!behaviorSkill.isActive() || behaviorSkill.getBehavior() != Behavior.BehaviorMode.Farm) {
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
        for (final EntityMonster entityMonster : this.petEntity.world.a((Class)EntityMonster.class, this.petOwnerEntity.getBoundingBox().grow((double)this.range, (double)this.range, (double)this.range))) {
            if (entityMonster.isAlive()) {
                if (this.petEntity.h((Entity)entityMonster) > 91.0) {
                    continue;
                }
                if (!MyPetApi.getHookHelper().canHurt(this.myPet.getOwner().getPlayer(), (org.bukkit.entity.Entity)entityMonster.getBukkitEntity())) {
                    continue;
                }
                this.target = (EntityLiving)entityMonster;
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
        if (!target.isAlive()) {
            return true;
        }
        final Behavior behaviorSkill = this.myPet.getSkills().get(Behavior.class);
        return behaviorSkill.getBehavior() != Behavior.BehaviorMode.Farm || (this.myPet.getDamage() <= 0.0 && this.myPet.getRangedDamage() <= 0.0) || target.world != this.petEntity.world || this.petEntity.h((Entity)target) > 400.0 || this.petEntity.h((Entity)((CraftPlayer)this.petEntity.getOwner().getPlayer()).getHandle()) > 600.0;
    }
    
    @Override
    public void start() {
        this.petEntity.setMyPetTarget((LivingEntity)this.target.getBukkitEntity(), TargetPriority.Farm);
    }
    
    @Override
    public void finish() {
        this.petEntity.forgetTarget();
        this.target = null;
    }
}

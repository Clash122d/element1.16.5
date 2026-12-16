// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_12_R1.entity.ai.attack;

import net.minecraft.server.v1_12_R1.EnumHand;
import de.Keyle.MyPet.api.entity.EquipmentSlot;
import de.Keyle.MyPet.api.entity.MyPetEquipment;
import net.minecraft.server.v1_12_R1.Entity;
import org.bukkit.entity.LivingEntity;
import net.minecraft.server.v1_12_R1.EntityPlayer;
import net.minecraft.server.v1_12_R1.EntityTameableAnimal;
import de.Keyle.MyPet.api.skill.skills.Behavior;
import net.minecraft.server.v1_12_R1.EntityArmorStand;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftLivingEntity;
import net.minecraft.server.v1_12_R1.EntityLiving;
import de.Keyle.MyPet.compat.v1_12_R1.entity.EntityMyPet;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.ai.AIGoal;

@Compat("v1_12_R1")
public class MeleeAttack implements AIGoal
{
    MyPet myPet;
    EntityMyPet petEntity;
    EntityLiving targetEntity;
    double range;
    float walkSpeedModifier;
    private int ticksUntilNextHitLeft;
    private int ticksUntilNextHit;
    private int timeUntilNextNavigationUpdate;
    
    public MeleeAttack(final EntityMyPet petEntity, final float walkSpeedModifier, final double range, final int ticksUntilNextHit) {
        this.ticksUntilNextHitLeft = 0;
        this.petEntity = petEntity;
        this.myPet = petEntity.getMyPet();
        this.walkSpeedModifier = walkSpeedModifier;
        this.range = range;
        this.ticksUntilNextHit = ticksUntilNextHit;
    }
    
    @Override
    public boolean shouldStart() {
        if (this.myPet.getDamage() <= 0.0) {
            return false;
        }
        if (!this.petEntity.hasTarget()) {
            return false;
        }
        final EntityLiving targetEntity = ((CraftLivingEntity)this.petEntity.getMyPetTarget()).getHandle();
        if (targetEntity instanceof EntityArmorStand) {
            return false;
        }
        if (this.petEntity.getMyPet().getRangedDamage() > 0.0 && this.petEntity.e(targetEntity.locX, targetEntity.getBoundingBox().b, targetEntity.locZ) >= 20.0) {
            return false;
        }
        final Behavior behaviorSkill = this.myPet.getSkills().get(Behavior.class);
        if (behaviorSkill != null && behaviorSkill.isActive()) {
            if (behaviorSkill.getBehavior() == Behavior.BehaviorMode.Friendly) {
                return false;
            }
            if (behaviorSkill.getBehavior() == Behavior.BehaviorMode.Raid) {
                if (targetEntity instanceof EntityTameableAnimal && ((EntityTameableAnimal)targetEntity).isTamed()) {
                    return false;
                }
                if (targetEntity instanceof EntityMyPet) {
                    return false;
                }
                if (targetEntity instanceof EntityPlayer) {
                    return false;
                }
            }
        }
        this.targetEntity = targetEntity;
        return true;
    }
    
    @Override
    public boolean shouldFinish() {
        if (!this.petEntity.hasTarget() || !this.petEntity.canMove()) {
            return true;
        }
        if (this.targetEntity.getBukkitEntity() != this.petEntity.getMyPetTarget()) {
            return true;
        }
        if (this.petEntity.getMyPet().getRangedDamage() > 0.0 && this.petEntity.e(this.targetEntity.locX, this.targetEntity.getBoundingBox().b, this.targetEntity.locZ) >= 20.0) {
            return true;
        }
        final Behavior behaviorSkill = this.myPet.getSkills().get(Behavior.class);
        if (behaviorSkill != null && behaviorSkill.isActive()) {
            if (behaviorSkill.getBehavior() == Behavior.BehaviorMode.Friendly) {
                return true;
            }
            if (behaviorSkill.getBehavior() == Behavior.BehaviorMode.Raid) {
                if (this.targetEntity instanceof EntityTameableAnimal && ((EntityTameableAnimal)this.targetEntity).isTamed()) {
                    return true;
                }
                if (this.targetEntity instanceof EntityMyPet) {
                    return true;
                }
                if (this.targetEntity instanceof EntityPlayer) {
                    return true;
                }
            }
        }
        return false;
    }
    
    @Override
    public void start() {
        this.petEntity.getPetNavigation().getParameters().addSpeedModifier("MeleeAttack", this.walkSpeedModifier);
        this.petEntity.getPetNavigation().navigateTo((LivingEntity)this.targetEntity.getBukkitEntity());
        this.timeUntilNextNavigationUpdate = 0;
    }
    
    @Override
    public void finish() {
        this.petEntity.getPetNavigation().getParameters().removeSpeedModifier("MeleeAttack");
        this.targetEntity = null;
        this.petEntity.getPetNavigation().stop();
    }
    
    @Override
    public void tick() {
        this.petEntity.getControllerLook().a((Entity)this.targetEntity, 30.0f, 30.0f);
        final int timeUntilNextNavigationUpdate = this.timeUntilNextNavigationUpdate - 1;
        this.timeUntilNextNavigationUpdate = timeUntilNextNavigationUpdate;
        if (timeUntilNextNavigationUpdate <= 0) {
            this.timeUntilNextNavigationUpdate = 4 + this.petEntity.getRandom().nextInt(7);
            this.petEntity.getPetNavigation().navigateTo((LivingEntity)this.targetEntity.getBukkitEntity());
        }
        if (this.petEntity.e(this.targetEntity.locX, this.targetEntity.getBoundingBox().b, this.targetEntity.locZ) - this.targetEntity.length * 0.6666666666666666 <= this.range && this.ticksUntilNextHitLeft-- <= 0 && this.petEntity.getEntitySenses().a((Entity)this.targetEntity)) {
            this.ticksUntilNextHitLeft = this.ticksUntilNextHit;
            if (this.petEntity instanceof MyPetEquipment && ((MyPetEquipment)this.petEntity).getEquipment(EquipmentSlot.MainHand) != null) {
                this.petEntity.a(EnumHand.MAIN_HAND);
            }
            this.petEntity.attack((Entity)this.targetEntity);
        }
    }
}

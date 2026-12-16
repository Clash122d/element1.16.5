// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R2.entity.ai.target;

import de.Keyle.MyPet.api.entity.ai.target.TargetPriority;
import org.bukkit.entity.LivingEntity;
import org.bukkit.craftbukkit.v1_21_R2.entity.CraftLivingEntity;
import de.Keyle.MyPet.api.skill.skills.Behavior;
import org.bukkit.entity.Entity;
import net.minecraft.world.entity.EntityTameableAnimal;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.entity.Player;
import net.minecraft.world.entity.decoration.EntityArmorStand;
import org.bukkit.craftbukkit.v1_21_R2.entity.CraftPlayer;
import net.minecraft.server.level.EntityPlayer;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.entity.EntityLiving;
import de.Keyle.MyPet.compat.v1_21_R2.entity.EntityMyPet;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.ai.AIGoal;

@Compat("v1_21_R2")
public class OwnerHurtByTarget implements AIGoal
{
    private final EntityMyPet petEntity;
    private EntityLiving lastDamager;
    private final MyPet myPet;
    private final EntityPlayer owner;
    
    public OwnerHurtByTarget(final EntityMyPet entityMyPet) {
        this.petEntity = entityMyPet;
        this.myPet = entityMyPet.getMyPet();
        this.owner = ((CraftPlayer)this.petEntity.getOwner().getPlayer()).getHandle();
    }
    
    @Override
    public boolean shouldStart() {
        if (!this.petEntity.canMove()) {
            return false;
        }
        if (this.myPet.getDamage() <= 0.0 && this.myPet.getRangedDamage() <= 0.0) {
            return false;
        }
        this.lastDamager = this.owner.eq();
        if (this.lastDamager == null || !this.lastDamager.bL()) {
            return false;
        }
        if (this.lastDamager instanceof EntityArmorStand) {
            return false;
        }
        if (this.lastDamager == this.petEntity) {
            return false;
        }
        if (this.lastDamager instanceof EntityPlayer) {
            if (this.owner == this.lastDamager) {
                return false;
            }
            final Player targetPlayer = (Player)this.lastDamager.getBukkitEntity();
            if (!MyPetApi.getHookHelper().canHurt(this.myPet.getOwner().getPlayer(), targetPlayer, true)) {
                return false;
            }
        }
        else if (this.lastDamager instanceof final EntityMyPet entityMyPet) {
            final MyPet targetMyPet = entityMyPet.getMyPet();
            if (!MyPetApi.getHookHelper().canHurt(this.myPet.getOwner().getPlayer(), targetMyPet.getOwner().getPlayer(), true)) {
                return false;
            }
        }
        else if (this.lastDamager instanceof final EntityTameableAnimal tameable) {
            if (tameable.p() && tameable.ah_() != null) {
                final Player tameableOwner = (Player)tameable.ah_().getBukkitEntity();
                if (this.myPet.getOwner().equals(tameableOwner)) {
                    return false;
                }
            }
        }
        if (!MyPetApi.getHookHelper().canHurt(this.myPet.getOwner().getPlayer(), (Entity)this.lastDamager.getBukkitEntity())) {
            return false;
        }
        final Behavior behaviorSkill = this.myPet.getSkills().get(Behavior.class);
        if (behaviorSkill != null && behaviorSkill.isActive()) {
            if (behaviorSkill.getBehavior() == Behavior.BehaviorMode.Friendly) {
                return false;
            }
            if (behaviorSkill.getBehavior() == Behavior.BehaviorMode.Raid) {
                return (!(this.lastDamager instanceof EntityTameableAnimal) || !((EntityTameableAnimal)this.lastDamager).p()) && !(this.lastDamager instanceof EntityMyPet) && !(this.lastDamager instanceof EntityPlayer);
            }
        }
        return true;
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
        return target.dW() != this.petEntity.dW() || this.petEntity.g((net.minecraft.world.entity.Entity)target) > 400.0 || this.petEntity.g((net.minecraft.world.entity.Entity)((CraftPlayer)this.petEntity.getOwner().getPlayer()).getHandle()) > 600.0;
    }
    
    @Override
    public void start() {
        this.petEntity.setMyPetTarget((LivingEntity)this.lastDamager.getBukkitEntity(), TargetPriority.OwnerGetsHurt);
    }
    
    @Override
    public void finish() {
        this.petEntity.forgetTarget();
    }
}

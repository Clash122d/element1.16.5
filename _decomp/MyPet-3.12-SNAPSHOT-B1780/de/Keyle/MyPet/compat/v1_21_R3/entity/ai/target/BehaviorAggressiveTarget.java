// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R3.entity.ai.target;

import de.Keyle.MyPet.api.entity.ai.target.TargetPriority;
import org.bukkit.entity.LivingEntity;
import org.bukkit.craftbukkit.v1_21_R3.entity.CraftLivingEntity;
import java.util.Iterator;
import net.minecraft.world.entity.EntityTameableAnimal;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.entity.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.decoration.EntityArmorStand;
import de.Keyle.MyPet.api.skill.skills.Behavior;
import org.bukkit.craftbukkit.v1_21_R3.entity.CraftPlayer;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.server.level.EntityPlayer;
import de.Keyle.MyPet.compat.v1_21_R3.entity.EntityMyPet;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.ai.AIGoal;

@Compat("v1_21_R3")
public class BehaviorAggressiveTarget implements AIGoal
{
    private final MyPet myPet;
    private final EntityMyPet petEntity;
    private final EntityPlayer petOwnerEntity;
    private EntityLiving target;
    private final float range;
    
    public BehaviorAggressiveTarget(final EntityMyPet petEntity, final float range) {
        this.petEntity = petEntity;
        this.myPet = petEntity.getMyPet();
        this.petOwnerEntity = ((CraftPlayer)this.myPet.getOwner().getPlayer()).getHandle();
        this.range = range;
    }
    
    @Override
    public boolean shouldStart() {
        final Behavior behaviorSkill = this.myPet.getSkills().get(Behavior.class);
        if (!behaviorSkill.isActive() || behaviorSkill.getBehavior() != Behavior.BehaviorMode.Aggressive) {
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
        for (final EntityLiving entityLiving : this.petEntity.dV().a((Class)EntityLiving.class, this.petOwnerEntity.cR().c((double)this.range, (double)this.range, (double)this.range))) {
            if (entityLiving != this.petEntity && !(entityLiving instanceof EntityArmorStand) && entityLiving.bL() && this.petEntity.g((Entity)entityLiving) <= 91.0) {
                if (entityLiving instanceof EntityPlayer) {
                    final Player targetPlayer = (Player)entityLiving.getBukkitEntity();
                    if (this.myPet.getOwner().equals(targetPlayer)) {
                        continue;
                    }
                    if (!MyPetApi.getHookHelper().canHurt(this.myPet.getOwner().getPlayer(), targetPlayer, true)) {
                        continue;
                    }
                }
                else if (entityLiving instanceof final EntityMyPet entityMyPet) {
                    final MyPet targetMyPet = entityMyPet.getMyPet();
                    if (!MyPetApi.getHookHelper().canHurt(this.myPet.getOwner().getPlayer(), targetMyPet.getOwner().getPlayer(), true)) {
                        continue;
                    }
                }
                else if (entityLiving instanceof final EntityTameableAnimal tameable) {
                    if (tameable.p() && tameable.ag_() != null) {
                        final Player tameableOwner = (Player)tameable.ag_().getBukkitEntity();
                        if (this.myPet.getOwner().equals(tameableOwner)) {
                            continue;
                        }
                        if (!MyPetApi.getHookHelper().canHurt(this.myPet.getOwner().getPlayer(), tameableOwner, true)) {
                            continue;
                        }
                    }
                }
                else if (!MyPetApi.getHookHelper().canHurt(this.myPet.getOwner().getPlayer(), (org.bukkit.entity.Entity)entityLiving.getBukkitEntity())) {
                    continue;
                }
                this.target = entityLiving;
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
        if (!target.bL()) {
            return true;
        }
        final Behavior behaviorSkill = this.myPet.getSkills().get(Behavior.class);
        return behaviorSkill.getBehavior() != Behavior.BehaviorMode.Aggressive || (this.myPet.getDamage() <= 0.0 && this.myPet.getRangedDamage() <= 0.0) || target.dV() != this.petEntity.dV() || this.petEntity.g((Entity)target) > 400.0 || this.petEntity.g((Entity)((CraftPlayer)this.petEntity.getOwner().getPlayer()).getHandle()) > 600.0;
    }
    
    @Override
    public void start() {
        this.petEntity.setMyPetTarget((LivingEntity)this.target.getBukkitEntity(), TargetPriority.Aggressive);
    }
    
    @Override
    public void finish() {
        this.petEntity.forgetTarget();
        this.target = null;
    }
}

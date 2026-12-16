// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R2.entity.ai.target;

import de.Keyle.MyPet.api.entity.ai.target.TargetPriority;
import org.bukkit.entity.LivingEntity;
import org.bukkit.craftbukkit.v1_21_R2.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_21_R2.entity.CraftLivingEntity;
import org.bukkit.entity.Entity;
import net.minecraft.world.entity.EntityTameableAnimal;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.entity.Player;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.world.entity.decoration.EntityArmorStand;
import net.minecraft.world.entity.EntityLiving;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.compat.v1_21_R2.entity.EntityMyPet;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.ai.AIGoal;

@Compat("v1_21_R2")
public class HurtByTarget implements AIGoal
{
    EntityMyPet petEntity;
    MyPet myPet;
    EntityLiving target;
    
    public HurtByTarget(final EntityMyPet petEntity) {
        this.target = null;
        this.petEntity = petEntity;
        this.myPet = petEntity.getMyPet();
    }
    
    @Override
    public boolean shouldStart() {
        if (this.myPet.getDamage() <= 0.0 && this.myPet.getRangedDamage() <= 0.0) {
            return false;
        }
        if (this.petEntity.eq() == null) {
            return false;
        }
        if (this.target != this.petEntity.eq()) {
            this.target = this.petEntity.eq();
        }
        if (this.target == this.petEntity) {
            return false;
        }
        if (this.target instanceof EntityArmorStand) {
            return false;
        }
        if (this.target instanceof EntityPlayer) {
            final Player targetPlayer = (Player)this.target.getBukkitEntity();
            if (targetPlayer == this.myPet.getOwner().getPlayer()) {
                return false;
            }
            if (!MyPetApi.getHookHelper().canHurt(this.myPet.getOwner().getPlayer(), targetPlayer, true)) {
                return false;
            }
        }
        else if (this.target instanceof final EntityMyPet entityMyPet) {
            final MyPet targetMyPet = entityMyPet.getMyPet();
            if (!MyPetApi.getHookHelper().canHurt(this.myPet.getOwner().getPlayer(), targetMyPet.getOwner().getPlayer(), true)) {
                return false;
            }
        }
        else if (this.target instanceof final EntityTameableAnimal tameable) {
            if (tameable.p() && tameable.ah_() != null) {
                final Player tameableOwner = (Player)tameable.ah_().getBukkitEntity();
                if (this.myPet.getOwner().equals(tameableOwner)) {
                    return false;
                }
            }
        }
        return MyPetApi.getHookHelper().canHurt(this.myPet.getOwner().getPlayer(), (Entity)this.target.getBukkitEntity());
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
        this.petEntity.setMyPetTarget((LivingEntity)this.target.getBukkitEntity(), TargetPriority.GetHurt);
    }
    
    @Override
    public void finish() {
        this.petEntity.forgetTarget();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_17_R1.entity.ai.target;

import de.Keyle.MyPet.api.entity.ai.target.TargetPriority;
import org.bukkit.entity.LivingEntity;
import org.bukkit.craftbukkit.v1_17_R1.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_17_R1.entity.CraftLivingEntity;
import java.lang.reflect.Method;
import java.util.Iterator;
import org.bukkit.entity.Entity;
import java.lang.reflect.InvocationTargetException;
import net.minecraft.world.entity.player.EntityHuman;
import de.Keyle.MyPet.api.util.ReflectionUtil;
import net.minecraft.world.entity.EntityTameableAnimal;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.entity.Player;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.world.entity.decoration.EntityArmorStand;
import de.Keyle.MyPet.api.skill.skills.Behavior;
import de.Keyle.MyPet.compat.v1_17_R1.entity.ai.movement.Control;
import net.minecraft.world.entity.EntityLiving;
import de.Keyle.MyPet.compat.v1_17_R1.entity.EntityMyPet;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.ai.AIGoal;

@Compat("v1_17_R1")
public class ControlTarget implements AIGoal
{
    private final MyPet myPet;
    private final EntityMyPet petEntity;
    private EntityLiving target;
    private final float range;
    private Control controlPathfinderGoal;
    
    public ControlTarget(final EntityMyPet petEntity, final float range) {
        this.petEntity = petEntity;
        this.myPet = petEntity.getMyPet();
        this.range = range;
    }
    
    @Override
    public boolean shouldStart() {
        if (this.controlPathfinderGoal == null && this.petEntity.getPathfinder().hasGoal("Control")) {
            this.controlPathfinderGoal = (Control)this.petEntity.getPathfinder().getGoal("Control");
        }
        if (this.controlPathfinderGoal == null) {
            return false;
        }
        if (this.myPet.getDamage() <= 0.0 && this.myPet.getRangedDamage() <= 0.0) {
            return false;
        }
        if (this.controlPathfinderGoal.moveTo != null && this.petEntity.canMove()) {
            final Behavior behaviorSkill = this.myPet.getSkills().get(Behavior.class);
            if (behaviorSkill.isActive() && behaviorSkill.getBehavior() == Behavior.BehaviorMode.Friendly) {
                return false;
            }
            for (final EntityLiving entityLiving : this.petEntity.t.a((Class)EntityLiving.class, this.petEntity.getBoundingBox().grow((double)this.range, 4.0, (double)this.range))) {
                if (entityLiving != this.petEntity && !(entityLiving instanceof EntityArmorStand)) {
                    if (entityLiving instanceof EntityPlayer) {
                        final Player targetPlayer = (Player)entityLiving.getBukkitEntity();
                        if (this.myPet.getOwner().equals(targetPlayer)) {
                            continue;
                        }
                        if (!MyPetApi.getHookHelper().canHurt(this.myPet.getOwner().getPlayer(), targetPlayer, true)) {
                            continue;
                        }
                    }
                    else if (entityLiving instanceof EntityTameableAnimal) {
                        final Method getOwnerReflect = ReflectionUtil.getMethod(EntityTameableAnimal.class, "getOwner", (Class<?>[])new Class[0]);
                        final EntityTameableAnimal tameable = (EntityTameableAnimal)entityLiving;
                        try {
                            if (tameable.isTamed() && getOwnerReflect.invoke(tameable, (Object[])null) != null) {
                                final Player tameableOwner = (Player)((EntityHuman)getOwnerReflect.invoke(tameable, (Object[])null)).getBukkitEntity();
                                if (this.myPet.getOwner().equals(tameableOwner)) {
                                    continue;
                                }
                                if (!MyPetApi.getHookHelper().canHurt(this.myPet.getOwner().getPlayer(), tameableOwner, true)) {
                                    continue;
                                }
                            }
                        }
                        catch (final IllegalAccessException | InvocationTargetException e) {
                            e.printStackTrace();
                        }
                    }
                    else if (entityLiving instanceof final EntityMyPet entityMyPet) {
                        final MyPet targetMyPet = entityMyPet.getMyPet();
                        if (!MyPetApi.getHookHelper().canHurt(this.myPet.getOwner().getPlayer(), targetMyPet.getOwner().getPlayer(), true)) {
                            continue;
                        }
                    }
                    if (!MyPetApi.getHookHelper().canHurt(this.myPet.getOwner().getPlayer(), (Entity)entityLiving.getBukkitEntity())) {
                        continue;
                    }
                    if (behaviorSkill != null && behaviorSkill.getBehavior() == Behavior.BehaviorMode.Raid) {
                        if (entityLiving instanceof EntityTameableAnimal) {
                            continue;
                        }
                        if (entityLiving instanceof EntityMyPet) {
                            continue;
                        }
                        if (entityLiving instanceof EntityPlayer) {
                            continue;
                        }
                    }
                    this.controlPathfinderGoal.stopControl();
                    this.target = entityLiving;
                    return true;
                }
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
        return target.t != this.petEntity.t || this.petEntity.f((net.minecraft.world.entity.Entity)target) > 400.0 || this.petEntity.f((net.minecraft.world.entity.Entity)((CraftPlayer)this.petEntity.getOwner().getPlayer()).getHandle()) > 600.0;
    }
    
    @Override
    public void start() {
        this.petEntity.setMyPetTarget((LivingEntity)this.target.getBukkitEntity(), TargetPriority.Control);
    }
    
    @Override
    public void finish() {
        this.petEntity.forgetTarget();
    }
}

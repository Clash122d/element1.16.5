// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_18_R2.entity.ai.attack;

import net.minecraft.world.entity.projectile.EntityTippedArrow;
import net.minecraft.world.level.World;
import de.Keyle.MyPet.compat.v1_18_R2.skill.skills.ranged.nms.MyPetArrow;
import de.Keyle.MyPet.compat.v1_18_R2.skill.skills.ranged.nms.MyPetLlamaSpit;
import de.Keyle.MyPet.compat.v1_18_R2.skill.skills.ranged.nms.MyPetEnderPearl;
import de.Keyle.MyPet.compat.v1_18_R2.skill.skills.ranged.nms.MyPetTrident;
import de.Keyle.MyPet.compat.v1_18_R2.skill.skills.ranged.nms.MyPetDragonFireball;
import de.Keyle.MyPet.compat.v1_18_R2.skill.skills.ranged.nms.MyPetWitherSkull;
import de.Keyle.MyPet.compat.v1_18_R2.skill.skills.ranged.nms.MyPetSmallFireball;
import de.Keyle.MyPet.compat.v1_18_R2.skill.skills.ranged.nms.MyPetLargeFireball;
import de.Keyle.MyPet.compat.v1_18_R2.skill.skills.ranged.nms.MyPetEgg;
import net.minecraft.util.MathHelper;
import de.Keyle.MyPet.compat.v1_18_R2.skill.skills.ranged.nms.MyPetSnowball;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.world.entity.EntityTameableAnimal;
import de.Keyle.MyPet.api.skill.skills.Behavior;
import de.Keyle.MyPet.api.skill.skills.Ranged;
import net.minecraft.world.entity.decoration.EntityArmorStand;
import org.bukkit.craftbukkit.v1_18_R2.entity.CraftLivingEntity;
import net.minecraft.world.entity.EntityLiving;
import de.Keyle.MyPet.compat.v1_18_R2.entity.EntityMyPet;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.ai.AIGoal;

@Compat("v1_18_R2")
public class RangedAttack implements AIGoal
{
    private final MyPet myPet;
    private final EntityMyPet entityMyPet;
    private EntityLiving target;
    private int shootTimer;
    private final float walkSpeedModifier;
    private int lastSeenTimer;
    private final float range;
    
    public RangedAttack(final EntityMyPet entityMyPet, final float walkSpeedModifier, final float range) {
        this.entityMyPet = entityMyPet;
        this.myPet = entityMyPet.getMyPet();
        this.shootTimer = -1;
        this.lastSeenTimer = 0;
        this.walkSpeedModifier = walkSpeedModifier;
        this.range = range * range;
    }
    
    @Override
    public boolean shouldStart() {
        if (this.myPet.getRangedDamage() <= 0.0) {
            return false;
        }
        if (!this.entityMyPet.canMove()) {
            return false;
        }
        if (!this.entityMyPet.hasTarget()) {
            return false;
        }
        final EntityLiving target = ((CraftLivingEntity)this.entityMyPet.getMyPetTarget()).getHandle();
        if (target instanceof EntityArmorStand) {
            return false;
        }
        final double meleeDamage = this.myPet.getDamage();
        if (meleeDamage > 0.0 && this.entityMyPet.h(target.dc(), target.cw().b, target.di()) < 4.0) {
            final Ranged rangedSkill = this.myPet.getSkills().get(Ranged.class);
            if (meleeDamage > rangedSkill.getDamage().getValue().doubleValue()) {
                return false;
            }
        }
        final Behavior behaviorSkill = this.myPet.getSkills().get(Behavior.class);
        if (behaviorSkill != null && behaviorSkill.isActive()) {
            if (behaviorSkill.getBehavior() == Behavior.BehaviorMode.Friendly) {
                return false;
            }
            if (behaviorSkill.getBehavior() == Behavior.BehaviorMode.Raid) {
                if (target instanceof EntityTameableAnimal && ((EntityTameableAnimal)target).q()) {
                    return false;
                }
                if (target instanceof EntityMyPet) {
                    return false;
                }
                if (target instanceof EntityPlayer) {
                    return false;
                }
            }
        }
        this.target = target;
        return true;
    }
    
    @Override
    public boolean shouldFinish() {
        if (!this.entityMyPet.hasTarget() || this.myPet.getRangedDamage() <= 0.0 || !this.entityMyPet.canMove()) {
            return true;
        }
        if (this.target.getBukkitEntity() != this.entityMyPet.getMyPetTarget()) {
            return true;
        }
        final double meleeDamage = this.myPet.getDamage();
        if (meleeDamage > 0.0 && this.entityMyPet.h(this.target.dc(), this.target.cw().b, this.target.di()) < 4.0) {
            final Ranged rangedSkill = this.myPet.getSkills().get(Ranged.class);
            if (meleeDamage > rangedSkill.getDamage().getValue().doubleValue()) {
                return true;
            }
        }
        final Behavior behaviorSkill = this.myPet.getSkills().get(Behavior.class);
        if (behaviorSkill != null && behaviorSkill.isActive()) {
            if (behaviorSkill.getBehavior() == Behavior.BehaviorMode.Friendly) {
                return true;
            }
            if (behaviorSkill.getBehavior() == Behavior.BehaviorMode.Raid) {
                return (this.target instanceof EntityTameableAnimal && ((EntityTameableAnimal)this.target).q()) || this.target instanceof EntityMyPet || this.target instanceof EntityPlayer;
            }
        }
        return false;
    }
    
    @Override
    public void finish() {
        this.target = null;
        this.lastSeenTimer = 0;
        this.entityMyPet.getPetNavigation().getParameters().removeSpeedModifier("RangedAttack");
    }
    
    @Override
    public void tick() {
        final double distanceToTarget = this.entityMyPet.h(this.target.dc(), this.target.cw().b, this.target.di());
        final boolean canSee = this.entityMyPet.E().a((Entity)this.target);
        if (canSee) {
            ++this.lastSeenTimer;
        }
        else {
            this.lastSeenTimer = 0;
        }
        if (distanceToTarget <= this.range && this.lastSeenTimer >= 20) {
            this.entityMyPet.getPetNavigation().getParameters().removeSpeedModifier("RangedAttack");
            this.entityMyPet.getPetNavigation().stop();
        }
        else {
            this.entityMyPet.getPetNavigation().getParameters().addSpeedModifier("RangedAttack", this.walkSpeedModifier);
            this.entityMyPet.getPetNavigation().navigateTo(this.target.getBukkitEntity().getLocation());
        }
        this.entityMyPet.z().a((Entity)this.target, 30.0f, 30.0f);
        final int shootTimer = this.shootTimer - 1;
        this.shootTimer = shootTimer;
        if (shootTimer <= 0 && distanceToTarget < this.range && canSee) {
            this.shootProjectile(this.target, (float)this.myPet.getRangedDamage(), this.getProjectile());
            final Ranged rangedSkill = this.myPet.getSkills().get(Ranged.class);
            this.shootTimer = rangedSkill.getRateOfFire().getValue();
        }
    }
    
    private Ranged.Projectile getProjectile() {
        final Ranged rangedSkill = this.myPet.getSkills().get(Ranged.class);
        if (rangedSkill.isActive()) {
            return rangedSkill.getProjectile().getValue();
        }
        return Ranged.Projectile.Arrow;
    }
    
    public void shootProjectile(final EntityLiving target, final float damage, final Ranged.Projectile projectile) {
        final World world = target.s;
        final double minY = this.target.cw().b;
        switch (projectile) {
            case Snowball: {
                final MyPetSnowball snowball = new MyPetSnowball(world, this.entityMyPet);
                final double distanceX = target.dc() - this.entityMyPet.dc();
                final double distanceY = target.de() + target.cy() - 1.100000023841858 - snowball.de();
                final double distanceZ = target.di() - this.entityMyPet.di();
                final double distance20percent = MathHelper.c((float)(distanceX * distanceX + distanceZ * distanceZ)) * 0.2f;
                snowball.setDamage(damage);
                snowball.c(distanceX, distanceY + distance20percent, distanceZ, 1.6f, 1.0f);
                this.entityMyPet.makeSound("entity.arrow.shoot", 0.5f, 0.4f / (this.entityMyPet.dL().nextFloat() * 0.4f + 0.8f));
                world.b((Entity)snowball);
                break;
            }
            case Egg: {
                final MyPetEgg egg = new MyPetEgg(world, this.entityMyPet);
                final double distanceX = target.dc() - this.entityMyPet.dc();
                final double distanceY = target.de() + target.cy() - 1.100000023841858 - egg.de();
                final double distanceZ = target.di() - this.entityMyPet.di();
                final double distance20percent = MathHelper.c((float)(distanceX * distanceX + distanceZ * distanceZ)) * 0.2f;
                egg.setDamage(damage);
                egg.c(distanceX, distanceY + distance20percent, distanceZ, 1.6f, 1.0f);
                this.entityMyPet.makeSound("entity.arrow.shoot", 0.5f, 0.4f / (this.entityMyPet.dL().nextFloat() * 0.4f + 0.8f));
                world.b((Entity)egg);
                break;
            }
            case LargeFireball: {
                final double distanceX2 = this.target.dc() - this.entityMyPet.dc();
                final double distanceY2 = minY + this.target.cU() / 2.0f - (0.5 + this.entityMyPet.de() + this.entityMyPet.cU() / 2.0f);
                final double distanceZ2 = this.target.di() - this.entityMyPet.di();
                final MyPetLargeFireball largeFireball = new MyPetLargeFireball(world, this.entityMyPet, distanceX2, distanceY2, distanceZ2);
                largeFireball.o(largeFireball.dc(), this.entityMyPet.de() + this.entityMyPet.cU() / 2.0f + 0.5, largeFireball.di());
                largeFireball.setDamage(damage);
                world.b((Entity)largeFireball);
                this.entityMyPet.makeSound("entity.ghast.shoot", 1.0f + this.entityMyPet.dL().nextFloat(), this.entityMyPet.dL().nextFloat() * 0.7f + 0.3f);
                break;
            }
            case SmallFireball: {
                final double distanceX2 = this.target.dc() - this.entityMyPet.dc();
                final double distanceY2 = minY + this.target.cU() / 2.0f - (0.5 + this.entityMyPet.de() + this.entityMyPet.cU() / 2.0f);
                final double distanceZ2 = this.target.di() - this.entityMyPet.di();
                final MyPetSmallFireball smallFireball = new MyPetSmallFireball(world, this.entityMyPet, distanceX2, distanceY2, distanceZ2);
                smallFireball.o(smallFireball.dc(), this.entityMyPet.de() + this.entityMyPet.cU() / 2.0f + 0.5, smallFireball.di());
                smallFireball.setDamage(damage);
                world.b((Entity)smallFireball);
                this.entityMyPet.makeSound("entity.ghast.shoot", 1.0f + this.entityMyPet.dL().nextFloat(), this.entityMyPet.dL().nextFloat() * 0.7f + 0.3f);
                break;
            }
            case WitherSkull: {
                final double distanceX2 = this.target.dc() - this.entityMyPet.dc();
                final double distanceY2 = minY + this.target.cU() / 2.0f - (0.5 + this.entityMyPet.de() + this.entityMyPet.cU() / 2.0f);
                final double distanceZ2 = this.target.di() - this.entityMyPet.di();
                final MyPetWitherSkull witherSkull = new MyPetWitherSkull(world, this.entityMyPet, distanceX2, distanceY2, distanceZ2);
                witherSkull.o(witherSkull.dc(), this.entityMyPet.de() + this.entityMyPet.cU() / 2.0f + 0.5, witherSkull.di());
                witherSkull.setDamage(damage);
                world.b((Entity)witherSkull);
                this.entityMyPet.makeSound("entity.wither.shoot", 1.0f + this.entityMyPet.dL().nextFloat(), this.entityMyPet.dL().nextFloat() * 0.7f + 0.3f);
                break;
            }
            case DragonFireball: {
                final double distanceX2 = this.target.dc() - this.entityMyPet.dc();
                final double distanceY2 = minY + this.target.cU() / 2.0f - (0.5 + this.entityMyPet.de() + this.entityMyPet.cU() / 2.0f);
                final double distanceZ2 = this.target.di() - this.entityMyPet.di();
                final MyPetDragonFireball dragonFireball = new MyPetDragonFireball(world, this.entityMyPet, distanceX2, distanceY2, distanceZ2);
                dragonFireball.o(dragonFireball.dc(), this.entityMyPet.de() + this.entityMyPet.cU() / 2.0f + 0.5, dragonFireball.di());
                dragonFireball.setDamage(damage);
                world.b((Entity)dragonFireball);
                this.entityMyPet.makeSound("entity.ender_dragon.shoot", 1.0f + this.entityMyPet.dL().nextFloat(), this.entityMyPet.dL().nextFloat() * 0.7f + 0.3f);
                break;
            }
            case Trident: {
                final MyPetTrident trident = new MyPetTrident(world, this.entityMyPet);
                trident.h((double)damage);
                trident.a(false);
                this.entityMyPet.makeSound("item.trident.throw", 1.0f, 1.0f / (this.entityMyPet.dL().nextFloat() * 0.4f + 0.8f));
                final double distanceX = target.dc() - this.entityMyPet.dc();
                final double distanceY = target.de() + target.cy() - 1.100000023841858 - trident.de();
                final double distanceZ = target.di() - this.entityMyPet.di();
                final double distance20percent = MathHelper.c((float)(distanceX * distanceX + distanceZ * distanceZ)) * 0.2f;
                trident.c(distanceX, distanceY + distance20percent, distanceZ, 1.6f, 1.0f);
                world.b((Entity)trident);
                break;
            }
            case EnderPearl: {
                final MyPetEnderPearl enderPearl = new MyPetEnderPearl(world, this.entityMyPet);
                enderPearl.setDamage(damage);
                this.entityMyPet.makeSound("entity.ender_pearl.throw", 1.0f, 1.0f / (this.entityMyPet.dL().nextFloat() * 0.4f + 0.8f));
                final double distanceX = target.dc() - this.entityMyPet.dc();
                final double distanceY = target.de() + target.cy() - 1.100000023841858 - enderPearl.de();
                final double distanceZ = target.di() - this.entityMyPet.di();
                final double distance20percent = MathHelper.c((float)(distanceX * distanceX + distanceZ * distanceZ)) * 0.2f;
                enderPearl.c(distanceX, distanceY + distance20percent, distanceZ, 1.6f, 1.0f);
                world.b((Entity)enderPearl);
                break;
            }
            case LlamaSpit: {
                final MyPetLlamaSpit llamaSpit = new MyPetLlamaSpit(world, this.entityMyPet);
                llamaSpit.setDamage(damage);
                this.entityMyPet.makeSound("entity.llama.spit", 1.0f, 1.0f / (this.entityMyPet.dL().nextFloat() * 0.4f + 0.8f));
                final double distanceX = target.dc() - this.entityMyPet.dc();
                final double distanceY = target.de() + target.cy() / 3.0f - llamaSpit.de();
                final double distanceZ = target.di() - this.entityMyPet.di();
                final double distance20percent = MathHelper.c((float)(distanceX * distanceX + distanceZ * distanceZ)) * 0.2;
                llamaSpit.c(distanceX, distanceY + distance20percent, distanceZ, 1.5f, 10.0f);
                world.b((Entity)llamaSpit);
                break;
            }
            default: {
                final EntityTippedArrow arrow = new MyPetArrow(world, this.entityMyPet);
                arrow.h((double)damage);
                arrow.a(false);
                this.entityMyPet.makeSound("entity.arrow.shoot", 1.0f, 1.0f / (this.entityMyPet.dL().nextFloat() * 0.4f + 0.8f));
                final double distanceX = target.dc() - this.entityMyPet.dc();
                final double distanceY = target.de() + target.cy() - 1.100000023841858 - arrow.de();
                final double distanceZ = target.di() - this.entityMyPet.di();
                final double distance20percent = MathHelper.c((float)(distanceX * distanceX + distanceZ * distanceZ)) * 0.2f;
                arrow.c(distanceX, distanceY + distance20percent, distanceZ, 1.6f, 1.0f);
                world.b((Entity)arrow);
                break;
            }
        }
    }
}

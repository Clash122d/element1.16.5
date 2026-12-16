// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_12_R1.entity.ai.attack;

import net.minecraft.server.v1_12_R1.EntityArrow;
import net.minecraft.server.v1_12_R1.World;
import de.Keyle.MyPet.compat.v1_12_R1.skill.skills.ranged.nms.MyPetArrow;
import de.Keyle.MyPet.compat.v1_12_R1.skill.skills.ranged.nms.MyPetLlamaSpit;
import de.Keyle.MyPet.compat.v1_12_R1.skill.skills.ranged.nms.MyPetEnderPearl;
import de.Keyle.MyPet.compat.v1_12_R1.skill.skills.ranged.nms.MyPetDragonFireball;
import de.Keyle.MyPet.compat.v1_12_R1.skill.skills.ranged.nms.MyPetWitherSkull;
import de.Keyle.MyPet.compat.v1_12_R1.skill.skills.ranged.nms.MyPetSmallFireball;
import de.Keyle.MyPet.compat.v1_12_R1.skill.skills.ranged.nms.MyPetLargeFireball;
import de.Keyle.MyPet.compat.v1_12_R1.skill.skills.ranged.nms.MyPetEgg;
import net.minecraft.server.v1_12_R1.MathHelper;
import de.Keyle.MyPet.compat.v1_12_R1.skill.skills.ranged.nms.MyPetSnowball;
import net.minecraft.server.v1_12_R1.Entity;
import net.minecraft.server.v1_12_R1.EntityPlayer;
import net.minecraft.server.v1_12_R1.EntityTameableAnimal;
import de.Keyle.MyPet.api.skill.skills.Behavior;
import de.Keyle.MyPet.api.skill.skills.Ranged;
import net.minecraft.server.v1_12_R1.EntityArmorStand;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftLivingEntity;
import net.minecraft.server.v1_12_R1.EntityLiving;
import de.Keyle.MyPet.compat.v1_12_R1.entity.EntityMyPet;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.ai.AIGoal;

@Compat("v1_12_R1")
public class RangedAttack implements AIGoal
{
    private MyPet myPet;
    private final EntityMyPet entityMyPet;
    private EntityLiving target;
    private int shootTimer;
    private float walkSpeedModifier;
    private int lastSeenTimer;
    private float range;
    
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
        if (meleeDamage > 0.0 && this.entityMyPet.e(target.locX, target.getBoundingBox().b, target.locZ) < 4.0) {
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
                if (target instanceof EntityTameableAnimal && ((EntityTameableAnimal)target).isTamed()) {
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
        if (meleeDamage > 0.0 && this.entityMyPet.e(this.target.locX, this.target.getBoundingBox().b, this.target.locZ) < 4.0) {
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
                if (this.target instanceof EntityTameableAnimal && ((EntityTameableAnimal)this.target).isTamed()) {
                    return true;
                }
                if (this.target instanceof EntityMyPet) {
                    return true;
                }
                if (this.target instanceof EntityPlayer) {
                    return true;
                }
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
        final double distanceToTarget = this.entityMyPet.e(this.target.locX, this.target.getBoundingBox().b, this.target.locZ);
        final boolean canSee = this.entityMyPet.getEntitySenses().a((Entity)this.target);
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
        this.entityMyPet.getControllerLook().a((Entity)this.target, 30.0f, 30.0f);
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
        final World world = target.world;
        switch (projectile) {
            case Snowball: {
                final MyPetSnowball snowball = new MyPetSnowball(world, this.entityMyPet);
                final double distanceX = target.locX - this.entityMyPet.locX;
                final double distanceY = target.locY + target.getHeadHeight() - 1.100000023841858 - snowball.locY;
                final double distanceZ = target.locZ - this.entityMyPet.locZ;
                final float distance20percent = MathHelper.sqrt(distanceX * distanceX + distanceZ * distanceZ) * 0.2f;
                snowball.setDamage(damage);
                snowball.shoot(distanceX, distanceY + distance20percent, distanceZ, 1.6f, 1.0f);
                this.entityMyPet.makeSound("entity.arrow.shoot", 0.5f, 0.4f / (this.entityMyPet.getRandom().nextFloat() * 0.4f + 0.8f));
                world.addEntity((Entity)snowball);
                break;
            }
            case Egg: {
                final MyPetEgg egg = new MyPetEgg(world, this.entityMyPet);
                final double distanceX = target.locX - this.entityMyPet.locX;
                final double distanceY = target.locY + target.getHeadHeight() - 1.100000023841858 - egg.locY;
                final double distanceZ = target.locZ - this.entityMyPet.locZ;
                final float distance20percent = MathHelper.sqrt(distanceX * distanceX + distanceZ * distanceZ) * 0.2f;
                egg.setDamage(damage);
                egg.shoot(distanceX, distanceY + distance20percent, distanceZ, 1.6f, 1.0f);
                this.entityMyPet.makeSound("entity.arrow.shoot", 0.5f, 0.4f / (this.entityMyPet.getRandom().nextFloat() * 0.4f + 0.8f));
                world.addEntity((Entity)egg);
                break;
            }
            case LargeFireball: {
                final double distanceX2 = this.target.locX - this.entityMyPet.locX;
                final double distanceY2 = this.target.getBoundingBox().b + this.target.length / 2.0f - (0.5 + this.entityMyPet.locY + this.entityMyPet.length / 2.0f);
                final double distanceZ2 = this.target.locZ - this.entityMyPet.locZ;
                final MyPetLargeFireball largeFireball = new MyPetLargeFireball(world, this.entityMyPet, distanceX2, distanceY2, distanceZ2);
                largeFireball.locY = this.entityMyPet.locY + this.entityMyPet.length / 2.0f + 0.5;
                largeFireball.setDamage(damage);
                world.addEntity((Entity)largeFireball);
                this.entityMyPet.makeSound("entity.ghast.shoot", 1.0f + this.entityMyPet.getRandom().nextFloat(), this.entityMyPet.getRandom().nextFloat() * 0.7f + 0.3f);
                break;
            }
            case SmallFireball: {
                final double distanceX2 = this.target.locX - this.entityMyPet.locX;
                final double distanceY2 = this.target.getBoundingBox().b + this.target.length / 2.0f - (0.5 + this.entityMyPet.locY + this.entityMyPet.length / 2.0f);
                final double distanceZ2 = this.target.locZ - this.entityMyPet.locZ;
                final MyPetSmallFireball smallFireball = new MyPetSmallFireball(world, this.entityMyPet, distanceX2, distanceY2, distanceZ2);
                smallFireball.locY = this.entityMyPet.locY + this.entityMyPet.length / 2.0f + 0.5;
                smallFireball.setDamage(damage);
                world.addEntity((Entity)smallFireball);
                this.entityMyPet.makeSound("entity.ghast.shoot", 1.0f + this.entityMyPet.getRandom().nextFloat(), this.entityMyPet.getRandom().nextFloat() * 0.7f + 0.3f);
                break;
            }
            case WitherSkull: {
                final double distanceX2 = this.target.locX - this.entityMyPet.locX;
                final double distanceY2 = this.target.getBoundingBox().b + this.target.length / 2.0f - (0.5 + this.entityMyPet.locY + this.entityMyPet.length / 2.0f);
                final double distanceZ2 = this.target.locZ - this.entityMyPet.locZ;
                final MyPetWitherSkull witherSkull = new MyPetWitherSkull(world, this.entityMyPet, distanceX2, distanceY2, distanceZ2);
                witherSkull.locY = this.entityMyPet.locY + this.entityMyPet.length / 2.0f + 0.5;
                witherSkull.setDamage(damage);
                world.addEntity((Entity)witherSkull);
                this.entityMyPet.makeSound("entity.wither.shoot", 1.0f + this.entityMyPet.getRandom().nextFloat(), this.entityMyPet.getRandom().nextFloat() * 0.7f + 0.3f);
                break;
            }
            case DragonFireball: {
                final double distanceX2 = this.target.locX - this.entityMyPet.locX;
                final double distanceY2 = this.target.getBoundingBox().b + this.target.length / 2.0f - (0.5 + this.entityMyPet.locY + this.entityMyPet.length / 2.0f);
                final double distanceZ2 = this.target.locZ - this.entityMyPet.locZ;
                final MyPetDragonFireball dragonFireball = new MyPetDragonFireball(world, this.entityMyPet, distanceX2, distanceY2, distanceZ2);
                dragonFireball.locY = this.entityMyPet.locY + this.entityMyPet.length / 2.0f + 0.5;
                dragonFireball.setDamage(damage);
                world.addEntity((Entity)dragonFireball);
                this.entityMyPet.makeSound("entity.enderdragon.shoot", 1.0f + this.entityMyPet.getRandom().nextFloat(), this.entityMyPet.getRandom().nextFloat() * 0.7f + 0.3f);
                break;
            }
            case EnderPearl: {
                final MyPetEnderPearl enderPearl = new MyPetEnderPearl(world, this.entityMyPet);
                enderPearl.setDamage(damage);
                this.entityMyPet.makeSound("entity.enderpearl.throw", 1.0f, 1.0f / (this.entityMyPet.getRandom().nextFloat() * 0.4f + 0.8f));
                final double distanceX = target.locX - this.entityMyPet.locX;
                final double distanceY = target.locY + target.getHeadHeight() - 1.100000023841858 - enderPearl.locY;
                final double distanceZ = target.locZ - this.entityMyPet.locZ;
                final float distance20percent = MathHelper.sqrt(distanceX * distanceX + distanceZ * distanceZ) * 0.2f;
                enderPearl.shoot(distanceX, distanceY + distance20percent, distanceZ, 1.6f, 1.0f);
                world.addEntity((Entity)enderPearl);
                break;
            }
            case LlamaSpit: {
                final MyPetLlamaSpit llamaSpit = new MyPetLlamaSpit(world, this.entityMyPet);
                llamaSpit.setDamage(damage);
                this.entityMyPet.makeSound("entity.llama.spit", 1.0f, 1.0f / (this.entityMyPet.getRandom().nextFloat() * 0.4f + 0.8f));
                final double distanceX = target.locX - this.entityMyPet.locX;
                final double distanceY = target.locY + target.getHeadHeight() / 3.0f - llamaSpit.locY;
                final double distanceZ = target.locZ - this.entityMyPet.locZ;
                final double distance20percent2 = MathHelper.sqrt(distanceX * distanceX + distanceZ * distanceZ) * 0.2;
                llamaSpit.shoot(distanceX, distanceY + distance20percent2, distanceZ, 1.5f, 10.0f);
                world.addEntity((Entity)llamaSpit);
                break;
            }
            default: {
                final EntityArrow arrow = (EntityArrow)new MyPetArrow(world, this.entityMyPet);
                arrow.c((double)damage);
                arrow.setCritical(false);
                this.entityMyPet.makeSound("entity.arrow.shoot", 1.0f, 1.0f / (this.entityMyPet.getRandom().nextFloat() * 0.4f + 0.8f));
                final double distanceX = target.locX - this.entityMyPet.locX;
                final double distanceY = target.locY + target.getHeadHeight() - 1.100000023841858 - arrow.locY;
                final double distanceZ = target.locZ - this.entityMyPet.locZ;
                final float distance20percent = MathHelper.sqrt(distanceX * distanceX + distanceZ * distanceZ) * 0.2f;
                arrow.shoot(distanceX, distanceY + distance20percent, distanceZ, 1.6f, 1.0f);
                world.addEntity((Entity)arrow);
                break;
            }
        }
    }
}

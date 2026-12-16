// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_17_R1.skill.skills.ranged.nms;

import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;
import org.bukkit.craftbukkit.v1_17_R1.entity.CraftEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.EntityFireballFireball;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.phys.MovingObjectPositionEntity;
import net.minecraft.world.phys.MovingObjectPosition;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.MathHelper;
import net.minecraft.world.entity.EntityLiving;
import de.Keyle.MyPet.compat.v1_17_R1.entity.EntityMyPet;
import net.minecraft.world.level.World;
import de.Keyle.MyPet.compat.v1_17_R1.skill.skills.ranged.bukkit.CraftMyPetLargeFireball;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.skill.ranged.EntityMyPetProjectile;
import net.minecraft.world.entity.projectile.EntityLargeFireball;

@Compat("v1_17_R1")
public class MyPetLargeFireball extends EntityLargeFireball implements EntityMyPetProjectile
{
    protected float damage;
    protected int deathCounter;
    protected CraftMyPetLargeFireball bukkitEntity;
    
    public MyPetLargeFireball(final World world, final EntityMyPet entityliving, final double d0, final double d1, final double d2) {
        super(world, (EntityLiving)entityliving, d0, d1, d2, 1);
        this.damage = 0.0f;
        this.deathCounter = 100;
        this.bukkitEntity = null;
    }
    
    public EntityMyPet getShooter() {
        return (EntityMyPet)super.getShooter();
    }
    
    public void setDamage(final float damage) {
        this.damage = damage;
    }
    
    public void setDirection(double d0, double d1, double d2) {
        d0 += this.Q.nextGaussian() * 0.2;
        d1 += this.Q.nextGaussian() * 0.2;
        d2 += this.Q.nextGaussian() * 0.2;
        final double d3 = MathHelper.c((float)(d0 * d0 + d1 * d1 + d2 * d2));
        this.b = d0 / d3 * 0.1;
        this.c = d1 / d3 * 0.1;
        this.d = d2 / d3 * 0.1;
    }
    
    public CraftMyPetLargeFireball getBukkitEntity() {
        if (this.bukkitEntity == null) {
            this.bukkitEntity = new CraftMyPetLargeFireball(this.t.getCraftServer(), this);
        }
        return this.bukkitEntity;
    }
    
    public void saveData(final NBTTagCompound nbtTagCompound) {
    }
    
    public void loadData(final NBTTagCompound nbtTagCompound) {
    }
    
    protected void a(final MovingObjectPosition movingObjectPosition) {
        if (movingObjectPosition.getType() == MovingObjectPosition.EnumMovingObjectType.c) {
            final Entity entity = ((MovingObjectPositionEntity)movingObjectPosition).getEntity();
            if (entity instanceof EntityLiving) {
                entity.damageEntity(DamageSource.fireball((EntityFireballFireball)this, (Entity)this.getShooter()), this.damage);
            }
        }
        this.die();
    }
    
    public void tick() {
        try {
            super.tick();
            if (this.deathCounter-- <= 0) {
                this.die();
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public boolean damageEntity(final DamageSource damagesource, final float f) {
        return false;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_12_R1.skill.skills.ranged.nms;

import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;
import net.minecraft.server.v1_12_R1.Entity;
import net.minecraft.server.v1_12_R1.EntityFireball;
import net.minecraft.server.v1_12_R1.DamageSource;
import net.minecraft.server.v1_12_R1.MovingObjectPosition;
import net.minecraft.server.v1_12_R1.NBTTagCompound;
import de.Keyle.MyPet.compat.v1_12_R1.skill.skills.ranged.bukkit.CraftMyPetLargeFireball;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftEntity;
import net.minecraft.server.v1_12_R1.MathHelper;
import net.minecraft.server.v1_12_R1.EntityLiving;
import de.Keyle.MyPet.compat.v1_12_R1.entity.EntityMyPet;
import net.minecraft.server.v1_12_R1.World;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.skill.ranged.EntityMyPetProjectile;
import net.minecraft.server.v1_12_R1.EntityLargeFireball;

@Compat("v1_12_R1")
public class MyPetLargeFireball extends EntityLargeFireball implements EntityMyPetProjectile
{
    protected float damage;
    protected int deathCounter;
    
    public MyPetLargeFireball(final World world, final EntityMyPet entityliving, final double d0, final double d1, final double d2) {
        super(world, (EntityLiving)entityliving, d0, d1, d2);
        this.damage = 0.0f;
        this.deathCounter = 100;
    }
    
    public EntityMyPet getShooter() {
        return (EntityMyPet)this.shooter;
    }
    
    public void setDamage(final float damage) {
        this.damage = damage;
    }
    
    public void setDirection(double d0, double d1, double d2) {
        d0 += this.random.nextGaussian() * 0.2;
        d1 += this.random.nextGaussian() * 0.2;
        d2 += this.random.nextGaussian() * 0.2;
        final double d3 = MathHelper.sqrt(d0 * d0 + d1 * d1 + d2 * d2);
        this.dirX = d0 / d3 * 0.1;
        this.dirY = d1 / d3 * 0.1;
        this.dirZ = d2 / d3 * 0.1;
    }
    
    public CraftEntity getBukkitEntity() {
        if (this.bukkitEntity == null) {
            this.bukkitEntity = (CraftEntity)new CraftMyPetLargeFireball(this.world.getServer(), this);
        }
        return this.bukkitEntity;
    }
    
    public void a(final NBTTagCompound nbtTagCompound) {
    }
    
    public void b(final NBTTagCompound nbtTagCompound) {
    }
    
    protected void a(final MovingObjectPosition movingObjectPosition) {
        if (movingObjectPosition.entity != null && movingObjectPosition.entity instanceof EntityLiving) {
            movingObjectPosition.entity.damageEntity(DamageSource.fireball((EntityFireball)this, (Entity)this.shooter), this.damage);
        }
        this.die();
    }
    
    public void B_() {
        try {
            super.B_();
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

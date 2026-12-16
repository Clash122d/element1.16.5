// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_12_R1.skill.skills.ranged.nms;

import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;
import net.minecraft.server.v1_12_R1.EnumParticle;
import net.minecraft.server.v1_12_R1.Entity;
import net.minecraft.server.v1_12_R1.DamageSource;
import net.minecraft.server.v1_12_R1.MovingObjectPosition;
import net.minecraft.server.v1_12_R1.NBTTagCompound;
import de.Keyle.MyPet.compat.v1_12_R1.skill.skills.ranged.bukkit.CraftMyPetSnowball;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftEntity;
import net.minecraft.server.v1_12_R1.EntityLiving;
import de.Keyle.MyPet.compat.v1_12_R1.entity.EntityMyPet;
import net.minecraft.server.v1_12_R1.World;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.skill.ranged.EntityMyPetProjectile;
import net.minecraft.server.v1_12_R1.EntitySnowball;

@Compat("v1_12_R1")
public class MyPetSnowball extends EntitySnowball implements EntityMyPetProjectile
{
    protected float damage;
    
    public MyPetSnowball(final World world, final EntityMyPet entityLiving) {
        super(world, (EntityLiving)entityLiving);
        this.damage = 0.0f;
    }
    
    public EntityMyPet getShooter() {
        return (EntityMyPet)this.shooter;
    }
    
    public void setDamage(final float damage) {
        this.damage = damage;
    }
    
    public CraftEntity getBukkitEntity() {
        if (this.bukkitEntity == null) {
            this.bukkitEntity = (CraftEntity)new CraftMyPetSnowball(this.world.getServer(), this);
        }
        return this.bukkitEntity;
    }
    
    public void a(final NBTTagCompound nbtTagCompound) {
    }
    
    public void b(final NBTTagCompound nbtTagCompound) {
    }
    
    protected void a(final MovingObjectPosition movingObjectPosition) {
        if (movingObjectPosition.entity != null && movingObjectPosition.entity instanceof EntityLiving) {
            movingObjectPosition.entity.damageEntity(DamageSource.projectile((Entity)this, (Entity)this.getShooter()), this.damage);
        }
        for (int i = 0; i < 8; ++i) {
            this.world.addParticle(EnumParticle.SNOWBALL, this.locX, this.locY, this.locZ, 0.0, 0.0, 0.0, new int[0]);
        }
        this.die();
    }
    
    public boolean damageEntity(final DamageSource damagesource, final float f) {
        return false;
    }
}

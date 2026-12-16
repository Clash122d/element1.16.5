// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_16_R3.skill.skills.ranged.nms;

import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftEntity;
import net.minecraft.server.v1_16_R3.ParticleParam;
import net.minecraft.server.v1_16_R3.Particles;
import net.minecraft.server.v1_16_R3.Entity;
import net.minecraft.server.v1_16_R3.DamageSource;
import net.minecraft.server.v1_16_R3.MovingObjectPositionEntity;
import net.minecraft.server.v1_16_R3.MovingObjectPosition;
import net.minecraft.server.v1_16_R3.NBTTagCompound;
import net.minecraft.server.v1_16_R3.EntityLiving;
import de.Keyle.MyPet.compat.v1_16_R3.entity.EntityMyPet;
import net.minecraft.server.v1_16_R3.World;
import de.Keyle.MyPet.compat.v1_16_R3.skill.skills.ranged.bukkit.CraftMyPetEnderPearl;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.skill.ranged.EntityMyPetProjectile;
import net.minecraft.server.v1_16_R3.EntityEnderPearl;

@Compat("v1_16_R3")
public class MyPetEnderPearl extends EntityEnderPearl implements EntityMyPetProjectile
{
    protected float damage;
    protected CraftMyPetEnderPearl bukkitEntity;
    
    public MyPetEnderPearl(final World world, final EntityMyPet entityLiving) {
        super(world, (EntityLiving)entityLiving);
        this.damage = 0.0f;
        this.bukkitEntity = null;
    }
    
    public EntityMyPet getShooter() {
        return (EntityMyPet)super.getShooter();
    }
    
    public void setDamage(final float damage) {
        this.damage = damage;
    }
    
    public CraftMyPetEnderPearl getBukkitEntity() {
        if (this.bukkitEntity == null) {
            this.bukkitEntity = new CraftMyPetEnderPearl(this.world.getServer(), this);
        }
        return this.bukkitEntity;
    }
    
    public void saveData(final NBTTagCompound nbtTagCompound) {
    }
    
    public void loadData(final NBTTagCompound nbtTagCompound) {
    }
    
    protected void a(final MovingObjectPosition movingObjectPosition) {
        if (movingObjectPosition.getType() == MovingObjectPosition.EnumMovingObjectType.ENTITY) {
            final Entity entity = ((MovingObjectPositionEntity)movingObjectPosition).getEntity();
            if (entity instanceof EntityLiving) {
                entity.damageEntity(DamageSource.projectile((Entity)this, (Entity)this.getShooter()), this.damage);
            }
        }
        for (int i = 0; i < 32; ++i) {
            this.world.addParticle((ParticleParam)Particles.PORTAL, this.locX(), this.locY() + this.random.nextDouble() * 2.0, this.locZ(), this.random.nextGaussian(), 0.0, this.random.nextGaussian());
        }
        this.die();
    }
    
    public boolean damageEntity(final DamageSource damagesource, final float f) {
        return false;
    }
}

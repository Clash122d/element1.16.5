// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R1.skill.skills.ranged.nms;

import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;
import org.bukkit.craftbukkit.v1_21_R1.entity.CraftEntity;
import net.minecraft.world.damagesource.DamageSource;
import java.lang.reflect.Field;
import net.minecraft.core.particles.ParticleParam;
import de.Keyle.MyPet.api.util.ReflectionUtil;
import net.minecraft.core.particles.Particles;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.MovingObjectPositionEntity;
import net.minecraft.world.phys.MovingObjectPosition;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.entity.EntityLiving;
import de.Keyle.MyPet.compat.v1_21_R1.entity.EntityMyPet;
import net.minecraft.world.level.World;
import de.Keyle.MyPet.compat.v1_21_R1.skill.skills.ranged.bukkit.CraftMyPetSnowball;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.skill.ranged.EntityMyPetProjectile;
import net.minecraft.world.entity.projectile.EntitySnowball;

@Compat("v1_21_R1")
public class MyPetSnowball extends EntitySnowball implements EntityMyPetProjectile
{
    protected float damage;
    protected CraftMyPetSnowball bukkitEntity;
    
    public MyPetSnowball(final World world, final EntityMyPet entityLiving) {
        super(world, (EntityLiving)entityLiving);
        this.damage = 0.0f;
        this.bukkitEntity = null;
    }
    
    public EntityMyPet getShooter() {
        return (EntityMyPet)super.s();
    }
    
    public void setDamage(final float damage) {
        this.damage = damage;
    }
    
    public CraftMyPetSnowball getBukkitEntity() {
        if (this.bukkitEntity == null) {
            this.bukkitEntity = new CraftMyPetSnowball(this.dO().getCraftServer(), this);
        }
        return this.bukkitEntity;
    }
    
    public void b(final NBTTagCompound nbtTagCompound) {
    }
    
    public void a(final NBTTagCompound nbtTagCompound) {
    }
    
    protected void a(final MovingObjectPosition movingObjectPosition) {
        if (movingObjectPosition.c() == MovingObjectPosition.EnumMovingObjectType.c) {
            final Entity entity = ((MovingObjectPositionEntity)movingObjectPosition).a();
            if (entity instanceof EntityLiving) {
                entity.a(this.dP().b((Entity)this, (Entity)this.getShooter()), this.damage);
            }
        }
        for (int i = 0; i < 8; ++i) {
            final Field snowballParticleField = ReflectionUtil.getField(Particles.class, "W");
            final ParticleParam snowballParticle = (ParticleParam)ReflectionUtil.getFieldValue(snowballParticleField, null);
            this.dO().a(snowballParticle, this.dt(), this.dv(), this.dz(), 0.0, 0.0, 0.0);
        }
        this.aq();
    }
    
    public boolean a(final DamageSource damagesource, final float f) {
        return false;
    }
}

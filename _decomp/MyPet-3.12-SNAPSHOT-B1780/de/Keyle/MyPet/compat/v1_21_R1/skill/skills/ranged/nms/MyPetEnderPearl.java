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
import de.Keyle.MyPet.compat.v1_21_R1.skill.skills.ranged.bukkit.CraftMyPetEnderPearl;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.skill.ranged.EntityMyPetProjectile;
import net.minecraft.world.entity.projectile.EntityEnderPearl;

@Compat("v1_21_R1")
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
        return (EntityMyPet)super.s();
    }
    
    public void setDamage(final float damage) {
        this.damage = damage;
    }
    
    public CraftMyPetEnderPearl getBukkitEntity() {
        if (this.bukkitEntity == null) {
            this.bukkitEntity = new CraftMyPetEnderPearl(this.dO().getCraftServer(), this);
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
        for (int i = 0; i < 32; ++i) {
            final Field portalParticleField = ReflectionUtil.getField(Particles.class, "ac");
            final ParticleParam portalParticle = (ParticleParam)ReflectionUtil.getFieldValue(portalParticleField, null);
            this.dO().a(portalParticle, this.dt(), this.dv() + this.ah.j() * 2.0, this.dz(), this.ah.k(), 0.0, this.ah.k());
        }
        this.aq();
    }
    
    public boolean a(final DamageSource damagesource, final float f) {
        return false;
    }
}

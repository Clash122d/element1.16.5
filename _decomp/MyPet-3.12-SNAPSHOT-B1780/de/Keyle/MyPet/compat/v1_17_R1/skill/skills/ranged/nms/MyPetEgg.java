// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_17_R1.skill.skills.ranged.nms;

import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;
import org.bukkit.craftbukkit.v1_17_R1.entity.CraftEntity;
import net.minecraft.core.particles.ParticleParam;
import net.minecraft.core.particles.ParticleParamItem;
import net.minecraft.world.level.IMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.core.particles.Particles;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.phys.MovingObjectPositionEntity;
import net.minecraft.world.phys.MovingObjectPosition;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.entity.EntityLiving;
import de.Keyle.MyPet.compat.v1_17_R1.entity.EntityMyPet;
import net.minecraft.world.level.World;
import de.Keyle.MyPet.compat.v1_17_R1.skill.skills.ranged.bukkit.CraftMyPetEgg;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.skill.ranged.EntityMyPetProjectile;
import net.minecraft.world.entity.projectile.EntityEgg;

@Compat("v1_17_R1")
public class MyPetEgg extends EntityEgg implements EntityMyPetProjectile
{
    protected float damage;
    protected CraftMyPetEgg bukkitEntity;
    
    public MyPetEgg(final World world, final EntityMyPet entityLiving) {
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
    
    public CraftMyPetEgg getBukkitEntity() {
        if (this.bukkitEntity == null) {
            this.bukkitEntity = new CraftMyPetEgg(this.t.getCraftServer(), this);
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
                entity.damageEntity(DamageSource.projectile((Entity)this, (Entity)this.getShooter()), this.damage);
            }
        }
        for (int i = 0; i < 8; ++i) {
            this.t.addParticle((ParticleParam)new ParticleParamItem(Particles.K, new ItemStack((IMaterial)Items.nn)), this.locX(), this.locY(), this.locZ(), (this.Q.nextFloat() - 0.5) * 0.08, (this.Q.nextFloat() - 0.5) * 0.08, (this.Q.nextFloat() - 0.5) * 0.08);
        }
        this.die();
    }
    
    public boolean damageEntity(final DamageSource damagesource, final float f) {
        return false;
    }
}

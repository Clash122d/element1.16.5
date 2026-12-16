// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_17_R1.skill.skills.ranged.nms;

import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;
import org.bukkit.craftbukkit.v1_17_R1.entity.CraftEntity;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.phys.MovingObjectPositionEntity;
import net.minecraft.world.phys.MovingObjectPosition;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.MathHelper;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityTypes;
import de.Keyle.MyPet.compat.v1_17_R1.entity.EntityMyPet;
import net.minecraft.world.level.World;
import de.Keyle.MyPet.compat.v1_17_R1.skill.skills.ranged.bukkit.CraftMyPetLlamaSpit;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.skill.ranged.EntityMyPetProjectile;
import net.minecraft.world.entity.projectile.EntityLlamaSpit;

@Compat("v1_17_R1")
public class MyPetLlamaSpit extends EntityLlamaSpit implements EntityMyPetProjectile
{
    protected float damage;
    protected CraftMyPetLlamaSpit bukkitEntity;
    
    public MyPetLlamaSpit(final World world, final EntityMyPet entityMyPet) {
        super(EntityTypes.W, world);
        this.damage = 0.0f;
        this.bukkitEntity = null;
        this.setShooter((Entity)entityMyPet);
        this.setPosition(entityMyPet.locX() - (entityMyPet.getWidth() + 1.0f) * 0.5 * MathHelper.sin(0.5f * 0.017453292f), entityMyPet.locY() + entityMyPet.getHeadHeight() - 0.10000000149011612, entityMyPet.locZ() + (entityMyPet.getWidth() + 1.0f) * 0.5 * MathHelper.cos(0.5f * 0.017453292f));
    }
    
    public EntityMyPet getShooter() {
        return (EntityMyPet)super.getShooter();
    }
    
    public CraftMyPetLlamaSpit getBukkitEntity() {
        if (this.bukkitEntity == null) {
            this.bukkitEntity = new CraftMyPetLlamaSpit(this.t.getCraftServer(), this);
        }
        return this.bukkitEntity;
    }
    
    public void saveData(final NBTTagCompound nbtTagCompound) {
    }
    
    public void loadData(final NBTTagCompound nbtTagCompound) {
    }
    
    public boolean damageEntity(final DamageSource damagesource, final float f) {
        return false;
    }
    
    public void a(final MovingObjectPosition movingObjectPosition) {
        if (movingObjectPosition.getType() == MovingObjectPosition.EnumMovingObjectType.c) {
            final Entity entity = ((MovingObjectPositionEntity)movingObjectPosition).getEntity();
            if (entity instanceof EntityLiving) {
                entity.damageEntity(DamageSource.a((Entity)this, (EntityLiving)this.getShooter()), this.damage);
            }
        }
        this.die();
    }
    
    public void setDamage(final float damage) {
        this.damage = damage;
    }
    
    public float getDamage() {
        return this.damage;
    }
}

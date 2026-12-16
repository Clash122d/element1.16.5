// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_19_R1_2.skill.skills.ranged.nms;

import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;
import org.bukkit.craftbukkit.v1_19_R1.entity.CraftEntity;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.phys.MovingObjectPositionEntity;
import net.minecraft.world.phys.MovingObjectPosition;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.MathHelper;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityTypes;
import de.Keyle.MyPet.compat.v1_19_R1_2.entity.EntityMyPet;
import net.minecraft.world.level.World;
import de.Keyle.MyPet.compat.v1_19_R1_2.skill.skills.ranged.bukkit.CraftMyPetLlamaSpit;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.skill.ranged.EntityMyPetProjectile;
import net.minecraft.world.entity.projectile.EntityLlamaSpit;

@Compat("v1_19_R1_2")
public class MyPetLlamaSpit extends EntityLlamaSpit implements EntityMyPetProjectile
{
    protected float damage;
    protected CraftMyPetLlamaSpit bukkitEntity;
    
    public MyPetLlamaSpit(final World world, final EntityMyPet entityMyPet) {
        super(EntityTypes.Z, world);
        this.damage = 0.0f;
        this.bukkitEntity = null;
        this.b((Entity)entityMyPet);
        this.e(entityMyPet.df() - (entityMyPet.cW() + 1.0f) * 0.5 * MathHelper.a(0.5f * 0.017453292f), entityMyPet.dh() + entityMyPet.cA() - 0.10000000149011612, entityMyPet.dl() + (entityMyPet.cW() + 1.0f) * 0.5 * MathHelper.b(0.5f * 0.017453292f));
    }
    
    public EntityMyPet getShooter() {
        return (EntityMyPet)super.x();
    }
    
    public CraftMyPetLlamaSpit getBukkitEntity() {
        if (this.bukkitEntity == null) {
            this.bukkitEntity = new CraftMyPetLlamaSpit(this.s.getCraftServer(), this);
        }
        return this.bukkitEntity;
    }
    
    public void b(final NBTTagCompound nbtTagCompound) {
    }
    
    public void a(final NBTTagCompound nbtTagCompound) {
    }
    
    public boolean a(final DamageSource damagesource, final float f) {
        return false;
    }
    
    public void a(final MovingObjectPosition movingObjectPosition) {
        if (movingObjectPosition.c() == MovingObjectPosition.EnumMovingObjectType.c) {
            final Entity entity = ((MovingObjectPositionEntity)movingObjectPosition).a();
            if (entity instanceof EntityLiving) {
                entity.a(DamageSource.a((Entity)this, (EntityLiving)this.getShooter()), this.damage);
            }
        }
        this.ah();
    }
    
    public void setDamage(final float damage) {
        this.damage = damage;
    }
    
    public float getDamage() {
        return this.damage;
    }
}

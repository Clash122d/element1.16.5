// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R2.skill.skills.ranged.nms;

import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;
import org.bukkit.craftbukkit.v1_21_R2.entity.CraftEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.MovingObjectPositionEntity;
import net.minecraft.world.phys.MovingObjectPosition;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.phys.Vec3D;
import de.Keyle.MyPet.compat.v1_21_R2.entity.EntityMyPet;
import net.minecraft.world.level.World;
import de.Keyle.MyPet.compat.v1_21_R2.skill.skills.ranged.bukkit.CraftMyPetWitherSkull;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.skill.ranged.EntityMyPetProjectile;
import net.minecraft.world.entity.projectile.EntityWitherSkull;

@Compat("v1_21_R2")
public class MyPetWitherSkull extends EntityWitherSkull implements EntityMyPetProjectile
{
    protected float damage;
    protected int deathCounter;
    protected CraftMyPetWitherSkull bukkitEntity;
    
    public MyPetWitherSkull(final World world, final EntityMyPet entityliving, final double d0, final double d1, final double d2) {
        super(world, (EntityLiving)entityliving, new Vec3D(d0, d1, d2));
        this.damage = 0.0f;
        this.deathCounter = 100;
        this.bukkitEntity = null;
    }
    
    public EntityMyPet getShooter() {
        return (EntityMyPet)super.p();
    }
    
    public void setDamage(final float damage) {
        this.damage = damage;
    }
    
    public CraftMyPetWitherSkull getBukkitEntity() {
        if (this.bukkitEntity == null) {
            this.bukkitEntity = new CraftMyPetWitherSkull(this.dW().getCraftServer(), this);
        }
        return this.bukkitEntity;
    }
    
    public void b(final NBTTagCompound nbtTagCompound) {
    }
    
    public void a(final NBTTagCompound nbtTagCompound) {
    }
    
    protected void a(final MovingObjectPosition movingObjectPosition) {
        if (movingObjectPosition.d() == MovingObjectPosition.EnumMovingObjectType.c) {
            final Entity entity = ((MovingObjectPositionEntity)movingObjectPosition).a();
            if (entity instanceof EntityLiving) {
                entity.a(this.dW().getMinecraftWorld(), this.dX().b((Entity)this, (Entity)this.getShooter()), this.damage);
            }
        }
        this.at();
    }
    
    public void h() {
        try {
            super.h();
            if (this.deathCounter-- <= 0) {
                this.at();
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
}

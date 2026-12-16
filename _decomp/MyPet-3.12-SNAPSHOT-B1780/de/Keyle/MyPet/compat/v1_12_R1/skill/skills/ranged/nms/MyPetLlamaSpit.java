// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_12_R1.skill.skills.ranged.nms;

import net.minecraft.server.v1_12_R1.EntityLiving;
import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;
import net.minecraft.server.v1_12_R1.Entity;
import net.minecraft.server.v1_12_R1.MovingObjectPosition;
import net.minecraft.server.v1_12_R1.DamageSource;
import net.minecraft.server.v1_12_R1.NBTTagCompound;
import de.Keyle.MyPet.compat.v1_12_R1.skill.skills.ranged.bukkit.CraftMyPetLlamaSpit;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftEntity;
import net.minecraft.server.v1_12_R1.MathHelper;
import de.Keyle.MyPet.compat.v1_12_R1.entity.EntityMyPet;
import net.minecraft.server.v1_12_R1.World;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.skill.ranged.EntityMyPetProjectile;
import net.minecraft.server.v1_12_R1.EntityLlamaSpit;

@Compat("v1_12_R1")
public class MyPetLlamaSpit extends EntityLlamaSpit implements EntityMyPetProjectile
{
    protected float damage;
    
    public MyPetLlamaSpit(final World world, final EntityMyPet entityMyPet) {
        super(world);
        this.damage = 0.0f;
        this.shooter = (EntityLiving)entityMyPet;
        this.setPosition(entityMyPet.locX - (entityMyPet.width + 1.0f) * 0.5 * MathHelper.sin(entityMyPet.aN * 0.017453292f), entityMyPet.locY + entityMyPet.getHeadHeight() - 0.10000000149011612, entityMyPet.locZ + (entityMyPet.width + 1.0f) * 0.5 * MathHelper.cos(entityMyPet.aN * 0.017453292f));
        this.setSize(0.25f, 0.25f);
    }
    
    public EntityMyPet getShooter() {
        return (EntityMyPet)this.shooter;
    }
    
    public CraftEntity getBukkitEntity() {
        if (this.bukkitEntity == null) {
            this.bukkitEntity = (CraftEntity)new CraftMyPetLlamaSpit(this.world.getServer(), this);
        }
        return this.bukkitEntity;
    }
    
    public void a(final NBTTagCompound nbtTagCompound) {
    }
    
    public void b(final NBTTagCompound nbtTagCompound) {
    }
    
    public boolean damageEntity(final DamageSource damagesource, final float f) {
        return false;
    }
    
    public void a(final MovingObjectPosition movingobjectposition) {
        if (movingobjectposition.entity != null && this.shooter != null) {
            movingobjectposition.entity.damageEntity(DamageSource.a((Entity)this, this.shooter).b(), this.getDamage());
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

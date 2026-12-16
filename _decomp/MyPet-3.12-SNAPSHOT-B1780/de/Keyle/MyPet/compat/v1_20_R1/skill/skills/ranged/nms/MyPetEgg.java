// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R1.skill.skills.ranged.nms;

import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;
import org.bukkit.craftbukkit.v1_20_R1.entity.CraftEntity;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.core.particles.ParticleParam;
import net.minecraft.core.particles.ParticleParamItem;
import net.minecraft.world.level.IMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.core.particles.Particles;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.MovingObjectPositionEntity;
import net.minecraft.world.phys.MovingObjectPosition;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.entity.EntityLiving;
import de.Keyle.MyPet.compat.v1_20_R1.entity.EntityMyPet;
import net.minecraft.world.level.World;
import de.Keyle.MyPet.compat.v1_20_R1.skill.skills.ranged.bukkit.CraftMyPetEgg;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.skill.ranged.EntityMyPetProjectile;
import net.minecraft.world.entity.projectile.EntityEgg;

@Compat("v1_20_R1")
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
        return (EntityMyPet)super.v();
    }
    
    public void setDamage(final float damage) {
        this.damage = damage;
    }
    
    public CraftMyPetEgg getBukkitEntity() {
        if (this.bukkitEntity == null) {
            this.bukkitEntity = new CraftMyPetEgg(this.dI().getCraftServer(), this);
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
                entity.a(this.dJ().b((Entity)this, (Entity)this.getShooter()), this.damage);
            }
        }
        for (int i = 0; i < 8; ++i) {
            this.dI().a((ParticleParam)new ParticleParamItem(Particles.O, new ItemStack((IMaterial)Items.oN)), this.dn(), this.dp(), this.dt(), (this.af.i() - 0.5) * 0.08, (this.af.i() - 0.5) * 0.08, (this.af.i() - 0.5) * 0.08);
        }
        this.ai();
    }
    
    public boolean a(final DamageSource damagesource, final float f) {
        return false;
    }
}

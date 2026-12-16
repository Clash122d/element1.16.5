// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R2.skill.skills.ranged.nms;

import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;
import org.bukkit.craftbukkit.v1_21_R2.entity.CraftEntity;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.server.level.WorldServer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.level.IMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import de.Keyle.MyPet.compat.v1_21_R2.entity.EntityMyPet;
import net.minecraft.world.level.World;
import de.Keyle.MyPet.compat.v1_21_R2.skill.skills.ranged.bukkit.CraftMyPetTrident;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.skill.ranged.EntityMyPetProjectile;
import net.minecraft.world.entity.projectile.EntityThrownTrident;

@Compat("v1_21_R2")
public class MyPetTrident extends EntityThrownTrident implements EntityMyPetProjectile
{
    protected CraftMyPetTrident bukkitEntity;
    
    public MyPetTrident(final World world, final EntityMyPet entityMyPet) {
        super(world, (EntityLiving)entityMyPet, new ItemStack((IMaterial)Items.wI));
        this.bukkitEntity = null;
    }
    
    public EntityMyPet getShooter() {
        return (EntityMyPet)super.p();
    }
    
    public CraftMyPetTrident getBukkitEntity() {
        if (this.bukkitEntity == null) {
            this.bukkitEntity = new CraftMyPetTrident(this.dW().getCraftServer(), this);
        }
        return this.bukkitEntity;
    }
    
    public void b(final NBTTagCompound nbtTagCompound) {
    }
    
    public void a(final NBTTagCompound nbtTagCompound) {
    }
    
    public void h() {
        try {
            super.h();
            if (this.l()) {
                this.at();
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public boolean a(final WorldServer level, final DamageSource damagesource, final float f) {
        return false;
    }
}

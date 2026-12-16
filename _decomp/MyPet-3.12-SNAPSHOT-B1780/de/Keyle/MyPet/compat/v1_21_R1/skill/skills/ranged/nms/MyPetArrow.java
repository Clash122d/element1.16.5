// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R1.skill.skills.ranged.nms;

import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;
import org.bukkit.craftbukkit.v1_21_R1.entity.CraftEntity;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.level.IMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import de.Keyle.MyPet.compat.v1_21_R1.entity.EntityMyPet;
import net.minecraft.world.level.World;
import de.Keyle.MyPet.compat.v1_21_R1.skill.skills.ranged.bukkit.CraftMyPetArrow;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.skill.ranged.EntityMyPetProjectile;
import net.minecraft.world.entity.projectile.EntityTippedArrow;

@Compat("v1_21_R1")
public class MyPetArrow extends EntityTippedArrow implements EntityMyPetProjectile
{
    protected CraftMyPetArrow bukkitEntity;
    
    public MyPetArrow(final World world, final EntityMyPet entityMyPet) {
        super(world, (EntityLiving)entityMyPet, new ItemStack((IMaterial)Items.ow), (ItemStack)null);
        this.bukkitEntity = null;
    }
    
    public EntityMyPet getShooter() {
        return (EntityMyPet)super.s();
    }
    
    public CraftMyPetArrow getBukkitEntity() {
        if (this.bukkitEntity == null) {
            this.bukkitEntity = new CraftMyPetArrow(this.dO().getCraftServer(), this);
        }
        return this.bukkitEntity;
    }
    
    public void b(final NBTTagCompound nbttagcompound) {
    }
    
    protected ItemStack w() {
        return new ItemStack((IMaterial)Items.ow);
    }
    
    public void a(final NBTTagCompound nbttagcompound) {
    }
    
    public void l() {
        try {
            super.l();
            if (this.b) {
                this.aq();
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public boolean a(final DamageSource damagesource, final float f) {
        return false;
    }
}

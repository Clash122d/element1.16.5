// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_16_R3.skill.skills.ranged.nms;

import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftEntity;
import net.minecraft.server.v1_16_R3.Entity;
import net.minecraft.server.v1_16_R3.DamageSource;
import net.minecraft.server.v1_16_R3.IMaterial;
import net.minecraft.server.v1_16_R3.Items;
import net.minecraft.server.v1_16_R3.ItemStack;
import net.minecraft.server.v1_16_R3.NBTTagCompound;
import net.minecraft.server.v1_16_R3.EntityArrow;
import net.minecraft.server.v1_16_R3.EntityLiving;
import de.Keyle.MyPet.compat.v1_16_R3.entity.EntityMyPet;
import net.minecraft.server.v1_16_R3.World;
import de.Keyle.MyPet.compat.v1_16_R3.skill.skills.ranged.bukkit.CraftMyPetArrow;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.skill.ranged.EntityMyPetProjectile;
import net.minecraft.server.v1_16_R3.EntityTippedArrow;

@Compat("v1_16_R3")
public class MyPetArrow extends EntityTippedArrow implements EntityMyPetProjectile
{
    protected CraftMyPetArrow bukkitEntity;
    
    public MyPetArrow(final World world, final EntityMyPet entityMyPet) {
        super(world, (EntityLiving)entityMyPet);
        this.bukkitEntity = null;
    }
    
    public EntityMyPet getShooter() {
        return (EntityMyPet)super.getShooter();
    }
    
    public CraftMyPetArrow getBukkitEntity() {
        if (this.bukkitEntity == null) {
            this.bukkitEntity = new CraftMyPetArrow(this.world.getServer(), (EntityArrow)this);
        }
        return this.bukkitEntity;
    }
    
    public void saveData(final NBTTagCompound nbttagcompound) {
    }
    
    protected ItemStack getItemStack() {
        return new ItemStack((IMaterial)Items.ARROW);
    }
    
    public void loadData(final NBTTagCompound nbttagcompound) {
    }
    
    public void tick() {
        try {
            super.tick();
            if (this.inGround) {
                this.die();
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public boolean damageEntity(final DamageSource damagesource, final float f) {
        return false;
    }
}

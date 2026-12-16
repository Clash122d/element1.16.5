// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_12_R1.skill.skills.ranged.nms;

import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;
import net.minecraft.server.v1_12_R1.DamageSource;
import net.minecraft.server.v1_12_R1.Items;
import net.minecraft.server.v1_12_R1.ItemStack;
import net.minecraft.server.v1_12_R1.NBTTagCompound;
import net.minecraft.server.v1_12_R1.EntityArrow;
import de.Keyle.MyPet.compat.v1_12_R1.skill.skills.ranged.bukkit.CraftMyPetArrow;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftEntity;
import net.minecraft.server.v1_12_R1.EntityLiving;
import de.Keyle.MyPet.compat.v1_12_R1.entity.EntityMyPet;
import net.minecraft.server.v1_12_R1.World;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.skill.ranged.EntityMyPetProjectile;
import net.minecraft.server.v1_12_R1.EntityTippedArrow;

@Compat("v1_12_R1")
public class MyPetArrow extends EntityTippedArrow implements EntityMyPetProjectile
{
    public MyPetArrow(final World world, final EntityMyPet entityMyPet) {
        super(world, (EntityLiving)entityMyPet);
    }
    
    public EntityMyPet getShooter() {
        return (EntityMyPet)this.shooter;
    }
    
    public CraftEntity getBukkitEntity() {
        if (this.bukkitEntity == null) {
            this.bukkitEntity = (CraftEntity)new CraftMyPetArrow(this.world.getServer(), (EntityArrow)this);
        }
        return this.bukkitEntity;
    }
    
    public void a(final NBTTagCompound nbtTagCompound) {
    }
    
    protected ItemStack j() {
        return new ItemStack(Items.ARROW);
    }
    
    public void b(final NBTTagCompound nbtTagCompound) {
    }
    
    public void B_() {
        try {
            super.B_();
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

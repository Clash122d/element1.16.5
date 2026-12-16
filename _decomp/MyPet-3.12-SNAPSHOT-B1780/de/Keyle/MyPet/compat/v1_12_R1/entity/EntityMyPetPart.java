// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_12_R1.entity;

import org.bukkit.craftbukkit.v1_12_R1.entity.CraftEntity;
import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;
import net.minecraft.server.v1_12_R1.DamageSource;
import net.minecraft.server.v1_12_R1.NBTTagCompound;
import de.Keyle.MyPet.api.entity.MyPetMinecraftPart;
import net.minecraft.server.v1_12_R1.Entity;

public class EntityMyPetPart extends Entity implements MyPetMinecraftPart
{
    public final EntityMyPet owner;
    
    public EntityMyPetPart(final EntityMyPet owner) {
        super(owner.world);
        this.owner = owner;
    }
    
    protected void i() {
    }
    
    protected void a(final NBTTagCompound var1) {
    }
    
    protected void b(final NBTTagCompound var1) {
    }
    
    public boolean isInteractable() {
        return true;
    }
    
    public boolean damageEntity(final DamageSource var1, final float var2) {
        return false;
    }
    
    public boolean s(final Entity var1) {
        return this == var1 || this.owner == var1;
    }
    
    public MyPetMinecraftEntity getPetOwner() {
        return this.owner;
    }
    
    public CraftEntity getBukkitEntity() {
        if (this.bukkitEntity == null) {
            this.bukkitEntity = new CraftMyPetPart(this.world.getServer(), this);
        }
        return this.bukkitEntity;
    }
}

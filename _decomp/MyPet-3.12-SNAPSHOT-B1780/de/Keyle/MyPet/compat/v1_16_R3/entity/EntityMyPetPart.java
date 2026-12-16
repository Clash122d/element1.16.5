// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_16_R3.entity;

import org.bukkit.craftbukkit.v1_16_R3.entity.CraftEntity;
import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;
import net.minecraft.server.v1_16_R3.EntityPose;
import net.minecraft.server.v1_16_R3.Packet;
import net.minecraft.server.v1_16_R3.DamageSource;
import net.minecraft.server.v1_16_R3.NBTTagCompound;
import de.Keyle.MyPet.api.util.ReflectionUtil;
import net.minecraft.server.v1_16_R3.EntityTypes;
import net.minecraft.server.v1_16_R3.EntitySize;
import de.Keyle.MyPet.api.entity.MyPetMinecraftPart;
import net.minecraft.server.v1_16_R3.Entity;

public class EntityMyPetPart extends Entity implements MyPetMinecraftPart
{
    public final EntityMyPet owner;
    private final EntitySize size;
    private final String part;
    protected CraftMyPetPart bukkitEntity;
    
    public EntityMyPetPart(final EntityMyPet owner, final String part, final float width, final float height) {
        super(EntityTypes.ENDER_DRAGON, owner.world);
        this.bukkitEntity = null;
        ReflectionUtil.setFieldValue("bukkitEntity", this, new CraftMyPetPart(this.world.getServer(), this));
        this.owner = owner;
        this.part = part;
        this.size = EntitySize.b(width, height);
    }
    
    protected void initDatawatcher() {
    }
    
    public boolean isInteractable() {
        return true;
    }
    
    protected void loadData(final NBTTagCompound nbtTagCompound) {
    }
    
    protected void saveData(final NBTTagCompound nbtTagCompound) {
    }
    
    public boolean damageEntity(final DamageSource var1, final float var2) {
        return false;
    }
    
    public boolean s(final Entity var1) {
        return this == var1 || this.owner == var1;
    }
    
    public Packet<?> P() {
        throw new UnsupportedOperationException();
    }
    
    public EntitySize a(final EntityPose entitypose) {
        return this.size;
    }
    
    public MyPetMinecraftEntity getPetOwner() {
        return this.owner;
    }
    
    public CraftMyPetPart getBukkitEntity() {
        if (this.bukkitEntity == null) {
            this.bukkitEntity = new CraftMyPetPart(this.world.getServer(), this);
        }
        return this.bukkitEntity;
    }
}

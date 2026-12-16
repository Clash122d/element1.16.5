// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_19_R1_2.entity;

import org.bukkit.craftbukkit.v1_19_R1.entity.CraftEntity;
import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;
import net.minecraft.world.entity.EntityPose;
import net.minecraft.network.protocol.Packet;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.nbt.NBTTagCompound;
import de.Keyle.MyPet.api.util.ReflectionUtil;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EntitySize;
import de.Keyle.MyPet.api.entity.MyPetMinecraftPart;
import net.minecraft.world.entity.Entity;

public class EntityMyPetPart extends Entity implements MyPetMinecraftPart
{
    public final EntityMyPet owner;
    private final EntitySize size;
    private final String part;
    protected CraftMyPetPart bukkitEntity;
    
    public EntityMyPetPart(final EntityMyPet owner, final String part, final float width, final float height) {
        super(EntityTypes.x, owner.s);
        this.bukkitEntity = null;
        ReflectionUtil.setFieldValue("bukkitEntity", this, new CraftMyPetPart(this.s.getCraftServer(), this));
        this.owner = owner;
        this.part = part;
        this.size = EntitySize.b(width, height);
    }
    
    protected void a_() {
    }
    
    public boolean bk() {
        return true;
    }
    
    public void a(final NBTTagCompound nbtTagCompound) {
    }
    
    public void b(final NBTTagCompound nbtTagCompound) {
    }
    
    public boolean a(final DamageSource var1, final float var2) {
        return false;
    }
    
    public boolean q(final Entity var1) {
        return this == var1 || this.owner == var1;
    }
    
    public Packet<?> S() {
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
            this.bukkitEntity = new CraftMyPetPart(this.s.getCraftServer(), this);
        }
        return this.bukkitEntity;
    }
}

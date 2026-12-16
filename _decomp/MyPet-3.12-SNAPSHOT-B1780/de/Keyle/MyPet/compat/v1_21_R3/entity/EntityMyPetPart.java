// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R3.entity;

import org.bukkit.craftbukkit.v1_21_R3.entity.CraftEntity;
import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;
import net.minecraft.world.entity.EntityPose;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.server.level.WorldServer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.syncher.DataWatcher;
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
        super(EntityTypes.P, owner.dV());
        this.bukkitEntity = null;
        ReflectionUtil.setFieldValue("bukkitEntity", this, new CraftMyPetPart(this.dV().getCraftServer(), this));
        this.owner = owner;
        this.part = part;
        this.size = EntitySize.b(width, height);
    }
    
    protected void a(final DataWatcher.a builder) {
    }
    
    public boolean bH() {
        return true;
    }
    
    public void a(final NBTTagCompound nbtTagCompound) {
    }
    
    public void b(final NBTTagCompound nbtTagCompound) {
    }
    
    public boolean a(final WorldServer var0, final DamageSource var1, final float var2) {
        return false;
    }
    
    public boolean u(final Entity var1) {
        return this == var1 || this.owner == var1;
    }
    
    public EntitySize a(final EntityPose entitypose) {
        return this.size;
    }
    
    public MyPetMinecraftEntity getPetOwner() {
        return this.owner;
    }
    
    public CraftMyPetPart getBukkitEntity() {
        if (this.bukkitEntity == null) {
            this.bukkitEntity = new CraftMyPetPart(this.dV().getCraftServer(), this);
        }
        return this.bukkitEntity;
    }
}

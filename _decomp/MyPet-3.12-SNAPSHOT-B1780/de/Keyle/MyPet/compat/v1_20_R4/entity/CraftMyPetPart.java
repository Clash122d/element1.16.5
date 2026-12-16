// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R4.entity;

import de.Keyle.MyPet.api.entity.MyPetMinecraftPart;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.SpawnCategory;
import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import net.minecraft.world.entity.Entity;
import org.bukkit.craftbukkit.v1_20_R4.CraftServer;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.MyPetBukkitPart;
import org.bukkit.craftbukkit.v1_20_R4.entity.CraftEntity;

@Compat("v1_20_R4")
public class CraftMyPetPart extends CraftEntity implements MyPetBukkitPart
{
    protected EntityMyPetPart petEntity;
    
    public CraftMyPetPart(final CraftServer server, final EntityMyPetPart entityMyPet) {
        super(server, (Entity)entityMyPet);
        this.petEntity = entityMyPet;
    }
    
    public MyPetBukkitEntity getPetOwner() {
        return this.petEntity.getPetOwner().getBukkitEntity();
    }
    
    public EntityMyPetPart getHandle() {
        return this.petEntity;
    }
    
    public String toString() {
        return "CraftMyPetPart{Owner=" + String.valueOf(this.getPetOwner());
    }
    
    public boolean isInWater() {
        return this.getHandle().be();
    }
    
    public boolean isPersistent() {
        return false;
    }
    
    public void setPersistent(final boolean b) {
    }
    
    @NotNull
    public SpawnCategory getSpawnCategory() {
        return SpawnCategory.MISC;
    }
    
    public void setVisibleByDefault(final boolean b) {
    }
    
    public boolean isVisibleByDefault() {
        return true;
    }
}

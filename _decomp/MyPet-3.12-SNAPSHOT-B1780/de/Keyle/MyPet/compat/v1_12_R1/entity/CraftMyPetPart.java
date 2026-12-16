// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_12_R1.entity;

import de.Keyle.MyPet.api.entity.MyPetMinecraftPart;
import org.bukkit.entity.EntityType;
import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import net.minecraft.server.v1_12_R1.Entity;
import org.bukkit.craftbukkit.v1_12_R1.CraftServer;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.MyPetBukkitPart;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftEntity;

@Compat("v1_12_R1")
public class CraftMyPetPart extends CraftEntity implements MyPetBukkitPart
{
    protected MyPetPlayer petOwner;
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
        return "CraftMyPetPart{Owner=" + this.getPetOwner() + "}";
    }
    
    public EntityType getType() {
        return EntityType.UNKNOWN;
    }
}

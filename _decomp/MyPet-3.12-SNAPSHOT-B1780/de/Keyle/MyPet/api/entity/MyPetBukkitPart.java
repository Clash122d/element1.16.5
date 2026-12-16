// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity;

import org.bukkit.entity.Entity;

public interface MyPetBukkitPart extends Entity
{
    MyPetBukkitEntity getPetOwner();
    
    MyPetMinecraftPart getHandle();
}

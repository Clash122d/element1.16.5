// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity;

import org.bukkit.World;

public abstract class EntityRegistry
{
    public abstract MyPetMinecraftEntity createMinecraftEntity(final MyPet p0, final World p1);
    
    public abstract boolean spawnMinecraftEntity(final MyPetMinecraftEntity p0, final World p1);
    
    public abstract void registerEntityTypes();
    
    public abstract void unregisterEntityTypes();
}

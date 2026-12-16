// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity.skill.ranged;

import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import org.bukkit.entity.Projectile;

public interface CraftMyPetProjectile extends Projectile
{
    EntityMyPetProjectile getMyPetProjectile();
    
    MyPetBukkitEntity getShootingMyPet();
}

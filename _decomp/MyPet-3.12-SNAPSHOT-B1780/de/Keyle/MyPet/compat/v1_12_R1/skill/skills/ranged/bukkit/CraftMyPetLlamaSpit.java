// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_12_R1.skill.skills.ranged.bukkit;

import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;
import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import de.Keyle.MyPet.api.entity.skill.ranged.EntityMyPetProjectile;
import net.minecraft.server.v1_12_R1.EntityLlamaSpit;
import org.bukkit.craftbukkit.v1_12_R1.CraftServer;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.skill.ranged.CraftMyPetProjectile;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftLlamaSpit;

@Compat("v1_12_R1")
public class CraftMyPetLlamaSpit extends CraftLlamaSpit implements CraftMyPetProjectile
{
    public CraftMyPetLlamaSpit(final CraftServer server, final EntityLlamaSpit entity) {
        super(server, entity);
    }
    
    public EntityMyPetProjectile getMyPetProjectile() {
        return (EntityMyPetProjectile)this.getHandle();
    }
    
    public MyPetBukkitEntity getShootingMyPet() {
        final MyPetMinecraftEntity shooter = this.getMyPetProjectile().getShooter();
        return (shooter != null) ? shooter.getBukkitEntity() : null;
    }
}

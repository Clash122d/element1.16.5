// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_8_R3.skill.skills.ranged.bukkit;

import net.minecraft.server.v1_8_R3.Entity;
import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;
import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import de.Keyle.MyPet.api.entity.skill.ranged.EntityMyPetProjectile;
import org.bukkit.projectiles.ProjectileSource;
import de.Keyle.MyPet.api.util.DoNotUse;
import org.bukkit.entity.LivingEntity;
import net.minecraft.server.v1_8_R3.EntitySmallFireball;
import org.bukkit.craftbukkit.v1_8_R3.CraftServer;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.skill.ranged.CraftMyPetProjectile;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftSmallFireball;

@Compat("v1_8_R3")
public class CraftMyPetSmallFireball extends CraftSmallFireball implements CraftMyPetProjectile
{
    public CraftMyPetSmallFireball(final CraftServer server, final EntitySmallFireball entity) {
        super(server, entity);
    }
    
    @DoNotUse
    public LivingEntity _INVALID_getShooter() {
        return (LivingEntity)super.getShooter();
    }
    
    @DoNotUse
    public void _INVALID_setShooter(final LivingEntity shooter) {
        super.setShooter((ProjectileSource)shooter);
    }
    
    public EntityMyPetProjectile getMyPetProjectile() {
        return (EntityMyPetProjectile)this.getHandle();
    }
    
    public MyPetBukkitEntity getShootingMyPet() {
        final MyPetMinecraftEntity shooter = this.getMyPetProjectile().getShooter();
        return (shooter != null) ? shooter.getBukkitEntity() : null;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_19_R2.skill.skills.ranged.bukkit;

import org.bukkit.entity.SpawnCategory;
import org.jetbrains.annotations.NotNull;
import org.bukkit.craftbukkit.v1_19_R2.inventory.CraftItemStack;
import org.bukkit.inventory.ItemStack;
import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;
import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import de.Keyle.MyPet.api.entity.skill.ranged.EntityMyPetProjectile;
import net.minecraft.world.entity.projectile.EntityThrownTrident;
import org.bukkit.craftbukkit.v1_19_R2.CraftServer;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.skill.ranged.CraftMyPetProjectile;
import org.bukkit.craftbukkit.v1_19_R2.entity.CraftTrident;

@Compat("v1_19_R2")
public class CraftMyPetTrident extends CraftTrident implements CraftMyPetProjectile
{
    public CraftMyPetTrident(final CraftServer server, final EntityThrownTrident entity) {
        super(server, entity);
    }
    
    public EntityMyPetProjectile getMyPetProjectile() {
        return (EntityMyPetProjectile)this.getHandle();
    }
    
    public MyPetBukkitEntity getShootingMyPet() {
        final MyPetMinecraftEntity shooter = this.getMyPetProjectile().getShooter();
        return (shooter != null) ? shooter.getBukkitEntity() : null;
    }
    
    public boolean isInWater() {
        return this.getHandle().aV();
    }
    
    public boolean isPersistent() {
        return false;
    }
    
    public void setPersistent(final boolean b) {
    }
    
    @NotNull
    public ItemStack getItem() {
        return CraftItemStack.asBukkitCopy(this.getHandle().aq);
    }
    
    public void setItem(@NotNull final ItemStack itemStack) {
        this.getHandle().aq = CraftItemStack.asNMSCopy(itemStack);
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

// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_19_R2.entity;

import org.bukkit.craftbukkit.v1_19_R2.inventory.CraftItemStack;
import org.bukkit.inventory.ItemStack;
import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;
import net.minecraft.world.entity.EntityLiving;
import de.Keyle.MyPet.api.entity.ai.target.TargetPriority;
import org.bukkit.entity.LivingEntity;
import org.bukkit.craftbukkit.v1_19_R2.entity.CraftEntity;
import org.bukkit.entity.Entity;
import org.bukkit.inventory.EntityEquipment;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.SpawnCategory;
import org.bukkit.entity.EntityType;
import de.Keyle.MyPet.api.entity.MyPetType;
import de.Keyle.MyPet.api.entity.MyPet;
import org.bukkit.craftbukkit.v1_19_R2.entity.CraftLivingEntity;
import net.minecraft.world.entity.EntityInsentient;
import org.bukkit.craftbukkit.v1_19_R2.CraftServer;
import org.bukkit.craftbukkit.v1_19_R2.inventory.CraftEntityEquipment;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import org.bukkit.craftbukkit.v1_19_R2.entity.CraftMob;

@Compat("v1_19_R2")
public class CraftMyPet extends CraftMob implements MyPetBukkitEntity
{
    protected MyPetPlayer petOwner;
    protected EntityMyPet petEntity;
    protected CraftEntityEquipment fakeEquipment;
    
    public CraftMyPet(final CraftServer server, final EntityMyPet entityMyPet) {
        super(server, (EntityInsentient)entityMyPet);
        this.petEntity = entityMyPet;
        this.fakeEquipment = new FakeEquipment((CraftLivingEntity)this);
    }
    
    public boolean canMove() {
        return this.petEntity.canMove();
    }
    
    public void setSitting(final boolean sitting) {
        this.getHandle().setSitting(sitting);
    }
    
    public boolean isSitting() {
        return this.getHandle().isSitting();
    }
    
    public boolean isInvisible() {
        return this.getHandle().ca();
    }
    
    public void setInvisible(final boolean invisible) {
    }
    
    public EntityMyPet getHandle() {
        return this.petEntity;
    }
    
    public MyPet getMyPet() {
        return this.petEntity.getMyPet();
    }
    
    public MyPetPlayer getOwner() {
        if (this.petOwner == null) {
            this.petOwner = this.getMyPet().getOwner();
        }
        return this.petOwner;
    }
    
    public void removeEntity() {
        this.getHandle().ak();
    }
    
    public MyPetType getPetType() {
        return this.getMyPet().getPetType();
    }
    
    public EntityType getType() {
        final StackTraceElement[] stackTraceElements = Thread.currentThread().getStackTrace();
        final String class1 = stackTraceElements[2].getClassName();
        final String class2 = stackTraceElements[3].getClassName();
        if (class1.contains("worldedit") || class2.contains("worldedit") || class1.contains("plotsquared") || class2.contains("plotsquared") || class1.contains("worldguard") || class2.contains("worldguard") || class1.contains("towny") || class2.contains("towny")) {
            return EntityType.valueOf(this.getPetType().getBukkitName());
        }
        return EntityType.UNKNOWN;
    }
    
    public void setVisibleByDefault(final boolean b) {
    }
    
    public boolean isVisibleByDefault() {
        return true;
    }
    
    @NotNull
    public SpawnCategory getSpawnCategory() {
        return SpawnCategory.MISC;
    }
    
    public boolean isInWater() {
        return this.getHandle().aV();
    }
    
    public void remove() {
    }
    
    public boolean isPersistent() {
        return false;
    }
    
    public void setPersistent(final boolean b) {
    }
    
    public void setHealth(double health) {
        if (health < 0.0) {
            health = 0.0;
        }
        if (health > this.getMaxHealth()) {
            health = this.getMaxHealth();
        }
        super.setHealth(health);
    }
    
    public int getArrowCooldown() {
        return 0;
    }
    
    public void setArrowCooldown(final int i) {
    }
    
    public int getArrowsInBody() {
        return 0;
    }
    
    public void setArrowsInBody(final int i) {
    }
    
    public EntityEquipment getEquipment() {
        return (EntityEquipment)this.fakeEquipment;
    }
    
    public void attack(@NotNull final Entity entity) {
        this.petEntity.attack(((CraftEntity)entity).getHandle());
    }
    
    public void swingMainHand() {
    }
    
    public void swingOffHand() {
    }
    
    public void setTarget(final LivingEntity target) {
        this.setTarget(target, TargetPriority.Bukkit);
    }
    
    public void setAware(final boolean b) {
    }
    
    public boolean isAware() {
        return true;
    }
    
    public void forgetTarget() {
        this.getHandle().forgetTarget();
    }
    
    public void setTarget(final LivingEntity target, final TargetPriority priority) {
        this.getHandle().setMyPetTarget(target, priority);
    }
    
    public String toString() {
        return "CraftMyPet{MyPet=" + this.getHandle().isMyPet() + ",owner=" + String.valueOf(this.getOwner()) + ",type=" + String.valueOf(this.getPetType());
    }
    
    private class FakeEquipment extends CraftEntityEquipment
    {
        public FakeEquipment(final CraftLivingEntity entity) {
            super(entity);
        }
        
        @NotNull
        public ItemStack getItemInMainHand() {
            return CraftItemStack.asBukkitCopy(net.minecraft.world.item.ItemStack.b);
        }
        
        @NotNull
        public ItemStack getItemInOffHand() {
            return CraftItemStack.asBukkitCopy(net.minecraft.world.item.ItemStack.b);
        }
        
        @NotNull
        public ItemStack getItemInHand() {
            return CraftItemStack.asBukkitCopy(net.minecraft.world.item.ItemStack.b);
        }
        
        public ItemStack getHelmet() {
            return CraftItemStack.asBukkitCopy(net.minecraft.world.item.ItemStack.b);
        }
        
        public ItemStack getChestplate() {
            return CraftItemStack.asBukkitCopy(net.minecraft.world.item.ItemStack.b);
        }
        
        public ItemStack getLeggings() {
            return CraftItemStack.asBukkitCopy(net.minecraft.world.item.ItemStack.b);
        }
        
        public ItemStack getBoots() {
            return CraftItemStack.asBukkitCopy(net.minecraft.world.item.ItemStack.b);
        }
        
        @NotNull
        public ItemStack[] getArmorContents() {
            final ItemStack empty = CraftItemStack.asBukkitCopy(net.minecraft.world.item.ItemStack.b);
            return new ItemStack[] { empty, empty, empty, empty };
        }
    }
}

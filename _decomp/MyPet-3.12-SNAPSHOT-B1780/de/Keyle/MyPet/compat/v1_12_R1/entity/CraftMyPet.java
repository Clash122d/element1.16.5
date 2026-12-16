// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_12_R1.entity;

import org.bukkit.inventory.ItemStack;
import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;
import net.minecraft.server.v1_12_R1.Entity;
import net.minecraft.server.v1_12_R1.EntityLiving;
import de.Keyle.MyPet.api.entity.ai.target.TargetPriority;
import org.bukkit.entity.LivingEntity;
import org.bukkit.inventory.EntityEquipment;
import org.bukkit.entity.EntityType;
import de.Keyle.MyPet.api.entity.MyPetType;
import de.Keyle.MyPet.api.entity.MyPet;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftLivingEntity;
import net.minecraft.server.v1_12_R1.EntityCreature;
import org.bukkit.craftbukkit.v1_12_R1.CraftServer;
import org.bukkit.craftbukkit.v1_12_R1.inventory.CraftEntityEquipment;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftCreature;

@Compat("v1_12_R1")
public class CraftMyPet extends CraftCreature implements MyPetBukkitEntity
{
    protected MyPetPlayer petOwner;
    protected EntityMyPet petEntity;
    protected CraftEntityEquipment fakeEquipment;
    
    public CraftMyPet(final CraftServer server, final EntityMyPet entityMyPet) {
        super(server, (EntityCreature)entityMyPet);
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
        this.getHandle().dead = true;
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
    
    public void remove() {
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
    
    public EntityEquipment getEquipment() {
        return (EntityEquipment)this.fakeEquipment;
    }
    
    public void setTarget(final LivingEntity target) {
        this.setTarget(target, TargetPriority.Bukkit);
    }
    
    public void forgetTarget() {
        this.getHandle().forgetTarget();
    }
    
    public void setTarget(final LivingEntity target, final TargetPriority priority) {
        this.getHandle().setMyPetTarget(target, priority);
    }
    
    public String toString() {
        return "CraftMyPet{MyPet=" + this.getHandle().isMyPet() + ",owner=" + this.getOwner() + ",type=" + this.getPetType() + "}";
    }
    
    private class FakeEquipment extends CraftEntityEquipment
    {
        public FakeEquipment(final CraftLivingEntity entity) {
            super(entity);
        }
        
        public ItemStack getItemInMainHand() {
            return null;
        }
        
        public ItemStack getItemInOffHand() {
            return null;
        }
        
        public ItemStack getItemInHand() {
            return null;
        }
        
        public ItemStack getHelmet() {
            return null;
        }
        
        public ItemStack getChestplate() {
            return null;
        }
        
        public ItemStack getLeggings() {
            return null;
        }
        
        public ItemStack getBoots() {
            return null;
        }
        
        public ItemStack[] getArmorContents() {
            return new ItemStack[] { null, null, null, null };
        }
    }
}

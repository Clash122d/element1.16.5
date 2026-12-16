// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_8_R3.entity.types;

import de.Keyle.MyPet.api.Util;
import net.minecraft.server.v1_8_R3.Packet;
import net.minecraft.server.v1_8_R3.Entity;
import net.minecraft.server.v1_8_R3.PacketPlayOutEntityEquipment;
import net.minecraft.server.v1_8_R3.WorldServer;
import de.Keyle.MyPet.api.entity.types.MyZombie;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import net.minecraft.server.v1_8_R3.EntityItem;
import de.Keyle.MyPet.api.Configuration;
import de.Keyle.MyPet.MyPetApi;
import net.minecraft.server.v1_8_R3.EntityLiving;
import org.bukkit.inventory.ItemStack;
import org.bukkit.craftbukkit.v1_8_R3.inventory.CraftItemStack;
import de.Keyle.MyPet.api.entity.EquipmentSlot;
import net.minecraft.server.v1_8_R3.Items;
import net.minecraft.server.v1_8_R3.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_8_R3.World;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_8_R3.entity.EntityMyPet;

@EntitySize(width = 0.6f, height = 1.9f)
public class EntityMyZombie extends EntityMyPet
{
    public EntityMyZombie(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getDeathSound() {
        return "mob.zombie.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "mob.zombie.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "mob.zombie.say";
    }
    
    @Override
    public boolean handlePlayerInteraction(final EntityHuman entityhuman) {
        if (super.handlePlayerInteraction(entityhuman)) {
            return true;
        }
        final net.minecraft.server.v1_8_R3.ItemStack itemStack = entityhuman.inventory.getItemInHand();
        if (this.getOwner().equals(entityhuman) && itemStack != null) {
            if (itemStack.getItem() == Items.SHEARS && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                boolean hadEquipment = false;
                for (final EquipmentSlot slot : EquipmentSlot.values()) {
                    final net.minecraft.server.v1_8_R3.ItemStack itemInSlot = CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(slot));
                    if (itemInSlot != null) {
                        final EntityItem a;
                        final EntityItem entityitem = a = this.a(itemInSlot.cloneItemStack(), 1.0f);
                        a.motY += this.random.nextFloat() * 0.05f;
                        final EntityItem entityItem = entityitem;
                        entityItem.motX += (this.random.nextFloat() - this.random.nextFloat()) * 0.1f;
                        final EntityItem entityItem2 = entityitem;
                        entityItem2.motZ += (this.random.nextFloat() - this.random.nextFloat()) * 0.1f;
                        this.getMyPet().setEquipment(slot, null);
                        hadEquipment = true;
                    }
                }
                if (hadEquipment && !entityhuman.abilities.canInstantlyBuild) {
                    itemStack.damage(1, (EntityLiving)entityhuman);
                }
                return true;
            }
            if (MyPetApi.getPlatformHelper().isEquipment(CraftItemStack.asBukkitCopy(itemStack)) && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                final EquipmentSlot slot2 = EquipmentSlot.getSlotById(c(itemStack));
                final net.minecraft.server.v1_8_R3.ItemStack itemInSlot2 = CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(slot2));
                if (itemInSlot2 != null && !entityhuman.abilities.canInstantlyBuild) {
                    final EntityItem a2;
                    final EntityItem entityitem2 = a2 = this.a(itemInSlot2.cloneItemStack(), 1.0f);
                    a2.motY += this.random.nextFloat() * 0.05f;
                    final EntityItem entityItem3 = entityitem2;
                    entityItem3.motX += (this.random.nextFloat() - this.random.nextFloat()) * 0.1f;
                    final EntityItem entityItem4 = entityitem2;
                    entityItem4.motZ += (this.random.nextFloat() - this.random.nextFloat()) * 0.1f;
                }
                this.getMyPet().setEquipment(slot2, CraftItemStack.asBukkitCopy(itemStack));
                if (!entityhuman.abilities.canInstantlyBuild) {
                    final net.minecraft.server.v1_8_R3.ItemStack itemStack2 = itemStack;
                    if (--itemStack2.count <= 0) {
                        entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, (net.minecraft.server.v1_8_R3.ItemStack)null);
                    }
                }
                return true;
            }
            if (Configuration.MyPet.Zombie.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
                if (!entityhuman.abilities.canInstantlyBuild) {
                    final net.minecraft.server.v1_8_R3.ItemStack itemStack3 = itemStack;
                    if (--itemStack3.count <= 0) {
                        entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, (net.minecraft.server.v1_8_R3.ItemStack)null);
                    }
                }
                this.getMyPet().setBaby(false);
                return true;
            }
        }
        return false;
    }
    
    @Override
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.getDataWatcher().a(12, (Object)0);
        this.getDataWatcher().a(13, (Object)0);
        this.getDataWatcher().a(14, (Object)0);
    }
    
    @Override
    public void updateVisuals() {
        this.datawatcher.watch(12, (Object)(byte)(this.getMyPet().isBaby() ? 1 : 0));
        this.datawatcher.watch(13, (Object)(byte)(this.getMyPet().isVillager() ? 1 : 0));
        Bukkit.getScheduler().runTaskLater((Plugin)MyPetApi.getPlugin(), () -> {
            if (this.getMyPet().getStatus() == MyPet.PetState.Here) {
                EquipmentSlot.values();
                final EquipmentSlot[] array;
                int i = 0;
                for (int length = array.length; i < length; ++i) {
                    final EquipmentSlot slot = array[i];
                    if (slot != EquipmentSlot.OffHand) {
                        this.setPetEquipment(slot.getSlotId(), CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(slot)));
                    }
                }
            }
        }, 5L);
    }
    
    @Override
    public void playStepSound() {
        this.makeSound("mob.zombie.step", 0.15f, 1.0f);
    }
    
    @Override
    public MyZombie getMyPet() {
        return (MyZombie)this.myPet;
    }
    
    public void setPetEquipment(final int slot, final net.minecraft.server.v1_8_R3.ItemStack itemStack) {
        ((WorldServer)this.world).getTracker().a((Entity)this, (Packet)new PacketPlayOutEntityEquipment(this.getId(), slot, itemStack));
    }
    
    public net.minecraft.server.v1_8_R3.ItemStack getEquipment(final int i) {
        if (Util.findClassInStackTrace(Thread.currentThread().getStackTrace(), "net.minecraft.server." + MyPetApi.getCompatUtil().getInternalVersion() + ".EntityTrackerEntry", 2)) {
            final EquipmentSlot slot = EquipmentSlot.getSlotById(i);
            if (this.getMyPet().getEquipment(slot) != null) {
                return CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(slot));
            }
        }
        return super.getEquipment(i);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.entity.types;

import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.Material;
import de.Keyle.MyPet.api.entity.EquipmentSlot;
import de.Keyle.MyPet.util.nbt.TagCompound;
import de.Keyle.MyPet.api.entity.MyPetType;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import org.bukkit.inventory.ItemStack;
import de.Keyle.MyPet.entity.MyPet;

public class MyIllusioner extends MyPet implements de.Keyle.MyPet.api.entity.types.MyIllusioner
{
    protected ItemStack weapon;
    protected ItemStack banner;
    
    public MyIllusioner(final MyPetPlayer petOwner) {
        super(petOwner);
    }
    
    @Override
    public MyPetType getPetType() {
        return MyPetType.Illusioner;
    }
    
    @Override
    public TagCompound writeExtendedInfo() {
        final TagCompound info = super.writeExtendedInfo();
        if (this.getEquipment(EquipmentSlot.MainHand) != null && this.getEquipment(EquipmentSlot.MainHand).getType() != Material.AIR) {
            final TagCompound item = MyPetApi.getPlatformHelper().itemStackToCompund(this.getEquipment(EquipmentSlot.MainHand));
            info.getCompoundData().put("Weapon", item);
        }
        if (this.getEquipment(EquipmentSlot.Helmet) != null && this.getEquipment(EquipmentSlot.Helmet).getType() != Material.AIR) {
            final TagCompound item = MyPetApi.getPlatformHelper().itemStackToCompund(this.getEquipment(EquipmentSlot.Helmet));
            info.getCompoundData().put("Banner", item);
        }
        return info;
    }
    
    @Override
    public void readExtendedInfo(final TagCompound info) {
        if (info.containsKey("Weapon")) {
            final TagCompound item = info.getAs("Weapon", TagCompound.class);
            try {
                final ItemStack itemStack = MyPetApi.getPlatformHelper().compundToItemStack(item);
                this.setEquipment(EquipmentSlot.MainHand, itemStack);
            }
            catch (final Exception e) {
                MyPetApi.getLogger().warning("Could not load Weapon item from pet data!");
            }
        }
        if (info.containsKey("Banner")) {
            final TagCompound item = info.getAs("Banner", TagCompound.class);
            try {
                final ItemStack itemStack = MyPetApi.getPlatformHelper().compundToItemStack(item);
                this.setEquipment(EquipmentSlot.Helmet, itemStack);
            }
            catch (final Exception e) {
                MyPetApi.getLogger().warning("Could not load Equipment item from pet data!");
            }
        }
    }
    
    @Override
    public ItemStack[] getEquipment() {
        final ItemStack[] equipment = new ItemStack[EquipmentSlot.values().length];
        for (int i = 0; i < EquipmentSlot.values().length; ++i) {
            equipment[i] = this.getEquipment(EquipmentSlot.getSlotById(i));
        }
        return equipment;
    }
    
    @Override
    public ItemStack getEquipment(final EquipmentSlot slot) {
        if (slot == EquipmentSlot.MainHand) {
            return this.weapon;
        }
        if (slot == EquipmentSlot.Helmet) {
            return this.banner;
        }
        return null;
    }
    
    @Override
    public void setEquipment(final EquipmentSlot slot, ItemStack item) {
        if (slot == EquipmentSlot.MainHand || slot == EquipmentSlot.Helmet) {
            if (item == null) {
                if (slot == EquipmentSlot.MainHand) {
                    this.weapon = null;
                }
                else {
                    this.banner = null;
                }
                this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
                return;
            }
            item = item.clone();
            item.setAmount(1);
            if (slot == EquipmentSlot.MainHand) {
                this.weapon = item;
            }
            else {
                this.banner = item;
            }
            if (this.status == PetState.Here) {
                this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
            }
        }
    }
    
    @Override
    public void dropEquipment() {
        if (this.getStatus() == PetState.Here) {
            if (this.weapon != null && this.weapon.getType() != Material.AIR) {
                final Location dropLocation = this.getLocation().get();
                dropLocation.getWorld().dropItem(dropLocation, this.weapon);
            }
            if (this.banner != null && this.banner.getType() != Material.AIR) {
                final Location dropLocation = this.getLocation().get();
                dropLocation.getWorld().dropItem(dropLocation, this.banner);
            }
        }
    }
    
    @Override
    public String toString() {
        return "MyIllusioner{owner=" + this.getOwner().getName() + ", name=" + ChatColor.stripColor(this.petName) + ", exp=" + this.experience.getExp() + "/" + this.experience.getRequiredExp() + ", lv=" + this.experience.getLevel() + ", status=" + this.status.name() + ", skilltree=" + ((this.skilltree != null) ? this.skilltree.getName() : "-") + ", worldgroup=" + this.worldGroup + "}";
    }
}

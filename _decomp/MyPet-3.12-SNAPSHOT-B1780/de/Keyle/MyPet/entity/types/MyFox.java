// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.entity.types;

import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.entity.MyPetType;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.util.nbt.TagByte;
import de.Keyle.MyPet.util.nbt.TagInt;
import de.Keyle.MyPet.util.nbt.TagCompound;
import org.bukkit.Location;
import org.bukkit.Material;
import de.Keyle.MyPet.api.entity.EquipmentSlot;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import org.bukkit.entity.Fox;
import org.bukkit.inventory.ItemStack;
import de.Keyle.MyPet.entity.MyPet;

public class MyFox extends MyPet implements de.Keyle.MyPet.api.entity.types.MyFox
{
    protected ItemStack weapon;
    protected boolean isBaby;
    protected Fox.Type foxType;
    
    public MyFox(final MyPetPlayer petOwner) {
        super(petOwner);
        this.isBaby = false;
        this.foxType = Fox.Type.RED;
    }
    
    @Override
    public Fox.Type getFoxType() {
        return this.foxType;
    }
    
    @Override
    public void setFoxType(final Fox.Type value) {
        this.foxType = value;
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
        }
    }
    
    @Override
    public boolean isBaby() {
        return this.isBaby;
    }
    
    @Override
    public void setBaby(final boolean flag) {
        this.isBaby = flag;
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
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
        return (slot == EquipmentSlot.MainHand) ? this.weapon : null;
    }
    
    @Override
    public void setEquipment(final EquipmentSlot slot, ItemStack item) {
        if (slot == EquipmentSlot.MainHand) {
            if (item == null) {
                this.weapon = null;
                this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
                return;
            }
            item = item.clone();
            item.setAmount(1);
            this.weapon = item;
            if (this.status == PetState.Here) {
                this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
            }
        }
    }
    
    @Override
    public void dropEquipment() {
        if (this.getStatus() == PetState.Here && this.weapon != null && this.weapon.getType() != Material.AIR) {
            final Location dropLocation = this.getLocation().get();
            dropLocation.getWorld().dropItem(dropLocation, this.weapon);
        }
    }
    
    @Override
    public TagCompound writeExtendedInfo() {
        final TagCompound info = super.writeExtendedInfo();
        info.getCompoundData().put("FoxType", new TagInt(this.getFoxType().ordinal()));
        info.getCompoundData().put("Baby", new TagByte(this.isBaby()));
        if (this.getEquipment(EquipmentSlot.MainHand) != null && this.getEquipment(EquipmentSlot.MainHand).getType() != Material.AIR) {
            final TagCompound item = MyPetApi.getPlatformHelper().itemStackToCompund(this.getEquipment(EquipmentSlot.MainHand));
            info.getCompoundData().put("MouthItem", item);
        }
        return info;
    }
    
    @Override
    public void readExtendedInfo(final TagCompound info) {
        if (info.containsKey("FoxType")) {
            this.setFoxType(Fox.Type.values()[info.getAs("FoxType", TagInt.class).getIntData()]);
        }
        if (info.containsKey("Baby")) {
            this.setBaby(info.getAs("Baby", TagByte.class).getBooleanData());
        }
        if (info.containsKey("MouthItem")) {
            final TagCompound item = info.getAs("MouthItem", TagCompound.class);
            try {
                final ItemStack itemStack = MyPetApi.getPlatformHelper().compundToItemStack(item);
                this.setEquipment(EquipmentSlot.MainHand, itemStack);
            }
            catch (final Exception e) {
                MyPetApi.getLogger().warning("Could not load Equipment item from pet data!");
            }
        }
    }
    
    @Override
    public MyPetType getPetType() {
        return MyPetType.Fox;
    }
    
    @Override
    public String toString() {
        return "MyFox{owner=" + this.getOwner().getName() + ", name=" + ChatColor.stripColor(this.petName) + ", exp=" + this.experience.getExp() + "/" + this.experience.getRequiredExp() + ", lv=" + this.experience.getLevel() + ", status=" + this.status.name() + ", skilltree=" + ((this.skilltree != null) ? this.skilltree.getName() : "-") + ", worldgroup=" + this.worldGroup + ", foxtype=" + this.getFoxType().name() + ", baby=" + this.isBaby() + "}";
    }
}

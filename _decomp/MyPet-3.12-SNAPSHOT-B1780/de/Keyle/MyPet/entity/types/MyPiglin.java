// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.entity.types;

import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.Location;
import de.Keyle.MyPet.api.Configuration;
import de.Keyle.MyPet.api.entity.MyPetType;
import java.util.Iterator;
import de.Keyle.MyPet.util.nbt.TagBase;
import java.util.List;
import de.Keyle.MyPet.util.nbt.TagList;
import de.Keyle.MyPet.util.nbt.TagInt;
import de.Keyle.MyPet.MyPetApi;
import java.util.ArrayList;
import de.Keyle.MyPet.util.nbt.TagByte;
import de.Keyle.MyPet.util.nbt.TagCompound;
import java.util.HashMap;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import org.bukkit.inventory.ItemStack;
import de.Keyle.MyPet.api.entity.EquipmentSlot;
import java.util.Map;
import de.Keyle.MyPet.entity.MyPet;

public class MyPiglin extends MyPet implements de.Keyle.MyPet.api.entity.types.MyPiglin
{
    protected boolean isBaby;
    protected boolean isShakeImmune;
    protected Map<EquipmentSlot, ItemStack> equipment;
    
    public MyPiglin(final MyPetPlayer petOwner) {
        super(petOwner);
        this.isBaby = false;
        this.isShakeImmune = false;
        this.equipment = new HashMap<EquipmentSlot, ItemStack>();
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
        return this.equipment.get(slot);
    }
    
    @Override
    public TagCompound writeExtendedInfo() {
        final TagCompound info = super.writeExtendedInfo();
        info.getCompoundData().put("Baby", new TagByte(this.isBaby()));
        info.getCompoundData().put("ShakeImmune", new TagByte(this.isShakeImmune()));
        final List<TagCompound> itemList = new ArrayList<TagCompound>();
        for (final EquipmentSlot slot : EquipmentSlot.values()) {
            if (this.getEquipment(slot) != null) {
                final TagCompound item = MyPetApi.getPlatformHelper().itemStackToCompund(this.getEquipment(slot));
                item.getCompoundData().put("Slot", new TagInt(slot.getSlotId()));
                itemList.add(item);
            }
        }
        info.getCompoundData().put("Equipment", new TagList(itemList));
        return info;
    }
    
    @Override
    public void readExtendedInfo(final TagCompound info) {
        if (info.containsKey("Baby")) {
            this.setBaby(info.getAs("Baby", TagByte.class).getBooleanData());
        }
        if (info.containsKey("ShakeImmune")) {
            this.setShakeImmune(info.getAs("ShakeImmune", TagByte.class).getBooleanData());
        }
        if (info.containsKey("Equipment")) {
            final TagList equipment = info.getAs("Equipment", TagList.class);
            final List<TagBase> equipmentList = (List<TagBase>)equipment.getData();
            for (final TagBase tag : equipmentList) {
                if (tag instanceof TagCompound) {
                    final TagCompound item = (TagCompound)tag;
                    try {
                        final ItemStack itemStack = MyPetApi.getPlatformHelper().compundToItemStack(item);
                        this.setEquipment(EquipmentSlot.getSlotById(item.getAs("Slot", TagInt.class).getIntData()), itemStack);
                    }
                    catch (final Exception e) {
                        MyPetApi.getLogger().warning("Could not load Equipment item from pet data!");
                    }
                }
            }
        }
    }
    
    @Override
    public MyPetType getPetType() {
        return MyPetType.Piglin;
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
    public boolean isShakeImmune() {
        return !Configuration.MyPet.Piglin.WILL_SHAKE || this.isShakeImmune;
    }
    
    @Override
    public void setShakeImmune(final boolean flag) {
        this.isShakeImmune = flag;
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
        }
    }
    
    @Override
    public void setEquipment(final EquipmentSlot slot, ItemStack item) {
        if (item == null) {
            this.equipment.remove(slot);
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
            return;
        }
        item = item.clone();
        item.setAmount(1);
        this.equipment.put(slot, item);
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
        }
    }
    
    @Override
    public void dropEquipment() {
        if (this.getStatus() == PetState.Here) {
            final Location dropLocation = this.getLocation().get();
            for (final ItemStack itemStack : this.equipment.values()) {
                if (itemStack != null && itemStack.getType() != Material.AIR) {
                    dropLocation.getWorld().dropItem(dropLocation, itemStack);
                }
            }
        }
    }
    
    @Override
    public String toString() {
        return "MyPiglin{owner=" + this.getOwner().getName() + ", name=" + ChatColor.stripColor(this.petName) + ", exp=" + this.experience.getExp() + "/" + this.experience.getRequiredExp() + ", lv=" + this.experience.getLevel() + ", status=" + this.status.name() + ", skilltree=" + ((this.skilltree != null) ? this.skilltree.getName() : "-") + ", worldgroup=" + this.worldGroup + "}";
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.entity.types;

import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.Location;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.entity.MyPetType;
import java.util.Iterator;
import de.Keyle.MyPet.util.nbt.TagByte;
import de.Keyle.MyPet.util.nbt.TagBase;
import java.util.List;
import de.Keyle.MyPet.util.nbt.TagList;
import de.Keyle.MyPet.MyPetApi;
import java.util.ArrayList;
import de.Keyle.MyPet.util.nbt.TagInt;
import de.Keyle.MyPet.util.nbt.TagCompound;
import java.util.HashMap;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import org.bukkit.inventory.ItemStack;
import de.Keyle.MyPet.api.entity.EquipmentSlot;
import java.util.Map;
import de.Keyle.MyPet.entity.MyPet;

public class MySkeleton extends MyPet implements de.Keyle.MyPet.api.entity.types.MySkeleton
{
    protected int type;
    protected Map<EquipmentSlot, ItemStack> equipment;
    
    public MySkeleton(final MyPetPlayer petOwner) {
        super(petOwner);
        this.type = 0;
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
        info.getCompoundData().put("Type", new TagInt(this.type));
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
        if (info.containsKey("Wither")) {
            this.setWither(info.getAs("Wither", TagByte.class).getBooleanData());
        }
        else if (info.containsKey("Type")) {
            this.setType(info.getAs("Type", TagInt.class).getIntData());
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
        return MyPetType.Skeleton;
    }
    
    @Override
    public boolean isWither() {
        return this.type == 1;
    }
    
    @Override
    public void setWither(final boolean flag) {
        if (flag) {
            this.type = 1;
        }
        else if (this.isWither()) {
            this.type = 0;
        }
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
            if (MyPetApi.getCompatUtil().compareWithMinecraftVersion("1.11") >= 0) {
                this.removePet();
                this.createEntity();
            }
        }
    }
    
    @Override
    public boolean isStray() {
        return this.type == 2;
    }
    
    @Override
    public void setStray(final boolean flag) {
        if (flag) {
            this.type = 2;
        }
        else if (this.isStray()) {
            this.type = 0;
        }
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
            if (MyPetApi.getCompatUtil().compareWithMinecraftVersion("1.11") >= 0) {
                this.removePet();
                this.createEntity();
            }
        }
    }
    
    @Override
    public boolean isBogged() {
        return this.type == 3;
    }
    
    @Override
    public void setBogged(final boolean flag) {
        if (flag) {
            this.type = 3;
        }
        else if (this.isBogged()) {
            this.type = 0;
        }
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
            if (MyPetApi.getCompatUtil().compareWithMinecraftVersion("1.21") >= 0) {
                this.removePet();
                this.createEntity();
            }
        }
    }
    
    @Override
    public int getType() {
        if (MyPetApi.getCompatUtil().compareWithMinecraftVersion("1.10") >= 0) {
            return this.type;
        }
        return (this.type >= 2) ? 0 : this.type;
    }
    
    @Override
    public void setType(final int type) {
        if (Util.isBetween(0, 2, type)) {
            this.type = type;
            if (this.status == PetState.Here) {
                this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
                if (MyPetApi.getCompatUtil().compareWithMinecraftVersion("1.11") >= 0) {
                    this.removePet();
                    this.createEntity();
                }
            }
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
        return "MySkeleton{owner=" + this.getOwner().getName() + ", name=" + ChatColor.stripColor(this.petName) + ", exp=" + this.experience.getExp() + "/" + this.experience.getRequiredExp() + ", lv=" + this.experience.getLevel() + ", status=" + this.status.name() + ", skilltree=" + ((this.skilltree != null) ? this.skilltree.getName() : "-") + ", worldgroup=" + this.worldGroup + "}";
    }
}

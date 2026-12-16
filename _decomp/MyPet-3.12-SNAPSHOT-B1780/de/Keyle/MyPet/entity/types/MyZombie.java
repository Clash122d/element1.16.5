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
import de.Keyle.MyPet.util.nbt.TagBase;
import java.util.List;
import de.Keyle.MyPet.util.nbt.TagList;
import de.Keyle.MyPet.MyPetApi;
import java.util.ArrayList;
import de.Keyle.MyPet.util.nbt.TagInt;
import de.Keyle.MyPet.util.nbt.TagByte;
import de.Keyle.MyPet.util.nbt.TagCompound;
import java.util.HashMap;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import org.bukkit.inventory.ItemStack;
import de.Keyle.MyPet.api.entity.EquipmentSlot;
import java.util.Map;
import de.Keyle.MyPet.entity.MyPet;

public class MyZombie extends MyPet implements de.Keyle.MyPet.api.entity.types.MyZombie
{
    protected boolean isBaby;
    protected Type type;
    protected int profession;
    protected Map<EquipmentSlot, ItemStack> equipment;
    
    public MyZombie(final MyPetPlayer petOwner) {
        super(petOwner);
        this.isBaby = false;
        this.type = Type.NORMAL;
        this.profession = 0;
        this.equipment = new HashMap<EquipmentSlot, ItemStack>();
    }
    
    @Override
    public TagCompound writeExtendedInfo() {
        final TagCompound info = super.writeExtendedInfo();
        info.getCompoundData().put("Baby", new TagByte(this.isBaby()));
        info.getCompoundData().put("Type", new TagInt(this.type.ordinal()));
        info.getCompoundData().put("Profession", new TagInt(this.profession));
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
        if (info.containsKey("Villager")) {
            this.setVillager(info.getAs("Villager", TagByte.class).getBooleanData());
        }
        if (info.containsKey("Husk")) {
            this.setHusk(info.getAs("Husk", TagByte.class).getBooleanData());
        }
        if (info.containsKey("Profession")) {
            this.setProfession(info.getAs("Profession", TagInt.class).getIntData());
        }
        if (info.containsKeyAs("Type", TagInt.class)) {
            final int type = info.getAs("Type", TagInt.class).getIntData();
            if (!info.containsKey("Version")) {
                if (type == 6) {
                    this.setHusk(true);
                }
                else if (type > 0 && type < 6) {
                    this.setVillager(true);
                    this.setProfession(type);
                }
            }
            else {
                this.setType(type);
            }
        }
        if (info.containsKey("Equipment")) {
            final TagList equipment = info.get("Equipment");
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
        return MyPetType.Zombie;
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
    public boolean isHusk() {
        return this.type == Type.HUSK;
    }
    
    @Override
    public void setHusk(final boolean flag) {
        this.type = Type.HUSK;
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
            if (MyPetApi.getCompatUtil().compareWithMinecraftVersion("1.11") >= 0) {
                this.removePet();
                this.createEntity();
            }
        }
    }
    
    @Override
    public boolean isVillager() {
        return this.type == Type.VILLAGER;
    }
    
    @Override
    public void setVillager(final boolean flag) {
        this.type = Type.VILLAGER;
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
        }
    }
    
    @Override
    public void setProfession(final int profession) {
        this.profession = profession;
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
            if (MyPetApi.getCompatUtil().compareWithMinecraftVersion("1.11") >= 0) {
                this.removePet();
                this.createEntity();
            }
        }
    }
    
    @Override
    public int getProfession() {
        return this.profession;
    }
    
    @Override
    public int getType() {
        return this.type.ordinal();
    }
    
    @Override
    public void setType(final int type) {
        if (Util.isBetween(0, 2, type)) {
            this.type = Type.values()[type];
            if (this.status == PetState.Here) {
                this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
            }
        }
    }
    
    @Override
    public Type getZombieType() {
        return this.type;
    }
    
    @Override
    public void setZombieType(final Type type) {
        this.type = type;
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
        return "MyZombie{owner=" + this.getOwner().getName() + ", name=" + ChatColor.stripColor(this.petName) + ", exp=" + this.experience.getExp() + "/" + this.experience.getRequiredExp() + ", lv=" + this.experience.getLevel() + ", status=" + this.status.name() + ", skilltree=" + ((this.skilltree != null) ? this.skilltree.getName() : "-") + ", worldgroup=" + this.worldGroup + ", villager=" + this.isVillager() + ", baby=" + this.isBaby() + "}";
    }
}

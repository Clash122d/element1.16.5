// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.entity.types;

import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.Location;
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
import de.Keyle.MyPet.api.entity.types.MyVillager;
import de.Keyle.MyPet.entity.MyPet;

public class MyZombieVillager extends MyPet implements de.Keyle.MyPet.api.entity.types.MyZombieVillager
{
    protected boolean isBaby;
    protected int profession;
    protected MyVillager.Type type;
    protected int level;
    protected Map<EquipmentSlot, ItemStack> equipment;
    
    public MyZombieVillager(final MyPetPlayer petOwner) {
        super(petOwner);
        this.isBaby = false;
        this.profession = 0;
        this.type = MyVillager.Type.Plains;
        this.level = 1;
        this.equipment = new HashMap<EquipmentSlot, ItemStack>();
    }
    
    @Override
    public TagCompound writeExtendedInfo() {
        final TagCompound info = super.writeExtendedInfo();
        info.getCompoundData().put("Baby", new TagByte(this.isBaby()));
        info.getCompoundData().put("Profession", new TagInt(this.getProfession()));
        info.getCompoundData().put("VillagerType", new TagInt(this.getType().ordinal()));
        info.getCompoundData().put("TradingLevel", new TagInt(this.getTradingLevel()));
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
        if (info.containsKey("Profession")) {
            this.setProfession(info.getAs("Profession", TagInt.class).getIntData());
        }
        if (info.containsKey("VillagerType")) {
            this.setType(MyVillager.Type.values()[info.getAs("VillagerType", TagInt.class).getIntData()]);
        }
        if (info.containsKey("TradingLevel")) {
            this.setTradingLevel(info.getAs("TradingLevel", TagInt.class).getIntData());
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
        return MyPetType.ZombieVillager;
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
    public int getProfession() {
        return this.profession;
    }
    
    @Override
    public void setProfession(final int value) {
        this.profession = value;
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
        }
    }
    
    @Override
    public MyVillager.Type getType() {
        return this.type;
    }
    
    @Override
    public void setType(final MyVillager.Type value) {
        this.type = value;
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
        }
    }
    
    @Override
    public int getTradingLevel() {
        return this.level;
    }
    
    @Override
    public void setTradingLevel(final int level) {
        this.level = Math.max(1, level);
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
        }
    }
    
    @Override
    public String toString() {
        return "MyZombieVillager{owner=" + this.getOwner().getName() + ", name=" + ChatColor.stripColor(this.petName) + ", exp=" + this.experience.getExp() + "/" + this.experience.getRequiredExp() + ", lv=" + this.experience.getLevel() + ", status=" + this.status.name() + ", skilltree=" + ((this.skilltree != null) ? this.skilltree.getName() : "-") + ", worldgroup=" + this.worldGroup + ", baby=" + this.isBaby() + "}";
    }
}

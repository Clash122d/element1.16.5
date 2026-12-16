// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.entity.types;

import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import org.bukkit.Location;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.entity.MyPetType;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.Material;
import de.Keyle.MyPet.api.entity.EquipmentSlot;
import de.Keyle.MyPet.util.nbt.TagByte;
import de.Keyle.MyPet.util.nbt.TagInt;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import org.bukkit.inventory.ItemStack;
import de.Keyle.MyPet.util.nbt.TagCompound;
import de.Keyle.MyPet.entity.MyPet;

public class MyVillager extends MyPet implements de.Keyle.MyPet.api.entity.types.MyVillager
{
    protected int profession;
    protected Type type;
    protected int level;
    protected boolean isBaby;
    protected TagCompound originalData;
    protected ItemStack handItem;
    
    public MyVillager(final MyPetPlayer petOwner) {
        super(petOwner);
        this.profession = 0;
        this.type = Type.Plains;
        this.level = 1;
        this.isBaby = false;
        this.originalData = null;
    }
    
    @Override
    public TagCompound writeExtendedInfo() {
        final TagCompound info = super.writeExtendedInfo();
        info.getCompoundData().put("Profession", new TagInt(this.getProfession()));
        info.getCompoundData().put("VillagerType", new TagInt(this.getType().ordinal()));
        info.getCompoundData().put("VillagerLevel", new TagInt(this.getVillagerLevel()));
        info.getCompoundData().put("Baby", new TagByte(this.isBaby()));
        if (this.getEquipment(EquipmentSlot.MainHand) != null && this.getEquipment(EquipmentSlot.MainHand).getType() != Material.AIR) {
            final TagCompound item = MyPetApi.getPlatformHelper().itemStackToCompund(this.getEquipment(EquipmentSlot.MainHand));
            info.getCompoundData().put("MainHand", item);
        }
        if (this.originalData != null) {
            info.getCompoundData().put("OriginalData", this.originalData);
        }
        return info;
    }
    
    @Override
    public void readExtendedInfo(final TagCompound info) {
        if (info.containsKey("Profession")) {
            this.setProfession(info.getAs("Profession", TagInt.class).getIntData());
        }
        if (info.containsKey("VillagerType")) {
            this.setType(Type.values()[info.getAs("VillagerType", TagInt.class).getIntData()]);
        }
        if (info.containsKey("VillagerLevel")) {
            this.setVillagerLevel(info.getAs("VillagerLevel", TagInt.class).getIntData());
        }
        if (info.containsKey("Baby")) {
            this.setBaby(info.getAs("Baby", TagByte.class).getBooleanData());
        }
        if (info.containsKey("MainHand")) {
            final TagCompound item = info.getAs("MainHand", TagCompound.class);
            try {
                final ItemStack itemStack = MyPetApi.getPlatformHelper().compundToItemStack(item);
                this.setEquipment(EquipmentSlot.MainHand, itemStack);
            }
            catch (final Exception e) {
                MyPetApi.getLogger().warning("Could not load Equipment item from pet data!");
            }
        }
        if (info.containsKey("OriginalData")) {
            this.originalData = info.getAs("OriginalData", TagCompound.class);
        }
    }
    
    @Override
    public MyPetType getPetType() {
        return MyPetType.Villager;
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
    public Type getType() {
        return this.type;
    }
    
    @Override
    public void setType(final Type value) {
        this.type = value;
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
        }
    }
    
    @Override
    public int getVillagerLevel() {
        return this.level;
    }
    
    @Override
    public void setVillagerLevel(final int level) {
        this.level = Math.max(1, level);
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
    public void setOriginalData(final TagCompound compound) {
        this.originalData = compound;
    }
    
    @Override
    public TagCompound getOriginalData() {
        return this.originalData;
    }
    
    @Override
    public boolean hasOriginalData() {
        return this.originalData != null;
    }
    
    @Override
    public String toString() {
        return "MyVillager{owner=" + this.getOwner().getName() + ", name=" + ChatColor.stripColor(this.petName) + ", exp=" + this.experience.getExp() + "/" + this.experience.getRequiredExp() + ", lv=" + this.experience.getLevel() + ", status=" + this.status.name() + ", skilltree=" + ((this.skilltree != null) ? this.skilltree.getName() : "-") + ", profession=" + this.getProfession() + ", type=" + this.getType().name() + ", baby=" + this.isBaby() + ", worldgroup=" + this.worldGroup + "}";
    }
    
    @Override
    public ItemStack getEquipment(final EquipmentSlot slot) {
        if (slot == EquipmentSlot.MainHand) {
            return this.handItem;
        }
        return null;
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
    public void setEquipment(final EquipmentSlot slot, ItemStack item) {
        if (slot == EquipmentSlot.MainHand || slot == EquipmentSlot.Helmet) {
            if (item == null) {
                if (slot == EquipmentSlot.MainHand) {
                    this.handItem = null;
                }
                this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
                return;
            }
            item = item.clone();
            item.setAmount(1);
            if (slot == EquipmentSlot.MainHand) {
                this.handItem = item;
            }
            if (this.status == PetState.Here) {
                this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
            }
        }
    }
    
    @Override
    public void dropEquipment() {
        if (this.getStatus() == PetState.Here && this.handItem != null && this.handItem.getType() != Material.AIR) {
            final Location dropLocation = this.getLocation().get();
            dropLocation.getWorld().dropItem(dropLocation, this.handItem);
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.entity.types;

import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.entity.MyPetType;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.util.nbt.TagInt;
import de.Keyle.MyPet.util.nbt.TagByte;
import de.Keyle.MyPet.util.nbt.TagCompound;
import de.Keyle.MyPet.api.util.EnumSelector;
import org.bukkit.Material;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import org.bukkit.inventory.ItemStack;
import de.Keyle.MyPet.entity.MyPet;

public class MyHorse extends MyPet implements de.Keyle.MyPet.api.entity.types.MyHorse
{
    public boolean baby;
    protected byte horseType;
    protected int variant;
    public ItemStack armor;
    public ItemStack chest;
    public ItemStack saddle;
    
    public MyHorse(final MyPetPlayer petOwner) {
        super(petOwner);
        this.baby = false;
        this.horseType = 0;
        this.variant = 0;
        this.armor = null;
        this.chest = null;
        this.saddle = null;
    }
    
    public int getAge() {
        return this.baby ? -24000 : 0;
    }
    
    public void setAge(final int value) {
        if (value < 0) {
            this.setBaby(true);
        }
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
        }
    }
    
    @Override
    public ItemStack getArmor() {
        return this.armor;
    }
    
    @Override
    public boolean hasArmor() {
        return this.armor != null;
    }
    
    @Override
    public void setArmor(final ItemStack item) {
        if (item != null && !item.getType().name().equals("LEATHER_HORSE_ARMOR") && item.getType() != EnumSelector.find((Class<Enum>)Material.class, "IRON_BARDING", "IRON_HORSE_ARMOR") && item.getType() != EnumSelector.find((Class<Enum>)Material.class, "GOLD_BARDING", "GOLDEN_HORSE_ARMOR") && item.getType() != EnumSelector.find((Class<Enum>)Material.class, "DIAMOND_BARDING", "DIAMOND_HORSE_ARMOR")) {
            return;
        }
        this.armor = item;
        if (this.armor != null) {
            this.armor.setAmount(1);
        }
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
        }
    }
    
    @Override
    public ItemStack getChest() {
        return this.chest;
    }
    
    @Override
    public boolean hasChest() {
        return this.chest != null;
    }
    
    @Override
    public void setChest(final ItemStack item) {
        if (item != null && item.getType() != Material.CHEST && item.getType() != Material.TRAPPED_CHEST) {
            return;
        }
        this.chest = item;
        if (this.chest != null) {
            this.chest.setAmount(1);
        }
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
        }
    }
    
    @Override
    public ItemStack getSaddle() {
        return this.saddle;
    }
    
    @Override
    public boolean hasSaddle() {
        return this.saddle != null;
    }
    
    @Override
    public void setSaddle(final ItemStack item) {
        if (item != null && item.getType() != Material.SADDLE) {
            return;
        }
        this.saddle = item;
        if (this.saddle != null) {
            this.saddle.setAmount(1);
        }
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
        }
    }
    
    @Override
    public TagCompound writeExtendedInfo() {
        final TagCompound info = super.writeExtendedInfo();
        info.getCompoundData().put("Type", new TagByte(this.getHorseType()));
        info.getCompoundData().put("Variant", new TagInt(this.getVariant()));
        if (this.hasArmor()) {
            info.getCompoundData().put("Armor", MyPetApi.getPlatformHelper().itemStackToCompund(this.getArmor()));
        }
        info.getCompoundData().put("Age", new TagInt(this.getAge()));
        if (this.hasChest()) {
            info.getCompoundData().put("Chest", MyPetApi.getPlatformHelper().itemStackToCompund(this.getChest()));
        }
        if (this.hasSaddle()) {
            info.getCompoundData().put("Saddle", MyPetApi.getPlatformHelper().itemStackToCompund(this.getSaddle()));
        }
        return info;
    }
    
    @Override
    public void readExtendedInfo(final TagCompound info) {
        if (info.containsKey("Type")) {
            this.setHorseType(info.getAs("Type", TagByte.class).getByteData());
        }
        if (info.containsKey("Baby")) {
            this.setBaby(info.getAs("Baby", TagByte.class).getBooleanData());
        }
        if (info.containsKey("Variant")) {
            this.setVariant(info.getAs("Variant", TagInt.class).getIntData());
        }
        if (info.containsKeyAs("Armor", TagInt.class)) {
            final int armorType = info.getAs("Armor", TagInt.class).getIntData();
            if (armorType != 0) {}
        }
        else if (info.containsKeyAs("Armor", TagCompound.class)) {
            final TagCompound itemTag = info.get("Armor");
            try {
                final ItemStack item = MyPetApi.getPlatformHelper().compundToItemStack(itemTag);
                this.setArmor(item);
            }
            catch (final Exception e) {
                MyPetApi.getLogger().warning("Could not load Armor item from pet data!");
            }
        }
        if (info.containsKey("Age")) {
            this.setAge(info.getAs("Age", TagInt.class).getIntData());
        }
        if (info.containsKeyAs("Chest", TagByte.class)) {
            final boolean chest = info.getAs("Chest", TagByte.class).getBooleanData();
            if (chest) {
                final ItemStack item = new ItemStack(Material.CHEST);
                this.setChest(item);
            }
        }
        else if (info.containsKeyAs("Chest", TagCompound.class)) {
            final TagCompound itemTag = info.get("Chest");
            try {
                final ItemStack item = MyPetApi.getPlatformHelper().compundToItemStack(itemTag);
                this.setChest(item);
            }
            catch (final Exception e) {
                MyPetApi.getLogger().warning("Could not load Chest item from pet data!");
            }
        }
        if (info.containsKeyAs("Saddle", TagByte.class)) {
            final boolean saddle = info.getAs("Saddle", TagByte.class).getBooleanData();
            if (saddle) {
                final ItemStack item = new ItemStack(Material.SADDLE);
                this.setSaddle(item);
            }
        }
        else if (info.containsKeyAs("Saddle", TagCompound.class)) {
            final TagCompound itemTag = info.get("Saddle");
            try {
                final ItemStack item = MyPetApi.getPlatformHelper().compundToItemStack(itemTag);
                this.setSaddle(item);
            }
            catch (final Exception e) {
                MyPetApi.getLogger().warning("Could not load Saddle item from pet data!");
            }
        }
    }
    
    @Override
    public byte getHorseType() {
        return this.horseType;
    }
    
    @Override
    public void setHorseType(byte horseType) {
        horseType = (byte)Math.min(Math.max(0, horseType), 4);
        this.horseType = horseType;
        if (horseType != 0) {
            this.setVariant(0);
        }
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
        }
    }
    
    @Override
    public MyPetType getPetType() {
        return MyPetType.Horse;
    }
    
    @Override
    public int getVariant() {
        return this.variant;
    }
    
    @Override
    public void setVariant(final int variant) {
        if (this.horseType != 0) {
            this.variant = 0;
        }
        else if (variant >= 0 && variant <= 6) {
            this.variant = variant;
        }
        else if (variant >= 256 && variant <= 262) {
            this.variant = variant;
        }
        else if (variant >= 512 && variant <= 518) {
            this.variant = variant;
        }
        else if (variant >= 768 && variant <= 774) {
            this.variant = variant;
        }
        else if (variant >= 1024 && variant <= 1030) {
            this.variant = variant;
        }
        else {
            this.variant = 0;
        }
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
        }
    }
    
    @Override
    public boolean isBaby() {
        return this.baby;
    }
    
    @Override
    public void setBaby(final boolean flag) {
        this.baby = flag;
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
        }
    }
    
    @Override
    public String toString() {
        return "MyHorse{owner=" + this.getOwner().getName() + ", name=" + ChatColor.stripColor(this.petName) + ", exp=" + this.experience.getExp() + "/" + this.experience.getRequiredExp() + ", lv=" + this.experience.getLevel() + ", status=" + this.status.name() + ", skilltree=" + ((this.skilltree != null) ? this.skilltree.getName() : "-") + ", worldgroup=" + this.worldGroup + ", type=" + this.horseType + ", variant=" + this.variant + ", armor=" + this.armor + ", saddle=" + this.saddle + ", chest=" + this.chest + "}";
    }
}

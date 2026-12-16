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
import org.bukkit.Material;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import org.bukkit.inventory.ItemStack;
import de.Keyle.MyPet.entity.MyPet;

public class MyTraderLlama extends MyPet implements de.Keyle.MyPet.api.entity.types.MyTraderLlama
{
    public boolean baby;
    protected byte horseType;
    protected int variant;
    public ItemStack armor;
    public ItemStack chest;
    public ItemStack decor;
    
    public MyTraderLlama(final MyPetPlayer petOwner) {
        super(petOwner);
        this.baby = false;
        this.horseType = 0;
        this.variant = 0;
        this.armor = null;
        this.chest = null;
        this.decor = null;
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
    public ItemStack getDecor() {
        return this.decor;
    }
    
    @Override
    public boolean hasDecor() {
        return this.decor != null;
    }
    
    @Override
    public void setDecor(final ItemStack item) {
        if (item != null) {
            final String name = item.getType().name();
            switch (name) {
                case "CARPET":
                case "RED_CARPET":
                case "BLACK_CARPET":
                case "CYAN_CARPET":
                case "BLUE_CARPET":
                case "BROWN_CARPET":
                case "GRAY_CARPET":
                case "GREEN_CARPET":
                case "LIME_CARPET":
                case "PINK_CARPET":
                case "ORANGE_CARPET":
                case "MAGENTA_CARPET":
                case "LIGHT_GRAY_CARPET":
                case "LIGHT_BLUE_CARPET":
                case "PURPLE_CARPET":
                case "WHITE_CARPET":
                case "YELLOW_CARPET": {
                    break;
                }
                default: {
                    return;
                }
            }
        }
        this.decor = item;
        if (this.decor != null) {
            this.decor.setAmount(1);
        }
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
        }
    }
    
    @Override
    public TagCompound writeExtendedInfo() {
        final TagCompound info = super.writeExtendedInfo();
        info.getCompoundData().put("Variant", new TagInt(this.getVariant()));
        info.getCompoundData().put("Baby", new TagByte(this.isBaby()));
        if (this.hasChest()) {
            info.getCompoundData().put("Chest", MyPetApi.getPlatformHelper().itemStackToCompund(this.getChest()));
        }
        if (this.hasDecor()) {
            info.getCompoundData().put("Decor", MyPetApi.getPlatformHelper().itemStackToCompund(this.getDecor()));
        }
        return info;
    }
    
    @Override
    public void readExtendedInfo(final TagCompound info) {
        if (info.containsKey("Baby")) {
            this.setBaby(info.getAs("Baby", TagByte.class).getBooleanData());
        }
        if (info.containsKey("Variant")) {
            this.setVariant(info.getAs("Variant", TagInt.class).getIntData());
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
        if (info.containsKeyAs("Decor", TagCompound.class)) {
            final TagCompound itemTag = info.get("Decor");
            try {
                final ItemStack item = MyPetApi.getPlatformHelper().compundToItemStack(itemTag);
                this.setDecor(item);
            }
            catch (final Exception e) {
                MyPetApi.getLogger().warning("Could not load Decor item from pet data!");
            }
        }
    }
    
    @Override
    public MyPetType getPetType() {
        return MyPetType.TraderLlama;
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
        return "MyTraderLlama{owner=" + this.getOwner().getName() + ", name=" + ChatColor.stripColor(this.petName) + ", exp=" + this.experience.getExp() + "/" + this.experience.getRequiredExp() + ", lv=" + this.experience.getLevel() + ", status=" + this.status.name() + ", skilltree=" + ((this.skilltree != null) ? this.skilltree.getName() : "-") + ", worldgroup=" + this.worldGroup + ", type=" + this.horseType + ", variant=" + this.variant + ", armor=" + this.armor + ", decor=" + this.decor + ", chest=" + this.chest + "}";
    }
}

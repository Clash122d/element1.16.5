// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.entity.types;

import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.entity.MyPetType;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.util.nbt.TagByte;
import de.Keyle.MyPet.util.nbt.TagCompound;
import org.bukkit.Material;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import org.bukkit.inventory.ItemStack;
import de.Keyle.MyPet.entity.MyPet;

public class MyDonkey extends MyPet implements de.Keyle.MyPet.api.entity.types.MyDonkey
{
    public boolean baby;
    public ItemStack chest;
    public ItemStack saddle;
    
    public MyDonkey(final MyPetPlayer petOwner) {
        super(petOwner);
        this.baby = false;
        this.chest = null;
        this.saddle = null;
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
        info.getCompoundData().put("Baby", new TagByte(this.isBaby()));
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
        if (info.containsKey("Baby")) {
            this.setBaby(info.getAs("Baby", TagByte.class).getBooleanData());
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
    public MyPetType getPetType() {
        return MyPetType.Donkey;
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
        return "MyMule{owner=" + this.getOwner().getName() + ", name=" + ChatColor.stripColor(this.petName) + ", exp=" + this.experience.getExp() + "/" + this.experience.getRequiredExp() + ", lv=" + this.experience.getLevel() + ", status=" + this.status.name() + ", skilltree=" + ((this.skilltree != null) ? this.skilltree.getName() : "-") + ", worldgroup=" + this.worldGroup + ", chest=" + this.chest + "}";
    }
}

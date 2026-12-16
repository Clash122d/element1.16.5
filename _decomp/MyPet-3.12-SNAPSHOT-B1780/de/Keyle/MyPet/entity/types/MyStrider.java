// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.entity.types;

import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.entity.MyPetType;
import org.bukkit.Material;
import de.Keyle.MyPet.util.nbt.TagByte;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.util.nbt.TagCompound;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import org.bukkit.inventory.ItemStack;
import de.Keyle.MyPet.entity.MyPet;

public class MyStrider extends MyPet implements de.Keyle.MyPet.api.entity.types.MyStrider
{
    protected boolean isBaby;
    public ItemStack saddle;
    
    public MyStrider(final MyPetPlayer petOwner) {
        super(petOwner);
        this.isBaby = false;
        this.saddle = null;
    }
    
    @Override
    public TagCompound writeExtendedInfo() {
        final TagCompound info = super.writeExtendedInfo();
        if (this.hasSaddle()) {
            info.getCompoundData().put("Saddle", MyPetApi.getPlatformHelper().itemStackToCompund(this.getSaddle()));
        }
        info.getCompoundData().put("Baby", new TagByte(this.isBaby()));
        return info;
    }
    
    @Override
    public void readExtendedInfo(final TagCompound info) {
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
        if (info.containsKey("Baby")) {
            this.setBaby(info.getAs("Baby", TagByte.class).getBooleanData());
        }
    }
    
    @Override
    public MyPetType getPetType() {
        return MyPetType.Strider;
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
    public String toString() {
        return "MyStrider{owner=" + this.getOwner().getName() + ", name=" + ChatColor.stripColor(this.petName) + ", exp=" + this.experience.getExp() + "/" + this.experience.getRequiredExp() + ", lv=" + this.experience.getLevel() + ", status=" + this.status.name() + ", skilltree=" + ((this.skilltree != null) ? this.skilltree.getName() : "-") + ", worldgroup=" + this.worldGroup + ", saddle=" + this.hasSaddle() + ", baby=" + this.isBaby() + "}";
    }
}

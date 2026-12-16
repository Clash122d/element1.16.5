// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.entity.types;

import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.util.EnumSelector;
import org.bukkit.Material;
import de.Keyle.MyPet.api.entity.MyPetType;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.util.nbt.TagCompound;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import org.bukkit.inventory.ItemStack;
import de.Keyle.MyPet.entity.MyPet;

public class MyIronGolem extends MyPet implements de.Keyle.MyPet.api.entity.types.MyIronGolem
{
    protected ItemStack flower;
    
    public MyIronGolem(final MyPetPlayer petOwner) {
        super(petOwner);
    }
    
    @Override
    public TagCompound writeExtendedInfo() {
        final TagCompound info = super.writeExtendedInfo();
        if (this.hasFlower()) {
            info.getCompoundData().put("Flower", MyPetApi.getPlatformHelper().itemStackToCompund(this.getFlower()));
        }
        return info;
    }
    
    @Override
    public void readExtendedInfo(final TagCompound info) {
        if (info.containsKeyAs("Flower", TagCompound.class)) {
            final TagCompound itemTag = info.get("Flower");
            try {
                final ItemStack item = MyPetApi.getPlatformHelper().compundToItemStack(itemTag);
                this.setFlower(item);
            }
            catch (final Exception e) {
                MyPetApi.getLogger().warning("Could not load Flower item from pet data!");
            }
        }
    }
    
    @Override
    public MyPetType getPetType() {
        return MyPetType.IronGolem;
    }
    
    @Override
    public ItemStack getFlower() {
        return this.flower;
    }
    
    @Override
    public boolean hasFlower() {
        return this.flower != null;
    }
    
    @Override
    public void setFlower(final ItemStack item) {
        if (item != null && item.getType() != EnumSelector.find((Class<Enum>)Material.class, "RED_ROSE", "POPPY") && item.getData().getData() == 0) {
            return;
        }
        this.flower = item;
        if (this.flower != null) {
            this.flower.setAmount(1);
        }
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
        }
    }
    
    @Override
    public String toString() {
        return "MyIronGolem{owner=" + this.getOwner().getName() + ", name=" + ChatColor.stripColor(this.petName) + ", exp=" + this.experience.getExp() + "/" + this.experience.getRequiredExp() + ", lv=" + this.experience.getLevel() + ", status=" + this.status.name() + ", skilltree=" + ((this.skilltree != null) ? this.skilltree.getName() : "-") + ", worldgroup=" + this.worldGroup + "}";
    }
}

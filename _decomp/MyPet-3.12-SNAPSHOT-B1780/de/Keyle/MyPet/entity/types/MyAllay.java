// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.entity.types;

import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.util.nbt.TagCompound;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.entity.MyPetType;
import java.util.HashMap;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.api.entity.EquipmentSlot;
import java.util.Map;
import org.bukkit.inventory.ItemStack;
import de.Keyle.MyPet.entity.MyPet;

public class MyAllay extends MyPet implements de.Keyle.MyPet.api.entity.types.MyAllay
{
    protected ItemStack leItem;
    protected Map<EquipmentSlot, ItemStack> equipment;
    protected boolean isGlowing;
    
    public MyAllay(final MyPetPlayer petOwner) {
        super(petOwner);
        this.equipment = new HashMap<EquipmentSlot, ItemStack>();
        this.isGlowing = false;
    }
    
    @Override
    public MyPetType getPetType() {
        return MyPetType.Allay;
    }
    
    @Override
    public String toString() {
        return "MyAllay{owner=" + this.getOwner().getName() + ", name=" + ChatColor.stripColor(this.petName) + ", exp=" + this.experience.getExp() + "/" + this.experience.getRequiredExp() + ", lv=" + this.experience.getLevel() + ", status=" + this.status.name() + ", skilltree=" + ((this.skilltree != null) ? this.skilltree.getName() : "-") + ", worldgroup=" + this.worldGroup + "}";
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
        return (slot == EquipmentSlot.MainHand) ? this.leItem : null;
    }
    
    @Override
    public void setEquipment(final EquipmentSlot slot, ItemStack item) {
        if (slot == EquipmentSlot.MainHand) {
            if (item == null) {
                this.leItem = null;
                this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
                return;
            }
            item = item.clone();
            item.setAmount(1);
            this.leItem = item;
            if (this.status == PetState.Here) {
                this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
            }
        }
    }
    
    @Override
    public void dropEquipment() {
        if (this.getStatus() == PetState.Here && this.leItem != null && this.leItem.getType() != Material.AIR) {
            final Location dropLocation = this.getLocation().get();
            dropLocation.getWorld().dropItem(dropLocation, this.leItem);
        }
    }
    
    @Override
    public TagCompound writeExtendedInfo() {
        final TagCompound info = super.writeExtendedInfo();
        if (this.getEquipment(EquipmentSlot.MainHand) != null && this.getEquipment(EquipmentSlot.MainHand).getType() != Material.AIR) {
            final TagCompound item = MyPetApi.getPlatformHelper().itemStackToCompund(this.getEquipment(EquipmentSlot.MainHand));
            info.getCompoundData().put("LeItem", item);
        }
        return info;
    }
    
    @Override
    public void readExtendedInfo(final TagCompound info) {
        if (info.containsKey("LeItem")) {
            final TagCompound item = info.getAs("LeItem", TagCompound.class);
            try {
                final ItemStack itemStack = MyPetApi.getPlatformHelper().compundToItemStack(item);
                this.setEquipment(EquipmentSlot.MainHand, itemStack);
            }
            catch (final Exception e) {
                MyPetApi.getLogger().warning("Could not load Equipment item from pet data!");
            }
        }
    }
}

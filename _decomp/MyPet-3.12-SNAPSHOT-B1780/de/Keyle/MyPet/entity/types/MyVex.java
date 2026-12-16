// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.entity.types;

import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import java.util.Iterator;
import org.bukkit.Location;
import de.Keyle.MyPet.util.nbt.TagByte;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.Material;
import de.Keyle.MyPet.util.nbt.TagCompound;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.entity.MyPetType;
import java.util.HashMap;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import org.bukkit.inventory.ItemStack;
import de.Keyle.MyPet.api.entity.EquipmentSlot;
import java.util.Map;
import de.Keyle.MyPet.entity.MyPet;

public class MyVex extends MyPet implements de.Keyle.MyPet.api.entity.types.MyVex
{
    protected Map<EquipmentSlot, ItemStack> equipment;
    protected boolean isGlowing;
    
    public MyVex(final MyPetPlayer petOwner) {
        super(petOwner);
        this.equipment = new HashMap<EquipmentSlot, ItemStack>();
        this.isGlowing = false;
    }
    
    @Override
    public MyPetType getPetType() {
        return MyPetType.Vex;
    }
    
    @Override
    public String toString() {
        return "MyVex{owner=" + this.getOwner().getName() + ", name=" + ChatColor.stripColor(this.petName) + ", exp=" + this.experience.getExp() + "/" + this.experience.getRequiredExp() + ", lv=" + this.experience.getLevel() + ", status=" + this.status.name() + ", skilltree=" + ((this.skilltree != null) ? this.skilltree.getName() : "-") + ", worldgroup=" + this.worldGroup + "}";
    }
    
    @Override
    public TagCompound writeExtendedInfo() {
        final TagCompound info = super.writeExtendedInfo();
        if (this.getEquipment(EquipmentSlot.MainHand) != null && this.getEquipment(EquipmentSlot.MainHand).getType() != Material.AIR) {
            final TagCompound item = MyPetApi.getPlatformHelper().itemStackToCompund(this.getEquipment(EquipmentSlot.MainHand));
            info.getCompoundData().put("Weapon", item);
        }
        info.getCompoundData().put("Glowing", new TagByte(this.isGlowing()));
        return info;
    }
    
    @Override
    public void readExtendedInfo(final TagCompound info) {
        if (info.containsKey("Weapon")) {
            final TagCompound item = info.getAs("Weapon", TagCompound.class);
            try {
                final ItemStack itemStack = MyPetApi.getPlatformHelper().compundToItemStack(item);
                this.setEquipment(EquipmentSlot.MainHand, itemStack);
            }
            catch (final Exception e) {
                MyPetApi.getLogger().warning("Could not load Weapon item from pet data!");
            }
        }
        if (info.containsKey("Glowing")) {
            this.setGlowing(info.getAs("Glowing", TagByte.class).getBooleanData());
        }
    }
    
    @Override
    public boolean isGlowing() {
        return this.isGlowing;
    }
    
    @Override
    public void setGlowing(final boolean flag) {
        this.isGlowing = flag;
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
        }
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
}

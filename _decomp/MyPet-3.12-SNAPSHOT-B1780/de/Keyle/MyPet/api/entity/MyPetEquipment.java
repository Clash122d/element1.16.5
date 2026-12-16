// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity;

import org.bukkit.inventory.ItemStack;

public interface MyPetEquipment
{
    ItemStack[] getEquipment();
    
    ItemStack getEquipment(final EquipmentSlot p0);
    
    void setEquipment(final EquipmentSlot p0, final ItemStack p1);
    
    void dropEquipment();
}

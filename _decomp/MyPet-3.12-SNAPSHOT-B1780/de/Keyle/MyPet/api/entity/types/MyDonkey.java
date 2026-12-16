// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity.types;

import org.bukkit.inventory.ItemStack;
import de.Keyle.MyPet.api.entity.DefaultInfo;
import de.Keyle.MyPet.api.entity.MyPetBaby;
import de.Keyle.MyPet.api.entity.MyPet;

@DefaultInfo(food = { "sugar", "wheat", "apple" }, leashFlags = { "Tamed" })
public interface MyDonkey extends MyPet, MyPetBaby
{
    ItemStack getChest();
    
    boolean hasChest();
    
    void setChest(final ItemStack p0);
    
    ItemStack getSaddle();
    
    boolean hasSaddle();
    
    void setSaddle(final ItemStack p0);
}

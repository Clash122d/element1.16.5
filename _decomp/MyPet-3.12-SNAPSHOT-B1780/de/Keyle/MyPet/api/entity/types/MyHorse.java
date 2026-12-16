// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity.types;

import org.bukkit.inventory.ItemStack;
import de.Keyle.MyPet.api.entity.DefaultInfo;
import de.Keyle.MyPet.api.entity.MyPetBaby;
import de.Keyle.MyPet.api.entity.MyPet;

@DefaultInfo(food = { "sugar", "wheat", "apple" }, leashFlags = { "Tamed" })
public interface MyHorse extends MyPet, MyPetBaby
{
    ItemStack getArmor();
    
    boolean hasArmor();
    
    void setArmor(final ItemStack p0);
    
    ItemStack getChest();
    
    boolean hasChest();
    
    void setChest(final ItemStack p0);
    
    ItemStack getSaddle();
    
    boolean hasSaddle();
    
    void setSaddle(final ItemStack p0);
    
    byte getHorseType();
    
    void setHorseType(final byte p0);
    
    int getVariant();
    
    void setVariant(final int p0);
}

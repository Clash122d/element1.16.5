// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity.types;

import org.bukkit.inventory.ItemStack;
import de.Keyle.MyPet.api.entity.DefaultInfo;
import de.Keyle.MyPet.api.entity.MyPetBaby;
import de.Keyle.MyPet.api.entity.MyPet;

@DefaultInfo(food = { "wheat" }, leashFlags = { "Tamed" })
public interface MyTraderLlama extends MyPet, MyPetBaby
{
    ItemStack getChest();
    
    boolean hasChest();
    
    void setChest(final ItemStack p0);
    
    ItemStack getDecor();
    
    boolean hasDecor();
    
    void setDecor(final ItemStack p0);
    
    int getVariant();
    
    void setVariant(final int p0);
}

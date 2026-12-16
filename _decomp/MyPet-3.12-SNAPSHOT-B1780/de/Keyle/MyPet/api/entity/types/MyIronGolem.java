// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity.types;

import org.bukkit.inventory.ItemStack;
import de.Keyle.MyPet.api.entity.DefaultInfo;
import de.Keyle.MyPet.api.entity.MyPet;

@DefaultInfo(food = { "iron_ingot" }, leashFlags = { "UserCreated" })
public interface MyIronGolem extends MyPet
{
    ItemStack getFlower();
    
    boolean hasFlower();
    
    void setFlower(final ItemStack p0);
}

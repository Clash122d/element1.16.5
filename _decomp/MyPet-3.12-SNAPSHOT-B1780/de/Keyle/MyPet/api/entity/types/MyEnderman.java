// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity.types;

import org.bukkit.inventory.ItemStack;
import de.Keyle.MyPet.api.entity.DefaultInfo;
import de.Keyle.MyPet.api.entity.MyPet;

@DefaultInfo(food = { "soul_sand" })
public interface MyEnderman extends MyPet
{
    boolean isScreaming();
    
    void setScreaming(final boolean p0);
    
    boolean hasBlock();
    
    ItemStack getBlock();
    
    void setBlock(final ItemStack p0);
}

// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity.types;

import org.bukkit.inventory.ItemStack;
import de.Keyle.MyPet.api.entity.DefaultInfo;
import de.Keyle.MyPet.api.entity.MyPetLavaEntity;
import de.Keyle.MyPet.api.entity.MyPetBaby;
import de.Keyle.MyPet.api.entity.MyPet;

@DefaultInfo(food = { "warped_fungus" })
public interface MyStrider extends MyPet, MyPetBaby, MyPetLavaEntity
{
    ItemStack getSaddle();
    
    boolean hasSaddle();
    
    void setSaddle(final ItemStack p0);
}

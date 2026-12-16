// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity.types;

import org.bukkit.DyeColor;
import de.Keyle.MyPet.api.entity.DefaultInfo;
import de.Keyle.MyPet.api.entity.MyPetBaby;
import de.Keyle.MyPet.api.entity.MyPet;

@DefaultInfo(food = { "wheat" })
public interface MySheep extends MyPet, MyPetBaby
{
    DyeColor getColor();
    
    void setColor(final DyeColor p0);
    
    boolean isSheared();
    
    void setSheared(final boolean p0);
}

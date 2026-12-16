// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity.types;

import org.bukkit.DyeColor;
import de.Keyle.MyPet.api.entity.DefaultInfo;
import de.Keyle.MyPet.api.entity.MyPetBaby;
import de.Keyle.MyPet.api.entity.MyPet;

@DefaultInfo(food = { "beef", "mutton" }, leashFlags = { "Tamed" })
public interface MyWolf extends MyPet, MyPetBaby
{
    DyeColor getCollarColor();
    
    void setCollarColor(final DyeColor p0);
    
    boolean isAngry();
    
    void setAngry(final boolean p0);
    
    boolean isTamed();
    
    void setTamed(final boolean p0);
    
    String getVariant();
    
    void setVariant(final String p0);
}

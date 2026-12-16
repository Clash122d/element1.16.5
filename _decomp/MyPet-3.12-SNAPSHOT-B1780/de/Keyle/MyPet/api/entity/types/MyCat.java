// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity.types;

import org.bukkit.DyeColor;
import org.bukkit.entity.Cat;
import de.Keyle.MyPet.api.entity.DefaultInfo;
import de.Keyle.MyPet.api.entity.MyPetBaby;
import de.Keyle.MyPet.api.entity.MyPet;

@DefaultInfo(food = { "cod" }, leashFlags = { "Tamed" })
public interface MyCat extends MyPet, MyPetBaby
{
    Cat.Type getCatType();
    
    void setCatType(final Cat.Type p0);
    
    DyeColor getCollarColor();
    
    void setCollarColor(final DyeColor p0);
    
    boolean isTamed();
    
    void setTamed(final boolean p0);
}

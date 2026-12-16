// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity.types;

import de.Keyle.MyPet.api.entity.DefaultInfo;
import de.Keyle.MyPet.api.entity.MyPetBaby;
import de.Keyle.MyPet.api.entity.MyPet;

@DefaultInfo(food = { "tropical_fish" })
public interface MyAxolotl extends MyPet, MyPetBaby
{
    int getVariant();
    
    void setVariant(final int p0);
}

// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity.types;

import de.Keyle.MyPet.api.entity.DefaultInfo;
import de.Keyle.MyPet.api.entity.MyPet;

@DefaultInfo(food = { "seagrass" })
public interface MyTropicalFish extends MyPet
{
    int getVariant();
    
    void setVariant(final int p0);
}

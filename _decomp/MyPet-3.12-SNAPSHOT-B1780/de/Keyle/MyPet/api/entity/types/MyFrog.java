// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity.types;

import de.Keyle.MyPet.api.entity.DefaultInfo;
import de.Keyle.MyPet.api.entity.MyPet;

@DefaultInfo(food = { "slime_ball" })
public interface MyFrog extends MyPet
{
    void setFrogVariant(final int p0);
    
    int getFrogVariant();
}

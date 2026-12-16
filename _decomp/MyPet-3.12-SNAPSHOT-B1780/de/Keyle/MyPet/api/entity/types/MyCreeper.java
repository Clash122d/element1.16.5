// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity.types;

import de.Keyle.MyPet.api.entity.DefaultInfo;
import de.Keyle.MyPet.api.entity.MyPet;

@DefaultInfo(food = { "gunpowder" })
public interface MyCreeper extends MyPet
{
    boolean isPowered();
    
    void setPowered(final boolean p0);
}

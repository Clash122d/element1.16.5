// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity.types;

import de.Keyle.MyPet.api.entity.DefaultInfo;
import de.Keyle.MyPet.api.entity.MyPet;

@DefaultInfo(food = { "sugar" })
public interface MyGuardian extends MyPet
{
    boolean isElder();
    
    void setElder(final boolean p0);
}

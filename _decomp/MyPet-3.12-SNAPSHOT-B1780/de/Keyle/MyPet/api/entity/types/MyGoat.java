// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity.types;

import de.Keyle.MyPet.api.entity.DefaultInfo;
import de.Keyle.MyPet.api.entity.MyPetBaby;
import de.Keyle.MyPet.api.entity.MyPet;

@DefaultInfo(food = { "wheat" })
public interface MyGoat extends MyPet, MyPetBaby
{
    boolean isScreaming();
    
    void setScreaming(final boolean p0);
    
    boolean hasLeftHorn();
    
    boolean hasRightHorn();
    
    void setLeftHorn(final boolean p0);
    
    void setRightHorn(final boolean p0);
}

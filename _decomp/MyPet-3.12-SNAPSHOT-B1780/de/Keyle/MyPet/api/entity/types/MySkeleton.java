// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity.types;

import de.Keyle.MyPet.api.entity.DefaultInfo;
import de.Keyle.MyPet.api.entity.MyPetEquipment;
import de.Keyle.MyPet.api.entity.MyPet;

@DefaultInfo(food = { "bone" })
public interface MySkeleton extends MyPet, MyPetEquipment
{
    boolean isWither();
    
    void setWither(final boolean p0);
    
    boolean isStray();
    
    void setStray(final boolean p0);
    
    boolean isBogged();
    
    void setBogged(final boolean p0);
    
    int getType();
    
    void setType(final int p0);
}

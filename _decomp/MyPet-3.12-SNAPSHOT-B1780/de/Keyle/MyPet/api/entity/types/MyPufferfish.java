// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity.types;

import de.Keyle.MyPet.api.entity.DefaultInfo;
import de.Keyle.MyPet.api.entity.MyPet;

@DefaultInfo(food = { "seagrass" })
public interface MyPufferfish extends MyPet
{
    void setPuffState(final PuffState p0);
    
    PuffState getPuffState();
    
    public enum PuffState
    {
        Unpuffed, 
        SemiPuffed, 
        FullyPuffed;
    }
}

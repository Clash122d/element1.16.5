// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity.types;

import de.Keyle.MyPet.util.nbt.TagCompound;
import de.Keyle.MyPet.api.entity.DefaultInfo;
import de.Keyle.MyPet.api.entity.MyPet;

@DefaultInfo(food = { "apple" })
public interface MyWanderingTrader extends MyPet
{
    void setOriginalData(final TagCompound p0);
    
    TagCompound getOriginalData();
    
    boolean hasOriginalData();
}

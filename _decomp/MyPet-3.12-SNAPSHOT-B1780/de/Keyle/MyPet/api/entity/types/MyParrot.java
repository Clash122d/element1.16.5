// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity.types;

import de.Keyle.MyPet.api.entity.DefaultInfo;
import de.Keyle.MyPet.api.entity.MyPetFlyingEntity;
import de.Keyle.MyPet.api.entity.MyPet;

@DefaultInfo(food = { "cookie", "sweet_berries" }, leashFlags = { "Tamed" })
public interface MyParrot extends MyPet, MyPetFlyingEntity
{
    int getVariant();
    
    void setVariant(final int p0);
}

// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity.types;

import de.Keyle.MyPet.api.entity.DefaultInfo;
import de.Keyle.MyPet.api.entity.MyPetFlyingEntity;
import de.Keyle.MyPet.api.entity.MyPetBaby;
import de.Keyle.MyPet.api.entity.MyPet;

@DefaultInfo(food = { "poppy", "dandelion", "blue_orchid", "allium", "azure_bluet", "red_tulip", "orange_tulip", "white_tulip", "pink_tulip", "oxeye_daisy", "cornflower", "lily_of_the_valley", "wither_rose" })
public interface MyBee extends MyPet, MyPetBaby, MyPetFlyingEntity
{
    boolean hasNectar();
    
    void setHasNectar(final boolean p0);
    
    boolean hasStung();
    
    void setHasStung(final boolean p0);
    
    boolean isAngry();
    
    void setAngry(final boolean p0);
}

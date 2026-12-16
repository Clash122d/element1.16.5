// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity.types;

import de.Keyle.MyPet.api.entity.DefaultInfo;
import de.Keyle.MyPet.api.entity.MyPetBaby;
import de.Keyle.MyPet.api.entity.MyPetEquipment;
import de.Keyle.MyPet.api.entity.MyPet;

@DefaultInfo(food = { "rotten_flesh" })
public interface MyZombieVillager extends MyPet, MyPetEquipment, MyPetBaby
{
    int getProfession();
    
    void setProfession(final int p0);
    
    MyVillager.Type getType();
    
    void setType(final MyVillager.Type p0);
    
    int getTradingLevel();
    
    void setTradingLevel(final int p0);
}

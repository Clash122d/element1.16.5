// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity.types;

import de.Keyle.MyPet.api.entity.DefaultInfo;
import de.Keyle.MyPet.api.entity.MyPetBaby;
import de.Keyle.MyPet.api.entity.MyPetEquipment;
import de.Keyle.MyPet.api.entity.MyPet;

@DefaultInfo(food = { "rotten_flesh" })
public interface MyZombie extends MyPet, MyPetEquipment, MyPetBaby
{
    boolean isHusk();
    
    void setHusk(final boolean p0);
    
    boolean isVillager();
    
    void setVillager(final boolean p0);
    
    void setProfession(final int p0);
    
    int getProfession();
    
    int getType();
    
    void setType(final int p0);
    
    Type getZombieType();
    
    void setZombieType(final Type p0);
    
    public enum Type
    {
        NORMAL, 
        HUSK, 
        VILLAGER;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity.types;

import org.bukkit.entity.Fox;
import de.Keyle.MyPet.api.entity.DefaultInfo;
import de.Keyle.MyPet.api.entity.MyPetEquipment;
import de.Keyle.MyPet.api.entity.MyPetBaby;
import de.Keyle.MyPet.api.entity.MyPet;

@DefaultInfo(food = { "sweet_berries" })
public interface MyFox extends MyPet, MyPetBaby, MyPetEquipment
{
    Fox.Type getFoxType();
    
    void setFoxType(final Fox.Type p0);
}

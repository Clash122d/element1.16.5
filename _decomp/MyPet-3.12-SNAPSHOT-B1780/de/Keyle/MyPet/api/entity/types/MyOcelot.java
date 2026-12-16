// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity.types;

import org.bukkit.entity.Ocelot;
import de.Keyle.MyPet.api.entity.DefaultInfo;
import de.Keyle.MyPet.api.entity.MyPetBaby;
import de.Keyle.MyPet.api.entity.MyPet;

@DefaultInfo(food = { "cod", "salmon" })
public interface MyOcelot extends MyPet, MyPetBaby
{
    Ocelot.Type getCatType();
    
    void setCatType(final Ocelot.Type p0);
}

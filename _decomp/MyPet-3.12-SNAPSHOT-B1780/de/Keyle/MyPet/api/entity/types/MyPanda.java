// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity.types;

import org.bukkit.entity.Panda;
import de.Keyle.MyPet.api.entity.DefaultInfo;
import de.Keyle.MyPet.api.entity.MyPetBaby;
import de.Keyle.MyPet.api.entity.MyPet;

@DefaultInfo(food = { "bamboo" })
public interface MyPanda extends MyPet, MyPetBaby
{
    Panda.Gene getMainGene();
    
    void setMainGene(final Panda.Gene p0);
    
    Panda.Gene getHiddenGene();
    
    void setHiddenGene(final Panda.Gene p0);
}

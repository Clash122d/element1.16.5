// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity.types;

import de.Keyle.MyPet.api.entity.DefaultInfo;
import de.Keyle.MyPet.api.entity.MyPetLavaEntity;
import de.Keyle.MyPet.api.entity.MyPetEquipment;
import de.Keyle.MyPet.api.entity.MyPet;

@DefaultInfo(food = { "bone" })
public interface MyWitherSkeleton extends MyPet, MyPetEquipment, MyPetLavaEntity
{
}

// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity.types;

import de.Keyle.MyPet.api.entity.DefaultInfo;
import de.Keyle.MyPet.api.entity.MyPetFlyingEntity;
import de.Keyle.MyPet.api.entity.MyPetLavaEntity;
import de.Keyle.MyPet.api.entity.MyPet;

@DefaultInfo(food = { "end_stone" }, leashFlags = { "Impossible" })
public interface MyEnderDragon extends MyPet, MyPetLavaEntity, MyPetFlyingEntity
{
}

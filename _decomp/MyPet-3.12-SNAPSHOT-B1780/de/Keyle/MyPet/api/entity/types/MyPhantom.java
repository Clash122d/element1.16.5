// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity.types;

import de.Keyle.MyPet.api.entity.DefaultInfo;
import de.Keyle.MyPet.api.entity.MyPetFlyingEntity;
import de.Keyle.MyPet.api.entity.MyPetSize;
import de.Keyle.MyPet.api.entity.MyPet;

@DefaultInfo(food = { "rotten_flesh" })
public interface MyPhantom extends MyPet, MyPetSize, MyPetFlyingEntity
{
}

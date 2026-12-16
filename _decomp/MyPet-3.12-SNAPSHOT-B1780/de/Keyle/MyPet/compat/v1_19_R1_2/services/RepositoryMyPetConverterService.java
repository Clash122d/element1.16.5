// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_19_R1_2.services;

import de.Keyle.MyPet.util.nbt.TagCompound;
import de.Keyle.MyPet.api.entity.MyPetType;
import de.Keyle.MyPet.api.entity.StoredMyPet;
import de.Keyle.MyPet.api.util.service.Load;

@Load(Load.State.AfterHooks)
public class RepositoryMyPetConverterService extends de.Keyle.MyPet.api.util.service.types.RepositoryMyPetConverterService
{
    public void v1_19_R1_2(final StoredMyPet pet) {
        final TagCompound info = pet.getInfo();
        switch (pet.getPetType()) {
            case PigZombie: {
                pet.setPetType(MyPetType.ZombifiedPiglin);
                break;
            }
        }
        pet.setInfo(info);
    }
}

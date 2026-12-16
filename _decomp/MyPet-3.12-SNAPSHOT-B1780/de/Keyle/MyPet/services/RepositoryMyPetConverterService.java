// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.services;

import de.Keyle.MyPet.util.nbt.TagCompound;
import de.Keyle.MyPet.util.nbt.TagBase;
import de.Keyle.MyPet.util.nbt.TagInt;
import de.Keyle.MyPet.api.entity.MyPetType;
import de.Keyle.MyPet.util.nbt.TagByte;
import de.Keyle.MyPet.api.entity.StoredMyPet;
import de.Keyle.MyPet.api.util.service.Load;

@Load(Load.State.AfterHooks)
public class RepositoryMyPetConverterService extends de.Keyle.MyPet.api.util.service.types.RepositoryMyPetConverterService
{
    public void v1_11_R1(final StoredMyPet pet) {
        final TagCompound info = pet.getInfo();
        switch (pet.getPetType()) {
            case Horse: {
                if (info.containsKey("Type")) {
                    final byte type = info.getAs("Type", TagByte.class).getByteData();
                    switch (type) {
                        case 1: {
                            pet.setPetType(MyPetType.Donkey);
                            break;
                        }
                        case 2: {
                            pet.setPetType(MyPetType.Mule);
                            break;
                        }
                        case 3: {
                            pet.setPetType(MyPetType.ZombieHorse);
                            break;
                        }
                        case 4: {
                            pet.setPetType(MyPetType.SkeletonHorse);
                            break;
                        }
                    }
                    info.remove("Type");
                    break;
                }
                break;
            }
            case Skeleton: {
                if (info.containsKey("Type")) {
                    final int type2 = info.getAs("Type", TagInt.class).getIntData();
                    switch (type2) {
                        case 1: {
                            pet.setPetType(MyPetType.WitherSkeleton);
                            break;
                        }
                        case 2: {
                            pet.setPetType(MyPetType.Stray);
                            break;
                        }
                    }
                    info.remove("Type");
                }
                if (info.containsKey("Wither") && info.getAs("Wither", TagByte.class).getBooleanData()) {
                    pet.setPetType(MyPetType.WitherSkeleton);
                    info.remove("Wither");
                    break;
                }
                break;
            }
            case Zombie: {
                if (info.containsKey("Type")) {
                    final int type2 = info.getAs("Type", TagInt.class).getIntData();
                    switch (type2) {
                        case 6: {
                            pet.setPetType(MyPetType.Husk);
                            break;
                        }
                        case 0: {
                            break;
                        }
                        default: {
                            if (type2 == 2) {
                                if (info.containsKey("Profession")) {
                                    pet.setPetType(MyPetType.ZombieVillager);
                                    info.put("Profession", new TagInt(info.getAs("Profession", TagInt.class).getIntData() - 1));
                                    break;
                                }
                                pet.setPetType(MyPetType.Husk);
                                break;
                            }
                            else {
                                pet.setPetType(MyPetType.ZombieVillager);
                                if (info.containsKey("Profession")) {
                                    info.put("Profession", new TagInt(info.getAs("Profession", TagInt.class).getIntData() - 1));
                                    break;
                                }
                                break;
                            }
                            break;
                        }
                    }
                    info.remove("Type");
                }
                if (info.containsKey("Villager") && info.getAs("Villager", TagByte.class).getBooleanData()) {
                    pet.setPetType(MyPetType.ZombieVillager);
                    info.remove("Villager");
                }
                if (info.containsKey("Husk") && info.getAs("Husk", TagByte.class).getBooleanData()) {
                    pet.setPetType(MyPetType.Husk);
                    info.remove("Husk");
                    break;
                }
                break;
            }
            case Guardian: {
                if (info.containsKey("Elder") && info.getAs("Elder", TagByte.class).getBooleanData()) {
                    pet.setPetType(MyPetType.ElderGuardian);
                    info.remove("Elder");
                    break;
                }
                break;
            }
        }
    }
}

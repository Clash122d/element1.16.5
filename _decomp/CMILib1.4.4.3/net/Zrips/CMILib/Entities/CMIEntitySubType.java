// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Entities;

import org.bukkit.entity.Axolotl;
import org.bukkit.entity.Goat;
import org.bukkit.entity.Bee;
import org.bukkit.entity.Cat;
import org.bukkit.entity.Panda;
import org.bukkit.entity.Fox;
import org.bukkit.entity.MushroomCow;
import org.bukkit.entity.Parrot;
import org.bukkit.entity.Shulker;
import org.bukkit.entity.ZombieVillager;
import org.bukkit.entity.TraderLlama;
import org.bukkit.entity.Llama;
import org.bukkit.entity.Rabbit;
import org.bukkit.entity.MagmaCube;
import org.bukkit.entity.Creeper;
import org.bukkit.entity.Slime;
import org.bukkit.entity.Horse;
import org.bukkit.entity.Wolf;
import org.bukkit.entity.Sheep;
import org.bukkit.entity.Ocelot;
import net.Zrips.CMILib.Version.Version;
import org.bukkit.entity.Villager;
import org.bukkit.entity.Ageable;
import org.bukkit.entity.Tameable;
import org.bukkit.entity.LivingEntity;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.entity.Entity;

public enum CMIEntitySubType
{
    TAMED, 
    UNTAMED, 
    BABY, 
    ADULT, 
    NOAI, 
    AI, 
    ANGRY, 
    PASIVE, 
    RED_CAT, 
    SIAMESE_CAT, 
    WILD_OCELOT, 
    BLACK_CAT, 
    WHITE, 
    ORANGE, 
    MAGENTA, 
    LIGHT_BLUE, 
    YELLOW, 
    LIME, 
    PINK, 
    GRAY, 
    LIGHT_GRAY, 
    CYAN, 
    PURPLE, 
    BLUE, 
    BROWN, 
    GREEN, 
    RED, 
    BLACK, 
    RAINBOW, 
    CHESTNUT, 
    CREAMY, 
    DARK_BROWN, 
    BLACK_AND_WHITE, 
    GOLD, 
    SALT_AND_PEPPER, 
    THE_KILLER_BUNNY, 
    SNOW, 
    SCREAMING, 
    LUCY, 
    WILD, 
    AGGRESSIVE, 
    LAZY, 
    PLAYFUL, 
    WEAK, 
    WORRIED, 
    ALL_BLACK, 
    BRITISH_SHORTHAIR, 
    CALICO, 
    JELLIE, 
    PERSIAN, 
    RAGDOLL, 
    SIAMESE, 
    TABBY, 
    SIZE1, 
    SIZE2, 
    SIZE3, 
    SIZE4, 
    SIZE5, 
    SIZE6, 
    SIZE7, 
    SIZE8, 
    SIZE9, 
    SIZE10, 
    POWERED, 
    UNPOWERED, 
    NORMAL, 
    FARMER, 
    LIBRARIAN, 
    PRIEST, 
    BLACKSMITH, 
    BUTCHER, 
    NITWIT, 
    HUSK, 
    ARMORER, 
    CARTOGRAPHER, 
    CLERIC, 
    FISHERMAN, 
    FLETCHER, 
    LEATHERWORKER, 
    MASON, 
    SHEPHERD, 
    TOOLSMITH, 
    WEAPONSMITH, 
    DESERT, 
    JUNGLE, 
    PLAINS, 
    SAVANNA, 
    SWAMP, 
    TAIGA;
    
    public static CMIEntitySubType getByName(String name) {
        name = name.replace("_", "");
        for (final CMIEntitySubType one : values()) {
            if (one.toString().replace("_", "").equalsIgnoreCase(name)) {
                return one;
            }
        }
        return null;
    }
    
    public static List<CMIEntitySubType> getSubTypes(final Entity ent) {
        final List<CMIEntitySubType> types = new ArrayList<CMIEntitySubType>();
        try {
            if (ent instanceof LivingEntity) {
                final LivingEntity lentity = (LivingEntity)ent;
                if (lentity instanceof Tameable) {
                    final Tameable tamable = (Tameable)ent;
                    types.add(tamable.isTamed() ? CMIEntitySubType.TAMED : CMIEntitySubType.UNTAMED);
                }
                try {
                    if (lentity instanceof Ageable) {
                        final Ageable ageable = (Ageable)ent;
                        types.add(ageable.isAdult() ? CMIEntitySubType.ADULT : CMIEntitySubType.BABY);
                    }
                }
                catch (final Exception ex) {}
            }
            if (ent instanceof Villager) {
                final Villager villager = (Villager)ent;
                CMIEntitySubType c = getByName(villager.getProfession().toString());
                if (c != null) {
                    types.add(c);
                }
                if (Version.isCurrentEqualOrHigher(Version.v1_14_R1)) {
                    c = getByName(villager.getVillagerType().toString());
                    if (c != null) {
                        types.add(c);
                    }
                }
            }
            else if (ent instanceof Ocelot) {
                final Ocelot ocelot = (Ocelot)ent;
                final CMIEntitySubType c = getByName(ocelot.getCatType().toString());
                if (c != null) {
                    types.add(c);
                }
            }
            else if (ent instanceof Sheep) {
                final Sheep sheep = (Sheep)ent;
                if (sheep.getCustomName() != null && sheep.getCustomName().equalsIgnoreCase("jeb_")) {
                    types.add(CMIEntitySubType.RAINBOW);
                }
                final CMIEntitySubType c = getByName(sheep.getColor().toString());
                if (c != null) {
                    types.add(c);
                }
            }
            else if (ent instanceof Wolf) {
                final Wolf wolf = (Wolf)ent;
                types.add(wolf.isAngry() ? CMIEntitySubType.ANGRY : CMIEntitySubType.PASIVE);
            }
            else if (ent instanceof Horse) {
                final Horse horse = (Horse)ent;
                final CMIEntitySubType c = getByName(horse.getColor().toString());
                if (c != null) {
                    types.add(c);
                }
            }
            else if (ent instanceof Slime) {
                final Slime slime = (Slime)ent;
                try {
                    final CMIEntitySubType c = getByName("SIZE" + slime.getSize());
                    if (c != null) {
                        types.add(c);
                    }
                }
                catch (final NumberFormatException ex2) {}
            }
            else if (ent instanceof Creeper) {
                final Creeper creeper = (Creeper)ent;
                types.add(creeper.isPowered() ? CMIEntitySubType.POWERED : CMIEntitySubType.UNPOWERED);
            }
            else if (ent instanceof MagmaCube) {
                final MagmaCube slime2 = (MagmaCube)ent;
                try {
                    final CMIEntitySubType c = getByName("SIZE" + slime2.getSize());
                    if (c != null) {
                        types.add(c);
                    }
                }
                catch (final NumberFormatException ex3) {}
            }
            else if (ent instanceof Rabbit) {
                final Rabbit rabbit = (Rabbit)ent;
                try {
                    final CMIEntitySubType c = getByName(rabbit.getRabbitType().toString());
                    if (c != null) {
                        types.add(c);
                    }
                }
                catch (final NumberFormatException ex4) {}
            }
            if (Version.isCurrentEqualOrHigher(Version.v1_11_R1)) {
                if (ent instanceof Llama) {
                    final Llama lam = (Llama)ent;
                    final CMIEntitySubType c = getByName(lam.getColor().toString());
                    if (c != null) {
                        types.add(c);
                    }
                    return types;
                }
                if (ent instanceof TraderLlama) {
                    final TraderLlama lam2 = (TraderLlama)ent;
                    final CMIEntitySubType c = getByName(lam2.getColor().toString());
                    if (c != null) {
                        types.add(c);
                    }
                    return types;
                }
                if (ent instanceof ZombieVillager) {
                    final ZombieVillager zvil = (ZombieVillager)ent;
                    final CMIEntitySubType c = getByName(zvil.getVillagerProfession().toString());
                    if (c != null) {
                        types.add(c);
                    }
                    return types;
                }
            }
            if (Version.isCurrentEqualOrHigher(Version.v1_12_R1)) {
                if (ent instanceof Shulker) {
                    final Shulker sl = (Shulker)ent;
                    final CMIEntitySubType c = getByName(sl.getColor().toString());
                    if (c != null) {
                        types.add(c);
                    }
                    return types;
                }
                if (ent instanceof Parrot) {
                    final Parrot par = (Parrot)ent;
                    final CMIEntitySubType c = getByName(par.getVariant().toString());
                    if (c != null) {
                        types.add(c);
                    }
                    return types;
                }
            }
            if (Version.isCurrentEqualOrHigher(Version.v1_14_R1)) {
                if (ent instanceof MushroomCow) {
                    final MushroomCow cow = (MushroomCow)ent;
                    final CMIEntitySubType c = getByName(cow.getVariant().toString());
                    if (c != null) {
                        types.add(c);
                    }
                    return types;
                }
                if (ent instanceof Fox) {
                    final Fox fox = (Fox)ent;
                    final CMIEntitySubType c = getByName(fox.getFoxType().toString());
                    if (c != null) {
                        types.add(c);
                    }
                    return types;
                }
                if (ent instanceof Panda) {
                    final Panda panda = (Panda)ent;
                    CMIEntitySubType c = getByName(panda.getMainGene().toString());
                    if (c != null) {
                        types.add(c);
                    }
                    c = getByName(panda.getHiddenGene().toString());
                    if (c != null) {
                        types.add(c);
                    }
                    return types;
                }
                if (ent instanceof Cat) {
                    final Cat cat = (Cat)ent;
                    final CMIEntitySubType c = getByName(cat.getCatType().toString());
                    if (c != null) {
                        types.add(c);
                    }
                    return types;
                }
            }
            if (Version.isCurrentEqualOrHigher(Version.v1_15_R1) && ent instanceof Bee) {
                final Bee bee = (Bee)ent;
                if (bee.getAnger() > 0) {
                    types.add(CMIEntitySubType.ANGRY);
                }
                else {
                    types.add(CMIEntitySubType.PASIVE);
                }
                return types;
            }
            if (Version.isCurrentEqualOrHigher(Version.v1_17_R1)) {
                if (ent instanceof Goat) {
                    final Goat goat = (Goat)ent;
                    if (goat.isScreaming()) {
                        types.add(CMIEntitySubType.SCREAMING);
                    }
                    return types;
                }
                if (ent instanceof Axolotl) {
                    final Axolotl axolotl = (Axolotl)ent;
                    final CMIEntitySubType c = getByName(axolotl.getVariant().toString());
                    if (c != null) {
                        types.add(c);
                    }
                    return types;
                }
            }
        }
        catch (final Exception | Error exception | Error) {}
        return types;
    }
}

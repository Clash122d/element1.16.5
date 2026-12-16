// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials;

import org.bukkit.entity.Boat;
import com.earth2me.essentials.utils.EnumUtil;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import org.bukkit.inventory.EntityEquipment;
import org.bukkit.entity.Goat;
import org.bukkit.entity.TropicalFish;
import org.bukkit.entity.Raider;
import com.earth2me.essentials.craftbukkit.Inventories;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Phantom;
import org.bukkit.entity.Slime;
import org.bukkit.entity.ExperienceOrb;
import net.ess3.api.TranslatableException;
import org.bukkit.DyeColor;
import org.bukkit.material.Colorable;
import java.util.Random;
import org.bukkit.entity.Tameable;
import org.bukkit.entity.Pig;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import org.bukkit.entity.AnimalTamer;
import org.bukkit.entity.Creeper;
import org.bukkit.entity.Zombie;
import org.bukkit.entity.Horse;
import org.bukkit.entity.ChestedHorse;
import com.earth2me.essentials.utils.VersionUtil;
import org.bukkit.entity.Ageable;
import org.bukkit.entity.Wolf;
import org.bukkit.entity.Player;
import java.util.Iterator;
import com.earth2me.essentials.utils.StringUtil;
import java.util.ArrayList;
import java.util.Locale;
import org.bukkit.entity.EntityType;
import java.util.LinkedHashMap;
import org.bukkit.entity.Entity;
import java.util.Collections;
import java.util.List;

public enum MobData
{
    BABY_AGEABLE("baby", (Object)Ageable.class, (Object)Data.BABY, true), 
    ADULT_AGEABLE("adult", (Object)Ageable.class, (Object)Data.ADULT, true), 
    BABY_CAT("kitten", (Object)MobCompat.CAT, (Object)Data.BABY, false), 
    BABY_PIG("piglet", (Object)EntityType.PIG, (Object)Data.BABY, false), 
    BABY_WOLF("puppy", (Object)EntityType.WOLF, (Object)Data.BABY, false), 
    BABY_CHICKEN("chick", (Object)EntityType.CHICKEN, (Object)Data.BABY, false), 
    BABY_HORSE("colt", (Object)EntityType.HORSE, (Object)Data.BABY, false), 
    BABY_OCELOT("kitten", (Object)EntityType.OCELOT, (Object)Data.BABY, false), 
    BABY_SHEEP("lamb", (Object)EntityType.SHEEP, (Object)Data.BABY, false), 
    BABY_COW("calf", (Object)EntityType.COW.getEntityClass(), (Object)Data.BABY, false), 
    BABY_VILLAGER("child", (Object)EntityType.VILLAGER, (Object)Data.BABY, false), 
    TAMED_TAMEABLE("tamed", (Object)Tameable.class, (Object)Data.TAMED, true), 
    TAME_TAMEABLE("tame", (Object)Tameable.class, (Object)Data.TAMED, false), 
    RANDOM_SHEEP("random", (Object)EntityType.SHEEP, (Object)Data.COLORABLE, true), 
    COLORABLE_SHEEP("", (List<String>)Arrays.stream(DyeColor.values()).map(color -> color.name().toLowerCase(Locale.ENGLISH)).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()), (Object)EntityType.SHEEP, (Object)Data.COLORABLE, true), 
    POLKA_HORSE("polka", (Object)EntityType.HORSE, (Object)Horse.Style.BLACK_DOTS, true), 
    SOOTY_HORSE("sooty", (Object)EntityType.HORSE, (Object)Horse.Style.BLACK_DOTS, false), 
    BLAZE_HORSE("blaze", (Object)EntityType.HORSE, (Object)Horse.Style.WHITE, true), 
    SOCKS_HORSE("socks", (Object)EntityType.HORSE, (Object)Horse.Style.WHITE, false), 
    LEOPARD_HORSE("leopard", (Object)EntityType.HORSE, (Object)Horse.Style.WHITE_DOTS, true), 
    APPALOOSA_HORSE("appaloosa", (Object)EntityType.HORSE, (Object)Horse.Style.WHITE_DOTS, false), 
    PAINT_HORSE("paint", (Object)EntityType.HORSE, (Object)Horse.Style.WHITEFIELD, true), 
    MILKY_HORSE("milky", (Object)EntityType.HORSE, (Object)Horse.Style.WHITEFIELD, false), 
    SPLOTCHY_HORSE("splotchy", (Object)EntityType.HORSE, (Object)Horse.Style.WHITEFIELD, false), 
    BLACK_HORSE("black", (Object)EntityType.HORSE, (Object)Horse.Color.BLACK, true), 
    CHESTNUT_HORSE("chestnut", (Object)EntityType.HORSE, (Object)Horse.Color.CHESTNUT, true), 
    LIVER_HORSE("liver", (Object)EntityType.HORSE, (Object)Horse.Color.CHESTNUT, false), 
    CREAMY_HORSE("creamy", (Object)EntityType.HORSE, (Object)Horse.Color.CREAMY, true), 
    FLAXEN_HORSE("flaxen", (Object)EntityType.HORSE, (Object)Horse.Color.CREAMY, false), 
    GRAY_HORSE("gray", (Object)EntityType.HORSE, (Object)Horse.Color.GRAY, true), 
    DAPPLE_HORSE("dapple", (Object)EntityType.HORSE, (Object)Horse.Color.GRAY, false), 
    BUCKSKIN_HORSE("buckskin", (Object)EntityType.HORSE, (Object)Horse.Color.DARK_BROWN, true), 
    DARKBROWN_HORSE("darkbrown", (Object)EntityType.HORSE, (Object)Horse.Color.DARK_BROWN, false), 
    DARK_HORSE("dark", (Object)EntityType.HORSE, (Object)Horse.Color.DARK_BROWN, false), 
    DBROWN_HORSE("dbrown", (Object)EntityType.HORSE, (Object)Horse.Color.DARK_BROWN, false), 
    BAY_HORSE("bay", (Object)EntityType.HORSE, (Object)Horse.Color.BROWN, true), 
    BROWN_HORSE("brown", (Object)EntityType.HORSE, (Object)Horse.Color.BROWN, false), 
    SADDLE_HORSE("saddle", (Object)EntityType.HORSE, (Object)Data.HORSESADDLE, true), 
    GOLD_ARMOR_HORSE("goldarmor", (Object)EntityType.HORSE, (Object)EnumUtil.getMaterial("GOLDEN_HORSE_ARMOR", "GOLD_BARDING"), true), 
    DIAMOND_ARMOR_HORSE("diamondarmor", (Object)EntityType.HORSE, (Object)EnumUtil.getMaterial("DIAMOND_HORSE_ARMOR", "DIAMOND_BARDING"), true), 
    ARMOR_HORSE("armor", (Object)EntityType.HORSE, (Object)EnumUtil.getMaterial("IRON_HORSE_ARMOR", "IRON_BARDING"), true), 
    SIAMESE_CAT("siamese", (Object)MobCompat.CAT, (Object)MobCompat.CatType.SIAMESE, true), 
    WHITE_CAT("white", (Object)MobCompat.CAT, (Object)MobCompat.CatType.WHITE, false), 
    RED_CAT("red", (Object)MobCompat.CAT, (Object)MobCompat.CatType.RED, true), 
    ORANGE_CAT("orange", (Object)MobCompat.CAT, (Object)MobCompat.CatType.RED, false), 
    TABBY_CAT("tabby", (Object)MobCompat.CAT, (Object)MobCompat.CatType.TABBY, true), 
    BLACK_CAT("black", (Object)MobCompat.CAT, (Object)MobCompat.CatType.BLACK, true), 
    TUXEDO_CAT("tuxedo", (Object)MobCompat.CAT, (Object)MobCompat.CatType.TUXEDO, true), 
    BRITISH_SHORTHAIR_CAT("britishshorthair", (Object)MobCompat.CAT, (Object)MobCompat.CatType.BRITISH_SHORTHAIR, true), 
    CALICO_CAT("calico", (Object)MobCompat.CAT, (Object)MobCompat.CatType.CALICO, true), 
    PERSIAN_CAT("persian", (Object)MobCompat.CAT, (Object)MobCompat.CatType.PERSIAN, true), 
    RAGDOLL_CAT("ragdoll", (Object)MobCompat.CAT, (Object)MobCompat.CatType.RAGDOLL, true), 
    JELLIE_CAT("jellie", (Object)MobCompat.CAT, (Object)MobCompat.CatType.JELLIE, true), 
    ALL_BLACK_CAT("allblack", (Object)MobCompat.CAT, (Object)MobCompat.CatType.BLACK, true), 
    BABY_ZOMBIE("baby", (Object)EntityType.ZOMBIE.getEntityClass(), (Object)Data.BABYZOMBIE, true), 
    ADULT_ZOMBIE("adult", (Object)EntityType.ZOMBIE.getEntityClass(), (Object)Data.ADULTZOMBIE, true), 
    NETHERITE_SWORD_ZOMBIE("netheritesword", (Object)EntityType.ZOMBIE.getEntityClass(), (Object)EnumUtil.getMaterial("NETHERITE_SWORD"), true), 
    DIAMOND_SWORD_ZOMBIE("diamondsword", (Object)EntityType.ZOMBIE.getEntityClass(), (Object)Material.DIAMOND_SWORD, true), 
    GOLD_SWORD_ZOMBIE("goldsword", (Object)EntityType.ZOMBIE.getEntityClass(), (Object)EnumUtil.getMaterial("GOLDEN_SWORD", "GOLD_SWORD"), true), 
    IRON_SWORD_ZOMBIE("ironsword", (Object)EntityType.ZOMBIE.getEntityClass(), (Object)Material.IRON_SWORD, true), 
    STONE_SWORD_ZOMBIE("stonesword", (Object)EntityType.ZOMBIE.getEntityClass(), (Object)Material.STONE_SWORD, false), 
    SWORD_ZOMBIE("sword", (Object)EntityType.ZOMBIE.getEntityClass(), (Object)Material.STONE_SWORD, true), 
    NETHERITE_SWORD_SKELETON("netheritesword", (Object)EntityType.SKELETON, (Object)EnumUtil.getMaterial("NETHERITE_SWORD"), true), 
    DIAMOND_SWORD_SKELETON("diamondsword", (Object)EntityType.SKELETON, (Object)Material.DIAMOND_SWORD, true), 
    GOLD_SWORD_SKELETON("goldsword", (Object)EntityType.SKELETON, (Object)EnumUtil.getMaterial("GOLDEN_SWORD", "GOLD_SWORD"), true), 
    IRON_SWORD_SKELETON("ironsword", (Object)EntityType.SKELETON, (Object)Material.IRON_SWORD, true), 
    STONE_SWORD_SKELETON("stonesword", (Object)EntityType.SKELETON, (Object)Material.STONE_SWORD, false), 
    SWORD_SKELETON("sword", (Object)EntityType.SKELETON, (Object)Material.STONE_SWORD, true), 
    BOW_SKELETON("bow", (Object)EntityType.SKELETON, (Object)Material.BOW, true), 
    POWERED_CREEPER("powered", (Object)EntityType.CREEPER, (Object)Data.ELECTRIFIED, true), 
    ELECTRIC_CREEPER("electric", (Object)EntityType.CREEPER, (Object)Data.ELECTRIFIED, false), 
    CHARGED_CREEPER("charged", (Object)EntityType.CREEPER, (Object)Data.ELECTRIFIED, false), 
    SADDLE_PIG("saddle", (Object)EntityType.PIG, (Object)Data.PIGSADDLE, true), 
    ANGRY_WOLF("angry", (Object)EntityType.WOLF, (Object)Data.ANGRY, true), 
    RABID_WOLF("rabid", (Object)EntityType.WOLF, (Object)Data.ANGRY, false), 
    VILLAGER("villager", (Object)EntityType.VILLAGER, (Object)MobCompat.VillagerProfession.NONE, true), 
    ARMORER_VILLAGER("armorer", (Object)EntityType.VILLAGER, (Object)MobCompat.VillagerProfession.ARMORER, true), 
    BUTCHER_VILLAGER("butcher", (Object)EntityType.VILLAGER, (Object)MobCompat.VillagerProfession.BUTCHER, true), 
    CARTOGRAPHER_VILLAGER("cartographer", (Object)EntityType.VILLAGER, (Object)MobCompat.VillagerProfession.CARTOGRAPHER, true), 
    CLERIC_VILLAGER("cleric", (Object)EntityType.VILLAGER, (Object)MobCompat.VillagerProfession.CLERIC, true), 
    FARMER_VILLAGER("farmer", (Object)EntityType.VILLAGER, (Object)MobCompat.VillagerProfession.FARMER, true), 
    FISHERMAN_VILLAGER("fisherman", (Object)EntityType.VILLAGER, (Object)MobCompat.VillagerProfession.FISHERMAN, true), 
    FLETCHER_VILLAGER("fletcher", (Object)EntityType.VILLAGER, (Object)MobCompat.VillagerProfession.FLETCHER, true), 
    LEATHERWORKER_VILLAGER("leatherworker", (Object)EntityType.VILLAGER, (Object)MobCompat.VillagerProfession.LEATHERWORKER, true), 
    LIBRARIAN_VILLAGER("librarian", (Object)EntityType.VILLAGER, (Object)MobCompat.VillagerProfession.LIBRARIAN, true), 
    MASON_VILLAGER("mason", (Object)EntityType.VILLAGER, (Object)MobCompat.VillagerProfession.MASON, true), 
    NITWIT_VILLAGER("nitwit", (Object)EntityType.VILLAGER, (Object)MobCompat.VillagerProfession.NITWIT, true), 
    SHEPHERD_VILLAGER("shepherd", (Object)EntityType.VILLAGER, (Object)MobCompat.VillagerProfession.SHEPHERD, true), 
    TOOLSMITH_VILLAGER("toolsmith", (Object)EntityType.VILLAGER, (Object)MobCompat.VillagerProfession.TOOLSMITH, true), 
    WEAPONSMITH_VILLAGER("weaponsmith", (Object)EntityType.VILLAGER, (Object)MobCompat.VillagerProfession.WEAPONSMITH, true), 
    DESERT_VILLAGER("desert", (Object)EntityType.VILLAGER, (Object)"villagertype:DESERT", true), 
    JUNGLE_VILLAGER("jungle", (Object)EntityType.VILLAGER, (Object)"villagertype:JUNGLE", true), 
    PLAINS_VILLAGER("plains", (Object)EntityType.VILLAGER, (Object)"villagertype:PLAINS", true), 
    SAVANNA_VILLAGER("savanna", (Object)EntityType.VILLAGER, (Object)"villagertype:SAVANNA", true), 
    SNOWY_VILLAGER("snowy", (Object)EntityType.VILLAGER, (Object)"villagertype:SNOWY", true), 
    SWAMP_VILLAGER("swamp", (Object)EntityType.VILLAGER, (Object)"villagertype:SWAMP", true), 
    TAIGA_VILLAGER("taiga", (Object)EntityType.VILLAGER, (Object)"villagertype:TAIGA", true), 
    SIZE_SLIME("", Collections.singletonList("<1-100>"), (Object)EntityType.SLIME.getEntityClass(), (Object)Data.SIZE, true), 
    NUM_EXPERIENCE_ORB("", Collections.singletonList("<1-2000000000>"), (Object)EntityType.EXPERIENCE_ORB, (Object)Data.EXP, true), 
    RED_PARROT("red", (Object)MobCompat.PARROT, (Object)"parrot:RED", true), 
    GREEN_PARROT("green", (Object)MobCompat.PARROT, (Object)"parrot:GREEN", true), 
    BLUE_PARROT("blue", (Object)MobCompat.PARROT, (Object)"parrot:BLUE", true), 
    CYAN_PARROT("cyan", (Object)MobCompat.PARROT, (Object)"parrot:CYAN", true), 
    GRAY_PARROT("gray", (Object)MobCompat.PARROT, (Object)"parrot:GRAY", true), 
    KOB_TROPICAL_FISH("kob", (Object)MobCompat.TROPICAL_FISH, (Object)"tropicalfish:KOB", true), 
    SUNSTREAK_TROPICAL_FISH("sunstreak", (Object)MobCompat.TROPICAL_FISH, (Object)"tropicalfish:SUNSTREAK", true), 
    SNOOPER_TROPICAL_FISH("snooper", (Object)MobCompat.TROPICAL_FISH, (Object)"tropicalfish:SNOOPER", true), 
    DASHER_TROPICAL_FISH("dasher", (Object)MobCompat.TROPICAL_FISH, (Object)"tropicalfish:DASHER", true), 
    BRINELY_TROPICAL_FISH("brinely", (Object)MobCompat.TROPICAL_FISH, (Object)"tropicalfish:BRINELY", true), 
    SPOTTY_TROPICAL_FISH("spotty", (Object)MobCompat.TROPICAL_FISH, (Object)"tropicalfish:SPOTTY", true), 
    FLOPPER_TROPICAL_FISH("flopper", (Object)MobCompat.TROPICAL_FISH, (Object)"tropicalfish:FLOPPER", true), 
    STRIPEY_TROPICAL_FISH("stripey", (Object)MobCompat.TROPICAL_FISH, (Object)"tropicalfish:STRIPEY", true), 
    GLITTER_TROPICAL_FISH("glitter", (Object)MobCompat.TROPICAL_FISH, (Object)"tropicalfish:GLITTER", true), 
    BLOCKFISH_TROPICAL_FISH("blockfish", (Object)MobCompat.TROPICAL_FISH, (Object)"tropicalfish:BLOCKFISH", true), 
    BETTY_TROPICAL_FISH("betty", (Object)MobCompat.TROPICAL_FISH, (Object)"tropicalfish:BETTY", true), 
    CLAYFISH_TROPICAL_FISH("clayfish", (Object)MobCompat.TROPICAL_FISH, (Object)"tropicalfish:CLAYFISH", true), 
    BROWN_MUSHROOM_COW("brown", (Object)MobCompat.MOOSHROOM, (Object)"mooshroom:BROWN", true), 
    RED_MUSHROOM_COW("red", (Object)MobCompat.MOOSHROOM, (Object)"mooshroom:RED", true), 
    AGGRESSIVE_PANDA_MAIN("aggressive", (Object)MobCompat.PANDA, (Object)"pandamain:AGGRESSIVE", true), 
    LAZY_PANDA_MAIN("lazy", (Object)MobCompat.PANDA, (Object)"pandamain:LAZY", true), 
    WORRIED_PANDA_MAIN("worried", (Object)MobCompat.PANDA, (Object)"pandamain:WORRIED", true), 
    PLAYFUL_PANDA_MAIN("playful", (Object)MobCompat.PANDA, (Object)"pandamain:PLAYFUL", true), 
    BROWN_PANDA_MAIN("brown", (Object)MobCompat.PANDA, (Object)"pandamain:BROWN", true), 
    WEAK_PANDA_MAIN("weak", (Object)MobCompat.PANDA, (Object)"pandamain:WEAK", true), 
    AGGRESSIVE_PANDA_HIDDEN("aggressive_hidden", (Object)MobCompat.PANDA, (Object)"pandahidden:AGGRESSIVE", true), 
    LAZY_PANDA_HIDDEN("lazy_hidden", (Object)MobCompat.PANDA, (Object)"pandahidden:LAZY", true), 
    WORRIED_PANDA_HIDDEN("worried_hidden", (Object)MobCompat.PANDA, (Object)"pandahidden:WORRIED", true), 
    PLAYFUL_PANDA_HIDDEN("playful_hidden", (Object)MobCompat.PANDA, (Object)"pandahidden:PLAYFUL", true), 
    BROWN_PANDA_HIDDEN("brown_hidden", (Object)MobCompat.PANDA, (Object)"pandahidden:BROWN", true), 
    WEAK_PANDA_HIDDEN("weak_hidden", (Object)MobCompat.PANDA, (Object)"pandahidden:WEAK", true), 
    CREAMY_LLAMA("creamy", (Object)MobCompat.LLAMA, (Object)"llama:CREAMY", true), 
    WHITE_LLAMA("white", (Object)MobCompat.LLAMA, (Object)"llama:WHITE", true), 
    BROWN_LLAMA("brown", (Object)MobCompat.LLAMA, (Object)"llama:BROWN", true), 
    GRAY_LLAMA("gray", (Object)MobCompat.LLAMA, (Object)"llama:GRAY", true), 
    CREAMY_TRADER_LLAMA("creamy", (Object)MobCompat.TRADER_LLAMA, (Object)"llama:CREAMY", true), 
    WHITE_TRADER_LLAMA("white", (Object)MobCompat.TRADER_LLAMA, (Object)"llama:WHITE", true), 
    BROWN_TRADER_LLAMA("brown", (Object)MobCompat.TRADER_LLAMA, (Object)"llama:BROWN", true), 
    GRAY_TRADER_LLAMA("gray", (Object)MobCompat.TRADER_LLAMA, (Object)"llama:GRAY", true), 
    RANDOM_SHULKER("random", (Object)MobCompat.SHULKER, (Object)Data.COLORABLE, true), 
    COLORABLE_SHULKER("", (List<String>)Arrays.stream(DyeColor.values()).map(color -> color.name().toLowerCase(Locale.ENGLISH)).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()), (Object)MobCompat.SHULKER, (Object)Data.COLORABLE, true), 
    RED_FOX("red", (Object)MobCompat.FOX, (Object)"fox:RED", true), 
    SNOW_FOX("snow", (Object)MobCompat.FOX, (Object)"fox:SNOW", true), 
    SIZE_PHANTOM("", Collections.singletonList("<1-100>"), (Object)MobCompat.PHANTOM, (Object)Data.SIZE, true), 
    RAID_LEADER("leader", (Object)MobCompat.RAIDER, (Object)Data.RAID_LEADER, true), 
    TROPICAL_FISH_BODY_COLOR("fish_body_color", (List<String>)Arrays.stream(DyeColor.values()).map(color -> color.name().toLowerCase(Locale.ENGLISH) + "body").collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()), (Object)MobCompat.TROPICAL_FISH, (Object)Data.FISH_BODY_COLOR, true), 
    TROPICAL_FISH_PATTERN_COLOR("fish_pattern_color", (List<String>)Arrays.stream(DyeColor.values()).map(color -> color.name().toLowerCase(Locale.ENGLISH) + "pattern").collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()), (Object)MobCompat.TROPICAL_FISH, (Object)Data.FISH_PATTERN_COLOR, true), 
    LUCY_AXOLOTL("lucy", (Object)MobCompat.AXOLOTL, (Object)"axolotl:LUCY", true), 
    LEUCISTIC_AXOLOTL("leucistic", (Object)MobCompat.AXOLOTL, (Object)"axolotl:LUCY", false), 
    PINK_AXOLOTL("pink", (Object)MobCompat.AXOLOTL, (Object)"axolotl:LUCY", false), 
    WILD_AXOLOTL("wild", (Object)MobCompat.AXOLOTL, (Object)"axolotl:WILD", true), 
    BROWN_AXOLOTL("brown", (Object)MobCompat.AXOLOTL, (Object)"axolotl:WILD", false), 
    GOLD_AXOLOTL("gold", (Object)MobCompat.AXOLOTL, (Object)"axolotl:GOLD", true), 
    CYAN_AXOLOTL("cyan", (Object)MobCompat.AXOLOTL, (Object)"axolotl:CYAN", true), 
    BLUE_AXOLOTL("blue", (Object)MobCompat.AXOLOTL, (Object)"axolotl:BLUE", true), 
    SCREAMING_GOAT("screaming", (Object)MobCompat.GOAT, (Object)Data.GOAT_SCREAMING, true), 
    TEMPERATE_FROG("temperate", (Object)MobCompat.FROG, (Object)"frog:TEMPERATE", true), 
    WARM_FROG("warm", (Object)MobCompat.FROG, (Object)"frog:WARM", true), 
    COLD_FROG("cold", (Object)MobCompat.FROG, (Object)"frog:COLD", true), 
    ACACIA_BOAT("acacia", (Object)Boat.class, (Object)MobCompat.BoatVariant.ACACIA, true), 
    BIRCH_BOAT("birch", (Object)Boat.class, (Object)MobCompat.BoatVariant.BIRCH, true), 
    DARK_OAK_BOAT("darkoak", (Object)Boat.class, (Object)MobCompat.BoatVariant.DARKOAK, true), 
    GENERIC_BOAT("generic", (Object)Boat.class, (Object)MobCompat.BoatVariant.GENERIC, true), 
    JUNGLE_BOAT("jungle", (Object)Boat.class, (Object)MobCompat.BoatVariant.JUNGLE, true), 
    REDWOOD_BOAT("redwood", (Object)Boat.class, (Object)MobCompat.BoatVariant.REDWOOD, true), 
    MANGROVE_BOAT("mangrove", (Object)Boat.class, (Object)MobCompat.BoatVariant.MANGROVE, true), 
    OAK_BOAT("oak", (Object)Boat.class, (Object)MobCompat.BoatVariant.OAK, true), 
    SPRUCE_BOAT("spruce", (Object)Boat.class, (Object)MobCompat.BoatVariant.SPRUCE, true), 
    SADDLE_CAMEL("saddle", (Object)MobCompat.CAMEL, (Object)Data.CAMELSADDLE, true), 
    PALE_WOLF("pale", (Object)EntityType.WOLF, (Object)"wolf:PALE", true), 
    SPOTTED_WOLF("spotted", (Object)EntityType.WOLF, (Object)"wolf:PALE", true), 
    SNOWY_WOLF("snowy", (Object)EntityType.WOLF, (Object)"wolf:PALE", true), 
    BLACK_WOLF("black", (Object)EntityType.WOLF, (Object)"wolf:BLACK", true), 
    ASHEN_WOLF("ashen", (Object)EntityType.WOLF, (Object)"wolf:ASHEN", true), 
    RUSTY_WOLF("rusty", (Object)EntityType.WOLF, (Object)"wolf:RUSTY", true), 
    WOODS_WOLF("woods", (Object)EntityType.WOLF, (Object)"wolf:WOODS", true), 
    CHESTNUT_WOLF("chestnut", (Object)EntityType.WOLF, (Object)"wolf:CHESTNUT", true), 
    STRIPED_WOLF("striped", (Object)EntityType.WOLF, (Object)"wolf:STRIPED", true), 
    SMALL_SALMON("small", (Object)MobCompat.SALMON, (Object)"salmon:SMALL", true), 
    MEDIUM_SALMON("medium", (Object)MobCompat.SALMON, (Object)"salmon:MEDIUM", true), 
    LARGE_SALMON("large", (Object)MobCompat.SALMON, (Object)"salmon:LARGE", true);
    
    private final String nickname;
    private final List<String> suggestions;
    private final Object type;
    private final Object value;
    private final boolean isPublic;
    private String matched;
    
    private MobData(final String n, final Object type, final Object value, final boolean isPublic) {
        this.nickname = n;
        this.matched = n;
        this.suggestions = Collections.singletonList(n);
        this.type = type;
        this.value = value;
        this.isPublic = isPublic;
    }
    
    private MobData(final String n, final List<String> s, final Object type, final Object value, final boolean isPublic) {
        this.nickname = n;
        this.matched = n;
        this.suggestions = s;
        this.type = type;
        this.value = value;
        this.isPublic = isPublic;
    }
    
    public static LinkedHashMap<String, MobData> getPossibleData(final Entity spawned, final boolean publicOnly) {
        final LinkedHashMap<String, MobData> mobList = new LinkedHashMap<String, MobData>();
        for (final MobData data : values()) {
            if (data.type != null) {
                if (!publicOnly || data.isPublic) {
                    if (data.type instanceof EntityType && spawned.getType().equals(data.type)) {
                        mobList.put(data.nickname.toLowerCase(Locale.ENGLISH), data);
                    }
                    else if (data.type instanceof Class && ((Class)data.type).isAssignableFrom(spawned.getClass())) {
                        mobList.put(data.nickname.toLowerCase(Locale.ENGLISH), data);
                    }
                }
            }
        }
        return mobList;
    }
    
    public static List<String> getValidHelp(final Entity spawned) {
        final List<String> output = new ArrayList<String>();
        final LinkedHashMap<String, MobData> posData = getPossibleData(spawned, true);
        for (final MobData data : posData.values()) {
            output.add(StringUtil.joinList(data.suggestions));
        }
        return output;
    }
    
    public static MobData fromData(final Entity spawned, final String name) {
        if (name.isEmpty()) {
            return null;
        }
        final LinkedHashMap<String, MobData> posData = getPossibleData(spawned, false);
        for (final MobData data : posData.values()) {
            for (final String suggestion : data.suggestions) {
                if (name.contains(suggestion)) {
                    return data;
                }
            }
        }
        return null;
    }
    
    public String getMatched() {
        return this.matched;
    }
    
    public void setData(final Entity spawned, final Player target, final String rawData) throws Exception {
        if (this.value == null) {
            return;
        }
        if (this.value.equals(Data.ANGRY)) {
            ((Wolf)spawned).setAngry(true);
        }
        else if (this.value.equals(Data.ADULT)) {
            ((Ageable)spawned).setAdult();
        }
        else if (this.value.equals(Data.BABY)) {
            ((Ageable)spawned).setBaby();
        }
        else if (this.value.equals(Data.CHEST)) {
            if (VersionUtil.getServerBukkitVersion().isHigherThanOrEqualTo(VersionUtil.v1_11_R01)) {
                ((ChestedHorse)spawned).setCarryingChest(true);
            }
            else {
                ((Horse)spawned).setCarryingChest(true);
            }
        }
        else if (this.value.equals(Data.ADULTZOMBIE)) {
            ((Zombie)spawned).setBaby(false);
        }
        else if (this.value.equals(Data.BABYZOMBIE)) {
            ((Zombie)spawned).setBaby(true);
        }
        else if (this.value.equals(Data.ELECTRIFIED)) {
            ((Creeper)spawned).setPowered(true);
        }
        else if (this.value.equals(Data.HORSESADDLE)) {
            final Horse horse = (Horse)spawned;
            horse.setTamed(true);
            horse.setOwner((AnimalTamer)target);
            horse.getInventory().setSaddle(new ItemStack(Material.SADDLE, 1));
        }
        else if (this.value.equals(Data.PIGSADDLE)) {
            ((Pig)spawned).setSaddle(true);
        }
        else if (this.value.equals(Data.TAMED)) {
            final Tameable tameable = (Tameable)spawned;
            tameable.setTamed(true);
            tameable.setOwner((AnimalTamer)target);
        }
        else if (this.value.equals(Data.COLORABLE)) {
            final String color = rawData.toUpperCase(Locale.ENGLISH);
            try {
                if (color.equals("RANDOM")) {
                    final Random rand = new Random();
                    ((Colorable)spawned).setColor(DyeColor.values()[rand.nextInt(DyeColor.values().length)]);
                }
                else if (!color.isEmpty()) {
                    ((Colorable)spawned).setColor(DyeColor.valueOf(color));
                }
                this.matched = rawData;
            }
            catch (final Exception e) {
                throw new TranslatableException(e, "sheepMalformedColor", new Object[0]);
            }
        }
        else {
            if (this.value.equals(Data.EXP)) {
                try {
                    ((ExperienceOrb)spawned).setExperience(Integer.parseInt(rawData));
                    this.matched = rawData;
                    return;
                }
                catch (final NumberFormatException e2) {
                    throw new TranslatableException(e2, "invalidNumber", new Object[0]);
                }
            }
            if (this.value.equals(Data.SIZE)) {
                try {
                    final int size = Integer.parseInt(rawData);
                    if (spawned instanceof Slime) {
                        ((Slime)spawned).setSize(size);
                    }
                    else if (spawned.getType() == MobCompat.PHANTOM) {
                        ((Phantom)spawned).setSize(size);
                    }
                    this.matched = rawData;
                    return;
                }
                catch (final NumberFormatException e2) {
                    throw new TranslatableException(e2, "slimeMalformedSize", new Object[0]);
                }
            }
            if (this.value instanceof Horse.Color) {
                ((Horse)spawned).setColor((Horse.Color)this.value);
            }
            else if (this.value instanceof Horse.Style) {
                ((Horse)spawned).setStyle((Horse.Style)this.value);
            }
            else if (this.value instanceof MobCompat.CatType) {
                MobCompat.setCatType(spawned, (MobCompat.CatType)this.value);
            }
            else if (this.value instanceof MobCompat.VillagerProfession) {
                MobCompat.setVillagerProfession(spawned, (MobCompat.VillagerProfession)this.value);
            }
            else if (this.value instanceof Material) {
                if (this.type.equals(EntityType.HORSE)) {
                    ((Horse)spawned).setTamed(true);
                    ((Horse)spawned).getInventory().setArmor(new ItemStack((Material)this.value, 1));
                }
                else if (this.type.equals(EntityType.ZOMBIE.getEntityClass()) || this.type.equals(EntityType.SKELETON)) {
                    final EntityEquipment invent = ((LivingEntity)spawned).getEquipment();
                    Inventories.setItemInMainHand(invent, new ItemStack((Material)this.value, 1));
                    Inventories.setItemInMainHandDropChance(invent, 0.1f);
                }
            }
            else if (this.value.equals(Data.RAID_LEADER)) {
                ((Raider)spawned).setPatrolLeader(true);
            }
            else if (this.value.equals(Data.FISH_BODY_COLOR)) {
                for (final String match : MobData.TROPICAL_FISH_BODY_COLOR.suggestions) {
                    if (rawData.contains(match)) {
                        this.matched = match;
                        final String color2 = match.substring(0, match.indexOf("body")).toUpperCase(Locale.ENGLISH);
                        ((TropicalFish)spawned).setBodyColor(DyeColor.valueOf(color2));
                        break;
                    }
                }
            }
            else if (this.value.equals(Data.FISH_PATTERN_COLOR)) {
                for (final String match : MobData.TROPICAL_FISH_PATTERN_COLOR.suggestions) {
                    if (rawData.contains(match)) {
                        this.matched = match;
                        final String color2 = match.substring(0, match.indexOf("pattern")).toUpperCase(Locale.ENGLISH);
                        ((TropicalFish)spawned).setPatternColor(DyeColor.valueOf(color2));
                        break;
                    }
                }
            }
            else if (this.value.equals(Data.GOAT_SCREAMING)) {
                ((Goat)spawned).setScreaming(true);
            }
            else if (this.value.equals(Data.CAMELSADDLE)) {
                MobCompat.setCamelSaddle(spawned, target);
            }
            else if (this.value instanceof MobCompat.BoatVariant) {
                MobCompat.setBoatVariant(spawned, (MobCompat.BoatVariant)this.value);
            }
            else if (this.value instanceof String) {
                final String[] split = ((String)this.value).split(":");
                final String s = split[0];
                switch (s) {
                    case "parrot": {
                        MobCompat.setParrotVariant(spawned, split[1]);
                        break;
                    }
                    case "tropicalfish": {
                        MobCompat.setTropicalFishPattern(spawned, split[1]);
                        break;
                    }
                    case "mooshroom": {
                        MobCompat.setMooshroomVariant(spawned, split[1]);
                        break;
                    }
                    case "pandamain": {
                        MobCompat.setPandaGene(spawned, split[1], true);
                        break;
                    }
                    case "pandahidden": {
                        MobCompat.setPandaGene(spawned, split[1], false);
                        break;
                    }
                    case "llama": {
                        MobCompat.setLlamaColor(spawned, split[1]);
                        break;
                    }
                    case "villagertype": {
                        MobCompat.setVillagerType(spawned, split[1]);
                        break;
                    }
                    case "fox": {
                        MobCompat.setFoxType(spawned, split[1]);
                        break;
                    }
                    case "axolotl": {
                        MobCompat.setAxolotlVariant(spawned, split[1]);
                        break;
                    }
                    case "frog": {
                        MobCompat.setFrogVariant(spawned, split[1]);
                        break;
                    }
                    case "wolf": {
                        MobCompat.setWolfVariant(spawned, split[1]);
                        break;
                    }
                    case "salmon": {
                        MobCompat.setSalmonSize(spawned, split[1]);
                        break;
                    }
                }
            }
            else {
                Essentials.getWrappedLogger().warning("Unknown mob data type: " + this.toString());
            }
        }
    }
    
    public enum Data
    {
        ADULT, 
        BABY, 
        CHEST, 
        ADULTZOMBIE, 
        BABYZOMBIE, 
        HORSESADDLE, 
        PIGSADDLE, 
        ELECTRIFIED, 
        ANGRY, 
        TAMED, 
        COLORABLE, 
        EXP, 
        SIZE, 
        RAID_LEADER, 
        FISH_BODY_COLOR, 
        FISH_PATTERN_COLOR, 
        GOAT_SCREAMING, 
        CAMELSADDLE;
    }
}

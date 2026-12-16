// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity;

import de.Keyle.MyPet.api.entity.types.MyZombieVillager;
import de.Keyle.MyPet.api.entity.types.MyZombifiedPiglin;
import de.Keyle.MyPet.api.entity.types.MyZombieHorse;
import de.Keyle.MyPet.api.entity.types.MyZombie;
import de.Keyle.MyPet.api.entity.types.MyZoglin;
import de.Keyle.MyPet.api.entity.types.MyWolf;
import de.Keyle.MyPet.api.entity.types.MyWitherSkeleton;
import de.Keyle.MyPet.api.entity.types.MyWither;
import de.Keyle.MyPet.api.entity.types.MyWitch;
import de.Keyle.MyPet.api.entity.types.MyWanderingTrader;
import de.Keyle.MyPet.api.entity.types.MyWarden;
import de.Keyle.MyPet.api.entity.types.MyVindicator;
import de.Keyle.MyPet.api.entity.types.MyVillager;
import de.Keyle.MyPet.api.entity.types.MyVex;
import de.Keyle.MyPet.api.entity.types.MyTurtle;
import de.Keyle.MyPet.api.entity.types.MyTropicalFish;
import de.Keyle.MyPet.api.entity.types.MyTraderLlama;
import de.Keyle.MyPet.api.entity.types.MyTadpole;
import de.Keyle.MyPet.api.entity.types.MyStray;
import de.Keyle.MyPet.api.entity.types.MySquid;
import de.Keyle.MyPet.api.entity.types.MySpider;
import de.Keyle.MyPet.api.entity.types.MySnowman;
import de.Keyle.MyPet.api.entity.types.MySniffer;
import de.Keyle.MyPet.api.entity.types.MySlime;
import de.Keyle.MyPet.api.entity.types.MySkeletonHorse;
import de.Keyle.MyPet.api.entity.types.MySkeleton;
import de.Keyle.MyPet.api.entity.types.MySilverfish;
import de.Keyle.MyPet.api.entity.types.MySheep;
import de.Keyle.MyPet.api.entity.types.MySalmon;
import de.Keyle.MyPet.api.entity.types.MyRavager;
import de.Keyle.MyPet.api.entity.types.MyRabbit;
import de.Keyle.MyPet.api.entity.types.MyPufferfish;
import de.Keyle.MyPet.api.entity.types.MyPolarBear;
import de.Keyle.MyPet.api.entity.types.MyPillager;
import de.Keyle.MyPet.api.entity.types.MyPigZombie;
import de.Keyle.MyPet.api.entity.types.MyPiglin;
import de.Keyle.MyPet.api.entity.types.MyPig;
import de.Keyle.MyPet.api.entity.types.MyPhantom;
import de.Keyle.MyPet.api.entity.types.MyParrot;
import de.Keyle.MyPet.api.entity.types.MyPanda;
import de.Keyle.MyPet.api.entity.types.MyOcelot;
import de.Keyle.MyPet.api.entity.types.MyMule;
import de.Keyle.MyPet.api.entity.types.MyMooshroom;
import de.Keyle.MyPet.api.entity.types.MyMagmaCube;
import de.Keyle.MyPet.api.entity.types.MyLlama;
import de.Keyle.MyPet.api.entity.types.MyIronGolem;
import de.Keyle.MyPet.api.entity.types.MyIllusioner;
import de.Keyle.MyPet.api.entity.types.MyHusk;
import de.Keyle.MyPet.api.entity.types.MyHoglin;
import de.Keyle.MyPet.api.entity.types.MyHorse;
import de.Keyle.MyPet.api.entity.types.MyGuardian;
import de.Keyle.MyPet.api.entity.types.MyGlowSquid;
import de.Keyle.MyPet.api.entity.types.MyGiant;
import de.Keyle.MyPet.api.entity.types.MyGoat;
import de.Keyle.MyPet.api.entity.types.MyGhast;
import de.Keyle.MyPet.api.entity.types.MyFrog;
import de.Keyle.MyPet.api.entity.types.MyFox;
import de.Keyle.MyPet.api.entity.types.MyEvoker;
import de.Keyle.MyPet.api.entity.types.MyEndermite;
import de.Keyle.MyPet.api.entity.types.MyEnderman;
import de.Keyle.MyPet.api.entity.types.MyEnderDragon;
import de.Keyle.MyPet.api.entity.types.MyElderGuardian;
import de.Keyle.MyPet.api.entity.types.MyDrowned;
import de.Keyle.MyPet.api.entity.types.MyDonkey;
import de.Keyle.MyPet.api.entity.types.MyDolphin;
import de.Keyle.MyPet.api.entity.types.MyCreeper;
import de.Keyle.MyPet.api.entity.types.MyCow;
import de.Keyle.MyPet.api.entity.types.MyCod;
import de.Keyle.MyPet.api.entity.types.MyChicken;
import de.Keyle.MyPet.api.entity.types.MyCaveSpider;
import de.Keyle.MyPet.api.entity.types.MyCat;
import de.Keyle.MyPet.api.entity.types.MyBreeze;
import de.Keyle.MyPet.api.entity.types.MyBogged;
import de.Keyle.MyPet.api.entity.types.MyBlaze;
import de.Keyle.MyPet.api.entity.types.MyBee;
import de.Keyle.MyPet.api.entity.types.MyBat;
import de.Keyle.MyPet.api.entity.types.MyArmadillo;
import de.Keyle.MyPet.api.entity.types.MyAllay;
import de.Keyle.MyPet.api.entity.types.MyAxolotl;
import de.Keyle.MyPet.api.exceptions.MyPetTypeNotFoundException;
import java.util.LinkedList;
import java.util.List;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.api.compat.Compat;

public enum MyPetType
{
    Axolotl("AXOLOTL", "1.17", (Class<? extends MyPet>)MyAxolotl.class, (Compat<?>)new Compat<String>().v("1.17", "axolotl").search()), 
    Allay("ALLAY", "1.19", (Class<? extends MyPet>)MyAllay.class, (Compat<?>)new Compat<String>().v("1.19", "allay").search()), 
    Armadillo("ARMADILLO", "1.20.5", (Class<? extends MyPet>)MyArmadillo.class, (Compat<?>)new Compat<String>().v("1.20.5", "armadillo").search()), 
    Bat("BAT", "1.7.10", (Class<? extends MyPet>)MyBat.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 65).v("1.13", (Integer)"bat").search()), 
    Bee("BEE", "1.15", (Class<? extends MyPet>)MyBee.class, (Compat<?>)new Compat<String>().v("1.13", "bee").search()), 
    Blaze("BLAZE", "1.7.10", (Class<? extends MyPet>)MyBlaze.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 61).v("1.13", (Integer)"blaze").search()), 
    Bogged("BOGGED", "1.21", (Class<? extends MyPet>)MyBogged.class, (Compat<?>)new Compat<String>().v("1.21", "bogged").search()), 
    Breeze("BREEZE", "1.21", (Class<? extends MyPet>)MyBreeze.class, (Compat<?>)new Compat<String>().v("1.21", "breeze").search()), 
    Camel("CAMEL", "1.20", (Class<? extends MyPet>)MyCat.class, (Compat<?>)new Compat<String>().v("1.20", "camel").search()), 
    Cat("CAT", "1.14", (Class<? extends MyPet>)MyCat.class, (Compat<?>)new Compat<String>().v("1.14", "cat").search()), 
    CaveSpider("CAVE_SPIDER", "1.7.10", (Class<? extends MyPet>)MyCaveSpider.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 59).v("1.13", (Integer)"cave_spider").search()), 
    Chicken("CHICKEN", "1.7.10", (Class<? extends MyPet>)MyChicken.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 93).v("1.13", (Integer)"chicken").search()), 
    Cod("COD", "1.13", (Class<? extends MyPet>)MyCod.class, (Compat<?>)new Compat<String>().v("1.13", "cod").search()), 
    Cow("COW", "1.7.10", (Class<? extends MyPet>)MyCow.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 92).v("1.13", (Integer)"cow").search()), 
    Creeper("CREEPER", "1.7.10", (Class<? extends MyPet>)MyCreeper.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 50).v("1.13", (Integer)"creeper").search()), 
    Dolphin("DOLPHIN", "1.13", (Class<? extends MyPet>)MyDolphin.class, (Compat<?>)new Compat<String>().v("1.13", "dolphin").search()), 
    Donkey("DONKEY", "1.11", (Class<? extends MyPet>)MyDonkey.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 31).v("1.13", (Integer)"donkey").search()), 
    Drowned("DROWNED", "1.13", (Class<? extends MyPet>)MyDrowned.class, (Compat<?>)new Compat<String>().v("1.13", "drowned").search()), 
    ElderGuardian("ELDER_GUARDIAN", "1.11", (Class<? extends MyPet>)MyElderGuardian.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 4).v("1.13", (Integer)"elder_guardian").search()), 
    EnderDragon("ENDER_DRAGON", "1.7.10", (Class<? extends MyPet>)MyEnderDragon.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 63).v("1.13", (Integer)"ender_dragon").search()), 
    Enderman("ENDERMAN", "1.7.10", (Class<? extends MyPet>)MyEnderman.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 58).v("1.13", (Integer)"enderman").search()), 
    Endermite("ENDERMITE", "1.8", (Class<? extends MyPet>)MyEndermite.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 67).v("1.13", (Integer)"endermite").search()), 
    Evoker("EVOKER", "1.11", (Class<? extends MyPet>)MyEvoker.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 34).v("1.13", (Integer)"evoker").search()), 
    Fox("FOX", "1.14", (Class<? extends MyPet>)MyFox.class, (Compat<?>)new Compat<String>().v("1.14", "fox").search()), 
    Frog("FROG", "1.19", (Class<? extends MyPet>)MyFrog.class, (Compat<?>)new Compat<String>().v("1.19", "frog").search()), 
    Ghast("GHAST", "1.7.10", (Class<? extends MyPet>)MyGhast.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 56).v("1.13", (Integer)"ghast").search()), 
    Goat("GOAT", "1.17", (Class<? extends MyPet>)MyGoat.class, (Compat<?>)new Compat<String>().v("1.17", "goat").search()), 
    Giant("GIANT", "1.7.10", (Class<? extends MyPet>)MyGiant.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 53).v("1.13", (Integer)"giant").search()), 
    GlowSquid("GLOW_SQUID", "1.17", (Class<? extends MyPet>)MyGlowSquid.class, (Compat<?>)new Compat<String>().v("1.17", "glow_squid").search()), 
    Guardian("GUARDIAN", "1.8", (Class<? extends MyPet>)MyGuardian.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 68).v("1.13", (Integer)"guardian").search()), 
    Horse("HORSE", "1.7.10", (Class<? extends MyPet>)MyHorse.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 100).v("1.13", (Integer)"horse").search()), 
    Hoglin("HOGLIN", "1.16", (Class<? extends MyPet>)MyHoglin.class, (Compat<?>)new Compat<String>().v("1.16", "hoglin").search()), 
    Husk("HUSK", "1.11", (Class<? extends MyPet>)MyHusk.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 23).v("1.13", (Integer)"husk").search()), 
    Illusioner("ILLUSIONER", "1.12", (Class<? extends MyPet>)MyIllusioner.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 37).v("1.13", (Integer)"illusioner").search()), 
    IronGolem("IRON_GOLEM", "1.7.10", (Class<? extends MyPet>)MyIronGolem.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 99).v("1.13", (Integer)"iron_golem").search()), 
    Llama("LLAMA", "1.11", (Class<? extends MyPet>)MyLlama.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 103).v("1.13", (Integer)"llama").search()), 
    MagmaCube("MAGMA_CUBE", "1.7.10", (Class<? extends MyPet>)MyMagmaCube.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 62).v("1.13", (Integer)"magma_cube").search()), 
    Mooshroom((String)new Compat<String>().v("1.7.10", "MUSHROOM_COW").v("1.20.6", "MOOSHROOM").search().get(), "1.7.10", (Class<? extends MyPet>)MyMooshroom.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 96).v("1.13", (Integer)"mooshroom").search()), 
    Mule("MULE", "1.11", (Class<? extends MyPet>)MyMule.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 32).v("1.13", (Integer)"mule").search()), 
    Ocelot("OCELOT", "1.7.10", (Class<? extends MyPet>)MyOcelot.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 98).v("1.13", (Integer)"ocelot").search()), 
    Panda("PANDA", "1.14", (Class<? extends MyPet>)MyPanda.class, (Compat<?>)new Compat<String>().v("1.14", "panda").search()), 
    Parrot("PARROT", "1.12", (Class<? extends MyPet>)MyParrot.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 105).v("1.13", (Integer)"parrot").search()), 
    Phantom("PHANTOM", "1.13", (Class<? extends MyPet>)MyPhantom.class, (Compat<?>)new Compat<String>().v("1.13", "phantom").search()), 
    Pig("PIG", "1.7.10", (Class<? extends MyPet>)MyPig.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 90).v("1.13", (Integer)"pig").search()), 
    Piglin("PIGLIN", "1.16", (Class<? extends MyPet>)MyPiglin.class, (Compat<?>)new Compat<String>().v("1.16", "piglin").search()), 
    PiglinBrute("PIGLIN_BRUTE", "1.16.2", (Class<? extends MyPet>)MyPiglin.class, (Compat<?>)new Compat<String>().v("1.16.2", "piglin_brute").search()), 
    PigZombie("PIG_ZOMBIE", "1.7.10", (Class<? extends MyPet>)MyPigZombie.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 57).v("1.13", (Integer)"zombie_pigman").removedAt("1.16").search()), 
    Pillager("PILLAGER", "1.14", (Class<? extends MyPet>)MyPillager.class, (Compat<?>)new Compat<String>().v("1.14", "pillager").search()), 
    PolarBear("POLAR_BEAR", "1.10", (Class<? extends MyPet>)MyPolarBear.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 102).v("1.13", (Integer)"polar_bear").search()), 
    Pufferfish("PUFFERFISH", "1.13", (Class<? extends MyPet>)MyPufferfish.class, (Compat<?>)new Compat<String>().v("1.13", "pufferfish").search()), 
    Rabbit("RABBIT", "1.8", (Class<? extends MyPet>)MyRabbit.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 101).v("1.13", (Integer)"rabbit").search()), 
    Ravager("RAVAGER", "1.14", (Class<? extends MyPet>)MyRavager.class, (Compat<?>)new Compat<String>().v("1.14", "ravager").search()), 
    Salmon("SALMON", "1.13", (Class<? extends MyPet>)MySalmon.class, (Compat<?>)new Compat<String>().v("1.13", "salmon").search()), 
    Sheep("SHEEP", "1.7.10", (Class<? extends MyPet>)MySheep.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 91).v("1.13", (Integer)"sheep").search()), 
    Silverfish("SILVERFISH", "1.7.10", (Class<? extends MyPet>)MySilverfish.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 60).v("1.13", (Integer)"silverfish").search()), 
    Skeleton("SKELETON", "1.7.10", (Class<? extends MyPet>)MySkeleton.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 51).v("1.13", (Integer)"skeleton").search()), 
    SkeletonHorse("SKELETON_HORSE", "1.11", (Class<? extends MyPet>)MySkeletonHorse.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 28).v("1.13", (Integer)"skeleton_horse").search()), 
    Slime("SLIME", "1.7.10", (Class<? extends MyPet>)MySlime.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 55).v("1.13", (Integer)"slime").search()), 
    Sniffer("SNIFFER", "1.20", (Class<? extends MyPet>)MySniffer.class, (Compat<?>)new Compat<String>().v("1.20", "sniffer").search()), 
    Snowman((String)new Compat<String>().v("1.7.10", "SNOWMAN").v("1.20.6", "SNOW_GOLEM").search().get(), "1.7.10", (Class<? extends MyPet>)MySnowman.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 97).v("1.13", (Integer)"snow_golem").search()), 
    Spider("SPIDER", "1.7.10", (Class<? extends MyPet>)MySpider.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 52).v("1.13", (Integer)"spider").search()), 
    Squid("SQUID", "1.7.10", (Class<? extends MyPet>)MySquid.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 94).v("1.13", (Integer)"squid").search()), 
    Stray("STRAY", "1.11", (Class<? extends MyPet>)MyStray.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 6).v("1.13", (Integer)"stray").search()), 
    Strider("STRIDER", "1.16", (Class<? extends MyPet>)MyStray.class, (Compat<?>)new Compat<String>().v("1.16", "strider").search()), 
    Tadpole("TADPOLE", "1.19", (Class<? extends MyPet>)MyTadpole.class, (Compat<?>)new Compat<String>().v("1.19", "tadpole").search()), 
    TraderLlama("TRADER_LLAMA", "1.14", (Class<? extends MyPet>)MyTraderLlama.class, (Compat<?>)new Compat<String>().v("1.14", "trader_llama").search()), 
    TropicalFish("TROPICAL_FISH", "1.13", (Class<? extends MyPet>)MyTropicalFish.class, (Compat<?>)new Compat<String>().v("1.13", "tropical_fish").search()), 
    Turtle("TURTLE", "1.13", (Class<? extends MyPet>)MyTurtle.class, (Compat<?>)new Compat<String>().v("1.13", "turtle").search()), 
    Vex("VEX", "1.11", (Class<? extends MyPet>)MyVex.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 35).v("1.13", (Integer)"vex").search()), 
    Villager("VILLAGER", "1.7.10", (Class<? extends MyPet>)MyVillager.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 120).v("1.13", (Integer)"villager").search()), 
    Vindicator("VINDICATOR", "1.11", (Class<? extends MyPet>)MyVindicator.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 36).v("1.13", (Integer)"vindicator").search()), 
    Warden("WARDEN", "1.19", (Class<? extends MyPet>)MyWarden.class, (Compat<?>)new Compat<String>().v("1.19", "warden").search()), 
    WanderingTrader("WANDERING_TRADER", "1.14", (Class<? extends MyPet>)MyWanderingTrader.class, (Compat<?>)new Compat<String>().v("1.14", "wandering_trader").search()), 
    Witch("WITCH", "1.7.10", (Class<? extends MyPet>)MyWitch.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 66).v("1.13", (Integer)"witch").search()), 
    Wither("WITHER", "1.7.10", (Class<? extends MyPet>)MyWither.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 64).v("1.13", (Integer)"wither").search()), 
    WitherSkeleton("WITHER_SKELETON", "1.11", (Class<? extends MyPet>)MyWitherSkeleton.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 5).v("1.13", (Integer)"wither_skeleton").search()), 
    Wolf("WOLF", "1.7.10", (Class<? extends MyPet>)MyWolf.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 95).v("1.13", (Integer)"wolf").search()), 
    Zoglin("ZOGLIN", "1.16", (Class<? extends MyPet>)MyZoglin.class, (Compat<?>)new Compat<String>().v("1.16", "zoglin").search()), 
    Zombie("ZOMBIE", "1.7.10", (Class<? extends MyPet>)MyZombie.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 54).v("1.13", (Integer)"zombie").search()), 
    ZombieHorse("ZOMBIE_HORSE", "1.11", (Class<? extends MyPet>)MyZombieHorse.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 29).v("1.13", (Integer)"zombie_horse").search()), 
    ZombifiedPiglin("ZOMBIFIED_PIGLIN", "1.16", (Class<? extends MyPet>)MyZombifiedPiglin.class, (Compat<?>)new Compat<String>().v("1.16", "zombified_piglin").search()), 
    ZombieVillager("ZOMBIE_VILLAGER", "1.11", (Class<? extends MyPet>)MyZombieVillager.class, (Compat<?>)new Compat<Integer>().v("1.7.10", 27).v("1.13", (Integer)"zombie_villager").search());
    
    private final String bukkitName;
    private final String minVersion;
    private final boolean removed;
    private final Object typeID;
    private final Class<? extends MyPet> mypetClass;
    
    private MyPetType(final String bukkitName, final String minecraftVersion, final Class<? extends MyPet> mypetClass, final Compat<?> id) {
        this.bukkitName = bukkitName;
        this.typeID = id.get();
        this.mypetClass = mypetClass;
        this.minVersion = minecraftVersion;
        this.removed = id.isRemoved();
    }
    
    public String getBukkitName() {
        return this.bukkitName;
    }
    
    public <T> T getTypeID() {
        return (T)this.typeID;
    }
    
    public Class<? extends MyPet> getMyPetClass() {
        return this.mypetClass;
    }
    
    public boolean checkMinecraftVersion() {
        return !this.removed && MyPetApi.getCompatUtil().compareWithMinecraftVersion(this.minVersion) >= 0;
    }
    
    public static List<MyPetType> all() {
        final List<MyPetType> all = new LinkedList<MyPetType>();
        for (final MyPetType t : values()) {
            if (t.checkMinecraftVersion()) {
                all.add(t);
            }
        }
        return all;
    }
    
    public static MyPetType byEntityTypeName(final String name) {
        return byEntityTypeName(name, true);
    }
    
    public static MyPetType byEntityTypeName(final String name, final boolean versionCheck) {
        final MyPetType[] values = values();
        final int length = values.length;
        int i = 0;
        while (i < length) {
            final MyPetType t = values[i];
            if (t.getBukkitName().equalsIgnoreCase(name)) {
                if (!versionCheck || t.checkMinecraftVersion()) {
                    return t;
                }
                break;
            }
            else {
                ++i;
            }
        }
        throw new MyPetTypeNotFoundException(name);
    }
    
    public static MyPetType byName(final String name) {
        return byName(name, true);
    }
    
    public static MyPetType byName(final String name, final boolean versionCheck) {
        final MyPetType[] values = values();
        final int length = values.length;
        int i = 0;
        while (i < length) {
            final MyPetType t = values[i];
            if (t.name().equalsIgnoreCase(name)) {
                if (!versionCheck || t.checkMinecraftVersion()) {
                    return t;
                }
                break;
            }
            else {
                ++i;
            }
        }
        throw new MyPetTypeNotFoundException(name);
    }
}

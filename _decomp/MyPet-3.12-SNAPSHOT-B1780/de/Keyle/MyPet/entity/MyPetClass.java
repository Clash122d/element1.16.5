// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.entity;

import de.Keyle.MyPet.entity.types.MyZombifiedPiglin;
import de.Keyle.MyPet.entity.types.MyZombieVillager;
import de.Keyle.MyPet.entity.types.MyZombieHorse;
import de.Keyle.MyPet.entity.types.MyZombie;
import de.Keyle.MyPet.entity.types.MyZoglin;
import de.Keyle.MyPet.entity.types.MyVindicator;
import de.Keyle.MyPet.entity.types.MyVillager;
import de.Keyle.MyPet.entity.types.MyVex;
import de.Keyle.MyPet.entity.types.MyWolf;
import de.Keyle.MyPet.entity.types.MyWitherSkeleton;
import de.Keyle.MyPet.entity.types.MyWither;
import de.Keyle.MyPet.entity.types.MyWitch;
import de.Keyle.MyPet.entity.types.MyWanderingTrader;
import de.Keyle.MyPet.entity.types.MyWarden;
import de.Keyle.MyPet.entity.types.MyTurtle;
import de.Keyle.MyPet.entity.types.MyTropicalFish;
import de.Keyle.MyPet.entity.types.MyTraderLlama;
import de.Keyle.MyPet.entity.types.MyTadpole;
import de.Keyle.MyPet.entity.types.MyStrider;
import de.Keyle.MyPet.entity.types.MyStray;
import de.Keyle.MyPet.entity.types.MySquid;
import de.Keyle.MyPet.entity.types.MySpider;
import de.Keyle.MyPet.entity.types.MySnowman;
import de.Keyle.MyPet.entity.types.MySniffer;
import de.Keyle.MyPet.entity.types.MySlime;
import de.Keyle.MyPet.entity.types.MySkeletonHorse;
import de.Keyle.MyPet.entity.types.MySkeleton;
import de.Keyle.MyPet.entity.types.MySilverfish;
import de.Keyle.MyPet.entity.types.MySheep;
import de.Keyle.MyPet.entity.types.MySalmon;
import de.Keyle.MyPet.entity.types.MyRavager;
import de.Keyle.MyPet.entity.types.MyRabbit;
import de.Keyle.MyPet.entity.types.MyPufferfish;
import de.Keyle.MyPet.entity.types.MyPolarBear;
import de.Keyle.MyPet.entity.types.MyPillager;
import de.Keyle.MyPet.entity.types.MyPigZombie;
import de.Keyle.MyPet.entity.types.MyPiglinBrute;
import de.Keyle.MyPet.entity.types.MyPiglin;
import de.Keyle.MyPet.entity.types.MyPig;
import de.Keyle.MyPet.entity.types.MyPhantom;
import de.Keyle.MyPet.entity.types.MyParrot;
import de.Keyle.MyPet.entity.types.MyPanda;
import de.Keyle.MyPet.entity.types.MyOcelot;
import de.Keyle.MyPet.entity.types.MyMule;
import de.Keyle.MyPet.entity.types.MyMooshroom;
import de.Keyle.MyPet.entity.types.MyMagmaCube;
import de.Keyle.MyPet.entity.types.MyLlama;
import de.Keyle.MyPet.entity.types.MyIronGolem;
import de.Keyle.MyPet.entity.types.MyIllusioner;
import de.Keyle.MyPet.entity.types.MyHusk;
import de.Keyle.MyPet.entity.types.MyHorse;
import de.Keyle.MyPet.entity.types.MyHoglin;
import de.Keyle.MyPet.entity.types.MyGuardian;
import de.Keyle.MyPet.entity.types.MyGiant;
import de.Keyle.MyPet.entity.types.MyGoat;
import de.Keyle.MyPet.entity.types.MyGlowSquid;
import de.Keyle.MyPet.entity.types.MyGhast;
import de.Keyle.MyPet.entity.types.MyFox;
import de.Keyle.MyPet.entity.types.MyFrog;
import de.Keyle.MyPet.entity.types.MyEvoker;
import de.Keyle.MyPet.entity.types.MyEndermite;
import de.Keyle.MyPet.entity.types.MyEnderman;
import de.Keyle.MyPet.entity.types.MyEnderDragon;
import de.Keyle.MyPet.entity.types.MyElderGuardian;
import de.Keyle.MyPet.entity.types.MyDrowned;
import de.Keyle.MyPet.entity.types.MyDonkey;
import de.Keyle.MyPet.entity.types.MyDolphin;
import de.Keyle.MyPet.entity.types.MyCreeper;
import de.Keyle.MyPet.entity.types.MyCow;
import de.Keyle.MyPet.entity.types.MyCod;
import de.Keyle.MyPet.entity.types.MyChicken;
import de.Keyle.MyPet.entity.types.MyCaveSpider;
import de.Keyle.MyPet.entity.types.MyCat;
import de.Keyle.MyPet.entity.types.MyCamel;
import de.Keyle.MyPet.entity.types.MyBreeze;
import de.Keyle.MyPet.entity.types.MyBogged;
import de.Keyle.MyPet.entity.types.MyBlaze;
import de.Keyle.MyPet.entity.types.MyBee;
import de.Keyle.MyPet.entity.types.MyBat;
import de.Keyle.MyPet.entity.types.MyAxolotl;
import de.Keyle.MyPet.entity.types.MyArmadillo;
import de.Keyle.MyPet.entity.types.MyAllay;
import java.lang.reflect.Constructor;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.api.entity.MyPetType;

public enum MyPetClass
{
    Allay((Class<? extends MyPet>)MyAllay.class), 
    Armadillo((Class<? extends MyPet>)MyArmadillo.class), 
    Axolotl((Class<? extends MyPet>)MyAxolotl.class), 
    Bat((Class<? extends MyPet>)MyBat.class), 
    Bee((Class<? extends MyPet>)MyBee.class), 
    Blaze((Class<? extends MyPet>)MyBlaze.class), 
    Bogged((Class<? extends MyPet>)MyBogged.class), 
    Breeze((Class<? extends MyPet>)MyBreeze.class), 
    Camel((Class<? extends MyPet>)MyCamel.class), 
    Cat((Class<? extends MyPet>)MyCat.class), 
    CaveSpider((Class<? extends MyPet>)MyCaveSpider.class), 
    Chicken((Class<? extends MyPet>)MyChicken.class), 
    Cod((Class<? extends MyPet>)MyCod.class), 
    Cow((Class<? extends MyPet>)MyCow.class), 
    Creeper((Class<? extends MyPet>)MyCreeper.class), 
    Dolphin((Class<? extends MyPet>)MyDolphin.class), 
    Donkey((Class<? extends MyPet>)MyDonkey.class), 
    Drowned((Class<? extends MyPet>)MyDrowned.class), 
    ElderGuardian((Class<? extends MyPet>)MyElderGuardian.class), 
    EnderDragon((Class<? extends MyPet>)MyEnderDragon.class), 
    Enderman((Class<? extends MyPet>)MyEnderman.class), 
    Endermite((Class<? extends MyPet>)MyEndermite.class), 
    Evoker((Class<? extends MyPet>)MyEvoker.class), 
    Frog((Class<? extends MyPet>)MyFrog.class), 
    Fox((Class<? extends MyPet>)MyFox.class), 
    Ghast((Class<? extends MyPet>)MyGhast.class), 
    GlowSquid((Class<? extends MyPet>)MyGlowSquid.class), 
    Goat((Class<? extends MyPet>)MyGoat.class), 
    Giant((Class<? extends MyPet>)MyGiant.class), 
    Guardian((Class<? extends MyPet>)MyGuardian.class), 
    Hoglin((Class<? extends MyPet>)MyHoglin.class), 
    Horse((Class<? extends MyPet>)MyHorse.class), 
    Husk((Class<? extends MyPet>)MyHusk.class), 
    Illusioner((Class<? extends MyPet>)MyIllusioner.class), 
    IronGolem((Class<? extends MyPet>)MyIronGolem.class), 
    Llama((Class<? extends MyPet>)MyLlama.class), 
    MagmaCube((Class<? extends MyPet>)MyMagmaCube.class), 
    Mooshroom((Class<? extends MyPet>)MyMooshroom.class), 
    Mule((Class<? extends MyPet>)MyMule.class), 
    Ocelot((Class<? extends MyPet>)MyOcelot.class), 
    Panda((Class<? extends MyPet>)MyPanda.class), 
    Parrot((Class<? extends MyPet>)MyParrot.class), 
    Phantom((Class<? extends MyPet>)MyPhantom.class), 
    Pig((Class<? extends MyPet>)MyPig.class), 
    Piglin((Class<? extends MyPet>)MyPiglin.class), 
    PiglinBrute((Class<? extends MyPet>)MyPiglinBrute.class), 
    PigZombie((Class<? extends MyPet>)MyPigZombie.class), 
    Pillager((Class<? extends MyPet>)MyPillager.class), 
    PolarBear((Class<? extends MyPet>)MyPolarBear.class), 
    Pufferfish((Class<? extends MyPet>)MyPufferfish.class), 
    Rabbit((Class<? extends MyPet>)MyRabbit.class), 
    Ravager((Class<? extends MyPet>)MyRavager.class), 
    Salmon((Class<? extends MyPet>)MySalmon.class), 
    Sheep((Class<? extends MyPet>)MySheep.class), 
    Silverfish((Class<? extends MyPet>)MySilverfish.class), 
    Skeleton((Class<? extends MyPet>)MySkeleton.class), 
    SkeletonHorse((Class<? extends MyPet>)MySkeletonHorse.class), 
    Slime((Class<? extends MyPet>)MySlime.class), 
    Sniffer((Class<? extends MyPet>)MySniffer.class), 
    Snowman((Class<? extends MyPet>)MySnowman.class), 
    Spider((Class<? extends MyPet>)MySpider.class), 
    Squid((Class<? extends MyPet>)MySquid.class), 
    Stray((Class<? extends MyPet>)MyStray.class), 
    Strider((Class<? extends MyPet>)MyStrider.class), 
    Tadpole((Class<? extends MyPet>)MyTadpole.class), 
    TraderLlama((Class<? extends MyPet>)MyTraderLlama.class), 
    TropicalFish((Class<? extends MyPet>)MyTropicalFish.class), 
    Turtle((Class<? extends MyPet>)MyTurtle.class), 
    Warden((Class<? extends MyPet>)MyWarden.class), 
    WanderingTrader((Class<? extends MyPet>)MyWanderingTrader.class), 
    Witch((Class<? extends MyPet>)MyWitch.class), 
    Wither((Class<? extends MyPet>)MyWither.class), 
    WitherSkeleton((Class<? extends MyPet>)MyWitherSkeleton.class), 
    Wolf((Class<? extends MyPet>)MyWolf.class), 
    Vex((Class<? extends MyPet>)MyVex.class), 
    Villager((Class<? extends MyPet>)MyVillager.class), 
    Vindicator((Class<? extends MyPet>)MyVindicator.class), 
    Zoglin((Class<? extends MyPet>)MyZoglin.class), 
    Zombie((Class<? extends MyPet>)MyZombie.class), 
    ZombieHorse((Class<? extends MyPet>)MyZombieHorse.class), 
    ZombieVillager((Class<? extends MyPet>)MyZombieVillager.class), 
    ZombifiedPiglin((Class<? extends MyPet>)MyZombifiedPiglin.class);
    
    private final Class<? extends MyPet> clazz;
    
    private MyPetClass(final Class<? extends MyPet> clazz) {
        this.clazz = clazz;
    }
    
    public static MyPetClass getByMyPetType(final MyPetType type) {
        return valueOf(type.name());
    }
    
    public Class<? extends MyPet> getMyPetClass() {
        return this.clazz;
    }
    
    public MyPet getNewMyPetInstance(final MyPetPlayer owner) {
        try {
            final Constructor<?> ctor = this.clazz.getConstructor(MyPetPlayer.class);
            final Object obj = ctor.newInstance(owner);
            if (obj instanceof MyPet) {
                return (MyPet)obj;
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_16_R3.entity;

import java.util.HashMap;
import net.minecraft.server.v1_16_R3.EntityPigZombie;
import net.minecraft.server.v1_16_R3.EntityHorseZombie;
import net.minecraft.server.v1_16_R3.EntityZoglin;
import net.minecraft.server.v1_16_R3.EntityWolf;
import net.minecraft.server.v1_16_R3.EntityWither;
import net.minecraft.server.v1_16_R3.EntityWitch;
import net.minecraft.server.v1_16_R3.EntityInsentient;
import net.minecraft.server.v1_16_R3.EntityVindicator;
import net.minecraft.server.v1_16_R3.EntityVillager;
import net.minecraft.server.v1_16_R3.EntityVex;
import net.minecraft.server.v1_16_R3.EntityTurtle;
import net.minecraft.server.v1_16_R3.EntityStrider;
import net.minecraft.server.v1_16_R3.EntitySquid;
import net.minecraft.server.v1_16_R3.EntitySpider;
import net.minecraft.server.v1_16_R3.EntitySnowman;
import net.minecraft.server.v1_16_R3.EntityHorseSkeleton;
import net.minecraft.server.v1_16_R3.EntitySkeletonAbstract;
import net.minecraft.server.v1_16_R3.EntitySilverfish;
import net.minecraft.server.v1_16_R3.EntityShulker;
import net.minecraft.server.v1_16_R3.EntitySheep;
import net.minecraft.server.v1_16_R3.EntityRavager;
import net.minecraft.server.v1_16_R3.EntityRabbit;
import net.minecraft.server.v1_16_R3.EntityPolarBear;
import net.minecraft.server.v1_16_R3.EntityHuman;
import net.minecraft.server.v1_16_R3.EntityPillager;
import net.minecraft.server.v1_16_R3.EntityPiglinBrute;
import net.minecraft.server.v1_16_R3.EntityPiglin;
import net.minecraft.server.v1_16_R3.EntityPig;
import net.minecraft.server.v1_16_R3.EntityMonster;
import net.minecraft.server.v1_16_R3.EntityParrot;
import net.minecraft.server.v1_16_R3.EntityPanda;
import net.minecraft.server.v1_16_R3.EntityOcelot;
import net.minecraft.server.v1_16_R3.EntityMagmaCube;
import net.minecraft.server.v1_16_R3.EntityLlama;
import net.minecraft.server.v1_16_R3.EntityIronGolem;
import net.minecraft.server.v1_16_R3.EntityIllagerIllusioner;
import net.minecraft.server.v1_16_R3.EntityHorseAbstract;
import net.minecraft.server.v1_16_R3.EntityHoglin;
import net.minecraft.server.v1_16_R3.EntityGuardian;
import net.minecraft.server.v1_16_R3.EntityGiantZombie;
import net.minecraft.server.v1_16_R3.EntityGhast;
import net.minecraft.server.v1_16_R3.EntityFox;
import net.minecraft.server.v1_16_R3.EntityEvoker;
import net.minecraft.server.v1_16_R3.EntityEnderDragon;
import net.minecraft.server.v1_16_R3.EntityEndermite;
import net.minecraft.server.v1_16_R3.EntityEnderman;
import net.minecraft.server.v1_16_R3.EntityGuardianElder;
import net.minecraft.server.v1_16_R3.EntityZombie;
import net.minecraft.server.v1_16_R3.EntityHorseChestedAbstract;
import net.minecraft.server.v1_16_R3.EntityDolphin;
import net.minecraft.server.v1_16_R3.EntityCreeper;
import net.minecraft.server.v1_16_R3.EntityCow;
import net.minecraft.server.v1_16_R3.EntityFish;
import net.minecraft.server.v1_16_R3.EntityChicken;
import net.minecraft.server.v1_16_R3.EntityCaveSpider;
import net.minecraft.server.v1_16_R3.EntityCat;
import net.minecraft.server.v1_16_R3.EntityBlaze;
import net.minecraft.server.v1_16_R3.EntityBee;
import net.minecraft.server.v1_16_R3.EntityBat;
import net.minecraft.server.v1_16_R3.AttributeProvider;
import net.minecraft.server.v1_16_R3.EntityLiving;
import net.minecraft.server.v1_16_R3.EntityTypes;

public class MyAttributeDefaults
{
    private static final FastMap<EntityTypes<? extends EntityLiving>, AttributeProvider> defaultAttribute;
    
    public static AttributeProvider getAttribute(final EntityTypes<?> types) {
        return MyAttributeDefaults.defaultAttribute.get(types);
    }
    
    public static void registerCustomEntityTypes(final EntityTypes<? extends EntityLiving> customType, final EntityTypes<? extends EntityLiving> rootType) {
        MyAttributeDefaults.defaultAttribute.put(customType, getAttribute(rootType));
    }
    
    static {
        defaultAttribute = new FastMap<EntityTypes<? extends EntityLiving>, AttributeProvider>();
        MyAttributeDefaults.defaultAttribute.putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ARMOR_STAND, EntityLiving.cL().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.BAT, EntityBat.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.BEE, EntityBee.eZ().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.BLAZE, EntityBlaze.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.CAT, EntityCat.fa().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.CAVE_SPIDER, EntityCaveSpider.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.CHICKEN, EntityChicken.eK().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.COD, EntityFish.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.COW, EntityCow.eK().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.CREEPER, EntityCreeper.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.DOLPHIN, EntityDolphin.eM().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.DONKEY, EntityHorseChestedAbstract.eL().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.DROWNED, EntityZombie.eS().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ELDER_GUARDIAN, EntityGuardianElder.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ENDERMAN, EntityEnderman.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ENDERMITE, EntityEndermite.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ENDER_DRAGON, EntityEnderDragon.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.EVOKER, EntityEvoker.eK().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.FOX, EntityFox.eK().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.GHAST, EntityGhast.eJ().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.GIANT, EntityGiantZombie.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.GUARDIAN, EntityGuardian.eM().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.HOGLIN, EntityHoglin.eK().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.HORSE, EntityHorseAbstract.fi().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.HUSK, EntityZombie.eS().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ILLUSIONER, EntityIllagerIllusioner.eK().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.IRON_GOLEM, EntityIronGolem.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.LLAMA, EntityLlama.fw().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.MAGMA_CUBE, EntityMagmaCube.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.MOOSHROOM, EntityCow.eK().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.MULE, EntityHorseChestedAbstract.eL().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.OCELOT, EntityOcelot.eK().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.PANDA, EntityPanda.eY().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.PARROT, EntityParrot.eU().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.PHANTOM, EntityMonster.eR().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.PIG, EntityPig.eK().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.PIGLIN, EntityPiglin.eT().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.PIGLIN_BRUTE, EntityPiglinBrute.eS().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.PILLAGER, EntityPillager.eK().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.PLAYER, EntityHuman.ep().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.POLAR_BEAR, EntityPolarBear.eK().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.PUFFERFISH, EntityFish.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.RABBIT, EntityRabbit.eL().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.RAVAGER, EntityRavager.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.SALMON, EntityFish.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.SHEEP, EntitySheep.eK().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.SHULKER, EntityShulker.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.SILVERFISH, EntitySilverfish.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.SKELETON, EntitySkeletonAbstract.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.SKELETON_HORSE, EntityHorseSkeleton.eL().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.SLIME, EntityMonster.eR().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.SNOW_GOLEM, EntitySnowman.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.SPIDER, EntitySpider.eK().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.SQUID, EntitySquid.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.STRAY, EntitySkeletonAbstract.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.STRIDER, EntityStrider.eM().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.TRADER_LLAMA, EntityLlama.fw().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.TROPICAL_FISH, EntityFish.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.TURTLE, EntityTurtle.eM().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.VEX, EntityVex.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.VILLAGER, EntityVillager.eY().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.VINDICATOR, EntityVindicator.eK().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.WANDERING_TRADER, EntityInsentient.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.WITCH, EntityWitch.eK().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.WITHER, EntityWither.eK().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.WITHER_SKELETON, EntitySkeletonAbstract.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.WOLF, EntityWolf.eU().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ZOGLIN, EntityZoglin.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ZOMBIE, EntityZombie.eS().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ZOMBIE_HORSE, EntityHorseZombie.eL().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ZOMBIE_VILLAGER, EntityZombie.eS().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ZOMBIFIED_PIGLIN, EntityPigZombie.eW().a());
    }
    
    static class FastMap<K, V> extends HashMap<K, V>
    {
        public FastMap<K, V> putFast(final K key, final V value) {
            this.put(key, value);
            return this;
        }
    }
}

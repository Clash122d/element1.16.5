// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R3.entity;

import java.util.HashMap;
import net.minecraft.world.entity.monster.EntityPigZombie;
import net.minecraft.world.entity.monster.EntityZombieVillager;
import net.minecraft.world.entity.animal.horse.EntityHorseZombie;
import net.minecraft.world.entity.monster.EntityZombie;
import net.minecraft.world.entity.monster.EntityZoglin;
import net.minecraft.world.entity.animal.EntityWolf;
import net.minecraft.world.entity.monster.EntitySkeletonWither;
import net.minecraft.world.entity.boss.wither.EntityWither;
import net.minecraft.world.entity.monster.EntityWitch;
import net.minecraft.world.entity.monster.warden.Warden;
import net.minecraft.world.entity.npc.EntityVillagerTrader;
import net.minecraft.world.entity.monster.EntityVindicator;
import net.minecraft.world.entity.npc.EntityVillager;
import net.minecraft.world.entity.monster.EntityVex;
import net.minecraft.world.entity.animal.EntityTurtle;
import net.minecraft.world.entity.animal.EntityTropicalFish;
import net.minecraft.world.entity.animal.horse.EntityLlamaTrader;
import net.minecraft.world.entity.animal.frog.Tadpole;
import net.minecraft.world.entity.monster.EntityStrider;
import net.minecraft.world.entity.monster.EntitySkeletonStray;
import net.minecraft.world.entity.animal.EntitySquid;
import net.minecraft.world.entity.monster.EntitySpider;
import net.minecraft.world.entity.animal.EntitySnowman;
import net.minecraft.world.entity.animal.sniffer.Sniffer;
import net.minecraft.world.entity.monster.EntitySlime;
import net.minecraft.world.entity.animal.horse.EntityHorseSkeleton;
import net.minecraft.world.entity.monster.EntitySkeleton;
import net.minecraft.world.entity.monster.EntitySilverfish;
import net.minecraft.world.entity.monster.EntityShulker;
import net.minecraft.world.entity.animal.EntitySheep;
import net.minecraft.world.entity.animal.EntitySalmon;
import net.minecraft.world.entity.monster.EntityRavager;
import net.minecraft.world.entity.animal.EntityRabbit;
import net.minecraft.world.entity.animal.EntityPufferFish;
import net.minecraft.world.entity.animal.EntityPolarBear;
import net.minecraft.world.entity.player.EntityHuman;
import net.minecraft.world.entity.monster.EntityPillager;
import net.minecraft.world.entity.monster.piglin.EntityPiglinBrute;
import net.minecraft.world.entity.monster.piglin.EntityPiglin;
import net.minecraft.world.entity.animal.EntityPig;
import net.minecraft.world.entity.monster.EntityPhantom;
import net.minecraft.world.entity.animal.EntityParrot;
import net.minecraft.world.entity.animal.EntityPanda;
import net.minecraft.world.entity.animal.EntityOcelot;
import net.minecraft.world.entity.animal.horse.EntityHorseMule;
import net.minecraft.world.entity.animal.EntityMushroomCow;
import net.minecraft.world.entity.monster.EntityMagmaCube;
import net.minecraft.world.entity.animal.horse.EntityLlama;
import net.minecraft.world.entity.animal.EntityIronGolem;
import net.minecraft.world.entity.monster.EntityIllagerIllusioner;
import net.minecraft.world.entity.monster.EntityZombieHusk;
import net.minecraft.world.entity.animal.horse.EntityHorse;
import net.minecraft.world.entity.monster.hoglin.EntityHoglin;
import net.minecraft.world.entity.GlowSquid;
import net.minecraft.world.entity.animal.goat.Goat;
import net.minecraft.world.entity.monster.EntityGuardian;
import net.minecraft.world.entity.monster.EntityGiantZombie;
import net.minecraft.world.entity.monster.EntityGhast;
import net.minecraft.world.entity.animal.frog.Frog;
import net.minecraft.world.entity.animal.EntityFox;
import net.minecraft.world.entity.monster.EntityEvoker;
import net.minecraft.world.entity.boss.enderdragon.EntityEnderDragon;
import net.minecraft.world.entity.monster.EntityEndermite;
import net.minecraft.world.entity.monster.EntityEnderman;
import net.minecraft.world.entity.monster.EntityGuardianElder;
import net.minecraft.world.entity.monster.EntityDrowned;
import net.minecraft.world.entity.animal.horse.EntityHorseDonkey;
import net.minecraft.world.entity.animal.EntityDolphin;
import net.minecraft.world.entity.monster.EntityCreeper;
import net.minecraft.world.entity.animal.EntityCow;
import net.minecraft.world.entity.animal.EntityCod;
import net.minecraft.world.entity.animal.EntityChicken;
import net.minecraft.world.entity.monster.EntityCaveSpider;
import net.minecraft.world.entity.animal.EntityCat;
import net.minecraft.world.entity.animal.camel.Camel;
import net.minecraft.world.entity.monster.breeze.Breeze;
import net.minecraft.world.entity.monster.Bogged;
import net.minecraft.world.entity.monster.EntityBlaze;
import net.minecraft.world.entity.animal.EntityBee;
import net.minecraft.world.entity.ambient.EntityBat;
import net.minecraft.world.entity.animal.axolotl.Axolotl;
import net.minecraft.world.entity.animal.armadillo.Armadillo;
import net.minecraft.world.entity.animal.allay.Allay;
import net.minecraft.world.entity.decoration.EntityArmorStand;
import net.minecraft.world.entity.ai.attributes.AttributeProvider;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.EntityTypes;

public class MyAttributeDefaults
{
    private static final FastMap<EntityTypes<? extends EntityLiving>, AttributeProvider> defaultAttribute;
    
    public static AttributeProvider getAttribute(final EntityTypes<?> types) {
        return MyAttributeDefaults.defaultAttribute.get(types);
    }
    
    public static void registerCustomEntityType(final EntityTypes<? extends EntityLiving> customType, final EntityTypes<? extends EntityLiving> rootType) {
        MyAttributeDefaults.defaultAttribute.put(customType, getAttribute(rootType));
    }
    
    static {
        defaultAttribute = new FastMap<EntityTypes<? extends EntityLiving>, AttributeProvider>();
        MyAttributeDefaults.defaultAttribute.putFast((EntityTypes<? extends EntityLiving>)EntityTypes.f, EntityArmorStand.ed().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.c, Allay.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.e, Armadillo.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.h, Axolotl.gu().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.k, EntityBat.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.l, EntityBee.gG().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.o, EntityBlaze.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.q, Bogged.gu().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.r, Breeze.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.t, Camel.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.u, EntityCat.gI().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.v, EntityCaveSpider.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.z, EntityChicken.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.A, EntityCod.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.C, EntityCow.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.E, EntityCreeper.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.H, EntityDolphin.gs().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.I, EntityHorseDonkey.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.K, EntityDrowned.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.M, EntityGuardianElder.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.N, EntityEnderman.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.O, EntityEndermite.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.P, EntityEnderDragon.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.S, EntityEvoker.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aa, EntityFox.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ab, Frog.gs().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ad, EntityGhast.t().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ae, EntityGiantZombie.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ai, EntityGuardian.x().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ah, Goat.t().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ag, GlowSquid.gs().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aj, EntityHoglin.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.al, EntityHorse.gU().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.am, EntityZombieHusk.gv().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.an, EntityIllagerIllusioner.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ap, EntityIronGolem.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ax, EntityLlama.gE().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.az, EntityMagmaCube.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aE, EntityMushroomCow.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aF, EntityHorseMule.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aI, EntityOcelot.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aN, EntityPanda.gF().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aO, EntityParrot.gE().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aP, EntityPhantom.F().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aQ, EntityPig.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aR, EntityPiglin.gy().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aS, EntityPiglinBrute.t().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aT, EntityPillager.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bR, EntityHuman.fX().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aU, EntityPolarBear.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aW, EntityPufferFish.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aX, EntityRabbit.t().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aY, EntityRavager.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aZ, EntitySalmon.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ba, EntitySheep.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bb, EntityShulker.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bd, EntitySilverfish.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.be, EntitySkeleton.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bf, EntityHorseSkeleton.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bg, EntitySlime.F().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bi, Sniffer.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bk, EntitySnowman.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bn, EntitySpider.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bq, EntitySquid.gs().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.br, EntitySkeletonStray.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bs, EntityStrider.t().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bt, Tadpole.gt().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bx, EntityLlamaTrader.gE().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bz, EntityTropicalFish.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bA, EntityTurtle.x().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bB, EntityVex.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bC, EntityVillager.gB().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bD, EntityVindicator.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bE, EntityVillagerTrader.F().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bF, Warden.F().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bH, EntityWitch.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bI, EntityWither.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bJ, EntitySkeletonWither.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bL, EntityWolf.gG().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bM, EntityZoglin.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bN, EntityZombie.gv().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bO, EntityHorseZombie.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bP, EntityZombieVillager.gv().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bQ, EntityPigZombie.gB().a());
    }
    
    static class FastMap<K, V> extends HashMap<K, V>
    {
        public FastMap<K, V> putFast(final K key, final V value) {
            this.put(key, value);
            return this;
        }
    }
}

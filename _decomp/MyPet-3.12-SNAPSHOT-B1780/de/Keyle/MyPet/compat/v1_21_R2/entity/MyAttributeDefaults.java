// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R2.entity;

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
        MyAttributeDefaults.defaultAttribute.putFast((EntityTypes<? extends EntityLiving>)EntityTypes.f, EntityArmorStand.ee().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.c, Allay.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.e, Armadillo.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.h, Axolotl.gq().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.k, EntityBat.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.l, EntityBee.gC().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.o, EntityBlaze.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.q, Bogged.gq().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.r, Breeze.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.t, Camel.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.u, EntityCat.gE().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.v, EntityCaveSpider.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.z, EntityChicken.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.A, EntityCod.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.C, EntityCow.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.F, EntityCreeper.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.I, EntityDolphin.go().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.J, EntityHorseDonkey.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.L, EntityDrowned.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.N, EntityGuardianElder.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.O, EntityEnderman.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.P, EntityEndermite.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.Q, EntityEnderDragon.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.T, EntityEvoker.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ab, EntityFox.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ac, Frog.go().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ae, EntityGhast.t().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.af, EntityGiantZombie.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aj, EntityGuardian.x().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ai, Goat.t().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ah, GlowSquid.go().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ak, EntityHoglin.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.am, EntityHorse.gQ().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.an, EntityZombieHusk.gr().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ao, EntityIllagerIllusioner.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aq, EntityIronGolem.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ay, EntityLlama.gA().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aA, EntityMagmaCube.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aF, EntityMushroomCow.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aG, EntityHorseMule.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aJ, EntityOcelot.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aO, EntityPanda.gB().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aP, EntityParrot.gA().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aQ, EntityPhantom.C().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aR, EntityPig.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aS, EntityPiglin.gu().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aT, EntityPiglinBrute.t().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aU, EntityPillager.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bS, EntityHuman.fX().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aV, EntityPolarBear.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aX, EntityPufferFish.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aY, EntityRabbit.t().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aZ, EntityRavager.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ba, EntitySalmon.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bb, EntitySheep.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bc, EntityShulker.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.be, EntitySilverfish.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bf, EntitySkeleton.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bg, EntityHorseSkeleton.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bh, EntitySlime.C().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bj, Sniffer.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bl, EntitySnowman.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bo, EntitySpider.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.br, EntitySquid.go().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bs, EntitySkeletonStray.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bt, EntityStrider.t().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bu, Tadpole.gp().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.by, EntityLlamaTrader.gA().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bA, EntityTropicalFish.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bB, EntityTurtle.x().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bC, EntityVex.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bD, EntityVillager.gx().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bE, EntityVindicator.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bF, EntityVillagerTrader.C().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bG, Warden.C().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bI, EntityWitch.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bJ, EntityWither.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bK, EntitySkeletonWither.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bM, EntityWolf.gC().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bN, EntityZoglin.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bO, EntityZombie.gr().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bP, EntityHorseZombie.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bQ, EntityZombieVillager.gr().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bR, EntityPigZombie.gx().a());
    }
    
    static class FastMap<K, V> extends HashMap<K, V>
    {
        public FastMap<K, V> putFast(final K key, final V value) {
            this.put(key, value);
            return this;
        }
    }
}
